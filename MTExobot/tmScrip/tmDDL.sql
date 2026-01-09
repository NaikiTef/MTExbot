-- database: ../tmDataBase/tmEXOBOT.sqlite

/*
CopyRight
autor: Tiffany Montaluisa
*/



DROP TABLE IF EXISTS tmEXOBOT;
DROP TABLE IF EXISTS tmPersona;
DROP TABLE IF EXISTS tmIABot;
DROP TABLE IF EXISTS tmCatalogo;
DROP TABLE IF EXISTS tmCatalogoTipo;



CREATE TABLE tmCatalogoTipo (
    tmidCatalogoTipo       INTEGER PRIMARY KEY AUTOINCREMENT,
    tmNombreCatalogo       VARCHAR(10) NOT NULL UNIQUE,
    tmDescripcionCatalogo  VARCHAR(100) NOT NULL UNIQUE,
    tmEstado               VARCHAR(1) NOT NULL DEFAULT 'A',
    tmFechaCreacion        DATETIME DEFAULT (datetime('now','localtime')),
    tmFechaModificacion    DATETIME
);

CREATE TABLE tmCatalogo (
    tmidCatalogo           INTEGER PRIMARY KEY AUTOINCREMENT,
    tmidCatalogoTipo       INTEGER NOT NULL,
    tmNombre               VARCHAR(50) NOT NULL UNIQUE,
    tmDescripcion          VARCHAR(100) NOT NULL,
    tmEstado               VARCHAR(1) NOT NULL DEFAULT ('A'),
    tmFechaCreacion        DATETIME DEFAULT (datetime('now','localtime')),
    tmFechaModificacion    DATETIME,
    FOREIGN KEY (tmidCatalogoTipo) REFERENCES tmCatalogoTipo(tmidCatalogoTipo)
);

CREATE TABLE tmIABot (
    tmidIABot            INTEGER PRIMARY KEY AUTOINCREMENT,
    tmNombreIA           TEXT NOT NULL UNIQUE,
    tmDescripcionIA      TEXT,
    tmEstado             VARCHAR(1) NOT NULL DEFAULT ('A'),
    tmFechaCreacion      DATETIME DEFAULT (datetime('now','localtime')),
    tmFechaModificacion  DATETIME
);

CREATE TABLE tmEXOBOT (
    tmidExoBot      INTEGER PRIMARY KEY AUTOINCREMENT,
    tmidIABot       INTEGER NOT NULL,
    tmNombre        TEXT NOT NULL,
    tmSerie         TEXT NOT NULL,
    CONSTRAINT fk_tmIABot FOREIGN KEY (tmidIABot) REFERENCES tmIABot(tmidIABot)
);

CREATE TABLE tmPersona (
    tmIdPersona                INTEGER PRIMARY KEY AUTOINCREMENT,
    tmIdCatalogoTipoPersona    INTEGER NOT NULL,
    tmIdCatalogoSexo           INTEGER NOT NULL,
    tmIdCatalogoEstadoCivil    INTEGER NOT NULL,
    tmCedula                   VARCHAR(10) NOT NULL UNIQUE,
    tmNombre                   VARCHAR(50) NOT NULL,
    tmApellido                 VARCHAR(50) NOT NULL,
    tmEstado                   VARCHAR(1) NOT NULL DEFAULT 'A',
    tmFechaCrea                DATETIME DEFAULT (datetime('now','localtime')),
    tmFechaModifica            DATETIME,
    FOREIGN KEY (tmIdCatalogoTipoPersona) REFERENCES tmCatalogo(tmidCatalogo),
    FOREIGN KEY (tmIdCatalogoSexo) REFERENCES tmCatalogo(tmidCatalogo),
    FOREIGN KEY (tmIdCatalogoEstadoCivil) REFERENCES tmCatalogo(tmidCatalogo)
);

SELECT * FROM tmCatalogoTipo;
SELECT * FROM tmCatalogo;