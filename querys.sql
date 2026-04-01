--- Consulta del usuario que más tiempo ha estado logueado:

WITH Eventos AS (
    SELECT 
        User_id,
        tipo_movimiento,
        fecha,
        LEAD(tipo_movimiento) OVER (PARTITION BY User_id ORDER BY Fecha) AS next_tipo,
        LEAD(Fecha) OVER (PARTITION BY User_id ORDER BY Fecha) AS next_fecha
    FROM testdevbackjr.dbo.Logins
),
Sesiones AS (
    SELECT 
        User_id,
        Fecha AS login_time,
        next_fecha AS logout_time,
        DATEDIFF(SECOND, Fecha, next_fecha) AS duracion
    FROM Eventos
    WHERE tipo_movimiento = 1 
      AND next_tipo = 0
)
SELECT TOP 1
    User_id,
    CONCAT(
        duracion / 86400, ' días, ',
        (duracion % 86400) / 3600, ' horas, ',
        (duracion % 3600) / 60, ' minutos, ',
        duracion % 60, ' segundos'
    ) AS duracion_legible
FROM Sesiones
ORDER BY duracion desc;

--- Consulta del usuario que menos tiempo ha estado logueado:

WITH Eventos AS (
    SELECT 
        User_id,
        tipo_movimiento,
        fecha,
        LEAD(tipo_movimiento) OVER (PARTITION BY User_id ORDER BY Fecha) AS next_tipo,
        LEAD(Fecha) OVER (PARTITION BY User_id ORDER BY Fecha) AS next_fecha
    FROM testdevbackjr.dbo.Logins
),
Sesiones AS (
    SELECT 
        User_id,
        Fecha AS login_time,
        next_fecha AS logout_time,
        DATEDIFF(SECOND, Fecha, next_fecha) AS duracion
    FROM Eventos
    WHERE tipo_movimiento = 1 
      AND next_tipo = 0
)
SELECT TOP 1
    User_id,
    CONCAT(
        duracion / 86400, ' días, ',
        (duracion % 86400) / 3600, ' horas, ',
        (duracion % 3600) / 60, ' minutos, ',
        duracion % 60, ' segundos'
    ) AS duracion_legible
FROM Sesiones
ORDER BY duracion asc;

-- promedio de tiempo que los usuarios han estado logueados x mes:

WITH Eventos AS (
    SELECT 
        user_id,
        tipo_movimiento,
        Fecha,
        LEAD(tipo_movimiento) OVER (PARTITION BY user_id ORDER BY Fecha) AS next_tipo,
        LEAD(Fecha) OVER (PARTITION BY user_id ORDER BY Fecha) AS next_fecha
    FROM testdevbackjr.dbo.Logins
),
Sesiones AS (
    SELECT 
        user_id,
        Fecha,
        next_fecha,
        DATEDIFF(SECOND, Fecha, next_fecha) AS duracion
    FROM Eventos
    WHERE tipo_movimiento = 1 
      AND next_tipo = 0
)
SELECT 
    user_id,
    YEAR(Fecha) AS anio,
    MONTH(Fecha) AS mes,
    AVG(duracion) AS promedio_segundos
FROM Sesiones
GROUP BY 
    User_id,
    YEAR(Fecha),
    MONTH(Fecha)
ORDER BY user_id, anio, mes;



