package app.hushmessenger.extension;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class InstantPickActivity extends Activity {
    private static final int PICK = 1;
    private boolean answered;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.onCreate(bundle);
        if (bundle != null) {
            return;
        }
        try {
            Intent intentPickIntent = InstantGallery.pickIntent(this);
            if (intentPickIntent == null) {
                give("gallery_missing");
            } else {
                startActivityForResult(intentPickIntent, 1);
            }
        } catch (ActivityNotFoundException e) {
            give("gallery_missing");
        } catch (RuntimeException e2) {
            Settings.hookFailedPrivately("instant_gallery", "Can't open your gallery app", e2);
            give("gallery_failed");
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1 || this.answered) {
            return;
        }
        this.answered = true;
        Uri uriFirst = i2 == -1 ? first(intent) : null;
        if (uriFirst == null) {
            InstantGallery.canceled();
            finish();
        } else {
            InstantGallery.picked(getApplicationContext(), uriFirst, new Runnable() { // from class: app.hushmessenger.extension.InstantPickActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.finish();
                }
            });
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (!this.answered && isFinishing()) {
            this.answered = true;
            InstantGallery.canceled();
        }
        super.onDestroy();
    }

    static Uri first(Intent intent) {
        if (intent == null) {
            return null;
        }
        if (intent.getData() != null) {
            return intent.getData();
        }
        ClipData clipData = intent.getClipData();
        if (clipData == null || clipData.getItemCount() <= 0) {
            return null;
        }
        return clipData.getItemAt(0).getUri();
    }

    private void give(String str) {
        this.answered = true;
        InstantGallery.canceled();
        Toast.makeText(this, new SettingsText(this).get(str, new Object[0]), 1).show();
        finish();
    }
}
