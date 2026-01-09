-- database: ../tmDataBase/tmEXOBOT.sqlite
/*
Archivo para operaciones DML (Data Manipulation Language)
Autor: Tiffany Montaluisa
Script: insertando Catalogo
*/

INSERT INTO tmCatalogoTipo (tmNombreCatalogo, tmDescripcionCatalogo) VALUES
    ('TipoPersona', 'tipos sol,meca,.....'),
    ('Sexo', 'genero masculino,femenino'),
    ('EstadoCivil', 'soltero,casado,divorciado'),
    ('Raza', 'negro,blanco,mestizo');

INSERT INTO tmCatalogo
    (tmidCatalogoTipo, tmNombre, tmDescripcion) VALUES
    (1, 'Soldado', 'tipos de perso del ejercito'),
    (1, 'Mecanico', 'tipos de perso del ejercito'),
    (1, 'Experto Ing', 'tipos de perso del ejercito'),
    (1, 'Experto Esp', 'tipos de perso del ejercito'),
    (2, 'Masculino', 'tipos de perso del sexualidad'),
    (2, 'Femenino', 'tipos de perso del sexualidad'),
    (2, 'Hibrido', 'tipos de perso del sexualidad'),
    (2, 'Asexual', 'tipos de perso del sexualidad'),
    (3, 'Soltero', 'tipos de perso del civil Ecuador'),
    (3, 'Casado', 'tipos de perso del civil Ecuador'),
    (3, 'Divorciado', 'tipos de perso del civil Ecuador'),
    (3, 'Viudo', 'tipos de perso del civil Ecuador'),
    (4, 'Blanco', 'tipos de perso de etnia Ecuador'),
    (4, 'Negro', 'tipos de perso de etnia Ecuador'),
    (4, 'Mestizo', 'tipos de perso de etnia Ecuador'),
    (4, 'Indigena', 'tipos de perso de etnia Ecuador');

INSERT INTO tmIABot(tmNombreIA, tmVersionIA, tmDescripcionIA)
    VALUES('IA-RUSO', 'v1.0', 'Inteligencia Artificial');

INSERT INTO tmEXOBOT
    (tmidIABot, tmNombre, tmSerie) VALUES
    (1, 'EXO-1', 'SERIE-001'),
    (1, 'EXO-2', 'SERIE-002');


INSERT INTO tmPersona
    (tmIdCatalogoTipoPersona, tmIdCatalogoSexo, tmIdCatalogoEstadoCivil, tmCedula, tmNombre, tmApellido)
    VALUES
    (1, 5, 9, '1234567890', 'Juan', 'Perez'),
    (2, 6, 10, '0987654321', 'Maria', 'Lopez'),
    (3, 7, 11, '1122334455', 'Carlos', 'Gomez'),
    (4, 6, 12, '9888877899', 'Carlos', 'Ramirez'),
    (1, 7, 11, '2233445566', 'Ana', 'Martinez'),
    (2, 6, 11, '3344556677', 'Lucia', 'Vega'),
    (3, 5, 9, '4455667788', 'Pedro', 'Suarez'),
    (4, 7, 11, '5566778899', 'Elena', 'Castro');

SELECT tmidCatalogo
,tmidCatalogoTipo
,tmNombre
,tmDescripcion
,tmEstado
,tmFechaCreacion
,tmFechaModificacion
FROM tmCatalogo
WHERE tmEstado = 'A'
AND tmidCatalogoTipo = 2;

SELECT COUNT(*) TotalReg
FROM tmCatalogo
WHERE tmEstado = 'A'
AND tmidCatalogoTipo = 2;