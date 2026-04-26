package ma.ens.convertisseur;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class TemperaturePanelFragment extends Fragment {

    private RadioButton choiceCelsiusToFahr;
    private EditText tempValueInput;
    private TextView tempOutputText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View screen = inflater.inflate(R.layout.fragment_temp, container, false);

        choiceCelsiusToFahr = screen.findViewById(R.id.choiceCelsiusToFahr);
        tempValueInput = screen.findViewById(R.id.tempValueInput);
        tempOutputText = screen.findViewById(R.id.tempOutputText);
        Button tempActionButton = screen.findViewById(R.id.tempActionButton);

        tempActionButton.setOnClickListener(v -> convertTemperature());

        return screen;
    }

    private void convertTemperature() {
        String rawValue = tempValueInput.getText().toString().trim();

        if (rawValue.isEmpty()) {
            Toast.makeText(getContext(), "Saisissez une valeur d'abord", Toast.LENGTH_SHORT).show();
            return;
        }

        double value = Double.parseDouble(rawValue);
        double convertedValue;
        String unit;

        if (choiceCelsiusToFahr.isChecked()) {
            convertedValue = value * 9 / 5 + 32;
            unit = "°F";
        } else {
            convertedValue = (value - 32) * 5 / 9;
            unit = "°C";
        }

        tempOutputText.setText(
                String.format(Locale.US, "Résultat : %.2f %s", convertedValue, unit)
        );
    }
}
