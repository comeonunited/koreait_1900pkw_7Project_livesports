CREATE TABLE baseball_channels (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    channel_name VARCHAR(255) NOT NULL,
    info TEXT,
    reference_url VARCHAR(255),
    notes TEXT
);

INSERT INTO baseball_channels (channel_name, info, reference_url, notes) VALUES
('티빙 (TVING)', 'KBO 리그 독점 온라인 중계 플랫폼', 'https://www.tving.com/sports/kbo', '유료'),
('스포티비나우 (SPOTV NOW)', '메이저리그 및 국제대회 중계 플랫폼', 'https://www.spotvnow.co.kr', '유료'),
('MLB.TV', '메이저리그 공식 스트리밍 서비스, 유료 구독 필요', 'https://www.mlb.com/tv', '지역 제한 및 시차 유의'),
('SOOP', 'NPB 무료 중계 서비스, 야구 중립 채널에서 중계', 'https://ch.sooplive.co.kr/afbaseball1', '무료'),
('SOOP 글로벌', 'KBO 해외 무료 중계 서비스', 'https://www.sooplive.com/soopbaseball/home', '무료');

select * from baseball_channels;