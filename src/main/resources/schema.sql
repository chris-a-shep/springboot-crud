DROP TABLE IF EXISTS `student`;

CREATE TABLE student (
    id int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name varchar(45) NOT NULL,
    last_name varchar(45) NOT NULL,
    email varchar(45)
);