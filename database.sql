CREATE DATABASE CarManagementDB;
GO

USE CarManagementDB;
GO

CREATE TABLE Cars (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Brand NVARCHAR(50) NOT NULL,
    Model NVARCHAR(50) NOT NULL,
    Year INT NOT NULL,
    Engine NVARCHAR(50),
    Price DECIMAL(12,2)
);
GO

INSERT INTO Cars (Brand, Model, Year, Engine, Price)
VALUES
('BMW', '520d', 2012, '2.0 Diesel', 12500),
('BMW', '530d', 2015, '3.0 Diesel', 18500),
('Audi', 'A4', 2018, '2.0 TDI', 22000),
('Mercedes-Benz', 'C220', 2017, '2.2 Diesel', 21000),
('Volkswagen', 'Golf 7', 2016, '1.6 TDI', 14500);
GO
