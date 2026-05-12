package com.example;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class Vuelo {

	private String destino;
	private double precio;
	private LocalDate fechaSalida;
	private LocalTime horaSalida;
	private LocalDate fechaLlegada;
	private LocalTime horaLlegada;
	private int numeroPlazas;
	private List<Pasajero> pasajeros;

	public Vuelo(String destino, double precio, LocalDate fechaSalida, LocalTime horaSalida, LocalDate fechaLlegada,
			LocalTime horaLlegada, int numeroPlazas) {

		if (numeroPlazas > 3) {
			throw new IllegalArgumentException("El número máximo de plazas es 3");
		}

		this.destino = destino;
		this.precio = precio;
		this.fechaSalida = fechaSalida;
		this.horaSalida = horaSalida;
		this.fechaLlegada = fechaLlegada;
		this.horaLlegada = horaLlegada;
		this.numeroPlazas = numeroPlazas;
		this.pasajeros = new ArrayList<>();
	}

// Método para añadir pasajeros
	public void agregarPasajero(Pasajero pasajero) {
		if (pasajeros.size() >= numeroPlazas) {
			System.out.println("No hay plazas disponibles.");
		} else {
			pasajeros.add(pasajero);
			System.out.println("Pasajero añadido correctamente.");
		}
	}

// Getters y Setters
	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public LocalDate getFechaSalida() {
		return fechaSalida;
	}

	public void setFechaSalida(LocalDate fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	public LocalTime getHoraSalida() {
		return horaSalida;
	}

	public void setHoraSalida(LocalTime horaSalida) {
		this.horaSalida = horaSalida;
	}

	public LocalDate getFechaLlegada() {
		return fechaLlegada;
	}

	public void setFechaLlegada(LocalDate fechaLlegada) {
		this.fechaLlegada = fechaLlegada;
	}

	public LocalTime getHoraLlegada() {
		return horaLlegada;
	}

	public void setHoraLlegada(LocalTime horaLlegada) {
		this.horaLlegada = horaLlegada;
	}

	public int getNumeroPlazas() {
		return numeroPlazas;
	}

	public List<Pasajero> getPasajeros() {
		return pasajeros;
	}

// Método toString
	@Override
	public String toString() {
		return "Vuelo{" + "destino='" + destino + '\'' + ", precio=" + precio + ", fechaSalida=" + fechaSalida
				+ ", horaSalida=" + horaSalida + ", fechaLlegada=" + fechaLlegada + ", horaLlegada=" + horaLlegada
				+ ", numeroPlazas=" + numeroPlazas + ", pasajeros=" + pasajeros + '}';
	}

}
