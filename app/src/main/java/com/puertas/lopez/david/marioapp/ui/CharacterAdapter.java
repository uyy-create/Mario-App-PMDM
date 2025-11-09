package com.puertas.lopez.david.marioapp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.puertas.lopez.david.marioapp.R;
import com.puertas.lopez.david.marioapp.model.Character;
import java.util.List;

/**
 * Adaptador para mostrar una lista de personajes en un {@link RecyclerView}.
 * <p>
 * Se encarga de crear las vistas de cada elemento, enlazar los datos de los
 * personajes y escuchar los clics en cada tarjeta.
 * </p>
 */
public class CharacterAdapter extends RecyclerView.Adapter<CharacterAdapter.ViewHolder> {

    /**
     * Interfaz para manejar eventos de clic sobre un personaje.
     */
    public interface OnCharacterClickListener {
        /**
         * Se ejecuta cuando el usuario pulsa sobre un personaje de la lista.
         *
         * @param character El personaje que fue seleccionado.
         */
        void onCharacterClick(Character character);
    }

    /** Lista de personajes que se mostrarán en el RecyclerView. */
    private List<Character> characters;

    /** Listener que recibe las acciones de clic sobre los personajes. */
    private OnCharacterClickListener listener;

    /**
     * Crea un nuevo adaptador de personajes.
     *
     * @param characters Lista de objetos {@link Character} que se mostrarán.
     * @param listener   Implementación del {@link OnCharacterClickListener} para gestionar los clics.
     */
    public CharacterAdapter(List<Character> characters, OnCharacterClickListener listener) {
        this.characters = characters;
        this.listener = listener;
    }

    /**
     * Representa la vista de un solo elemento (tarjeta) de personaje dentro del RecyclerView.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        /** Imagen del personaje. */
        ImageView imgCharacter;
        /** Nombre del personaje. */
        TextView txtName;
        /** Descripción del personaje. */
        TextView txtDesc;

        /**
         * Constructor que obtiene las referencias a las vistas.
         *
         * @param itemView Vista del elemento.
         */
        public ViewHolder(View itemView) {
            super(itemView);
            imgCharacter = itemView.findViewById(R.id.imgCharacter);
            txtName = itemView.findViewById(R.id.txtName);
            txtDesc = itemView.findViewById(R.id.txtDesc);
        }

        /**
         * Asocia los datos del personaje a las vistas.
         *
         * @param character Personaje cuyos datos se mostrarán.
         * @param listener  Listener que gestiona el clic en el personaje.
         */
        public void bind(Character character, OnCharacterClickListener listener) {
            imgCharacter.setImageResource(character.getImage());
            txtName.setText(character.getName());
            txtDesc.setText(character.getDescription());
            itemView.setOnClickListener(v -> listener.onCharacterClick(character));
        }
    }

    /**
     * Vista del elemento de lista y crea un nuevo {@link ViewHolder}.
     *
     * @param parent   Contenedor donde se insertará la vista.
     * @param viewType Tipo de vista.
     * @return Un nuevo {@link ViewHolder} listo para ser enlazado con datos.
     */
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_character, parent, false);
        return new ViewHolder(view);
    }

    /**
     * Enlaza los datos de un personaje con la vista correspondiente.
     *
     * @param holder   Contenedor de vistas para un elemento específico.
     * @param position Posición del elemento dentro de la lista.
     */
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.bind(characters.get(position), listener);
    }

    /**
     * Devuelve el número total de personajes en la lista.
     *
     * @return Cantidad de elementos a mostrar en el RecyclerView.
     */
    @Override
    public int getItemCount() {
        return characters.size();
    }
}
