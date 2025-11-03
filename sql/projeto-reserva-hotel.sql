CREATE TABLE hospedes(
	id SERIAL PRIMARY KEY,
	nome VARCHAR(100) NOT NULL,
	email VARCHAR(100) NOT NULL
);

CREATE TABLE quartos(
	id SERIAL PRIMARY KEY,
	tipo_quarto VARCHAR(8) NOT NULL,
	preco_por_noite DECIMAL NOT NULL
);

CREATE TABLE reservas(
	id SERIAL PRIMARY KEY,
	data_checkin DATE NOT NULL,
	data_checkout DATE NOT NULL,
	preco DECIMAL NOT NULL,
	id_hospede INT NOT NULL,
    id_quarto INT NOT NULL,
	FOREIGN KEY (id_hospede) REFERENCES hospedes(id),
	FOREIGN KEY (id_quarto) REFERENCES quartos(id)
);