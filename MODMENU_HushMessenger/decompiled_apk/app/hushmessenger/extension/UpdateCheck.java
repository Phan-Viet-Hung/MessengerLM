package app.hushmessenger.extension;

import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.util.Date;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class UpdateCheck {
    private final SettingsActivity page;
    private Button updateCheckNow;
    private HttpURLConnection updateConnection;
    private volatile long updateGeneration;
    private Button updateRelease;
    private TextView updateStatus;
    static String releasesUrl = "https://api.github.com/repos/SysAdminDoc/HushMessenger/releases/latest";
    static int updateTimeoutMillis = 5000;
    static LongSupplier updateClock = new QuietMode$$ExternalSyntheticLambda0();
    private static final Object UPDATE_CACHE_LOCK = new Object();

    UpdateCheck(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    static int compareVersions(String str, String str2) {
        int iCompareTo;
        String[] strArrSplit = str.trim().replaceFirst("^v", "").split("\\+", 2)[0].split("-", 2);
        String[] strArrSplit2 = str2.trim().replaceFirst("^v", "").split("\\+", 2)[0].split("-", 2);
        String[] strArrSplit3 = strArrSplit[0].split("\\.");
        String[] strArrSplit4 = strArrSplit2[0].split("\\.");
        for (int i = 0; i < Math.max(strArrSplit3.length, strArrSplit4.length); i++) {
            int iCompareTo2 = versionPart(strArrSplit3, i).compareTo(versionPart(strArrSplit4, i));
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
        }
        if (strArrSplit.length != strArrSplit2.length) {
            return strArrSplit.length > strArrSplit2.length ? -1 : 1;
        }
        if (strArrSplit.length == 1) {
            return 0;
        }
        String[] strArrSplit5 = strArrSplit[1].split("\\.");
        String[] strArrSplit6 = strArrSplit2[1].split("\\.");
        for (int i2 = 0; i2 < Math.min(strArrSplit5.length, strArrSplit6.length); i2++) {
            boolean zMatches = strArrSplit5[i2].matches("[0-9]+");
            boolean zMatches2 = strArrSplit6[i2].matches("[0-9]+");
            if (zMatches && zMatches2) {
                iCompareTo = versionPart(strArrSplit5, i2).compareTo(versionPart(strArrSplit6, i2));
            } else if (zMatches != zMatches2) {
                iCompareTo = zMatches ? -1 : 1;
            } else {
                iCompareTo = strArrSplit5[i2].compareTo(strArrSplit6[i2]);
            }
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.compare(strArrSplit5.length, strArrSplit6.length);
    }

    private static BigInteger versionPart(String[] strArr, int i) {
        return (i >= strArr.length || !strArr[i].matches("[0-9]+")) ? BigInteger.ZERO : new BigInteger(strArr[i]);
    }

    static String releasePage(String str) {
        return (!str.matches("https://github\\.com/SysAdminDoc/HushMessenger/releases/tag/[0-9A-Za-z._+-]+") || str.contains("..")) ? "" : str;
    }

    static String releasePage(String str, String str2) {
        return (ReleaseCheck.validTag(str2) && !releasePage(str).isEmpty() && str.equals(new StringBuilder().append("https://github.com/SysAdminDoc/HushMessenger/releases/tag/").append(str2).toString())) ? str : "";
    }

    void addTo(LinearLayout linearLayout) {
        this.updateStatus = this.page.ui.text("", 13, this.page.ui.muted, false);
        this.updateStatus.setTag("update_status");
        this.updateStatus.setAccessibilityLiveRegion(1);
        this.updateStatus.setVisibility(8);
        this.page.ui.add(linearLayout, this.updateStatus, 8);
        this.updateCheckNow = this.page.ui.button(this.page.text.get("check_now", new Object[0]));
        this.updateCheckNow.setTag("check_now");
        this.updateCheckNow.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.UpdateCheck$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m282lambda$1$apphushmessengerextensionUpdateCheck(view);
            }
        });
        this.page.ui.add(linearLayout, this.updateCheckNow, 8);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-UpdateCheck, reason: not valid java name */
    /* synthetic */ void m282lambda$1$apphushmessengerextensionUpdateCheck(View view) {
        checkForUpdates();
    }

    void syncUpdateChoice(boolean z) {
        if (this.updateStatus == null) {
            return;
        }
        boolean z2 = Settings.preferences.getBoolean("check_updates", false);
        this.updateCheckNow.setVisibility(z2 ? 0 : 8);
        if (!z2) {
            cancelUpdateCheck();
            this.updateStatus.setVisibility(8);
        } else if (z) {
            checkForUpdates();
        }
    }

    synchronized void cancelUpdateCheck() {
        this.updateGeneration++;
        if (this.updateConnection != null) {
            this.updateConnection.disconnect();
            this.updateConnection = null;
        }
        if (this.updateRelease != null) {
            ((ViewGroup) this.updateRelease.getParent()).removeView(this.updateRelease);
            this.updateRelease = null;
        }
    }

    private boolean currentUpdate(long j) {
        return j == this.updateGeneration && !this.page.isDestroyed() && Settings.preferences.getBoolean("check_updates", false);
    }

    private boolean saveUpdate(long j, SharedPreferences.Editor editor, String str) {
        synchronized (UPDATE_CACHE_LOCK) {
            if (!currentUpdate(j)) {
                return false;
            }
            if (!editor.commit()) {
                Log.w("MessengerLM", str);
            }
            return true;
        }
    }

    private void showRelease(final long j, final ReleaseCheck releaseCheck) {
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.UpdateCheck$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m283lambda$2$apphushmessengerextensionUpdateCheck(j, releaseCheck);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-UpdateCheck, reason: not valid java name */
    /* synthetic */ void m283lambda$2$apphushmessengerextensionUpdateCheck(long j, final ReleaseCheck releaseCheck) {
        String str;
        if (currentUpdate(j)) {
            String strVersion = releaseCheck.version();
            int iCompareVersions = compareVersions(strVersion, "v0.31.0");
            TextView textView = this.updateStatus;
            SettingsUi settingsUi = this.page.ui;
            textView.setTextColor(iCompareVersions > 0 ? settingsUi.accent : settingsUi.muted);
            if (iCompareVersions > 0) {
                this.updateStatus.setText(this.page.text.get("update_available", strVersion));
                Button buttonPrimaryButton = this.page.ui.primaryButton(this.page.text.get("update_action", new Object[0]));
                buttonPrimaryButton.setTag("update_release");
                this.updateRelease = buttonPrimaryButton;
                buttonPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.UpdateCheck$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m284lambda$3$apphushmessengerextensionUpdateCheck(releaseCheck, view);
                    }
                });
                ViewGroup viewGroup = (ViewGroup) this.updateStatus.getParent();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = this.page.ui.dp(8);
                viewGroup.addView(buttonPrimaryButton, viewGroup.indexOfChild(this.updateStatus) + 1, layoutParams);
            } else {
                TextView textView2 = this.updateStatus;
                if (iCompareVersions != 0) {
                    str = this.page.text.get("update_ahead", "v0.31.0", strVersion);
                } else {
                    str = this.page.text.get("up_to_date", new Object[0]);
                }
                textView2.setText(str);
            }
            this.updateStatus.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-UpdateCheck, reason: not valid java name */
    /* synthetic */ void m284lambda$3$apphushmessengerextensionUpdateCheck(ReleaseCheck releaseCheck, View view) {
        this.page.openPage(releaseCheck.page);
    }

    private void showRetry(final long j, final long j2) {
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.UpdateCheck$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m285lambda$4$apphushmessengerextensionUpdateCheck(j, j2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-UpdateCheck, reason: not valid java name */
    /* synthetic */ void m285lambda$4$apphushmessengerextensionUpdateCheck(long j, long j2) {
        if (currentUpdate(j)) {
            this.updateStatus.setText(this.page.text.get("update_retry", DateFormat.getDateTimeInstance(3, 2, this.page.getResources().getConfiguration().getLocales().get(0)).format(new Date(j2))));
            this.updateStatus.setVisibility(0);
        }
    }

    private void showError(final long j) {
        this.page.runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.UpdateCheck$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m286lambda$5$apphushmessengerextensionUpdateCheck(j);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-UpdateCheck, reason: not valid java name */
    /* synthetic */ void m286lambda$5$apphushmessengerextensionUpdateCheck(long j) {
        if (currentUpdate(j)) {
            this.updateStatus.setText(this.page.text.get("update_error", new Object[0]));
            this.updateStatus.setTextColor(this.page.ui.error);
            this.updateStatus.setVisibility(0);
        }
    }

    private void checkForUpdates() {
        cancelUpdateCheck();
        if (!Settings.preferences.getBoolean("check_updates", false) || this.page.isDestroyed()) {
            return;
        }
        final long j = this.updateGeneration;
        final String str = releasesUrl;
        this.updateStatus.setText(this.page.text.get("update_loading", new Object[0]));
        this.updateStatus.setTextColor(this.page.ui.muted);
        this.updateStatus.setVisibility(0);
        new Thread(new Runnable() { // from class: app.hushmessenger.extension.UpdateCheck$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.m287lambda$6$apphushmessengerextensionUpdateCheck(str, j);
            }
        }, "MessengerLMUpdateCheck").start();
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0275 A[Catch: all -> 0x0290, TryCatch #20 {all -> 0x0290, blocks: (B:30:0x0049, B:48:0x0066, B:50:0x0073, B:52:0x007b, B:53:0x0082, B:61:0x00a0, B:63:0x00a8, B:65:0x00ba, B:78:0x00de, B:79:0x00e5, B:94:0x013f, B:107:0x017c, B:80:0x00e6, B:81:0x00ed, B:84:0x00f2, B:93:0x010c, B:134:0x01ba, B:136:0x01be, B:137:0x01bf, B:138:0x01d7, B:139:0x01d8, B:152:0x021f, B:166:0x0235, B:181:0x0245, B:183:0x024b, B:184:0x0253, B:204:0x026f, B:206:0x0275, B:207:0x027c), top: B:250:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0281  */
    /* JADX WARN: Code duplicated, block: B:213:0x0289 A[Catch: all -> 0x028d, TryCatch #18 {, blocks: (B:211:0x0285, B:213:0x0289, B:214:0x028b), top: B:246:0x0285 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0293  */
    /* JADX WARN: Code duplicated, block: B:225:0x029b A[Catch: all -> 0x029f, TryCatch #24 {, blocks: (B:223:0x0297, B:225:0x029b, B:226:0x029d), top: B:255:0x0297 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0285 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0297 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-UpdateCheck, reason: not valid java name */
    /* synthetic */ void m287lambda$6$apphushmessengerextensionUpdateCheck(String str, long j) throws Throwable {
        HttpURLConnection httpURLConnection;
        Throwable th;
        ReleaseCheck releaseCheckRevalidated;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                long asLong = updateClock.getAsLong();
                SharedPreferences sharedPreferences = Settings.preferences;
                long jRetryDeadline = ReleaseCheck.retryDeadline(sharedPreferences, str, asLong);
                if (asLong < jRetryDeadline) {
                    showRetry(j, jRetryDeadline);
                    synchronized (this) {
                        if (this.updateConnection == null) {
                            this.updateConnection = null;
                        }
                    }
                    return;
                }
                ReleaseCheck releaseCheckCached = ReleaseCheck.cached(sharedPreferences, str, asLong);
                if (releaseCheckCached != null && releaseCheckCached.recent(asLong)) {
                    showRelease(j, releaseCheckCached);
                    synchronized (this) {
                        if (this.updateConnection == null) {
                            this.updateConnection = null;
                        }
                    }
                    return;
                }
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    synchronized (this) {
                        if (!currentUpdate(j)) {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            synchronized (this) {
                                if (this.updateConnection == httpURLConnection) {
                                    this.updateConnection = null;
                                }
                            }
                            return;
                        }
                        this.updateConnection = httpURLConnection;
                        httpURLConnection.setInstanceFollowRedirects(false);
                        httpURLConnection.setRequestProperty("Accept", "application/vnd.github.v3+json");
                        if (releaseCheckCached != null && !releaseCheckCached.etag.isEmpty()) {
                            httpURLConnection.setRequestProperty("If-None-Match", releaseCheckCached.etag);
                        }
                        httpURLConnection.setConnectTimeout(updateTimeoutMillis);
                        httpURLConnection.setReadTimeout(updateTimeoutMillis);
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode != 403 && responseCode != 429) {
                            if (responseCode == 304) {
                                if (releaseCheckCached == null || releaseCheckCached.etag.isEmpty()) {
                                    throw new IOException("304 without a conditional release cache");
                                }
                                releaseCheckRevalidated = releaseCheckCached.revalidated(httpURLConnection.getHeaderField("ETag"), updateClock.getAsLong());
                                if (releaseCheckRevalidated == null) {
                                    if (saveUpdate(j, sharedPreferences.edit().remove("update_release_cache"), "Couldn't clear the cached release")) {
                                        throw new IOException("Changed ETag on 304");
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    synchronized (this) {
                                        if (this.updateConnection == httpURLConnection) {
                                            this.updateConnection = null;
                                        }
                                    }
                                    return;
                                }
                            } else {
                                if (responseCode != 200) {
                                    throw new IOException("HTTP " + responseCode);
                                }
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    InputStream inputStream = httpURLConnection.getInputStream();
                                    try {
                                        byte[] bArr = new byte[4096];
                                        while (true) {
                                            int i = inputStream.read(bArr);
                                            if (i == -1) {
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                releaseCheckRevalidated = ReleaseCheck.parse(StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())).toString(), str, httpURLConnection.getHeaderField("ETag"), updateClock.getAsLong());
                                                break;
                                            } else {
                                                if (byteArrayOutputStream.size() + i > 262144) {
                                                    throw new IOException("Release response exceeds 256 KiB");
                                                }
                                                byteArrayOutputStream.write(bArr, 0, i);
                                            }
                                            if (th == null) {
                                                throw th;
                                            }
                                            if (th != th) {
                                                th.addSuppressed(th);
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable th3) {
                                                th = th2;
                                                th = th3;
                                            }
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = null;
                                }
                            }
                            if (!saveUpdate(j, sharedPreferences.edit().putString("update_release_cache", releaseCheckRevalidated.encode()).remove("update_retry_at").remove("update_retry_endpoint").remove("update_retry_count"), "Couldn't save checked release")) {
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                synchronized (this) {
                                    if (this.updateConnection == httpURLConnection) {
                                        this.updateConnection = null;
                                    }
                                }
                                return;
                            }
                            showRelease(j, releaseCheckRevalidated);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            synchronized (this) {
                                if (this.updateConnection == httpURLConnection) {
                                    this.updateConnection = null;
                                }
                            }
                            return;
                        }
                        int iFailures = ReleaseCheck.failures(sharedPreferences);
                        long jRetryAt = ReleaseCheck.retryAt(httpURLConnection, updateClock.getAsLong(), iFailures);
                        if (!saveUpdate(j, sharedPreferences.edit().putLong("update_retry_at", jRetryAt).putString("update_retry_endpoint", str).putInt("update_retry_count", Math.min(6, iFailures + 1)), "Couldn't save update retry time")) {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            synchronized (this) {
                                if (this.updateConnection == httpURLConnection) {
                                    this.updateConnection = null;
                                }
                            }
                            return;
                        }
                        showRetry(j, jRetryAt);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        synchronized (this) {
                            if (this.updateConnection == httpURLConnection) {
                                this.updateConnection = null;
                            }
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    if (j == this.updateGeneration) {
                        Log.e("MessengerLM", "Update check failed", e);
                    }
                    showError(j);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    synchronized (this) {
                        if (this.updateConnection == httpURLConnection) {
                            this.updateConnection = null;
                        }
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    if (j == this.updateGeneration) {
                        Log.e("MessengerLM", "Update check failed", e);
                    }
                    showError(j);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    synchronized (this) {
                        if (this.updateConnection == httpURLConnection) {
                            this.updateConnection = null;
                        }
                    }
                } catch (IllegalStateException e3) {
                    e = e3;
                    if (j == this.updateGeneration) {
                        Log.e("MessengerLM", "Update check failed", e);
                    }
                    showError(j);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    synchronized (this) {
                        if (this.updateConnection == httpURLConnection) {
                            this.updateConnection = null;
                        }
                    }
                } catch (SecurityException e4) {
                    e = e4;
                    if (j == this.updateGeneration) {
                        Log.e("MessengerLM", "Update check failed", e);
                    }
                    showError(j);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    synchronized (this) {
                        if (this.updateConnection == httpURLConnection) {
                            this.updateConnection = null;
                        }
                    }
                } catch (RuntimeException e5) {
                    e = e5;
                    if (j == this.updateGeneration) {
                        Settings.hookFailedPrivately("check_updates", "Update check failed", e);
                    }
                    showError(j);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    synchronized (this) {
                        if (this.updateConnection == httpURLConnection) {
                            this.updateConnection = null;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                if (0 != 0) {
                    httpURLConnection2.disconnect();
                }
                synchronized (this) {
                    if (this.updateConnection == null) {
                        this.updateConnection = null;
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            httpURLConnection = null;
            if (j == this.updateGeneration) {
                Log.e("MessengerLM", "Update check failed", e);
            }
            showError(j);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            synchronized (this) {
                if (this.updateConnection == httpURLConnection) {
                    this.updateConnection = null;
                }
            }
        } catch (IllegalArgumentException e7) {
            e = e7;
            httpURLConnection = null;
            if (j == this.updateGeneration) {
                Log.e("MessengerLM", "Update check failed", e);
            }
            showError(j);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            synchronized (this) {
                if (this.updateConnection == httpURLConnection) {
                    this.updateConnection = null;
                }
            }
        } catch (IllegalStateException e8) {
            e = e8;
            httpURLConnection = null;
            if (j == this.updateGeneration) {
                Log.e("MessengerLM", "Update check failed", e);
            }
            showError(j);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            synchronized (this) {
                if (this.updateConnection == httpURLConnection) {
                    this.updateConnection = null;
                }
            }
        } catch (SecurityException e9) {
            e = e9;
            httpURLConnection = null;
            if (j == this.updateGeneration) {
                Log.e("MessengerLM", "Update check failed", e);
            }
            showError(j);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            synchronized (this) {
                if (this.updateConnection == httpURLConnection) {
                    this.updateConnection = null;
                }
            }
        } catch (RuntimeException e10) {
            e = e10;
            httpURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            if (0 != 0) {
                httpURLConnection2.disconnect();
            }
            synchronized (this) {
                if (this.updateConnection == null) {
                    this.updateConnection = null;
                }
                throw th;
            }
        }
    }
}
