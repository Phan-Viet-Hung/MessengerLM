package X;

import android.content.Context;

/* JADX INFO: renamed from: X.LgV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2659LgV extends 1NX {
    public long A00;
    public emx A01;

    public 1Jx render(2Gk r7) {
        csz.A0q(r7, 0);
        emx emxVar = this.A01;
        Context context = emxVar.A00;
        if (context == null) {
            context = r7.A0D.A0B;
        }
        int iFzs = r7.Fzs(this.A00);
        int iA00 = C4850Mch.A00(emxVar.A0O, 1js.A1l);
        r7.A09(-766169917, 0);
        try {
            return new 98C((1jW) 2Gp.A00(r7, new HiS(context, iFzs, iA00, 0), new Object[]{context, Integer.valueOf(iFzs), Integer.valueOf(iA00)}), Fv8.A0Q(Fv3.A0R(r7), iFzs), 0, 0);
        } catch (Throwable th) {
            r7.A07();
            throw th;
        }
    }
}
