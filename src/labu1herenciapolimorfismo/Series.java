/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labu1herenciapolimorfismo;

/**
 * @author Leonardo
 * 
 */
public class Series extends Media {
    
    //Campo privado que guardara el número de temporadas que tiene la serie.
    private int temporadas;
    
    //Constructor inicializando todos los campos, incluyendo los de la superclase.
    public Series(String titulo, String autor, int temporadas) {
        super(titulo, autor);
        setTemporadas(temporadas);
    }

    /**
     * @return the temporadas
     */
    public int getTemporadas() {
        return temporadas;
    }

    /**
     * @param temporadas the temporadas to set
     */
    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }
    
    //Método play() sobreescrito.
    @Override
    public void play() {
        System.out.println("Watching " + getTitulo() + " created by " + getAutor() + " whit " + temporadas +" seasons.");
    }
    
}
