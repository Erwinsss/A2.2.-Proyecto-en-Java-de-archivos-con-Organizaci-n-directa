package archivotextoswing1;
public class Estudiante {
    private String numControl;
    private String nombre;
    private String apellidos;
    private int semestre;
    private char grupo;
    private String carrera;

    public Estudiante(String numControl, String nombre, String apellidos, int semestre, char grupo, String carrera) {
        this.numControl = numControl;        
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.semestre = semestre;
        this.grupo = grupo;
        this.carrera = carrera;
    }

    public Estudiante() {
        this("","","",0,'A',"");
    }

    /**
     * @return the numControl
     */
    public String getNumControl() {
        return numControl;
    }

    /**
     * @param numControl the numControl to set
     */
    public void setNumControl(String numControl) {
        this.numControl = numControl;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the apellidos
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * @param apellidos the apellidos to set
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * @return the semestre
     */
    public int getSemestre() {
        return semestre;
    }

    /**
     * @param semestre the semestre to set
     */
    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    /**
     * @return the grupo
     */
    public char getGrupo() {
        return grupo;
    }

    /**
     * @param grupo the grupo to set
     */
    public void setGrupo(char grupo) {
        this.grupo = grupo;
    }

    /**
     * @return the carrera
     */
    public String getCarrera() {
        return carrera;
    }

    /**
     * @param carrera the carrera to set
     */
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    
    @Override
    public String toString(){
        return this.getNumControl() + "," +
               this.getNombre()+ ","+
                this.getApellidos()+"," +
                this.getSemestre()+ "," +
                this.getGrupo()+","+
                this.getCarrera();
    }
    
}
