package app.hushmessenger.extension;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CameraActivity extends Activity {
    static final String ASK = "system_camera_ask";
    private static final int CAPTURE = 1;
    private static final String CHOOSING = "hush_camera_choosing";
    static final int EXTERNAL_MEDIA_REQUEST = 1112;
    static final long KEEP_MS = 600000;
    static final String KEY = "system_camera";
    private static final String PENDING = "hush_camera_photo";
    private static final int PERMISSION = 2;
    static volatile String handedBack;
    Dialog choice;
    File photo;

    static Intent captureIntent(Context context) {
        String packageName = context.getPackageName();
        Intent className = new Intent().setClassName(packageName, CameraActivity.class.getName());
        PackageManager packageManager = context.getPackageManager();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(className, 0);
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(packageName + ".hush.camera", 0);
        if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null || !packageName.equals(resolveInfoResolveActivity.activityInfo.packageName) || providerInfoResolveContentProvider == null || !packageName.equals(providerInfoResolveContentProvider.packageName) || !CameraProvider.class.getName().equals(providerInfoResolveContentProvider.name)) {
            return null;
        }
        return className;
    }

    static boolean isCapture(Context context, Intent intent) {
        ComponentName component = intent == null ? null : intent.getComponent();
        return context != null && component != null && context.getPackageName().equals(component.getPackageName()) && CameraActivity.class.getName().equals(component.getClassName());
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.onCreate(bundle);
        if (bundle != null) {
            String string = bundle.getString(PENDING);
            if (string == null) {
                if (bundle.getBoolean(CHOOSING)) {
                    choose();
                    return;
                }
                return;
            }
            this.photo = new File(CameraProvider.directory(this), string);
            return;
        }
        if (!needsPermission()) {
            start();
        } else {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 2);
        }
    }

    private void start() throws PackageManager.NameNotFoundException {
        if (Settings.preferences == null || !Settings.preferences.getBoolean(ASK, false)) {
            capture(false);
        } else {
            choose();
        }
    }

    private void choose() {
        SettingsText settingsText = new SettingsText(this);
        this.choice = new AlertDialog.Builder(this, R.style.Theme.DeviceDefault.Dialog.Alert).setItems(new CharSequence[]{settingsText.get("camera_photo", new Object[0]), settingsText.get("camera_video", new Object[0])}, new DialogInterface.OnClickListener() { // from class: app.hushmessenger.extension.CameraActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws PackageManager.NameNotFoundException {
                this.f$0.m46lambda$0$apphushmessengerextensionCameraActivity(dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: app.hushmessenger.extension.CameraActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.m47lambda$1$apphushmessengerextensionCameraActivity(dialogInterface);
            }
        }).show();
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-CameraActivity, reason: not valid java name */
    /* synthetic */ void m46lambda$0$apphushmessengerextensionCameraActivity(DialogInterface dialogInterface, int i) throws PackageManager.NameNotFoundException {
        this.choice = null;
        capture(i == 1);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-CameraActivity, reason: not valid java name */
    /* synthetic */ void m47lambda$1$apphushmessengerextensionCameraActivity(DialogInterface dialogInterface) {
        this.choice = null;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (this.choice != null) {
            this.choice.dismiss();
        }
        super.onDestroy();
    }

    private boolean needsPermission() {
        if (checkSelfPermission("android.permission.CAMERA") == 0) {
            return false;
        }
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 4096);
            if (packageInfo.requestedPermissions != null) {
                for (String str : packageInfo.requestedPermissions) {
                    if ("android.permission.CAMERA".equals(str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("MessengerLM", "Can't read Messenger's permissions", e);
        }
        return false;
    }

    private void capture(boolean z) throws PackageManager.NameNotFoundException {
        try {
            File fileDirectory = CameraProvider.directory(this);
            removeLeftovers(fileDirectory, System.currentTimeMillis());
            if (!fileDirectory.isDirectory() && !fileDirectory.mkdirs()) {
                throw new IOException("No camera folder");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(fileDirectory, (z ? new StringBuilder().append("VID_").append(jCurrentTimeMillis).append(".mp4") : new StringBuilder().append("IMG_").append(jCurrentTimeMillis).append(".jpg")).toString());
            if (!file.createNewFile()) {
                throw new IOException("The photo file already exists");
            }
            this.photo = file;
            Uri uriUriFor = CameraProvider.uriFor(this, file);
            Intent intentAddFlags = new Intent(z ? "android.media.action.VIDEO_CAPTURE" : "android.media.action.IMAGE_CAPTURE").putExtra("output", uriUriFor).addFlags(3);
            intentAddFlags.setClipData(ClipData.newRawUri("", uriUriFor));
            startActivityForResult(intentAddFlags, 1);
        } catch (ActivityNotFoundException e) {
            give("camera_missing");
        } catch (IOException e2) {
            e = e2;
            Settings.hookFailedPrivately(KEY, "Can't open the phone's camera app", e);
            give("camera_failed");
        } catch (RuntimeException e3) {
            e = e3;
            Settings.hookFailedPrivately(KEY, "Can't open the phone's camera app", e);
            give("camera_failed");
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) throws PackageManager.NameNotFoundException {
        if (i != 2) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            give("camera_permission");
        } else {
            start();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        String type;
        if (i != 1) {
            return;
        }
        File file = this.photo;
        Uri data = intent == null ? null : intent.getData();
        if (i2 != -1 || file == null || file.length() <= 0) {
            if (i2 == -1 && file != null && file.getName().startsWith("VID_") && data != null) {
                if (!file.delete() && file.exists()) {
                    Log.w("MessengerLM", "Can't remove an empty camera video");
                }
                try {
                    type = getContentResolver().getType(data);
                } catch (RuntimeException e) {
                    Log.w("MessengerLM", "Can't read the camera video's type", e);
                    type = null;
                }
                Intent intent2 = new Intent();
                if (type == null || !type.startsWith("video/")) {
                    type = "video/mp4";
                }
                setResult(-1, intent2.setDataAndType(data, type).addFlags(1));
            } else {
                if (file != null && !file.delete() && file.exists()) {
                    Log.w("MessengerLM", "Can't remove an empty camera photo");
                }
                setResult(0);
            }
        } else {
            Uri uriUriFor = CameraProvider.uriFor(this, file);
            handedBack = file.getName();
            setResult(-1, new Intent().setDataAndType(uriUriFor, CameraProvider.typeOf(file.getName())).addFlags(1));
        }
        this.photo = null;
        finish();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (this.photo == null) {
            if (this.choice != null) {
                bundle.putBoolean(CHOOSING, true);
                return;
            }
            return;
        }
        bundle.putString(PENDING, this.photo.getName());
    }

    private void give(String str) {
        File file = this.photo;
        if (file != null && !file.delete() && file.exists()) {
            Log.w("MessengerLM", "Can't remove an unused camera photo");
        }
        this.photo = null;
        Toast.makeText(this, new SettingsText(this).get(str, new Object[0]), 1).show();
        setResult(0);
        finish();
    }

    static void removeLeftovers(File file, long j) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (j - file2.lastModified() > KEEP_MS && !file2.delete() && file2.exists()) {
                Log.w("MessengerLM", "Can't remove an old camera photo");
            }
        }
    }
}
