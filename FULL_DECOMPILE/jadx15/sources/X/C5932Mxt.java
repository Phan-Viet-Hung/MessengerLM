package X;

import android.view.View;

/* JADX INFO: renamed from: X.Mxt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5932Mxt implements 52v {
    public static final C5932Mxt A00 = new C5932Mxt();

    public /* synthetic */ 2bA ARi(1RF r3, Object obj, Object obj2) {
        csz.A0o(r3);
        View view = (View) obj;
        boolean zA1U = 18m.A1U(r3, view);
        boolean zIsHapticFeedbackEnabled = view.isHapticFeedbackEnabled();
        view.setHapticFeedbackEnabled(zA1U);
        return AbstractC1600L6t.A0a(C6565NMn.A00(view, 13, zIsHapticFeedbackEnabled));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
