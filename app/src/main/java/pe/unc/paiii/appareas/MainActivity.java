package pe.unc.paiii.appareas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
import pe.unc.paiii.appareas.model.Circulo;
import pe.unc.paiii.appareas.model.Cuadrado;
import pe.unc.paiii.appareas.model.FiguraG;
import pe.unc.paiii.appareas.model.Rectangulo;
import pe.unc.paiii.appareas.model.Triangulo;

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

        etAncho.setHint("Lado");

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

        btnCalcular.setOnClickListener(v -> calcularAreaSeleccionada());
    }

    private void calcularAreaSeleccionada() {
        int seleccionado = rgFiguras.getCheckedRadioButtonId();
        String strAncho = etAncho.getText().toString().trim();
        String strAlto = etAlto.getText().toString().trim();

        if (strAncho.isEmpty()) {
            tvResultado.setText("Valor inválido");
            return;
        }

        try {
            double ancho = Double.parseDouble(strAncho);
            if (ancho <= 0) {
                tvResultado.setText("Valor inválido");
                return;
            }

            FiguraG figura = null;

            if (seleccionado == R.id.rbCuadrado) {
                figura = new Cuadrado(ancho);
            } else if (seleccionado == R.id.rbCirculo) {
                figura = new Circulo(ancho);
            } else {
                if (strAlto.isEmpty()) {
                    tvResultado.setText("Valor inválido");
                    return;
                }
                double alto = Double.parseDouble(strAlto);
                if (alto <= 0) {
                    tvResultado.setText("Valor inválido");
                    return;
                }

                if (seleccionado == R.id.rbRectangulo) {
                    figura = new Rectangulo(ancho, alto);
                } else if (seleccionado == R.id.rbTriangulo) {
                    figura = new Triangulo(ancho, alto);
                }
            }

            if (figura != null) {
                double area = figura.calcularArea();
                tvResultado.setText(String.format(Locale.US, "%.2f", area));
            }
        } catch (NumberFormatException e) {
            tvResultado.setText("Valor inválido");
        }
    }
}