USE bdcasazapatillas20262;

-- DISTRITO
INSERT INTO distrito(nomdis,estdis) VALUES
('Ate',1),('Barranco',1),('Breña',1),('Chorrillos',1),('Comas',1),
('Independencia',1),('Jesús María',1),('La Molina',1),('La Victoria',1),('Lima',1),
('Lince',1),('Los Olivos',1),('Miraflores',1),('Pueblo Libre',1),('San Borja',1),
('San Isidro',1),('San Juan de Lurigancho',1),('San Juan de Miraflores',1),('San Miguel',1),('Santiago de Surco',1);

-- SEXO
INSERT INTO sexo(nomsex,estsex) VALUES
('Masculino',1),('Femenino',1),('Otro',1);

-- TIPO DE DOCUMENTO
INSERT INTO tipodocumento(nomtipd,esttipd) VALUES
('DNI',1),('Pasaporte',1),('Carnet Extranjería',1),('RUC',1);

-- ESTADO CIVIL
INSERT INTO estadocivil(nomestc,estestc) VALUES
('Soltero',1),('Casado',1),('Divorciado',1),('Viudo',1),('Conviviente',1);

-- ROL
INSERT INTO rol(nomrol,estrol) VALUES
('Administrador',1),('Vendedor',1),('Almacenero',1),('Cajero',1),('Supervisor',1);

-- MARCA
INSERT INTO marca(nommar,estmar) VALUES
('Nike',1),('Adidas',1),('Puma',1),('Reebok',1),('New Balance',1);

-- CATEGORIA
INSERT INTO categoria(nomcat,estcat) VALUES
('Running',1),('Urbano',1),('Basketball',1),('Training',1),('Skate',1);

-- COLOR
INSERT INTO color(nomcol,estcol) VALUES
('Negro',1),('Blanco',1),('Rojo',1),('Azul',1),('Gris',1);

-- CLIENTE
INSERT INTO cliente(nomcli,apepcli,apemcli,doccli,feccli,naccli,dircli,telcli,celcli,corcli,estcli,coddis,codsex,codtipd) VALUES
('Juan','Perez','Lopez','71234561','1995-05-10','Peruana','Av. Arequipa 123','4211111','987654321','juan.perez@mail.com',1,11,1,1),
('Maria','Gomez','Diaz','72345672','1998-03-15','Peruana','Jr. Las Flores 456','4222222','912345678','maria.gomez@mail.com',1,13,2,1),
('Carlos','Quispe','Torres','73456783','1992-07-20','Peruana','Av. Javier Prado 789','4233333','999888777','carlos.quispe@mail.com',1,15,1,1),
('Lucia','Fernandez','Castro','74567894','2000-11-30','Peruana','Av. Benavides 321','4244444','988776655','lucia.fer@mail.com',1,20,2,1),
('Pedro','Sanchez','Vega','75678905','1994-01-25','Peruana','Calle Los Pinos 654','4255555','977665544','pedro.sanchez@mail.com',1,19,1,1);

-- EMPLEADO
INSERT INTO empleado(nomemp,apepemp,apememp,docemp,fecemp,nacemp,diremp,telemp,celemp,coremp,usuemp,claemp,sueemp,estemp,coddis,codrol,codsex,codtipd,codestc) VALUES
('Luis','Martinez','Rojas','41234561','1990-02-12','Peruana','Av. Aviación 100','4311111','955443322','luis.m@casazapatillas.pe','lmartinez','123456',2200.00,1,15,1,1,1,1),
('Ana','Lopez','Garcia','42345672','1996-06-18','Peruana','Calle Comercio 200','4322222','944332211','ana.l@casazapatillas.pe','alopez','123456',1600.00,1,11,2,2,1,1),
('Diego','Diaz','Mendoza','43456783','1993-09-25','Peruana','Jr. Progreso 300','4333333','933221100','diego.d@casazapatillas.pe','ddiaz','123456',1550.00,1,10,3,1,1,2),
('Elena','Castillo','Ruiz','44567894','1997-12-05','Peruana','Av. La Marina 400','4344444','922110099','elena.c@casazapatillas.pe','ecastillo','123456',1700.00,1,19,4,2,1,1),
('Miguel','Torres','Silva','45678905','1991-04-14','Peruana','Av. Universitaria 500','4355555','911009988','miguel.t@casazapatillas.pe','mtorres','123456',2500.00,1,12,5,1,1,2);

-- PRODUCTO (ZAPATILLAS)
INSERT INTO producto(nompro,despro,talpro,prepro,stopro,estpro,codmar,codcat,codcol) VALUES
('Nike Air Force 1','Zapatilla urbana clásica de cuero sintético','42',389.90,20,1,1,2,2),
('Adidas Ultraboost 22','Zapatilla de running con amortiguación Boost','41',499.00,15,1,2,1,1),
('Puma RS-X Reinvention','Zapatilla urbana diseño retro chunky','40',349.50,12,1,3,2,3),
('Reebok Nano X3','Zapatilla de entrenamiento funcional y gimnasio','43',379.00,10,1,4,4,4),
('New Balance 574','Zapatilla casual cómoda con gamuza y malla','39',329.90,18,1,5,2,5);

-- LOG DEL SISTEMA
INSERT INTO log_sistema(codemp,accion,tabla_afectada,fecha) VALUES
(1,'Registro inicial de productos','producto','2026-12-01 09:15:00'),
(2,'Registro de cliente nuevo','cliente','2026-12-02 10:30:00'),
(3,'Actualización de stock','producto','2026-12-03 14:20:00'),
(2,'Registro de venta','venta','2026-12-04 16:45:00');

-- VENTA
INSERT INTO venta(fecven,obsven,totven,codcli,codemp,estven) VALUES
('2026-12-04','Entrega en tienda Lima',389.90,1,2,1),
('2026-12-05','Envío motorizado Miraflores',848.50,2,2,1),
('2026-12-06','Pago con Yape',329.90,3,4,1);

-- DETALLE DE VENTA
INSERT INTO detalleventa(numven,codpro,predet,candet) VALUES
(1,1,389.90,1),
(2,2,499.00,1),
(2,3,349.50,1),
(3,5,329.90,1);

-- CONSULTAS DE VERIFICACION
SELECT * FROM distrito;
SELECT * FROM sexo;
SELECT * FROM tipodocumento;
SELECT * FROM estadocivil;
SELECT * FROM rol;
SELECT * FROM marca;
SELECT * FROM categoria;
SELECT * FROM color;
SELECT * FROM cliente;
SELECT * FROM empleado;
SELECT * FROM producto;
SELECT * FROM venta;
SELECT * FROM detalleventa;