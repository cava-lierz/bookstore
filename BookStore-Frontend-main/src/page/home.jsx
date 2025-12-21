import { Card, Space } from "antd";
import BookList from "../components/book_list";
import { useEffect, useState } from "react";
import { useSearchParams } from "react-router-dom";
import { searchBooks, searchBooksByGraphQL } from "../service/book";
import ActiveTag from "../components/active_tag";
import { Input } from 'antd';
import SearchWithAuthorHint from "../components/serach_author_hint";

export default function HomePage() {
    const [books, setBooks] = useState([]);
    const [totalPage, setTotalPage] = useState(0);

    const [searchParams, setSearchParams] = useSearchParams();
    const keyword = searchParams.get("keyword") || "";
    const tag = searchParams.get("tag") || "";
    const pageIndex = searchParams.get("pageIndex") != null ? Number.parseInt(searchParams.get("pageIndex")) : 0;
    const pageSize = searchParams.get("pageSize") != null ? Number.parseInt(searchParams.get("pageSize")) : 10;

    const getBooks = async () => {
        let pagedBooks = await searchBooksByGraphQL(keyword, tag, pageIndex, pageSize);
        let books = pagedBooks.items;
        let totalPage = pagedBooks.total;
        setBooks(books);
        setTotalPage(totalPage);
    };

    useEffect(() => {
        getBooks();
    }, [keyword, tag, pageIndex, pageSize])

    const handleSearch = (keyword) => {
        setSearchParams({
            "keyword": keyword,
            "tag": tag,
            "pageIndex": 0,
            "pageSize": 10
        });
    };

    const handleClearTag = () => {
        setSearchParams({
            "keyword": keyword,
            "tag": "",
            "pageIndex": 0,
            "pageSize": 10
        });
    };

    const handlePageChange = (page) => {
        const currentParams = Object.fromEntries(searchParams.entries()); 
        setSearchParams({ 
            ...currentParams, 
            pageIndex: page - 1
        });
    }

    return <Card className="card-container">
            <Space direction="vertical" size="large" style={{ width: "100%" }}>
                <SearchWithAuthorHint onSearch={handleSearch} />
                <ActiveTag tag={tag} onClear={handleClearTag} />
                <BookList books={books} pageSize={pageSize} total={totalPage * pageSize} current={pageIndex + 1} onPageChange={handlePageChange} />
            </Space>
        </Card>

}