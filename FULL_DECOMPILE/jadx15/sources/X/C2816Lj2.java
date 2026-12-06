package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Lj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2816Lj2 extends 1NX {
    public 1Rt A00;
    public String A01;
    public List A02;

    public 1Jx render(2Gk r13) {
        csz.A0q(r13, 0);
        float fA00 = AbstractC5346Mmq.A00(r13, MGT.A09) * Fv8.A00(r13);
        int iA06 = AbstractC5346Mmq.A06(r13, MGY.A0N, this.A01);
        r13.A09(-1275849953, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r13, new HiP(fA00, iA06, 19), new Object[]{Float.valueOf(fA00), Integer.valueOf(iA06)});
            1S9 r3 = 1S9.A06(AbstractC4579MVe.A00);
            1Rt r2 = 2H1.A0W(Fv5.A0K(gradientDrawableA09, this.A00), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                Fv7.A1Y(arrayListA0z, it);
            }
            return new 2IP(r2, r3, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }
}
