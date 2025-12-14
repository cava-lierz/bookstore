import { BrowserRouter, Route, Routes } from "react-router-dom";
import HomePage from "../page/home";
import LoginPage from "../page/login";
import BookPage from "../page/book";
import CartPage from "../page/cart";
import OrderPage from "../page/order";
import RankPage from "../page/rank";
import ApiPage from "../page/api";
import AIChatPage from "../page/ai_chat";
import { PrivateLayout, BasicLayout } from "./layout";

export default function AppRouter() {
    return <BrowserRouter>
        <Routes>
            {/* Public routes using BasicLayout */}
            <Route element={<BasicLayout />}>
                <Route path="/login" element={<LoginPage />} />
                <Route path="/api-docs" element={<ApiPage />} />
            </Route>

            {/* Protected routes under PrivateLayout (keeps layout mounted) */}
            <Route element={<PrivateLayout />}>
                <Route index element={<HomePage />} />
                <Route path="/book/:id" element={<BookPage />} />
                <Route path="/cart" element={<CartPage />} />
                <Route path="/order" element={<OrderPage />} />
                <Route path="/rank" element={<RankPage />} />
                <Route path="/ai-chat" element={<AIChatPage />} />
                <Route path="/*" element={<HomePage />} />
            </Route>
        </Routes>
    </BrowserRouter>
}