import React, { useState, useCallback, useMemo } from 'react';
import { Input, Spin } from 'antd';
import { getBookAuthorByTitle } from '../service/book';


const debounce = (func, delay) => {
    let timeoutId;
    return (...args) => {
        if (timeoutId) {
            clearTimeout(timeoutId);
        }
        timeoutId = setTimeout(() => {
            func(...args);
        }, delay);
    };
};


export default function SearchWithAuthorHint({ handleSearch }) {
    const [inputValue, setInputValue] = useState('');
    const [authorHint, setAuthorHint] = useState('');
    const [loading, setLoading] = useState(false);

    // 核心搜索逻辑：请求后端 API
    const fetchAuthorHint = async (title) => {
        if (!title.trim()) {
            setAuthorHint('');
            return;
        }

        setLoading(true);
        try {
            const author = await getBookAuthorByTitle(title);
            setAuthorHint(author); 
        } catch (error) {
            console.error("搜索作者失败:", error);
            setAuthorHint('搜索失败');
        } finally {
            setLoading(false);
        }
    };

    // 使用 useMemo 创建一个防抖版本的搜索函数，延迟 500ms
    const debouncedFetchAuthor = useMemo(
        () => debounce(fetchAuthorHint, 500),
        []
    );

    // 处理输入框内容变化
    const handleChange = (e) => {
        const value = e.target.value;
        setInputValue(value);

        debouncedFetchAuthor(value);
    };

    const suffixContent = <div style={{
                position: 'absolute',
                top: '50%', // 垂直居中
                right: 50, // 调整位置使其在按钮左侧
                transform: 'translateY(-50%)',
                paddingRight: 15,
                color: '#999', // 弱化颜色
                fontSize: 14,
                zIndex: 10 // 确保在输入框之上
            }}>
                {loading ? <Spin size="small" /> : authorHint && `${authorHint}`}
            </div>;


    return (
        <Input.Search 
            placeholder="输入关键字" 
            onChange={handleChange} 
            onSearch={handleSearch} 
            enterButton 
            size="large" 
            value={inputValue}
            suffix={suffixContent}
        />
    );
};
