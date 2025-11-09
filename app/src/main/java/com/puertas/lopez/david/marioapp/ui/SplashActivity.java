package com.puertas.lopez.david.marioapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.puertas.lopez.david.marioapp.R;

/**
 * Actividad que representa la pantalla de inicio de la aplicación.
 * <p>
 * Su función es mostrar el icono de la aplicación mientras
 * se prepara el entorno, después
 * redirige al usuario a la pantalla principal ({@link MainActivity}).
 * </p>
 */
public class SplashActivity extends AppCompatActivity {

    /**
     * Metodo que inicializa la pantalla de inicio.
     * <p>
     * Aplica el tema , asegura que el idioma guardado se cargue correctamente
     * y añade la transición a {@link MainActivity} después de unos sgundos.
     * </p>
     *
     * @param savedInstanceState Estado anterior de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // --- Aplica el tema de styles.xml ---
        setTheme(R.style.Theme_SuperMarioApp);

        // --- Aplica el idioma guardado antes de crear la vista ---
        LanguageManager.applySavedLocale(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // --- Paso a la pantalla principal ---
        new Handler().postDelayed(new Runnable() {
            /**
             * Ejecuta la transición hacia la {@link MainActivity} después de unos segundos.
             */
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }, 2500); // 2.5 segundos
    }
}
