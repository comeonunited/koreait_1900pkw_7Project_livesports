CREATE TABLE football_liveranksmore_domestic_details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    league_name VARCHAR(255) NOT NULL,
    info TEXT,
    reference_url VARCHAR(255),
    notes TEXT,
    image_url VARCHAR(255)
);

ALTER TABLE football_liveranksmore_domestic_details ADD COLUMN image_url VARCHAR(255);

INSERT INTO football_liveranksmore_domestic_details (league_name, info, reference_url, notes, image_url) VALUES
('AFC Championsleague Elite', '아시아 챔피언스리그 상위리그', 'https://www.sofascore.com/tournament/football/asia/afc-champions-league/463#id:77010', '동아시아, 서아시아 리그로 구분하고 일정이 시작되면 현재 상황, 리그 순위 등 확인 가능', '/images/afcce.png'),
('AFC Championsleague Two', '아시아 챔피언스리그 2티어리그', 'https://www.sofascore.com/tournament/football/asia/afc-cup/668#id:77009', '일정이 시작되면 조편성 및 현재 상황, 조별리그 순위 등 확인 가능', '/images/afcc2.jpg'),
('K League 1', '대한민국 프로축구 1부리그', 'https://www.sofascore.com/tournament/football/south-korea/k-league-1/410#id:70830', '현재 리그 상황, 기록 순위, 일정 등 확인 가능', '/images/kleague.png'),
('K League 2', '대한민국 프로축구 2부리그', 'https://www.sofascore.com/tournament/football/south-korea/k-league-2/777#id:71101', '현재 리그 상황, 기록 순위, 일정 등 확인 가능', '/images/kleague.png'),
('J1 League', '일본 프로축구 1부리그', 'https://www.sofascore.com/tournament/football/japan/j1-league/196#id:69871', '현재 리그 상황, 기록 순위, 일정 등 확인 가능', '/images/jl1.png'),
('J2 League', '일본 프로축구 2부리그', 'https://www.sofascore.com/tournament/football/japan/j2-league/402#id:70418', '현재 리그 상황, 기록 순위, 일정 등 확인 가능', '/images/jl2.png'),
('Chinese Super League', '중국 프로축구 1부리그', 'https://www.sofascore.com/tournament/football/china/cfa-super-league/649#id:71364', '현재 리그 상황, 기록 순위, 일정 등 확인 가능', '/images/csl.jpg'),
('Saudi Pro League', '사우디아라비아 프로축구 1부리그', 'https://www.sofascore.com/tournament/football/saudi-arabia/saudi-pro-league/955#id:63998', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/spl.png')
;

delete from football_liveranksmore_domestic_details;

DROP TABLE IF EXISTS football_liveranksmore_domestic_details;

select * from football_liveranksmore_domestic_details;