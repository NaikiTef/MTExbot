-- database:  ../tmDataBase/tmExobot.sqlite
/*
CopyRight
autor: Tiffany Montaluisa
*/

DROP TABLE IF EXISTS tmExoBot;
DROP TABLE IF EXISTS tmIABot;
DROP TABLE IF EXISTS tmPersona;
DROP TABLE IF EXISTS tmPersonaTipo;

CREATE TABLE tmIABot(
    tmidIABot integer PRIMARY KEY AUTOINCREMENT,
    .tmNombreIA Text
