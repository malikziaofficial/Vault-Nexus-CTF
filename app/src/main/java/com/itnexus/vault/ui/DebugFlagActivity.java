package com.itnexus.vault.ui;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.itnexus.vault.R;

public class DebugFlagActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_debug);

        TextView operationalLogs = findViewById(R.id.operationalLogs);
        TextView extractedArtifactView = findViewById(R.id.extractedArtifactView);

        String structuredArtifact = compileSystemArtifact();

        operationalLogs.setText("[SYSTEM LOG]: De-obfuscation complete.\n[STATUS]: Integrity Verified.");
        extractedArtifactView.setText(structuredArtifact);
    }

    private String compileSystemArtifact() {
        try {

            byte[] vulnName = {
                72^42, 65^42, 82^42, 68^42, 67^42, 79^42, 68^42, 69^42, 
                68^42, 95^42, 67^42, 82^42, 69^42, 68^42, 69^42, 78^42, 
                84^42, 73^42, 65^42, 76^42, 83^42
            };

            byte xorKey = 42;
            StringBuilder flag = new StringBuilder("PKCERT{");

            for (byte b : vulnName) {
                flag.append((char) (b ^ xorKey));
            }

            flag.append("}");
            return flag.toString();
        } catch (Exception e) {
            return "ERROR: Access Denied";
        }
    }
}
