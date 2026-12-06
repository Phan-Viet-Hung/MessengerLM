package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: X.Lh7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2697Lh7 extends 1NX {
    public 1Rt A00;
    public InterfaceC6997NbQ A01;

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r6);
        r6.A09(-608187660, 0);
        try {
            InterfaceC6997NbQ interfaceC6997NbQ = this.A01;
            MNA mna = (MNA) AbstractC5253Mkf.A02(r6, interfaceC6997NbQ);
            r6.A07();
            r6.A09(-608187659, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A02(r6, L7G.A03(mna, 131), new Object[]{interfaceC6997NbQ, ns1A00});
            r6.A07();
            if (drawableA02 == null) {
                return null;
            }
            1Rt r2 = Fv4.A0S(1Rt.A02, Fv3.A04(mna.A00));
            1Rt r0 = this.A00;
            if (r0 != null) {
                r2 = r0.A00(r2);
            }
            return new C3678Lwy(drawableA02, ImageView.ScaleType.CENTER_CROP, r2);
        } catch (Throwable th) {
            r6.A07();
            throw th;
        }
    }
}
