package X;

import android.text.Layout;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6626NOx extends Vuw implements fum {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6626NOx(int i, int i2, Object obj, Object obj2) {
        super(2);
        this.$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        1Rt r5;
        1Rt r4;
        boolean z;
        20X r3;
        long jA06;
        switch (this.$t) {
            case 0:
                Qx9 qx9 = (Qx9) obj2;
                csz.A0n(obj);
                csz.A0o(qx9);
                if (qx9.A0X == 0Rv.A00) {
                    QrA.A02((Fqo) this.A01, (QrA) this.A02, qx9, this.A00);
                }
                return AbstractC1600L6t.A0a(new SXl(qx9, 79));
            case TonePalette.NEUTRAL /* 1 */:
                8em r1 = (8em) obj;
                IpL ipL = (IpL) obj2;
                boolean zA1Q = 18m.A1Q(r1, ipL);
                CallerContext callerContext = Ixk.A01;
                int i = this.A00;
                MigColorScheme migColorScheme = ((Ixk) this.A02).A00.A02;
                Object obj3 = this.A01;
                if (obj3 == null) {
                    throw 18l.A0W();
                }
                KdK kdK = ipL.A01;
                if (kdK != null) {
                    r4 = 1Rt.A02;
                    1Rt r6 = Fv3.A0U(r4);
                    NCS ncs = new NCS();
                    ncs.A00 = kdK;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r5 = 20Y.A0T(r6, ncs);
                } else {
                    r5 = 1Rt.A02;
                    r4 = r5;
                }
                2JS r50 = 2JS.A04;
                1Rt r10 = Fv5.A0V(Fv8.A0R(r4, i), 84);
                String str = ipL.A06;
                String str2 = ipL.A05;
                1Rt r9 = Fv4.A0U(2Jv.A07(r10, QJb.A14(", ", "", "", Dhk.A0x(str, str2))), 1gz.A07, migColorScheme);
                AU4 au4 = AU3.A00;
                1Rt r7 = 20Y.A0d(Fv6.A0U(r9, Fv6.A03()), zA1Q);
                2QH r13 = 2QH.A05;
                1Rt r45 = 2QR.A06(2QR.A07(2H1.A0W(r7, 1S9.A07(r13)), new C0597Klo(ipL, obj3, 19), 1.0f, 0.5f), new C0597Klo(ipL, obj3, 20), 0.0f, 0.0f).A00(r5);
                ArrayList arrayListA0z = 001.A0z();
                String str3 = ipL.A04;
                if (str3 == null || str3.length() == 0) {
                    1i4 r8 = ipL.A00;
                    if (r8 != null) {
                        int iOrdinal = r8.ordinal();
                        arrayListA0z.add(new 8zP(ImageView.ScaleType.FIT_CENTER, r8, (iOrdinal == 192 || iOrdinal == 275 || iOrdinal == 295 || iOrdinal == 396) ? 1zw.A07 : 1zw.A08, 2QL.A0Q(Fv4.A0S(r4, 2J6.A0A()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A02, migColorScheme, 0Rv.A01));
                    }
                } else {
                    2JR r22 = 2JR.A03;
                    1Rt r17 = 20Y.A0d(20Y.A0L(Fv4.A0U(2QL.A0Q(Fv8.A0S(r4, 64), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 1gz.A0A, migColorScheme), new AU6(Double.doubleToRawLongBits(12.0d))), zA1Q);
                    ArrayList arrayListA0z2 = 001.A0z();
                    8f2 r2 = 8f0.A05(r1.A00);
                    Fv4.A1B(r2, str3, (java.util.Map) null);
                    r2.A26(Ixk.A02);
                    r2.A28(Ixk.A01);
                    r2.A0g(100.0f);
                    r2.A0T(100.0f);
                    ANS.A1B(r2, arrayListA0z2);
                    arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r50, r22, (5tT) null, (String) null, arrayListA0z2, false));
                }
                1S9 r11 = Fv6.A0u(2);
                Float fValueOf = Float.valueOf(1.0f);
                1Rt r12 = Fv9.A0Q(2QL.A0Q(r4, (1S9) null, fValueOf, fValueOf, (Float) null), r13);
                ArrayList arrayListA0z3 = 001.A0z();
                20V r25 = 20V.A03;
                2QF r23 = 2QF.A0B;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                5dD r18 = 1VA.A03;
                2QN r24 = 2QN.A04;
                arrayListA0z3.add(new 2QO(alignment, truncateAt, r18, (5nA) null, (1Rt) null, (2Qs) null, r24, r23, (5Dq) null, r25, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, zA1Q, false, zA1Q, false, false, false, false));
                if (str2 != null) {
                    arrayListA0z3.add(new 2QO(alignment, truncateAt, r18, (5nA) null, (1Rt) null, (2Qs) null, r24, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, zA1Q ? 1 : 0, 0, -1, zA1Q, false, zA1Q, false, false, false, false));
                }
                arrayListA0z.add(new 2IP(r12, r11, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                return new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                long j = ((2Zc) obj2).A00;
                int iMin = (int) (168.0f * ((DisplayMetrics) this.A01).density);
                if (2Zc.A07(j)) {
                    iMin = Math.min(iMin, 2Zc.A01(j));
                }
                return ((fum) this.A02).invoke(Integer.valueOf(Math.min(this.A00, iMin)), Integer.valueOf(iMin));
            case 3:
                int iA00 = 001.A00(obj);
                View view = (View) obj2;
                csz.A0o(view);
                H2J h2j = (H2J) this.A01;
                int left = view.getLeft();
                int width = view.getWidth() + left;
                int i2 = left - 64;
                if (width < this.A00) {
                    i2 = 0;
                }
                AP7 ap7 = h2j.A00;
                if (ap7 != null) {
                    ap7.smoothScrollTo(i2, 0);
                }
                5nA r14 = ((C3399LsR) this.A02).A03;
                if (r14 != null) {
                    C4645MXt c4645MXt = new C4645MXt();
                    c4645MXt.A01 = view;
                    c4645MXt.A00 = iA00;
                    r14.A00(c4645MXt);
                }
                break;
            case 4:
                C5127MhR c5127MhR = (C5127MhR) obj;
                C5110MhA c5110MhA = (C5110MhA) obj2;
                csz.A0n(c5127MhR);
                csz.A0o(c5110MhA);
                C3465LtV.A03(c5127MhR, (C3465LtV) this.A02, c5110MhA, null, C6564NMm.A05(14), this.A00, 7Br.A08(this.A01));
                break;
            default:
                2Gk r15 = (2Gk) obj;
                long j2 = ((2Zc) obj2).A00;
                csz.A0q(r15, 0);
                long j3 = C3458LtO.A0B;
                int iFzs = r15.Fzs(j3);
                int i3 = this.A00;
                int i4 = iFzs * i3;
                int iA01 = 2Zc.A01(j2);
                if (i4 > iA01) {
                    z = true;
                    r3 = 1Rt.A02;
                    jA06 = 1S9.A04(j3, i3);
                } else {
                    z = false;
                    r3 = 1Rt.A02;
                    jA06 = Fv5.A06(iA01);
                }
                1Rt r21 = 2H1.A0E(r3, jA06);
                String strValueOf = String.valueOf(i3);
                C3160Loa c3160Loa = (C3160Loa) this.A02;
                Iterable iterable = (Iterable) this.A01;
                Integer num = c3160Loa.A04;
                1S9 r30 = num != null ? Fv7.A0x(num.intValue()) : null;
                Integer num2 = c3160Loa.A03;
                1S9 r31 = num2 != null ? Fv7.A0x(num2.intValue()) : null;
                Integer numA0v = AbstractC1600L6t.A0v();
                C5524MrH c5524MrH = c3160Loa.A09 ? null : new C5524MrH();
                long jA07 = ANS.A07();
                6C6 r16 = 8et.A0U;
                1PS r19 = r15.A0D;
                04s r20 = r19.A03.A01;
                boolean z2 = r20.A0O;
                XTE xte = r20.A06;
                boolean z3 = r20.A0g;
                Integer num3 = 0Rv.A00;
                C5727MuZ c5727MuZ = new C5727MuZ(r19);
                C5727MuZ.A01(c5727MuZ, C5748Muu.A00, C4998Mf7.A00, iterable, C6607NOe.A02(65), new L7P(7, c3160Loa, z));
                8er r110 = new 8er(r16, (6CF) null, c5524MrH, (9S6) null, (2Cj) null, r21, (2rI) null, (5pK) null, 9Pv.A00(r19, xte, AbstractC1600L6t.A08(r19.A0E, 1, jA07), i3, z2, z3), c5727MuZ.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, r30, r31, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, numA0v, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
                AjZ.A00(r110, strValueOf);
                return c3160Loa.A08 ? AP1.A02(r15, r3, C6615NOm.A04(r110, c3160Loa, 164), AbstractC1600L6t.A0D()) : r110;
        }
        return Unit.INSTANCE;
    }
}
