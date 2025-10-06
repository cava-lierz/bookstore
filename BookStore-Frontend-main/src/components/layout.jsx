import { Layout, Space } from "antd";
import { Content, Footer, Header } from "antd/es/layout/layout";
import NavBar from "./navbar";
import { Link, useNavigate, Outlet } from "react-router-dom";
import { useEffect, useState } from "react";
import { getMe } from "../service/user";
import { UserContext } from "../lib/context";
import WebSocketProvider from "./websocket_provider";

export function BasicLayout() {
    return (
        <Layout className="basic-layout">
            <Header className="header"><NavBar user={null} /></Header>
            <Content>
                <Outlet />
            </Content>
            <Footer className="footer">
                <Space direction="vertical">
                    <Link target="_blank" to="https://github.com/Okabe-Rintarou-0">关于作者</Link>
                    <div>电子书城 REINS 2024</div>
                </Space>
            </Footer>
        </Layout>
    )
}

export function PrivateLayout() {
    const [user, setUser] = useState(null);
    const navigate = useNavigate();

    const checkLogin = async () => {
        let me = await getMe();
        if (!me) {
            navigate("/login");
        } else {
            setUser(me);
        }
    }

    useEffect(() => {
        checkLogin();
    }, []);

    return (
        <Layout className="basic-layout">
            <UserContext.Provider value={user}>
                <WebSocketProvider>
                    <Header className="header"><NavBar user={user} /></Header>
                    <Content>
                        {user && <Outlet />}
                    </Content>
                    <Footer className="footer">
                        <Space direction="vertical">
                            <Link target="_blank" to="https://github.com/Okabe-Rintarou-0">关于作者</Link>
                            <div>电子书城 REINS 2024</div>
                        </Space>
                    </Footer>
                </WebSocketProvider>
            </UserContext.Provider>
        </Layout>
    )
}