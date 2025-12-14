from fastapi import FastAPI
from bookstore_mcp import _search_books

app = FastAPI()

@app.get("/api/books/search")
def search(keyword: str):
    return _search_books(keyword)
