package X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: renamed from: X.NBe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6329NBe implements Runnable {
    public static final String __redex_internal_original_name = "JewelCounters$OnJewelCountChangeListener$onSharedPreferenceChanged$1$1";
    public final /* synthetic */ 7OI A00;
    public final /* synthetic */ L72 A01;
    public final /* synthetic */ FbSharedPreferences A02;
    public final /* synthetic */ 1Dh A03;

    public RunnableC6329NBe(7OI r1, L72 l72, FbSharedPreferences fbSharedPreferences, 1Dh r4) {
        this.A01 = l72;
        this.A00 = r1;
        this.A02 = fbSharedPreferences;
        this.A03 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        L72 l72 = this.A01;
        7OI r3 = this.A00;
        FbSharedPreferences fbSharedPreferences = this.A02;
        fbSharedPreferences.BzP(r3.A01(), 0);
        l72.A00(r3, fbSharedPreferences.BzP(this.A03, 0));
    }
}
