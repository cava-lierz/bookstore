from fastmcp import FastMCP
import mysql.connector

mcp = FastMCP("BookSearchMCP")

def get_connection():
    return mysql.connector.connect(
        host="localhost",
        port=3306,
        user="root",
        password="cava_lierz&2001",
        database="bookstore_new"
    )

def _search_books(keyword: str):
    """
    根据标题搜索书籍。
    """
    conn = get_connection()
    cursor = conn.cursor(dictionary=True)

    keywords = keyword.split()
    sql = "SELECT * FROM book_info WHERE " + " OR ".join(["title LIKE %s" for _ in keywords])
    params = tuple(f"%{k}%" for k in keywords)

    cursor.execute(sql, params)
    rows = cursor.fetchall()

    for row in rows:
        if "price" in row and row["price"] is not None:
            row["price"] = row["price"] / 100

    cursor.close()
    conn.close()

    return rows


@mcp.tool()
def search_books(keyword: str):
    return _search_books(keyword)

if __name__ == "__main__":
    mcp.run()
