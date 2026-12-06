package X;

import android.os.Handler;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MYm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4664MYm {
    public Handler A00;
    public Runnable A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public static final void A00(C4664MYm c4664MYm) {
        Function0 function0;
        if (!c4664MYm.A05 || !c4664MYm.A06 || c4664MYm.A04) {
            Runnable runnable = c4664MYm.A01;
            if (runnable != null) {
                c4664MYm.A00.removeCallbacks(runnable);
            }
            c4664MYm.A01 = null;
            return;
        }
        if (c4664MYm.A01 != null || (function0 = c4664MYm.A03) == null) {
            return;
        }
        long jA06 = 18n.A06(function0);
        N8R n8r = new N8R(c4664MYm);
        c4664MYm.A01 = n8r;
        c4664MYm.A00.postDelayed(n8r, jA06);
    }
}
