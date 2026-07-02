-- Script para crear la tabla Matricula
-- Reemplaza la tabla Equipo anterior

IF EXISTS (SELECT * FROM sysobjects WHERE name='Matricula' AND xtype='U')
    DROP TABLE Matricula;

GO

CREATE TABLE Matricula (
    id INT IDENTITY(1,1) NOT NULL,
    
    id_matricula VARCHAR(50) NOT NULL UNIQUE,
    
    estudiante VARCHAR(150) NOT NULL,
    
    nombre_carrera VARCHAR(100) NOT NULL,
    
    nombre_sede VARCHAR(100) NOT NULL,
    
    promotor VARCHAR(100) NOT NULL,
    
    monto DECIMAL(10,2) NOT NULL,
    
    -- Estado para baja lógica
    estado VARCHAR(20) NOT NULL
        CONSTRAINT DF_Matricula_Estado DEFAULT('Activo'),
    
    -- Auditoría
    fecha_creacion DATETIME2(6) NOT NULL
        CONSTRAINT DF_Matricula_FechaCreacion DEFAULT(GETDATE()),
    
    fecha_actualizacion DATETIME2(6) NULL,
    
    fecha_eliminacion DATETIME2(6) NULL,
    
    fecha_restauracion DATETIME2(6) NULL,
    
    CONSTRAINT PK_Matricula PRIMARY KEY(id)
);

GO

-- Script para insertar datos de ejemplo
INSERT INTO Matricula (id_matricula, estudiante, nombre_carrera, nombre_sede, promotor, monto, estado)
VALUES 
    ('MAT-10001', 'Ana María Pérez Gómez', 'Desarrollo de Software', 'San Carlos', 'Carlos Mendoza', 4500.00, 'Activo'),
    ('MAT-10002', 'Luis Felipe Torres Rivas', 'Animación Digital 3D', 'Parque Empresarial', 'Lucia Ramírez', 4800.00, 'Activo'),
    ('MAT-10003', 'Carmen Rojas Silva', 'Marketing Digital', 'Miraflores', 'Jorge Valladolid', 3200.00, 'Activo'),
    ('MAT-10004', 'Ana María Pérez Gómez', 'Administración de Empresas', 'San Carlos', 'Carlos Mendoza', 3800.00, 'Activo');

GO
