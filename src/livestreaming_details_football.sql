CREATE TABLE football_channels (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    channel_name VARCHAR(255) NOT NULL,
    info TEXT,
    reference_url VARCHAR(255),
    notes TEXT
);

INSERT INTO football_channels (channel_name, info, reference_url, notes) VALUES
('쿠팡플레이 (CoupangPlay)', '잉글랜드, 스페인, 독일, 프랑스 등 유럽 주요리그 및 컵대회 중계 + 한국 주요 리그 및 컵대회 중계 + 주요 국가대표 경기 중계', 'https://www.coupangplay.com/home', '유로'),
('스포티비나우 (SPOTV NOW)', '이탈리아 리그 및 컵대회 중계 + 유럽대항전 주요 경기 중계 + 유럽 국가대표 경기 중계 + 동남아 국가 대항전 경기 중계 + 호주, 사우디아라비아 주요 리그 및 컵대회 중계', 'https://www.spotvnow.co.kr', '유료'),
('티빙 (TVING)', '유럽 청소년 국가 대항전 중계', 'https://www.tving.com/sports', '유료'),
('DAZN | Football', '유럽 비주류 국가 및 하부 리그 및 컵대회 중계', 'https://www.dazn.com/en-KR/sport/Sport:289u5typ3vp4ifwh5thalohmq', '유료'),
('SOOP', '유럽 주요 클럽 프리시즌 친선 경기 중계', 'https://ch.sooplive.co.kr/afsoccer1', '무료'),
('Apple TV+', '미국 프로 및 하부 구단 리그 및 컵대회 중계', 'https://tv.apple.com/kr/channel/mls-season-pass/tvs.sbd.7000', '유료');

select * from football_channels;