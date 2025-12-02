package ricardosornosa.a2025_2026dam2cpmdmsharedpreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText txtNombre;
    private ImageButton btnBorrarNombre;
    private EditText txtEdad;
    private ImageButton btnBorrarEdad;
    private Button btnGuardar;
    private Button btnBorrar;

    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();

        sp = getSharedPreferences(Constantes.PERSONAS, MODE_PRIVATE);

        // BORRAR
        btnBorrarNombre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.remove(Constantes.NOMBRE);
                editor.apply();
                txtNombre.setText("");
            }
        });

        btnBorrarEdad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.remove(Constantes.EDAD);
                editor.apply();
                txtEdad.setText("");
            }
        });

        btnBorrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.clear();
                editor.apply();
                txtNombre.setText("");
                txtEdad.setText("");
            }
        });

        // LEER
        String nombre = sp.getString(Constantes.NOMBRE, "");
        int edad = sp.getInt(Constantes.EDAD, -1);

        if (!nombre.isEmpty()) {
            txtNombre.setText(nombre);
        }
        if (edad != -1) {
            txtEdad.setText(String.valueOf(edad));
        }

        // ESCRIBIR
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = txtNombre.getText().toString();
                String edadS = txtEdad.getText().toString();

                if (!nombre.isEmpty() && !edadS.isEmpty()) {
                    int edad = Integer.parseInt(edadS);

                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString(Constantes.NOMBRE, nombre);
                    editor.putInt(Constantes.EDAD, edad);
                    editor.apply();
                }
            }
        });
    }

    private void inicializarVistas() {
        txtNombre = findViewById(R.id.txtNombreMain);
        btnBorrarNombre = findViewById(R.id.btnBorrarNombreMain);
        txtEdad = findViewById(R.id.txtEdadMain);
        btnBorrarEdad = findViewById(R.id.btnBorrarEdadMain);
        btnGuardar = findViewById(R.id.btnGuardarMain);
        btnBorrar = findViewById(R.id.btnBorrarMain);
    }
}