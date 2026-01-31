from mcp.server.fastmcp import FastMCP
import logging

logging.basicConfig(
    level=logging.DEBUG,
    filename='mcp.log'
)

logging.debug('start app')

mcp = FastMCP("simple server") # take care about the variable name

@mcp.tool() # mcp tool
def echo(msg: str) -> str:
    return f'this is the return {msg}'

@mcp.tool(
    name="add",
    description="This function is registered as the 'add' tool. 'a' and 'b' are to be added",
)
def add(a: int, b: int) -> int:
    '''
    'a' und 'b' be added and the result returned


    :param first value:
    :param second value:
    :return result:
    '''
    return a + b

@mcp.tool()
def hello() -> str:
    return 'hello'

@mcp.resource(uri='http://shai/ass')
def get_resource() -> str:
    return 'get resource'

@mcp.prompt()
def get_prompt() -> str:
    return 'get prompt'

if __name__ == '__main__':
    mcp.run(transport='stdio')
