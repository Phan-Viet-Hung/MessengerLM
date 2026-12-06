package X;

import androidx.fragment.app.FragmentActivity;

/* JADX INFO: renamed from: X.Mks, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5266Mks {
    public static final C5266Mks A00 = new C5266Mks();

    public static final void A00(09m r2, FragmentActivity fragmentActivity, fum fumVar, boolean z) {
        csz.A0o(fragmentActivity);
        0YG r1 = 18k.A0N(fragmentActivity);
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            fumVar.invoke((Object) null, "Activity is finishing or destroyed, not launching CDS bottom sheet fragment.");
        } else {
            A01(r2, r1, null, fumVar, z);
        }
    }

    public static final void A01(09m r2, 0YG r3, String str, fum fumVar, boolean z) {
        if (r3.A0B) {
            fumVar.invoke((Object) null, "Fragment manager is destroyed, not launching CDS bottom sheet fragment.");
            return;
        }
        try {
            if (!r3.A1W() || !z) {
                08j r0 = new 08j(r3);
                r0.A0X((String) null);
                r2.A1G(r0, str);
                return;
            }
            try {
                if (!18m.A1a(C6567NMp.A07(0Rv.A0C, 34))) {
                    r3.A1X();
                }
                08j r1 = new 08j(r3);
                r1.A0Q(r2, str);
                r1.A07();
            } catch (Exception e) {
                0sS.A0H("CdsContainerLauncher", "Attempting to show CDS fragment while allowing state loss failed.", e);
            }
        } catch (IllegalStateException e2) {
            fumVar.invoke(e2, "Failed to open bottom sheet.");
        }
    }
}
