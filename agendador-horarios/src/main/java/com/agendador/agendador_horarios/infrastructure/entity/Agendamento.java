package com.agendador.agendador_horarios.infrastructure.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name ="agendamento")
public class Agendamento {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String servico;
	private String profissional;
	private LocalDateTime dataHoraAgendamento;
	private String cliente;
	private String telefoneCliente;
	private LocalDateTime dataInsercao = LocalDateTime.now();
	

}
