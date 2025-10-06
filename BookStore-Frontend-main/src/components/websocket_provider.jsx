import { createContext, useContext, useEffect, useRef, useState } from "react";
import { UserContext } from "../lib/context";
import SockJS from "sockjs-client";
import { Client } from "@stomp/stompjs";
import { BASEURL } from "../service/common";

const OrderNotificationContext = createContext({hasNewOrder: false, setHasNewOrder: null});
export function useOrderNotification() {
    return useContext(OrderNotificationContext);
}

export default function WebSocketProvider({ children }) {
    const user = useContext(UserContext);

    const clientRef = useRef(null);

    const [ hasNewOrder, setHasNewOrder ] = useState(false);
    const [ connected, setConnected ] = useState(false);

    useEffect(() => {
        if (!user) return;

        const client = new Client({
            webSocketFactory: () => new SockJS(`${BASEURL}/ws`),
            reconnectDelay: 5000,
            heartbeatIncoming: 4000,
            heartbeatOutgoing: 4000,
            debug: (str) => console.log('[STOMP]', str),
        });

    clientRef.current = client;

    client.onConnect = () => {
      console.log('✅ WebSocket connected');
      setConnected(true);

      client.subscribe('/user/queue/orders', (msg) => {
        setHasNewOrder(true);
      });
    };

    client.onStompError = (frame) => {
      console.error('❌ STOMP error', frame);
      setConnected(false);
    };

    client.onDisconnect = () => {
      console.log('🔌 WebSocket disconnected');
      setConnected(false);
    };

    client.activate();

    return () => {
      client.deactivate();
      setConnected(false);
    };
  }, [user]);

    return (
        <OrderNotificationContext.Provider value={{ hasNewOrder, setHasNewOrder }}>
            {children}
        </OrderNotificationContext.Provider>
    );
}