import { DUMMY_RESPONSE, PREFIX, getJson, get, post, BASEURL } from "./common";

export async function searchBooks(keyword, tag, pageIndex, pageSize) {
    const url = `${PREFIX}/books?keyword=${keyword}&tag=${tag}&pageIndex=${pageIndex}&pageSize=${pageSize}`;
    let books;
    try {
        books = await getJson(url);
    } catch (e) {
        console.log(e);
        books = {
            total: 0,
            items: []
        };
    }
    return books;
}

export async function searchBooksByGraphQL(keyword, tag, pageIndex, pageSize) {
    const url = `${BASEURL}/graphql`;
    const data = {
      query: `
        query searchBooksByGraphQL($keyword: String, $tag: String, $pageIndex: Int!, $pageSize: Int!) {
          searchBooksByGraphQL(
            keyword: $keyword,
            tag: $tag,
            pageIndex: $pageIndex,
            pageSize: $pageSize
          ) {
            total
            items {
              id
              title
              cover
              price
            }
          }
        }
      `,
      variables: {
        keyword: keyword,
        tag: tag,
        pageIndex: pageIndex,
        pageSize: pageSize
      }
    }
    let books;
    try {
        books = await post(url, data);
    } catch (e) {
        console.log(e);
        books = {
            total: 0,
            items: []
        };
    }
    return books.data.searchBooksByGraphQL;
}

export async function getBookById(id) {
    const url = `${PREFIX}/book/${id}`;
    let book;
    try {
        book = await getJson(url);
    } catch (e) {
        console.log(e);
        book = null;
    }
    return book;
}

export async function getBookAuthorByTitle(title) {
    const url = `${PREFIX}/book/author?title=${title}`;
    let author;
    try {
        let response = await get(url);
        author = await response.text();

    } catch (e) {
        console.log(e);
        author = "搜索失败";
    }
    return author;
}

export async function getTop10BestSellingBooks() {
    const url = `${PREFIX}/books/rank`;
    let books;
    try {
        books = await getJson(url);
    } catch (e) {
        console.log(e);
        books = null;
    }
    return books;
}

export async function getBookComments(bookId, pageIndex, pageSize, sort) {
    const url = `${PREFIX}/book/${bookId}/comments?pageIndex=${pageIndex}&pageSize=${pageSize}&sort=${sort}`;
    let comments;
    try {
        comments = await getJson(url);
    } catch (e) {
        console.log(e);
        comments = {
            total: 0,
            items: []
        };
    }
    return comments;
}

export async function addBookComment(bookId, content) {
    const url = `${PREFIX}/book/${bookId}/comments`;
    let res;
    try {
        res = await post(url, { 'content': content });
    } catch (e) {
        console.log(e);
        res = DUMMY_RESPONSE;
    }
    return res;
}