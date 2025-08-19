CREATE TABLE football_liveranksmore_internationaleurope_details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    league_name VARCHAR(255) NOT NULL,
    info TEXT,
    reference_url VARCHAR(255),
    notes TEXT,
    image_url VARCHAR(255)
);

ALTER TABLE football_liveranksmore_internationaleurope_details ADD COLUMN image_url VARCHAR(255);

INSERT INTO football_liveranksmore_internationaleurope_details (league_name, info, reference_url, notes, image_url) VALUES
('UEFA Champions League', '유에파 챔피언스리그', 'https://www.sofascore.com/tournament/football/europe/uefa-champions-league/7#id:76953', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/uefachl.png'),
('UEFA Europa League', '유에파 유로파리그', 'https://www.sofascore.com/tournament/football/europe/uefa-europa-league/679#id:76984', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/uefaerl.png'),
('UEFA Conference League', '유에파 컨퍼런스리그', 'https://www.sofascore.com/tournament/football/europe/uefa-europa-conference-league/17015#id:76960', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/uefacfl.png'),
('England Premier League', '잉글랜드 1부리그', 'https://www.sofascore.com/tournament/football/england/premier-league/17#id:76986', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/epl1.png'),
('England Championship', '잉글랜드 2부리그', 'https://www.sofascore.com/tournament/football/england/championship/18#id:77347', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/echampionship.png'),
('England League One', '잉글랜드 3부리그', 'https://www.sofascore.com/tournament/football/england/league-one/24#id:77352', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/el1.png'),
('England League Two', '잉글랜드 4부리그', 'https://www.sofascore.com/tournament/football/england/league-two/25#id:77351', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/el2.jpg'),
('LaLiga', '스페인 1부리그', 'https://www.sofascore.com/tournament/football/spain/laliga/8#id:77559', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/laliga.png'),
('LaLiga 2', '스페인 2부리그', 'https://www.sofascore.com/tournament/football/spain/laliga-2/54#id:77558', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/laliga2.png'),
('Bundesliga', '독일 1부리그', 'https://www.sofascore.com/tournament/football/germany/bundesliga/35#id:77333', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/bundesliga.jpg'),
('2. Bundesliga', '독일 2부리그', 'https://www.sofascore.com/tournament/football/germany/2-bundesliga/44#id:77354', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/bundesliga2.png'),
('Serie A', '이탈리아 1부리그', 'https://www.sofascore.com/tournament/football/italy/serie-a/23#id:76457', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/seriea.png'),
('Ligue 1', '프랑스 1부리그', 'https://www.sofascore.com/tournament/football/france/ligue-1/34#id:77356', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/franceleague1.png'),
('Eredivisie', '네덜란드 1부리그', 'https://www.sofascore.com/tournament/football/netherlands/eredivisie/37#id:77012', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/eredivisie.png'),
('Liga Portugal Betclic', '포르투갈 1부리그', 'https://www.sofascore.com/tournament/football/portugal/liga-portugal-betclic/238#id:77806', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/liga_portugal.png'),
('Pro League', '벨기에 1부리그', 'https://www.sofascore.com/tournament/football/belgium/pro-league/38#id:77040', '현재 리그 상황, 기록, 순위, 일정 등 확인 가능', '/images/belpl.png'),
('Trendyol Süper Lig', '튀르키예 1부리그', 'https://www.sofascore.com/tournament/football/turkey/trendyol-super-lig/52#id:77805', '과거 리그 기록, 순위 및 일정 발표되면 차후 일정 확인 가능', '/images/turkiesl.png')
;

delete from football_liveranksmore_internationaleurope_details;

DROP TABLE IF EXISTS football_liveranksmore_internationaleurope_details;

select * from football_liveranksmore_internationaleurope_details;