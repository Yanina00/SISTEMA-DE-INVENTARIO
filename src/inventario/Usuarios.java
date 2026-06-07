package inventario;

public class Usuarios {
	
	//atributos
	
	private int id;
	private String rut;
	private String nombreusuario;
	private String fechanacimiento;
	private String ciudadactual;
	private boolean extrangero;
	
	
	public Usuarios () {
		
			this.id = 0;
			this.rut = "";
			this.nombreusuario = "";
			this.fechanacimiento = "";
			this.ciudadactual = "";
			this.extrangero = true;
			}
	//constructores con parametros

	public Usuarios(int id, String rut, String nombreusuario, String fechanacimiento, String ciudadactual,
			boolean extrangero) {
		super();
		this.id = id;
		this.rut = rut;
		this.nombreusuario = nombreusuario;
		this.fechanacimiento = fechanacimiento;
		this.ciudadactual = ciudadactual;
		this.extrangero = extrangero;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getRut() {
		return rut;
	}

	public void setRut(String rut) {
		this.rut = rut;
	}

	public String getNombreusuario() {
		return nombreusuario;
	}

	public void setNombreusuario(String nombreusuario) {
		this.nombreusuario = nombreusuario;
	}

	public String getFechanacimiento() {
		return fechanacimiento;
	}

	public void setFechanacimiento(String fechanacimiento) {
		this.fechanacimiento = fechanacimiento;
	}

	public String getCiudadactual() {
		return ciudadactual;
	}

	public void setCiudadactual(String ciudadactual) {
		this.ciudadactual = ciudadactual;
	}

	public boolean isExtrangero() {
		return extrangero;
	}

	public void setExtrangero(boolean extrangero) {
		this.extrangero = extrangero;
	}
	
	
	//getters and setters
	 //metodos personalizados
	
	 public void mostrarInformacion() {
         System.out.println("Número de ID             : " + id);
         System.out.println("RUT                      : " + rut);
         System.out.println("Nombre de Usuario        : " + nombreusuario);
         System.out.println("Fecha de nacimiento      : " + fechanacimiento);
         System.out.println("Ciudad actual donde vive : " + ciudadactual);
         System.out.println("Extrangero               : " + extrangero);
         
 }

}
