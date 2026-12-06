package X;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3139LoF extends 1NX {
    public Bitmap A00;
    public 1Rt A01;
    public InterfaceC6707NSb A02;
    public 7HQ A03;
    public EnumC4147MDq A04;
    public Integer A05;
    public String A06;
    public List A07;
    public Function1 A08;
    public Function1 A09;
    public boolean A0A;

    /* JADX WARN: Code duplicated, block: B:19:0x00f6  */
    public 1Jx render(2Gk r105) {
        5dD r24;
        4Yc r27;
        boolean z;
        MGY mgy;
        long jA09;
        Float fValueOf;
        1RT r55;
        Gsw gsw;
        1S9 r33;
        2JS r34;
        2JR r36;
        5tT r37;
        boolean z2;
        csz.A0q(r105, 0);
        if (this.A00 != null) {
            csz.A0q(this.A02, 0);
            C3916M4g c3916M4g = C3916M4g.A00;
        }
        String str = this.A06;
        Fqo fqoA04 = str != null ? 8f3.A04(str, (java.util.Map) null) : null;
        boolean zA1T = 001.A1T(fqoA04);
        boolean zA1W = 001.A1W(this.A05, 0Rv.A01);
        1Rt r94 = Fv5.A0Q(this.A01, 100.0f);
        ArrayList arrayListA0z = 001.A0z();
        2JS r72 = 2JS.A04;
        2JR r89 = 2JR.A03;
        20X r4 = 1Rt.A02;
        1Rt r84 = Fv6.A0O(Fv5.A0Q(r4, 100.0f), 2J6.A0H());
        ArrayList arrayListA0z2 = 001.A0z();
        if (zA1T) {
            r24 = null;
            r27 = null;
            arrayListA0z2.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, fqoA04, (5Tr) null, 2QL.A0Q(2H1.A0a(2QL.A07(Fv4.A0Q(r4, 200), 1.0f), 1S9.A06(2J6.A0D()), Fv6.A0u(72)), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), "MEmuSwapMePermissionsComponent", 0, false, true, false, false));
        } else {
            r24 = null;
            r27 = null;
            arrayListA0z2.add(new 2IP(Fv6.A0R(r4, 2J6.A0K()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        }
        r105.A08(-762245751);
        try {
            2Vu r17 = ANR.A0U(r105, C6558NMg.A02(this, 79), new Object[]{this.A04});
            List list = this.A07;
            if (list.size() == 1) {
                z = list.contains(EnumC4147MDq.A04);
            }
            if (this.A0A) {
                String strA0I = 2ZT.A0I(r105, zA1W ? 2132026287 : 2132028401);
                mgy = MGY.A2p;
                MGV mgv = MGV.A09;
                1Rt r2 = 2H1.A08(r4, 100.0f);
                jA09 = 2J6.A09();
                1Rt r3 = Fv6.A0M(r2, jA09);
                fValueOf = Float.valueOf(0.0f);
                1Rt r25 = 2Jv.A0A(2QL.A0Q(r3, (1S9) null, (Float) null, fValueOf, (Float) null), true);
                1QN r26 = 1QN.A07;
                1RT r28 = 1RT.A03;
                r55 = r28;
                Gsw gsw2 = GqK.A00;
                gsw = gsw2;
                r33 = null;
                r34 = null;
                r37 = null;
                arrayListA0z2.add(new C3489Ltt(null, r24, r25, r26, r27, r28, mgy, mgv, gsw2, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                1Rt r67 = Fv6.A0N(2H1.A08(r4, 100.0f), jA09);
                ArrayList arrayListA0z3 = 001.A0z();
                Fv4.A0v(AbstractC5346Mmq.A0D(r105, 7HS.A2C, MGY.A2b), 2QL.A0Q(2QL.A07(2H1.A0E(r4, 2J6.A0J()), 1.0f), (1S9) null, (Float) null, fValueOf, (Float) null), arrayListA0z3);
                1Rt r74 = 2H1.A0I(2QL.A0Q(r4, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), Fv5.A0m());
                ArrayList arrayListA0z4 = 001.A0z();
                arrayListA0z4.add(new C3489Ltt(null, null, null, r26, null, r28, MGY.A2d, MGV.A03, gsw2, 2ZT.A0I(r105, 2132028403), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z3.add(new 2IP(r74, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                arrayListA0z2.add(new 2JV(r67, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r72, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                r36 = null;
                z2 = false;
                arrayListA0z2.add(new C3489Ltt(null, r24, 2QL.A0Q(2H1.A08(r4, 100.0f), (1S9) null, (Float) null, fValueOf, (Float) null), r26, r27, r28, mgy, MGV.A0A, gsw2, 2ZT.A0I(r105, 2132028402), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            } else if (z) {
                String strA0I2 = 2ZT.A0I(r105, 2132028412);
                MGY mgy2 = MGY.A2d;
                MGV mgv2 = MGV.A0c;
                1QN r29 = 1QN.A01;
                1Rt r5 = 2H1.A08(r4, 100.0f);
                jA09 = 2J6.A09();
                1Rt r6 = Fv6.A0M(r5, jA09);
                fValueOf = Float.valueOf(0.0f);
                1Rt r210 = 2QL.A0Q(r6, (1S9) null, (Float) null, fValueOf, (Float) null);
                1RT r211 = 1RT.A03;
                r55 = r211;
                Gsw gsw3 = GqK.A00;
                gsw = gsw3;
                r33 = null;
                r34 = null;
                r36 = null;
                r37 = null;
                z2 = false;
                arrayListA0z2.add(new C3489Ltt(null, r24, r210, r29, r27, r211, mgy2, mgv2, gsw3, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                String strA0I3 = 2ZT.A0I(r105, 2132028406);
                String strA0I4 = 2ZT.A0I(r105, 2132028318);
                CharSequence charSequenceA01 = AbstractC5254Mkg.A01(r105, strA0I3, new NOU(r105.A0D.A0B, this, strA0I4, new NOJ(strA0I4, 18)));
                csz.A0p(charSequenceA01);
                mgy = MGY.A2p;
                arrayListA0z2.add(new C3489Ltt(null, r24, 2QL.A0Q(2H1.A08(r4, 100.0f), (1S9) null, (Float) null, fValueOf, (Float) null), r29, r27, r211, mgy, MGV.A02, gsw3, charSequenceA01, null, null, Integer.valueOf(AbstractC5346Mmq.A06(r105, MGY.A3V, null)), null, null, 0, 0, 0, false, false, false, false));
            } else {
                String strA0I5 = 2ZT.A0I(r105, zA1W ? 2132026287 : 2132028401);
                mgy = MGY.A2p;
                MGV mgv3 = MGV.A09;
                1Rt r7 = 2H1.A08(r4, 100.0f);
                jA09 = 2J6.A09();
                1Rt r8 = Fv6.A0M(r7, jA09);
                fValueOf = Float.valueOf(0.0f);
                1Rt r212 = 2Jv.A0A(2QL.A0Q(r8, (1S9) null, (Float) null, fValueOf, (Float) null), true);
                1QN r213 = 1QN.A07;
                r55 = 1RT.A03;
                gsw = GqK.A00;
                r33 = null;
                r34 = null;
                r36 = null;
                r37 = null;
                z2 = false;
                arrayListA0z2.add(new C3489Ltt(null, r24, r212, r213, r27, r55, mgy, mgv3, gsw, strA0I5, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                L7L l7l = new L7L(12, this, r17, zA1W);
                long jA07 = ANS.A07();
                arrayListA0z2.add(AbstractC5327MmX.A02(r105, r4, l7l, jA07, jA07));
            }
            arrayListA0z2.add(new 2IP(2QL.A0Q(r4, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, r33, r34, (2JS) null, r36, r37, (String) null, 001.A0z(), z2));
            if (!z && !this.A0A) {
                if (zA1W) {
                    arrayListA0z2.add(new C3489Ltt(null, null, 2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null), 1QN.A07, null, r55, mgy, MGV.A0A, gsw, 2ZT.A0I(r105, 2132026285), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                } else {
                    String strA0I6 = 2ZT.A0I(r105, 2132028399);
                    String strA0I7 = 2ZT.A0I(r105, 2132028318);
                    CharSequence charSequenceA02 = AbstractC5254Mkg.A01(r105, strA0I6, new NOU(r105.A0D.A0B, this, strA0I7, new NOJ(strA0I7, 18)));
                    csz.A0a(charSequenceA02);
                    arrayListA0z2.add(new C3489Ltt(null, null, 2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null), 1QN.A07, null, r55, mgy, MGV.A0A, gsw, charSequenceA02, null, null, Integer.valueOf(AbstractC5346Mmq.A06(r105, MGY.A3V, null)), null, null, 0, 0, 0, false, false, false, false));
                }
            }
            arrayListA0z2.add(new C3352Lrg(2QL.A0Q(AbstractC1602L6v.A0d(r4, 1S9.A06(2J6.A0A()), jA09), (1S9) null, (Float) null, fValueOf, (Float) null), 2ZT.A0I(r105, 2132028398), C6570NMs.A00(r17, this, 101), null, true));
            arrayListA0z.add(new 2IP(r84, (1S9) null, (1S9) null, r72, r72, r89, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r94, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r105.A07();
            throw th;
        }
    }
}
