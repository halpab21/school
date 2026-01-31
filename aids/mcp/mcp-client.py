import logging
import sys
import asyncio
from mcp import StdioServerParameters
from mcp.client.stdio import stdio_client
from mcp.client.session import ClientSession

logging.basicConfig(
    level=logging.DEBUG,
    stream=sys.stderr
)


def print_tool_result(result):
    """Safely print tool result, handling both structured and text content."""
    if result.isError:
        print(f"Error: {result.content}")
        return

    # Try structured content first
    if result.structuredContent is not None and 'result' in result.structuredContent:
        print(result.structuredContent['result'])
    # Fall back to text content
    elif result.content:
        print(result.content[0].text)
    else:
        print("No result returned")


async def call_tool():
    server_parameter = StdioServerParameters(
        command='python',
        args=['mcp-server.py']
    )

    async with stdio_client(server_parameter) as (read, write):
        async with ClientSession(read, write) as session:
            logging.debug('Server init')
            await session.initialize()

            tools = await session.list_tools()
            print('tools: ', [tool for tool in tools])
            print(tools)

            server_prompt = await session.list_prompts()
            print('prompts: ', [prompt.name for prompt in server_prompt.prompts])

            result = await session.call_tool('hello')
            print(result)
            print_tool_result(result)

            result = await session.call_tool('echo', {'msg': 'this is a message'})
            print_tool_result(result)

            result = await session.call_tool('add', {'a': 3, 'b': 4})
            print_tool_result(result)


if __name__ == '__main__':
    asyncio.run(call_tool())