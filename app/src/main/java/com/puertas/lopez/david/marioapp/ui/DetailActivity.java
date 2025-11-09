package com.puertas.lopez.david.marioapp.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.puertas.lopez.david.marioapp.R;
import com.puertas.lopez.david.marioapp.model.Character;

/**
 * Actividad encargada de mostrar los detalles del personaje seleccionado.
 * <p>
 * Muestra una imagen, el nombre, la descripción y las habilidades
 * del personaje elegido desde la lista principal. Además, muestra un mensaje
 * {@link Toast} informando del personaje seleccionado.
 * </p>
 */
public class DetailActivity extends AppCompatActivity {

    /** Clave utilizada para recibir el objeto {@link Character} mediante un Intent. */
    public static final String EXTRA_CHARACTER = "extra_character";

    /** Imagen del personaje. */
    private ImageView imgLarge;
    /** Texto con el nombre del personaje. */
    private TextView txtName;
    /** Texto con la descripción del personaje. */
    private TextView txtDesc;
    /** Texto con las habilidades del personaje. */
    private TextView txtAbilities;

    /**
     * Metodo de ciclo de vida que se ejecuta al crear la actividad.
     * <p>
     * Aplica el idioma guardado, el layout y muestra
     * la información del personaje seleccionado.
     * </p>
     *
     * @param savedInstanceState Estado anterior de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Aplicar el idioma guardado antes de crear la interfaz
        LanguageManager.applySavedLocale(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // --- Referencias a las vistas del layout ---
        imgLarge = findViewById(R.id.imgLarge);
        txtName = findViewById(R.id.txtName);
        txtDesc = findViewById(R.id.txtDesc);
        txtAbilities = findViewById(R.id.txtAbilities);

        // --- Configurar botón de volver atrás ---
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.detail_title);
        }

        // --- Obtener el personaje recibido desde el Intent ---
        Character character = (Character) getIntent().getSerializableExtra(EXTRA_CHARACTER);
        if (character == null) {
            finish(); // Cierra la actividad si no se recibe un personaje válido
            return;
        }

        // --- Mostrar los datos del personaje en la interfaz ---
        imgLarge.setImageResource(character.getImage());
        txtName.setText(character.getName());
        txtDesc.setText(character.getDescription());
        txtAbilities.setText(character.getAbilities());

        // --- Mostrar un Toast informando del personaje seleccionado ---
        String name = character.getName();
        Toast.makeText(
                this,
                getString(R.string.toast_selected, name),
                Toast.LENGTH_SHORT
        ).show();
    }

    /**
     * Permite que el botón de navegación "atrás" de la ActionBar
     * funcione como el botón físico de retroceso.
     *
     * @return {@code true} para indicar que el evento fue manejado.
     */
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
