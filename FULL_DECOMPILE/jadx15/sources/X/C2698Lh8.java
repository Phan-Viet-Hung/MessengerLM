package X;

import android.widget.ImageView;

/* JADX INFO: renamed from: X.Lh8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2698Lh8 extends 1NX {
    public 1Rt A00;
    public C6034Mzi A01;

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        r6.A09(-2131794764, 0);
        try {
            MNB mnb = (MNB) AbstractC5253Mkf.A02(r6, this.A01);
            r6.A07();
            long jA04 = Fv3.A04(mnb.A00);
            r6.A09(-2131794763, 0);
            return new C3678Lwy(AbstractC5189MiZ.A00(r6, L7G.A03(mnb, 133), new Object[]{mnb}), ImageView.ScaleType.CENTER_CROP, Fv4.A0S(this.A00, jA04));
        } catch (Throwable th) {
            r6.A07();
            throw th;
        }
    }
}
