import { Card } from "antd"
import { Link } from "react-router-dom";

const { Meta } = Card;

export default function BookCard({ book }) {
    return <Link to={`/book/${book.id}`}>
        <Card
            hoverable
            className="book-card"
            cover={<img alt={book.title} src={`${process.env.REACT_APP_BASE_URL}${book.cover}`} />}
        >
            <Meta title={book.title} description={`${book.price / 100}元`} />
        </Card>
    </Link>
}