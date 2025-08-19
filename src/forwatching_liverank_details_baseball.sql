CREATE TABLE baseball_liveranks_details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    hompage_name VARCHAR(255) NOT NULL,
    info TEXT,
    reference_url VARCHAR(255),
    notes TEXT,
    image_url VARCHAR(255)
);

ALTER TABLE baseball_liveranks_details ADD COLUMN image_url VARCHAR(255);

INSERT INTO baseball_liveranks_details (hompage_name, info, reference_url, notes, image_url) VALUES
('MLB', 'MLB 경기후 실시간 모든 리그 모든 지구 순위 확인 가능', 'https://www.mlb.com/standings/', 'stats탭에서 선수 개인 기록 순위 확인가능', '/images/mlb.png'),
('KBO', 'KBO 경기후 실시간 순위 확인 가능', 'https://www.koreabaseball.com/Record/TeamRank/TeamRankDaily.aspx', '기록*순위 탭에서 팀 기록 외 선수 개인 기록 및 관중 현황 등 확인가능', '/images/kbo.jpg'),
('NPB', 'NPB 경기후 실시간 모든 리그 순위 확인 가능', 'https://npb.jp/bis/eng/2025/standings/', '영어번역 페이지에서 Regular Season 탭 통해 선수 개인 기록 및 일정, 그외 리그 및 팀 공홈 접근 가능', '/images/npb.jpg'),
('Sofascore', '야구 외 다양한 스포츠 종목들의 실시간 경기 상황과 리그 순위 확인 가능', 'https://www.sofascore.com/baseball', '종목별 영어 탭 있음', '/images/sofascore.png');

delete from baseball_liveranks_details;

DROP TABLE IF EXISTS baseball_liveranks_details;

select * from baseball_liveranks_details;