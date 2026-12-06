package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: X.Lir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2805Lir extends 1NX {
    public int A00;
    public long A01;
    public 1Rt A02;

    public 1Jx render(2Gk r57) {
        csz.A0q(r57, 0);
        int iA0E = (int) 18k.A0E(this.A01);
        String str = String.format(new 1DG().B0k(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iA0E / 60), Integer.valueOf(iA0E % 60)}, 2));
        r57.A09(1423959004, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r57, C6558NMg.A02(r57, 115), new Object[0]);
            boolean zA1Z = AbstractC1603L6w.A1Z(r57.A0D.A0B, 1);
            r57.A09(1423959005, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r57, C6558NMg.A02(r57, 114), new Object[]{Boolean.valueOf(zA1Z)});
            2JS r50 = 2JS.A04;
            1Rt r13 = this.A02;
            ArrayList arrayListA0z = 001.A0z();
            20X r1 = 1Rt.A02;
            1Rt r4 = 2QL.A06(r1);
            long jA0K = 2J6.A0K();
            1Rt r45 = 2QL.A0B(r4, 1S9.A06(jA0K));
            ArrayList arrayListA0z2 = 001.A0z();
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            AbstractC1601L6u.A1E(drawableA01, scaleType, 2H1.A0M(Fv7.A0V(r1), Fv5.A0r()), arrayListA0z2);
            String strA0I = 2ZT.A0I(r57, 2132029721);
            MGV mgv = MGV.A05;
            MGY mgy = MGY.A2p;
            1QN r18 = 1QN.A07;
            1RT r20 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z2.add(new C3489Ltt(null, null, null, r18, null, r20, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            long jA0G = 2J6.A0G();
            1S9 r25 = 1S9.A06(jA0G);
            1Rt r24 = 2H1.A0O(20Y.A0G(r1, this.A00), 1S9.A06(jA0G));
            ArrayList arrayListA0z3 = 001.A0z();
            AbstractC1601L6u.A1E(drawableA00, scaleType, 2H1.A0M(Fv4.A0S(r1, jA0K), Fv5.A0t()), arrayListA0z3);
            arrayListA0z3.add(new C3489Ltt(null, null, 2QL.A0Q(2H1.A08(r1, 40.0f), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), r18, null, r20, mgy, MGV.A02, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r24, r25, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r57.A07();
            throw th;
        }
    }
}
