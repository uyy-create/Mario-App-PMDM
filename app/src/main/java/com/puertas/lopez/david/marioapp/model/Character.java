package com.puertas.lopez.david.marioapp.model;

import java.io.Serializable;

/**
 * Modelo de datos de un personaje de Mario.
 * <p>
 * Contiene información de cada personaje, incluye su nombre,
 * descripción, habilidades principales e imagen asociada.
 * </p>
 *
 * <p>Implementa {@link Serializable} para permitir que los objetos puedan
 * enviarse entre actividades mediante {@code Intent.putExtra()}.</p>
 */
public class Character implements Serializable {

    /** Nombre del personaje. */
    private String name;

    /** Descripción del personaje. */
    private String description;

    /** Habilidades principales del personaje. */
    private String abilities;

    /** Recurso de imagen asociado al personaje. */
    private int image;

    /**
     * Crea una nueva instancia de {@link Character}.
     *
     * @param name        Nombre del personaje.
     * @param description Descripción del personaje.
     * @param abilities   Habilidades del personaje.
     * @param image       ID de la imagen del personaje.
     */
    public Character(String name, String description, String abilities, int image) {
        this.name = name;
        this.description = description;
        this.abilities = abilities;
        this.image = image;
    }

    /**
     * Obtiene el nombre del personaje.
     *
     * @return Nombre del personaje.
     */
    public String getName() { return name; }

    /**
     * Obtiene la descripción del personaje.
     *
     * @return Descripción del personaje.
     */
    public String getDescription() { return description; }

    /**
     * Obtiene las habilidades del personaje.
     *
     * @return Texto con las habilidades del personaje.
     */
    public String getAbilities() { return abilities; }

    /**
     * Obtiene la imagen asociada al personaje.
     *
     * @return Drawable que contiene la imagen.
     */
    public int getImage() { return image; }
}
