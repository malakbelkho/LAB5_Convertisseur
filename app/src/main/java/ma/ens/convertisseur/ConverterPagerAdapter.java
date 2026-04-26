package ma.ens.convertisseur;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ConverterPagerAdapter extends FragmentStateAdapter {

    public ConverterPagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int pageIndex) {
        if (pageIndex == 0) {
            return new TemperaturePanelFragment();
        }
        return new DistancePanelFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}