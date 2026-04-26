package ma.ens.convertisseur;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private TabLayout converterTabs;
    private ViewPager2 converterPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        converterTabs = findViewById(R.id.converterTabs);
        converterPager = findViewById(R.id.converterPager);

        converterPager.setAdapter(new ConverterPagerAdapter(this));

        new TabLayoutMediator(converterTabs, converterPager,
                (tab, index) -> tab.setText(index == 0 ? "Température" : "Distance")
        ).attach();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                showExitDialog();
            }
        });
    }

    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Quitter l'application")
                .setMessage("Voulez-vous vraiment fermer le convertisseur ?")
                .setPositiveButton("Oui", (dialog, which) -> finish())
                .setNegativeButton("Annuler", null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("Quitter");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        showExitDialog();
        return true;
    }
}