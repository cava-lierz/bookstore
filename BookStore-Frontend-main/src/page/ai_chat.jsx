import { useEffect, useRef, useState } from "react";
import { Card, Space, Input, Button, Typography } from "antd";

const { Text } = Typography;

export default function AIChatPage() {
  const [messages, setMessages] = useState([]);
  const [input, setInput] = useState("");
  const [loading, setLoading] = useState(false);

  // sessionId：整个页面生命周期保持一致
  const sessionIdRef = useRef(
    localStorage.getItem("ai-chat-session") || crypto.randomUUID()
  );

  useEffect(() => {
    localStorage.setItem("ai-chat-session", sessionIdRef.current);
  }, []);

  const handleSend = async () => {
    if (!input.trim() || loading) return;

    const userMessage = {
      role: "user",
      content: input,
    };

    setMessages((prev) => [...prev, userMessage]);
    setInput("");
    setLoading(true);

    try {
      const res = await fetch("http://localhost:5678/webhook-test/chat", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          message: userMessage.content,
          sessionId: sessionIdRef.current,
        }),
      });

      const data = await res.json();

      const aiMessage = {
        role: "assistant",
        content: data.output || "（AI 没有返回内容）",
      };

      setMessages((prev) => [...prev, aiMessage]);
    } catch (err) {
      setMessages((prev) => [
        ...prev,
        {
          role: "assistant",
          content: "出错了，请稍后再试。",
        },
      ]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <Card className="card-container">
      <Space
        direction="vertical"
        size="large"
        style={{ width: "100%", height: "100%" }}
      >
        {/* 消息区 */}
        <div
          style={{
            flex: 1,
            overflowY: "auto",
            padding: "8px",
            border: "1px solid #f0f0f0",
            borderRadius: 8,
          }}
        >
          {messages.map((msg, idx) => (
            <div
              key={idx}
              style={{
                marginBottom: 12,
                textAlign: msg.role === "user" ? "right" : "left",
              }}
            >
              <Text
                style={{
                  display: "inline-block",
                  padding: "8px 12px",
                  borderRadius: 8,
                  background:
                    msg.role === "user" ? "#e6f4ff" : "#f5f5f5",
                }}
              >
                {msg.content}
              </Text>
            </div>
          ))}

          {loading && (
            <Text type="secondary">AI 正在思考中…</Text>
          )}
        </div>

        {/* 输入区 */}
        <Space direction="vertical" style={{ width: "100%" }}>
          <Input.TextArea
            value={input}
            onChange={(e) => setInput(e.target.value)}
            onPressEnter={(e) => {
              if (!e.shiftKey) {
                e.preventDefault();
                handleSend();
              }
            }}
            autoSize={{ minRows: 2, maxRows: 4 }}
            placeholder="输入你的问题…"
          />
          <Button
            type="primary"
            loading={loading}
            onClick={handleSend}
          >
            发送
          </Button>
        </Space>
      </Space>
    </Card>
  );
}
