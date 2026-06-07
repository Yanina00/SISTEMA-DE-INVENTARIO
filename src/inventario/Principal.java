package inventario;

import java.util.Scanner;

import inventario.Usuarios;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("SISTEMA DE INVENTARIO\n");
		Usuarios ide = new Usuarios (1,"18.728.677-8","Yanina Belmar","03-10-1993","Temuco",false );
		
		
		ide.mostrarInformacion();
		
		System.out.println("\n");
		Usuarios id2 = new Usuarios (2,"27.435.532-2","Emilia Alvarez Belmar","20-12-2020","Temuco",false );
		id2.mostrarInformacion();
		
		// ahora lo creamos con parametros
		System.out.println("\n");
		Usuarios id3 = new Usuarios ();
		id3.setId(3);
		id3.setRut("11.420532-k");
		id3.setNombreusuario("Jorge Alvarez");
		id3.setFechanacimiento("21-12-1968");
		id3.setCiudadactual("Temuco");
		id3.setExtrangero(false);
		
		id3.mostrarInformacion();
		System.out.println("\n");
		System.out.println("******OTRO USUARIO*****\n");
		
		
		Usuarios id4 = new Usuarios ();
		
		Scanner leerTeclado = new Scanner(System.in);
		
		System.out.print("Ingrese numero de id(numero de la fila):");
		int id = leerTeclado.nextInt();
		
		System.out.print("Ingrese su RUT:");
		String rut = leerTeclado.next();
	
		System.out.print("Ingrese su nombre :");
		String nombreusuario = leerTeclado.next();
		
		System.out.print("Ingrese fecha de nacimiento:");
		String fechanacimiento = leerTeclado.next();
		
		System.out.print("Ingrese ciudad donde vive actualmente:");
		String ciudadactual = leerTeclado.next();
		
		System.out.print("Usted es extrangero ( indique false o true):");
		boolean extrangero = leerTeclado.nextBoolean();
		
		// ahora traspasamos los datos a los metodos personalizados
		
		System.out.println("\n");
		Usuarios id41 = new Usuarios ();
		id41.setId(id);
		id41.setRut(rut);
		id41.setNombreusuario(nombreusuario);
		id41.setFechanacimiento(fechanacimiento);
		id41.setCiudadactual(ciudadactual);
		id41.setExtrangero(extrangero);
		
		id41.mostrarInformacion();
		
		
	}

}
