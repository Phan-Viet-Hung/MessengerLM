package X;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2713LhN extends 1NX {
    public Mm8 A00;
    public M6U A01;

    public 1Jx render(2Gk r65) {
        C3489Ltt c3489LttA02;
        csz.A0q(r65, 0);
        r65.A09(-1519758154, 0);
        try {
            M6U m6u = this.A01;
            C5151Mhq c5151Mhq = (C5151Mhq) 4a9.A01(r65, m6u.A0W);
            r65.A07();
            r65.A09(-1519758153, 0);
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r65, "android.permission.RECORD_AUDIO", C6613NOk.A04(this, 137));
            20X r2 = Fv3.A0R(r65);
            1Rt r54 = 2H1.A0U(Fv5.A0Q(r2, 100.0f), Fv5.A0n());
            2JS r41 = 2JS.A04;
            2JR r49 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            Bitmap bitmap = c5151Mhq.A00;
            String str = c5151Mhq.A01;
            r65.A08(-1519758152);
            Fqo fqo = (Fqo) 2Gp.A00(r65, new C6516NKq(str, bitmap, 16), new Object[]{bitmap, str});
            r65.A07();
            boolean z = c5151Mhq.A06;
            long jA04 = Fv3.A04(z ? 320 : 200);
            long jA0D = z ? 2J6.A0D() : 2J6.A0J();
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            8f6 r24 = 8f6.A05;
            1Rt r4 = 2H1.A0a(2QL.A07(2H1.A0E(r2, jA04), 1.0f), 1S9.A06(jA0D), Fv6.A0u(72));
            Float fA0i = ANR.A0i();
            arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, r24, fqo, (5Tr) null, 2QL.A0Q(r4, (1S9) null, (Float) null, fA0i, (Float) null), "MEmuVoiceCloningComponent", 0, false, true, false, false));
            if (ex6VarA01.A00 == -1) {
                String strA0I = 2ZT.A0I(r65, 2132028367);
                String strA0I2 = 2ZT.A0I(r65, 2132028366);
                C2801Lin c2801Lin = new C2801Lin();
                c2801Lin.A01 = strA0I;
                c2801Lin.A02 = strA0I2;
                c2801Lin.A00 = r2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2801Lin);
            } else {
                if (z) {
                    String strA0I3 = 2ZT.A0I(r65, 2132028430);
                    MGY mgy = MGY.A2d;
                    MGV mgv = MGV.A0b;
                    1QN r22 = 1QN.A01;
                    1Rt r6 = 2H1.A08(r2, 100.0f);
                    long jA09 = 2J6.A09();
                    1Rt r21 = 2Jv.A0A(Fv6.A0M(r6, jA09), true);
                    1RT r25 = 1RT.A03;
                    GqK gqK = GqK.A00;
                    arrayListA0z.add(new C3489Ltt(null, null, r21, r22, null, r25, mgy, mgv, gqK, strA0I3, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    c3489LttA02 = new C3489Ltt(null, null, Fv6.A0M(2H1.A08(r2, 100.0f), jA09), r22, null, r25, MGY.A2p, MGV.A03, gqK, 2ZT.A0I(r65, 2132028429), null, null, null, null, null, 0, 0, 0, false, false, false, false);
                } else {
                    arrayListA0z.add(new C3489Ltt(null, null, 2QL.A0Q(Fv6.A0M(2H1.A08(r2, 100.0f), 2J6.A0J()), (1S9) null, (Float) null, fA0i, (Float) null), 1QN.A01, null, 1RT.A03, MGY.A2p, MGV.A03, GqK.A00, 2ZT.A0I(r65, 2132028427), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    C6613NOk c6613NOkA04 = C6613NOk.A04(c5151Mhq, 136);
                    long jA07 = ANS.A07();
                    c3489LttA02 = AbstractC5327MmX.A02(r65, r2, c6613NOkA04, jA07, jA07);
                }
                arrayListA0z.add(c3489LttA02);
                arrayListA0z.add(new 2IP(2QL.A0Q(r2, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                if (z) {
                    arrayListA0z.add(new C3352Lrg(2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, (Float) null), 2ZT.A0I(r65, 2132028428), C6570NMs.A00(ex6VarA01, this, 102), C6558NMg.A02(this, 80), true));
                } else if (c5151Mhq.A07) {
                    1Rt r19 = 2QL.A0Q(2H1.A08(r2, 100.0f), (1S9) null, (Float) null, fA0i, (Float) null);
                    ArrayList arrayListA0z2 = 001.A0z();
                    long jA0d = 2J6.A0d(80);
                    1Rt r37 = Fv6.A0O(2H1.A09(r2, jA0d), 2J6.A0K());
                    2JR r43 = 2JR.A08;
                    ArrayList arrayListA0z3 = 001.A0z();
                    Iterator it = c5151Mhq.A03.iterator();
                    while (it.hasNext()) {
                        float fA02 = 18k.A02(it.next());
                        long jA08 = 2J6.A08();
                        1Rt r13 = 2H1.A0H(2H1.A0E(r2, jA08), Fv5.A0r());
                        MGY mgy2 = MGY.A2U;
                        C3659Lwf c3659Lwf = new C3659Lwf();
                        c3659Lwf.A00 = fA02;
                        c3659Lwf.A03 = r13;
                        c3659Lwf.A02 = jA08;
                        c3659Lwf.A01 = jA0d;
                        c3659Lwf.A04 = mgy2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z3.add(c3659Lwf);
                    }
                    arrayListA0z2.add(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, r41, r41, r43, (5tT) null, (String) null, arrayListA0z3, false));
                    arrayListA0z2.add(new C3352Lrg(2QL.A0Q(2H1.A0j(r2, Fv5.A0m(), Fv5.A0t()), (1S9) null, (Float) null, fA0i, (Float) null), 2ZT.A0I(r65, 2132028411), AbstractC1600L6t.A14(m6u, 104), C6558NMg.A02(this, 81), c5151Mhq.A04));
                    arrayListA0z.add(new 2IP(r19, (1S9) null, (1S9) null, r41, r41, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                } else if (c5151Mhq.A05) {
                    1Rt r44 = 2QL.A0Q(2H1.A08(r2, 100.0f), (1S9) null, (Float) null, fA0i, (Float) null);
                    ArrayList arrayListA0z4 = 001.A0z();
                    Fv5.A1B((Drawable) null, 2H1.A0R(2QL.A07(Fv5.A0U(r2, 64), 1.0f), Fv5.A0m()), arrayListA0z4, AbstractC5346Mmq.A06(r65, MGY.A2U, null), 0);
                    arrayListA0z.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, r41, r41, r49, (5tT) null, (String) null, arrayListA0z4, false));
                }
            }
            return new 2IP(r54, (1S9) null, (1S9) null, r41, r41, r49, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r65.A07();
            throw th;
        }
    }
}
