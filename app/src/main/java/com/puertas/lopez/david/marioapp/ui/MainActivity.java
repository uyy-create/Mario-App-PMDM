package com.puertas.lopez.david.marioapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.puertas.lopez.david.marioapp.R;
import com.puertas.lopez.david.marioapp.data.CharacterRepository;
import com.puertas.lopez.david.marioapp.model.Character;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.List;

/**
 * Actividad principal de la aplicación.
 * <p>
 * Muestra una lista de personajes de Mario dentro de un {@link RecyclerView},
 * junto con un menú lateral de navegación y una barra superior personalizada.
 * Además, aplica el idioma seleccionado y gestiona el acceso a otras pantallas
 * como los ajustes o los detalles de cada personaje.
 * </p>
 */
public class MainActivity extends AppCompatActivity {

    /** Contenedor del menú lateral. */
    private DrawerLayout drawerLayout;

    /** Vista del menú lateral que contiene los elementos de navegación. */
    private NavigationView navView;

    /** Barra superior. */
    private MaterialToolbar toolbar;

    /** Lista que muestra los personajes disponibles. */
    private RecyclerView recyclerView;

    /** Elemento que sincroniza la apertura y cierre del menú lateral. */
    private ActionBarDrawerToggle toggle;

    /** Idioma anterior al actual, usado para detectar cambios de idioma. */
    private String lastLang;

    /**
     * Metodo que inicializa la actividad.
     * <p>
     * Configura el idioma, la interfaz de usuario, el menú lateral
     * y carga los personajes con su idioma actual.
     * </p>
     *
     * @param savedInstanceState Estado previo de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // --- Aplica el idioma guardado antes de crear la interfaz ---
        LanguageManager.applySavedLocale(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        lastLang = LanguageManager.getSavedLang(this);

        // --- Referencias a vistas del layout ---
        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.drawerLayout);
        navView = findViewById(R.id.navView);
        recyclerView = findViewById(R.id.recycler);

        // --- Configuración del Toolbar ---
        setSupportActionBar(toolbar);

        // --- Configuración del menú lateral ---
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.nav_open, R.string.nav_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Listener para manejar las selecciones del menú lateral
        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            } else if (id == R.id.nav_settings) {
                startActivity(new Intent(MainActivity.this, SettingsActivity.class));
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
            return false;
        });

        // --- Cargar personajes ---
        loadCharacters();

        // --- Mostrar mensaje de bienvenida ---
        Snackbar.make(recyclerView, R.string.snackbar_welcome, Snackbar.LENGTH_LONG).show();
    }

    /**
     * Carga la lista de personajes desde el {@link CharacterRepository}
     * y la muestra en el {@link RecyclerView}.
     * <p>
     * Cada elemento responde al clic mostrando la {@link DetailActivity}
     * con la información del personaje seleccionado.
     * </p>
     */
    private void loadCharacters() {
        List<Character> characters = CharacterRepository.getCharacters(this);
        CharacterAdapter adapter = new CharacterAdapter(characters, character -> {
            Intent i = new Intent(MainActivity.this, DetailActivity.class);
            i.putExtra(DetailActivity.EXTRA_CHARACTER, character);
            startActivity(i);
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    /**
     * Detecta si el idioma ha cambiado.
     * <p>
     * Si se detecta un cambio, se vuelve a crear la actividad para
     * recargar todos los textos.
     * </p>
     */
    @Override
    protected void onResume() {
        super.onResume();
        String currentLang = LanguageManager.getSavedLang(this);
        if (!currentLang.equals(lastLang)) {
            lastLang = currentLang;
            recreate(); // Recarga la actividad si el idioma cambió
        }
    }

    /**
     * Crea el menú superior.
     *
     * @param menu Objeto que contendrá los ítems del menú.
     * @return {@code true} para mostrar el menú en la barra de acciones.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    /**
     * Gestiona las acciones de los elementos del menú.
     * <p>
     * Muestra el cuadro de diálogo "Acerca de".
     * </p>
     *
     * @param item Elemento del menú que fue seleccionado.
     * @return {@code true} si el evento fue manejado correctamente.
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setIcon(R.drawable.inicio)
                    .setTitle(R.string.about_title)
                    .setMessage(getString(R.string.about_message))
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
