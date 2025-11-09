package com.puertas.lopez.david.marioapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.puertas.lopez.david.marioapp.R;

/**
 * Actividad que muestra la pantalla de ajustes.
 * <p>
 * Permite al usuario cambiar el idioma entre español e inglés mediante un interruptor
 * ({@link Switch}). La preferencia seleccionada se guarda en {@link android.content.SharedPreferences}
 * y se reinicia la aplicación en el idioma elegido.
 * </p>
 */
public class SettingsActivity extends AppCompatActivity {

    /** Interruptor que permite seleccionar el idioma de la aplicación. */
    private Switch switchLanguage;

    /** Etiqueta de texto que acompaña al interruptor de idioma. */
    private TextView labelLanguage;

    /**
     * Metodo que inicializa la actividad.
     * <p>
     * Aplica el idioma guardado, configura el layout y configura
     * el interruptor que cambia el idioma entre español e inglés.
     * </p>
     *
     * @param savedInstanceState Estado previo de la actividad (si existía).
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // --- Aplica el idioma guardado antes de crear la interfaz ---
        LanguageManager.applySavedLocale(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // --- Referencias a los elementos de la interfaz ---
        switchLanguage = findViewById(R.id.switchLanguage);
        labelLanguage = findViewById(R.id.labelLanguage);

        // --- Configura la ActionBar ---
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.settings_title);
        }

        // --- Estado inicial del interruptor según el idioma actual ---
        boolean isEnglish = "en".equals(LanguageManager.getSavedLang(this));
        switchLanguage.setChecked(isEnglish);

        // --- Listener para detectar cambios en el interruptor de idioma ---
        switchLanguage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            /**
             * Se ejecuta cuando el usuario cambia el interruptor de idioma.
             *
             * @param buttonView Referencia al interruptor que ha sido modificado.
             * @param isChecked  {@code true} si el idioma seleccionado es inglés, {@code false} si es español.
             */
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                String lang = isChecked ? "en" : "es";
                LanguageManager.saveAndApplyLocale(SettingsActivity.this, lang);

                // --- Reinicia la aplicación en el nuevo idioma ---
                Intent i = new Intent(SettingsActivity.this, MainActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                        | Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
                finish();
            }
        });
    }

    /**
     * Permite que el botón de navegación superior actúe
     * de la misma manera que el botón físico de retroceso.
     *
     * @return {@code true} para indicar que el evento fue gestionado correctamente.
     */
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
