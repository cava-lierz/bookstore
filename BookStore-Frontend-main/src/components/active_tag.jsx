import React from 'react';
import { Tag } from 'antd';

export default function ActiveTag({ tag, onClear }) {
    if (!tag) {
        return null;
    }

    return (
        <div style={{ display: 'flex', alignItems: 'center', gap: 8, marginTop: 16 }}>
            <span>当前过滤标签：</span>
            <Tag 
                color="blue" 
                closable
                onClose={onClear} 
            >
                {tag}
            </Tag>
        </div>
    );
}