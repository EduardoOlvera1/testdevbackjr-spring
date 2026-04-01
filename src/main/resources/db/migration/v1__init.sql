-- testdevbackjr.dbo.areas definition

-- Drop table

-- DROP TABLE testdevbackjr.dbo.areas;

CREATE TABLE testdevbackjr.dbo.areas (
	id varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	nombre varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	status int NOT NULL,
	fecha_creacion datetime2 NULL,
	CONSTRAINT PK__areas__3213E83FC113368F PRIMARY KEY (id)
);


-- testdevbackjr.dbo.users definition

-- Drop table

-- DROP TABLE testdevbackjr.dbo.users;

CREATE TABLE testdevbackjr.dbo.users (
	id varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	apellido_materno varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	apellido_paterno varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	fecha_creacion varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	last_login_attempt datetime2 NOT NULL,
	[login] varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	nombres varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	password varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	status int NOT NULL,
	tipo int NOT NULL,
	area_id varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CONSTRAINT PK__users__3213E83FCFB4ABEA PRIMARY KEY (id),
	CONSTRAINT FKencoalns01uv8mqpe0ywabxdw FOREIGN KEY (area_id) REFERENCES testdevbackjr.dbo.areas(id)
);


-- testdevbackjr.dbo.logins definition

-- Drop table

-- DROP TABLE testdevbackjr.dbo.logins;

CREATE TABLE testdevbackjr.dbo.logins (
	id varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	extension int NOT NULL,
	fecha datetime2 NOT NULL,
	tipo_movimiento int NOT NULL,
	user_id varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	CONSTRAINT PK__logins__3213E83FBB9F2DB0 PRIMARY KEY (id),
	CONSTRAINT FKfpt7v1v7qgn7x5bj76qse0pl2 FOREIGN KEY (user_id) REFERENCES testdevbackjr.dbo.users(id) ON DELETE CASCADE
);