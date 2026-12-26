-- CREACION DE LA BD
DROP DATABASE IF EXISTS bdcasazapatillas20262;
CREATE DATABASE bdcasazapatillas20262 CHARACTER SET utf8mb4 COLLATE utf8mb4_bin;
USE bdcasazapatillas20262;

-- TABLAS SIMPLES (8)
CREATE TABLE distrito(
    coddis INT PRIMARY KEY AUTO_INCREMENT,
    nomdis VARCHAR(50) NOT NULL UNIQUE,
    estdis BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE sexo(
    codsex INT PRIMARY KEY AUTO_INCREMENT,
    nomsex VARCHAR(20) NOT NULL UNIQUE,
    estsex BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE tipodocumento(
    codtipd INT PRIMARY KEY AUTO_INCREMENT,
    nomtipd VARCHAR(30) NOT NULL UNIQUE,
    esttipd BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE estadocivil(
    codestc INT PRIMARY KEY AUTO_INCREMENT,
    nomestc VARCHAR(30) NOT NULL UNIQUE,
    estestc BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE rol(
    codrol INT PRIMARY KEY AUTO_INCREMENT,
    nomrol VARCHAR(40) NOT NULL UNIQUE,
    estrol BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE marca(
    codmar INT PRIMARY KEY AUTO_INCREMENT,
    nommar VARCHAR(50) NOT NULL UNIQUE,
    estmar BIT NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE categoria(
    codcat INT PRIMARY KEY AUTO_INCREMENT,
    nomcat VARCHAR(50) NOT NULL UNIQUE,
    estcat BIT NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE color(
    codcol INT PRIMARY KEY AUTO_INCREMENT,
    nomcol VARCHAR(30) NOT NULL UNIQUE,
    estcol BIT NOT NULL DEFAULT 1
) ENGINE=InnoDB;

-- TABLAS CRUZADAS / DOBLES (3)
CREATE TABLE cliente(
    codcli INT PRIMARY KEY AUTO_INCREMENT,
    nomcli VARCHAR(40) NOT NULL,
    apepcli VARCHAR(40) NOT NULL,
    apemcli VARCHAR(40) NOT NULL,
    doccli VARCHAR(20) NOT NULL UNIQUE,
    feccli DATE NOT NULL,
    naccli VARCHAR(50) NOT NULL,
    dircli VARCHAR(300) NOT NULL,
    telcli VARCHAR(15) NULL,
    celcli VARCHAR(15) NOT NULL UNIQUE,
    corcli VARCHAR(100) NULL UNIQUE,
    estcli BIT NOT NULL,
    coddis INT NOT NULL,
    codsex INT NOT NULL,
    codtipd INT NOT NULL,
    FOREIGN KEY (coddis) REFERENCES distrito(coddis),
    FOREIGN KEY (codsex) REFERENCES sexo(codsex),
    FOREIGN KEY (codtipd) REFERENCES tipodocumento(codtipd)
) ENGINE=InnoDB;

CREATE TABLE empleado(
    codemp INT PRIMARY KEY AUTO_INCREMENT,
    nomemp VARCHAR(40) NOT NULL,
    apepemp VARCHAR(40) NOT NULL,
    apememp VARCHAR(40) NOT NULL,
    docemp VARCHAR(20) NOT NULL UNIQUE,
    fecemp DATE NOT NULL,
    nacemp VARCHAR(50) NOT NULL,
    diremp VARCHAR(300) NOT NULL,
    telemp VARCHAR(15) NOT NULL,
    celemp VARCHAR(15) NOT NULL UNIQUE,
    coremp VARCHAR(100) NOT NULL UNIQUE,
    usuemp VARCHAR(40) NOT NULL UNIQUE,
    claemp VARCHAR(255) NOT NULL,
    sueemp DECIMAL(10,2) NOT NULL,
    estemp BIT NOT NULL,
    coddis INT NOT NULL,
    codrol INT NOT NULL,
    codsex INT NOT NULL,
    codtipd INT NOT NULL,
    codestc INT NOT NULL,
    FOREIGN KEY (coddis) REFERENCES distrito(coddis),
    FOREIGN KEY (codrol) REFERENCES rol(codrol),
    FOREIGN KEY (codsex) REFERENCES sexo(codsex),
    FOREIGN KEY (codtipd) REFERENCES tipodocumento(codtipd),
    FOREIGN KEY (codestc) REFERENCES estadocivil(codestc)
) ENGINE=InnoDB;

CREATE TABLE producto(
    codpro INT PRIMARY KEY AUTO_INCREMENT,
    nompro VARCHAR(80) NOT NULL,
    despro VARCHAR(300) NOT NULL,
    talpro VARCHAR(10) NOT NULL,
    prepro DECIMAL(10,2) NOT NULL,
    stopro INT NOT NULL,
    estpro BIT NOT NULL DEFAULT 1,
    codmar INT NOT NULL,
    codcat INT NOT NULL,
    codcol INT NOT NULL,
    FOREIGN KEY (codmar) REFERENCES marca(codmar),
    FOREIGN KEY (codcat) REFERENCES categoria(codcat),
    FOREIGN KEY (codcol) REFERENCES color(codcol)
) ENGINE=InnoDB;

-- AUDITORIA
CREATE TABLE log_sistema(
    idlog INT PRIMARY KEY AUTO_INCREMENT,
    codemp INT NOT NULL,
    accion VARCHAR(100) NOT NULL,
    tabla_afectada VARCHAR(40) NOT NULL,
    fecha DATETIME NOT NULL,
    FOREIGN KEY (codemp) REFERENCES empleado(codemp)
) ENGINE=InnoDB;

-- MAESTRO - DETALLE (PROCESO DE VENTAS)
CREATE TABLE venta(
    numven INT PRIMARY KEY AUTO_INCREMENT,
    fecven DATE NOT NULL,
    obsven VARCHAR(300) NOT NULL,
    totven DECIMAL(10,2) NOT NULL,
    codcli INT NOT NULL,
    codemp INT NOT NULL,
    estven BIT NOT NULL DEFAULT 1,
    FOREIGN KEY (codcli) REFERENCES cliente(codcli),
    FOREIGN KEY (codemp) REFERENCES empleado(codemp)
) ENGINE=InnoDB;

CREATE TABLE detalleventa(
    numdetven INT PRIMARY KEY AUTO_INCREMENT,
    numven INT NOT NULL,
    codpro INT NOT NULL,
    predet DECIMAL(10,2) NOT NULL,
    candet INT NOT NULL,
    FOREIGN KEY (numven) REFERENCES venta(numven),
    FOREIGN KEY (codpro) REFERENCES producto(codpro)
) ENGINE=InnoDB;