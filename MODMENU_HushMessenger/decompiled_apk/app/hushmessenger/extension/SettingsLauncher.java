package app.hushmessenger.extension;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class SettingsLauncher extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            try {
                HostScreens.openStudioFromLauncher(this);
            } catch (RuntimeException e) {
                Log.w("MessengerLM", "Studio launcher entry is unavailable", e);
            }
        } finally {
            finish();
        }
    }
}
