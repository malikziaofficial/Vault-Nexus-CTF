package com.itnexus.vault;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.itnexus.vault.ui.DebugFlagActivity;

public class MainActivity extends AppCompatActivity {

    private EditText securityTokenInput;
    private Button authenticationTrigger;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        securityTokenInput = findViewById(R.id.securityTokenInput);
        authenticationTrigger = findViewById(R.id.authenticationTrigger);


        FrameLayout adContainer = findViewById(R.id.adViewContainer);
        AdView adView = new AdView(this);
        adView.setAdSize(AdSize.BANNER);
        adView.setAdUnitId("ca-app-pub-3940256099942544/6300978111");
        adContainer.addView(adView);
        adView.loadAd(new AdRequest.Builder().build());

        authenticationTrigger.setOnClickListener(v -> {
            String token = securityTokenInput.getText().toString().trim();

            if ("ITNEXUS-ROOT-2026".equals(token)) {
                Intent intent = new Intent(MainActivity.this, DebugFlagActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(MainActivity.this, "Access Denied: Invalid Security Token", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
