package com.example.a35fragmentstheater;

import static com.example.a35fragmentstheater.Shakespeare.DIALOGUE;
import static com.example.a35fragmentstheater.Shakespeare.TITLES;

import android.os.Bundle;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {


    boolean mDualPanel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MasterFragment masterFragment = null;
        FrameLayout frameLayout = findViewById(R.id.frameLayout);

        if (frameLayout != null) {
            mDualPanel = false;
            FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
            masterFragment = (MasterFragment) getSupportFragmentManager().findFragmentByTag("MASTER");
            if (masterFragment == null) {
                masterFragment = new MasterFragment();
                fragmentTransaction.add(R.id.frameLayout, masterFragment, "MASTER");
            }
            DetailFragment detailFragment = (DetailFragment) getSupportFragmentManager().findFragmentById(R.id.frameLayoutDetail);

            if (detailFragment != null) {
                fragmentTransaction.remove(detailFragment);
            }

            fragmentTransaction.commit();
        } else {
            mDualPanel = true;
            FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
            masterFragment = (MasterFragment) getSupportFragmentManager().findFragmentById(R.id.frameLayoutMaster);

            if (masterFragment == null) {
                masterFragment = new MasterFragment();
                fragmentTransaction.add(R.id.frameLayoutMaster, masterFragment);
            }

            DetailFragment detailFragment = (DetailFragment) getSupportFragmentManager().findFragmentById(R.id.frameLayoutDetail);
            if (detailFragment == null) {
                detailFragment = new DetailFragment();
                fragmentTransaction.add(R.id.frameLayoutDetail, detailFragment);
            }


            fragmentTransaction.commit();
        }

        masterFragment.setOnMasterSelectedListener(new MasterFragment.OnMasterSelectedListenner() {
            @Override
            public void onItemSelected(int position) {
                String titulo=DIALOGUE[position];
                int index = -1;

//                for (int i = 0; i < TITLES.length; i++) {
//                    if (titulo == TITLES[i]) {
//                        index = i;
//                        break;
//                    }
//                }
                if (titulo.length() == 0){
                    sendObraName("TITLE NOT FOUND");
                }
                else
                    sendObraName(titulo);
            }
        });
    }

    private void sendObraName(String parrafos) {
        DetailFragment detailFragment;
        if (mDualPanel) {
            detailFragment = (DetailFragment) getSupportFragmentManager().findFragmentById(R.id.frameLayoutDetail);
            detailFragment.showSelectedObra(parrafos);
        } else {
            detailFragment = new DetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString(DetailFragment.KEY_OBRA_NAME, parrafos);

            detailFragment.setArguments(bundle);

            FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.frameLayout, detailFragment);
            fragmentTransaction.addToBackStack(null);
            fragmentTransaction.commit();

        }
    }
}