CREATE TABLE footballboard_domestic_category (
    bno BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT,
    writer VARCHAR(50) NOT NULL,
    regdate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedate TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

insert into footballboard_domestic_category(bno, title, writer)
values(nextval(seq_board), '서울 뭐하죠?', '사용자1');

CREATE TABLE footballboard_domestic_attach
(
    UUID        VARCHAR(100) NOT NULL,
    uploadpath  VARCHAR(200) NOT NULL,
    filename    VARCHAR(100) NOT NULL,
    image       VARCHAR(1),  /* image면 1, 아니면 0 */
    bno         BIGINT,
    FOREIGN KEY (bno) REFERENCES footballboard_domestic_category(bno)
);

CREATE TABLE footballboard_domestic_reply
(
    rno         BIGINT AUTO_INCREMENT PRIMARY KEY,
    bno         BIGINT,
    reply       VARCHAR(1000),
    replier     VARCHAR(100),
    replydate   DATETIME DEFAULT CURRENT_TIMESTAMP,
    updatedate  DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (bno) REFERENCES footballboard_domestic_category(bno)
);


DROP TABLE IF EXISTS footballboard_domestic_reply;
DROP TABLE IF EXISTS footballboard_domestic_attach;
DROP TABLE IF EXISTS footballboard_domestic_category;