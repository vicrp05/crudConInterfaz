use ListaTareas;

Create database if not exists ListaTareas;

CREATE TABLE if not exists Tareas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(255),
    descripcion TEXT,
    fecha_vencimiento DATE,
    estado VARCHAR(50)
 
   
);

ALTER TABLE Tareas ADD COLUMN etiquetas VARCHAR(255);

desc Tareas;
select* From Tareas;

