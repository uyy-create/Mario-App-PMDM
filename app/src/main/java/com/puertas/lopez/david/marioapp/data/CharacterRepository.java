package com.puertas.lopez.david.marioapp.data;

import android.content.Context;
import com.puertas.lopez.david.marioapp.R;
import com.puertas.lopez.david.marioapp.model.Character;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona los datos de los personajes de Mario, Luigi, Peach y Toad.
 * <p>
 * Esta clase es la fuente de datos , crea una lista
 * predefinida de personajes con sus nombres, descripciones, habilidades e imágenes.
 * </p>
 */
public class CharacterRepository {

    /**
     * Obtiene una lista de personajes.
     *
     * @param context El contexto de la aplicación, necesario para acceder a los recursos
     *                y obtener los textos mediante {@link Context#getString(int)}.
     * @return Una {@link List} de objetos {@link Character} con la información completa
     *         (nombre, descripción, habilidades e imagen) de cada personaje.
     */
    public static List<Character> getCharacters(Context context) {
        List<Character> list = new ArrayList<>();

        list.add(new Character(
                context.getString(R.string.mario_name),
                context.getString(R.string.mario_desc),
                context.getString(R.string.mario_abilities),
                R.drawable.mario
        ));
        list.add(new Character(
                context.getString(R.string.luigi_name),
                context.getString(R.string.luigi_desc),
                context.getString(R.string.luigi_abilities),
                R.drawable.luigi
        ));
        list.add(new Character(
                context.getString(R.string.peach_name),
                context.getString(R.string.peach_desc),
                context.getString(R.string.peach_abilities),
                R.drawable.peach
        ));
        list.add(new Character(
                context.getString(R.string.toad_name),
                context.getString(R.string.toad_desc),
                context.getString(R.string.toad_abilities),
                R.drawable.toad
        ));

        return list;
    }
}
