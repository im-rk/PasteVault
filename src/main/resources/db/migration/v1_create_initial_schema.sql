CREATE TABLE content_blob (
                              hash VARCHAR(64) PRIMARY KEY,
                              storage_key VARCHAR(255) NOT NULL,
                              size_bytes BIGINT NOT NULL,
                              ref_count INT NOT NULL DEFAULT 1,
                              created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE paste_metadata (
                                id BIGSERIAL PRIMARY KEY,
                                short_code VARCHAR(16) UNIQUE,
                                content_hash VARCHAR(64) NOT NULL REFERENCES content_blob(hash),
                                title VARCHAR(100),
                                language VARCHAR(30) DEFAULT 'text',
                                ttl_seconds BIGINT,
                                expires_at TIMESTAMP WITH TIME ZONE,
                                view_count BIGINT DEFAULT 0,
                                has_password BOOLEAN DEFAULT FALSE,
                                password_hash VARCHAR(255),
                                created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_paste_metadata_short_code ON paste_metadata(short_code);
CREATE INDEX idx_paste_metadata_expires_at ON paste_metadata(expires_at);