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

public class DistancePanelFragment extends Fragment {

    private RadioButton choiceKmToMiles;
    private EditText distanceValueInput;
    private TextView distanceOutputText;

    private static final double MILES_FACTOR = 0.621371;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View screen = inflater.inflate(R.layout.fragment_distance, container, false);

        choiceKmToMiles = screen.findViewById(R.id.choiceKmToMiles);
        distanceValueInput = screen.findViewById(R.id.distanceValueInput);
        distanceOutputText = screen.findViewById(R.id.distanceOutputText);
        Button distanceActionButton = screen.findViewById(R.id.distanceActionButton);

        distanceActionButton.setOnClickListener(v -> convertDistance());

        return screen;
    }

    private void convertDistance() {
        String rawValue = distanceValueInput.getText().toString().trim();

        if (rawValue.isEmpty()) {
            Toast.makeText(getContext(), "Veuillez entrer une distance", Toast.LENGTH_SHORT).show();
            return;
        }

        double value = Double.parseDouble(rawValue);
        double convertedValue;
        String unit;

        if (choiceKmToMiles.isChecked()) {
            convertedValue = value * MILES_FACTOR;
            unit = "miles";
        } else {
            convertedValue = value / MILES_FACTOR;
            unit = "km";
        }

        distanceOutputText.setText(
                String.format(Locale.US, "Résultat : %.2f %s", convertedValue, unit)
        );
    }
}