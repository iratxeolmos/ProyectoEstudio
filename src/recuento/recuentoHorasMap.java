package recuento;

import java.util.HashMap;
import java.util.Collections;
import java.util.Map;
import java.util.Scanner;

public class recuentoHorasMap {

	private int horasTotales;
	private Map<Integer,Integer> historialHoras; //Número semana, número de horas estudiadas
	
	public recuentoHorasMap() {
		this.horasTotales=0;
		this.historialHoras = new HashMap<>();
	}	
	
	public void nuevosDatos(Scanner sc) {
		System.out.println("\n¿Qué número de la semana quieres registrar(poner tus horas de estudio)?;");
		int numeroSemana = sc.nextInt();
		
		System.out.println("Introduce las horas estudiadas en la Semana " + numeroSemana + ":");
		int nuevasHoras = sc.nextInt();
		
		Integer horasAntiguas = historialHoras.put(numeroSemana, nuevasHoras);
		
		if(horasAntiguas != null) {
			
			horasTotales -= horasAntiguas;
			System.out.println("Se han actualizado las horas de la Semana " + numeroSemana);
		} else {
			System.out.println("Guardadas con éxito las hora de la semana " + numeroSemana);
		}	
			horasTotales += nuevasHoras;
	}

	
	public void buscarSemana(Scanner sc) {
		System.out.println("\n¿Qué número de semana quieres consultar?: ");
		int semanaBuscada = sc.nextInt();
		
		if(historialHoras.containsKey(semanaBuscada)) {
			int horas = historialHoras.get(semanaBuscada);
			System.out.println("En esa semana estudiaste " + horas + " horas.\n");
		}else {
			System.out.println("No hay un registro de la semana " + semanaBuscada + ".\n");
		
		}
	}
	
	public void mostrarHistorias() {
		System.out.println("\n HISTORIAL DE ESTUDIO");
		if(historialHoras.isEmpty()) {
			System.out.println("No hay registros todavía");
		}else {
			for (Map.Entry<Integer, Integer> entry : historialHoras.entrySet()) {
				System.out.println("Semana" + entry.getKey() + ":" + entry.getValue() + "horas");
				
			}
			}	
	}
	
	public void eliminarSemana(Scanner sc) {
		System.out.println("\n¿Qué número de semana quieres eliminar?");
		int semana = sc.nextInt();
		Integer horas = historialHoras.remove(semana);
		
		if(horas!=null) {
			horasTotales -= horas;
			System.out.println("Semana"+semana+" eliminada.");
		}else{
			System.out.println("No hay registrode la semana "+semana);
		}
		
	}
	
	public void semanaMasEstudiada() {
		if (historialHoras.isEmpty()) {
			System.out.println("No hay registros todavía");
			return;
		}
		Map.Entry<Integer,Integer> max = Collections.max(historialHoras.entrySet(),Map.Entry.comparingByValue());
		System.out.println("Semana con más horas estudiadas: " + max.getKey()+ " (" + max.getValue() + " horas). \n !Cuántas horas! !Sigue así!");
	}

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		recuentoHorasMap miEstudio = new recuentoHorasMap();
		
		int opcion;
		do {
			System.out.println("\n--- MENÚ RECUENTO DE HORAS ---");
			System.out.println("1. Registrar / Actualizar horas");
			System.out.println("2. Buscar semana");
			System.out.println("3. Ver historial");
			System.out.println("4. Eliminar semana");
			System.out.println("5. Salir");
			System.out.println("6. Semana con más horas estudiadas");
			System.out.print("Elige una opción: ");
			opcion = sc.nextInt();
			
			switch (opcion) {
				case 1:
					miEstudio.nuevosDatos(sc);
					break;
				case 2:
					miEstudio.buscarSemana(sc);
					break;
				case 3:
					System.out.println();
					break;
				case 4:
					miEstudio.eliminarSemana(sc);
					break;
				case 5:
					System.out.println("Saliendo del programa.");
					break;
				case 6:
					miEstudio.semanaMasEstudiada();
					break;
				default:
					System.out.println("Opción no válida.");
			}
		} while (opcion != 5);

		
		sc.close();
		
	}
		
	
	
}
