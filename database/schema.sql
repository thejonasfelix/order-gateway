CREATE DATABASE IF NOT EXISTS bd_order_gateway;
USE bd_order_gateway;

CREATE TABLE tbl_ordem (
    id_ordem INT AUTO_INCREMENT PRIMARY KEY,
    codigo_ativo VARCHAR(10) NOT NULL,
    quantidade INT NOT NULL,
    preco DOUBLE NOT NULL,
    tipo_ordem VARCHAR(10) NOT NULL
);

CREATE TABLE tbl_ordem_gateway (
    fk_ordem INT PRIMARY KEY,
    porta_entrada INT NOT NULL,
    limite_slippage_maximo DOUBLE NOT NULL,
    status_roteamento VARCHAR(30) NOT NULL,
    FOREIGN KEY (fk_ordem) REFERENCES tbl_ordem(id_ordem) ON DELETE CASCADE
);
