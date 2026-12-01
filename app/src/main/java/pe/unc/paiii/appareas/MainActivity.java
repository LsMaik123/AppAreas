package pe.unc.paiii.appareas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgFiguras;
    private EditText etAncho, etAlto;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rgFiguras = findViewById(R.id.rgFiguras);
        etAncho = findViewById(R.id.etAncho);
        etAlto = findViewById(R.id.etAlto);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        // Usabilidad: habilitar Alto solo para Rectángulo y Triángulo
        rgFiguras.setOnCheckedChangeListener((group, checkedId) -> {
            tvResultado.setText("");
            etAncho.setText("");
            etAlto.setText("");

            if (checkedId == R.id.rbCuadrado || checkedId == R.id.rbCirculo) {
                etAlto.setEnabled(false);
                etAncho.setHint(checkedId == R.id.rbCirculo ? "Radio" : "Lado");
            } else {
                etAlto.setEnabled(true);
                etAncho.setHint("Ancho / Base");
                etAlto.setHint("Alto");
            }
        });
    }
}