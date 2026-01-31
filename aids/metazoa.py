import gzip
import json
import ijson

DUMP_PATH = "wikidata-all.json.gz"  # rename your dump file
METAZOA = "Q729"
EXCLUDED_RANKS = {"Q68947", "Q210999", "Q713623"}  # subspecies, variety, form
SPECIES = "Q7432"

nodes = {}

def ensure_node(qid):
    if qid not in nodes:
        nodes[qid] = {
            "id": qid,
            "name": None,
            "rank": None,
            "description": None,
            "parents": [],
            "children": []
        }

def get_claim_ids(claims, pid):
    return [
        c["mainsnak"]["datavalue"]["value"]["id"]
        for c in claims.get(pid, [])
        if c["mainsnak"].get("datavalue")
    ]

print("Streaming Wikidata dump...")

with gzip.open(DUMP_PATH, "rb") as f:
    for item in ijson.items(f, "item"):
        if item.get("type") != "item":
            continue

        qid = item["id"]
        claims = item.get("claims", {})

        parents = get_claim_ids(claims, "P171")
        rank_ids = get_claim_ids(claims, "P105")

        if not parents:
            continue

        if any(r in EXCLUDED_RANKS for r in rank_ids):
            continue

        ensure_node(qid)

        # label
        labels = item.get("labels", {})
        if "en" in labels:
            nodes[qid]["name"] = labels["en"]["value"]

        # description
        descs = item.get("descriptions", {})
        if "en" in descs:
            nodes[qid]["description"] = descs["en"]["value"]

        # rank
        if rank_ids:
            nodes[qid]["rank"] = rank_ids[0]

        for parent in parents:
            ensure_node(parent)
            nodes[qid]["parents"].append(parent)
            nodes[parent]["children"].append(qid)

print(f"Collected {len(nodes)} raw taxa")

# --- prune everything not under Metazoa --------------------------

def is_under_metazoa(qid, seen=None):
    if qid == METAZOA:
        return True
    if seen is None:
        seen = set()
    if qid in seen:
        return False
    seen.add(qid)
    for p in nodes.get(qid, {}).get("parents", []):
        if is_under_metazoa(p, seen):
            return True
    return False

nodes = {k: v for k, v in nodes.items() if is_under_metazoa(k)}

with open("metazoa_full_to_species.json", "w", encoding="utf-8") as f:
    json.dump(nodes, f, indent=2, ensure_ascii=False)

print(f"Done. Final taxa count: {len(nodes)}")
