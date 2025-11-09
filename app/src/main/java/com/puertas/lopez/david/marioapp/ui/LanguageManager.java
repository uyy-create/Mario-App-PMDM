package com.puertas.lopez.david.marioapp.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/**
 * Clase que gestiona la configuración del idioma en la aplicación.
 * <p>
 * Permite guardar, recuperar y aplicar el idioma seleccionado por el usuario.
 * Debe utilizarse desde las {@link android.app.Activity Activities} para asegurar
 * que los textos se muestren en el idioma seleccionado.
 * </p>
 */
public class LanguageManager {

    /** Nombre del archivo de preferencias donde se guarda el idioma. */
    private static final String PREFS = "prefs_lang";

    /** Clave usada para almacenar el código de idioma en las preferencias. */
    private static final String KEY = "lang";

    /**
     * Obtiene el código del idioma actualmente guardado en las preferencias.
     * <p>
     * Si no existe ningún idioma guardado, se devuelve el idioma
     * predeterminado del sistema (por ejemplo, "es" o "en").
     * </p>
     *
     * @param context Contexto de la aplicación, necesario para acceder a las preferencias.
     * @return Código de idioma guardado "es" o "en".
     */
    public static String getSavedLang(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return prefs.getString(KEY, Locale.getDefault().getLanguage().substring(0, 2));
    }

    /**
     * Guarda un nuevo idioma en las preferencias y lo aplica inmediatamente.
     * <p>
     * Este metodo permite cambiar el idioma, debe ser llamado
     * cuando el usuario seleccione un idioma diferente desde la pantalla de ajustes.
     * </p>
     *
     * @param context Contexto actual desde el que se realiza el cambio.
     * @param lang    Código del idioma a guardar.
     */
    public static void saveAndApplyLocale(Context context, String lang) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY, lang).apply();
        applySavedLocale(context);
    }

    /**
     * Aplica el idioma actualmente guardado.
     * <p>
     * Debe llamarse antes de {@code setContentView()} en cada Activity
     * para que las cadenas de texto se carguen correctamente en el idioma seleccionado.
     * </p>
     *
     * @param context Contexto de la aplicación o actividad donde se aplicará el idioma.
     */
    public static void applySavedLocale(Context context) {
        String lang = getSavedLang(context);
        Locale locale = new Locale(lang);
        Locale.setDefault(locale);

        Configuration config = new Configuration(context.getResources().getConfiguration());
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            config.setLocales(new LocaleList(locale));
        } else {
            config.locale = locale;
        }

        context.getResources().updateConfiguration(config, context.getResources().getDisplayMetrics());
    }
}
