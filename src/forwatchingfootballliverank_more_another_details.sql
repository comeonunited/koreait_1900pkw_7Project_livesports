CREATE TABLE football_liveranksmore_internationalother_details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    league_name VARCHAR(255) NOT NULL,
    info TEXT,
    reference_url VARCHAR(255),
    notes TEXT,
    image_url VARCHAR(255)
);

ALTER TABLE football_liveranksmore_internationalother_details ADD COLUMN image_url VARCHAR(255);

INSERT INTO football_liveranksmore_internationalother_details (league_name, info, reference_url, notes, image_url) VALUES
('CONMEBOL Libertadores', '남미 챔피언스리그', 'https://www.sofascore.com/tournament/football/south-america/conmebol-libertadores/384#id:70083', '현재 조별리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/conliber.png'),
('CONMEBOL Sudamericana', '남미 유로파리그', 'https://www.sofascore.com/tournament/football/south-america/conmebol-sudamericana/480#id:70070', '현재 조별리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/consuda.png'),
('Brasileirão Betano', '브라질 1부리그', 'https://www.sofascore.com/tournament/football/brazil/brasileirao-serie-a/325#id:72034', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/brasilbetano.jpg'),
('Liga Profesional de Fútbol', '아르헨티나 1부리그', 'https://www.sofascore.com/tournament/football/argentina/liga-profesional-de-futbol/155#id:77826', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/alpf.jpg'),
('CONCACAF Champions Cup', '북중미 챔피언스리그', 'https://www.sofascore.com/tournament/football/north-central-america/concacaf-champions-cup/498#id:69806', '과거 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/concacachampions.png'),
('Leagues Cup', '미국, 멕시코리그 팀들간의 교류전', 'https://www.sofascore.com/tournament/football/north-central-america/leagues-cup/13783#id:72227', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/leaguescup.png'),
('MLS', '미국 프로축구리그', 'https://www.sofascore.com/tournament/football/usa/mls/242#id:70158', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/mls.jpg'),
('Liga MX, Apertura', '멕시코 1부리그', 'https://www.sofascore.com/tournament/football/mexico/liga-mx-apertura/11621#id:76500', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/ligamx.jpg'),
('CAF Champions League', '아프리카 챔피언스리그', 'https://www.sofascore.com/tournament/football/africa/caf-champions-league/1054#id:64021', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/cafchampions.png')
;

delete from football_liveranksmore_internationalother_details;

DROP TABLE IF EXISTS football_liveranksmore_internationalother_details;

select * from football_liveranksmore_internationalother_details;