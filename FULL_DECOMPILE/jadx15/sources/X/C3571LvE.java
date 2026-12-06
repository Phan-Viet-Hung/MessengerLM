package X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LvE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3571LvE extends 1NX {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final FbUserSession A04;
    public final 1zx A05;
    public final 1PX A06;
    public final 9A6 A07;
    public final C2485Lct A08;
    public final C4677MYz A09;
    public final MigColorScheme A0A;
    public final Function1 A0B;
    public final Function1 A0C;

    public /* synthetic */ C3571LvE(FbUserSession fbUserSession, 1zx r13, 9A6 r14, C2485Lct c2485Lct, C4677MYz c4677MYz, MigColorScheme migColorScheme, Function1 function1, Function1 function2, int i, int i2, int i3, int i4, int i5) {
        Function1 function3 = function2;
        int iBEe = i;
        int iCzP = i2;
        int iC41 = i3;
        int i6 = i4;
        Function1 function4 = (i5 & 16) != 0 ? c2485Lct.A08 : function1;
        function3 = (i5 & 32) != 0 ? c2485Lct.A09 : function3;
        iBEe = (i5 & 64) != 0 ? migColorScheme.BEe() : iBEe;
        iCzP = (i5 & 128) != 0 ? migColorScheme.CzP() : iCzP;
        iC41 = (i5 & 256) != 0 ? migColorScheme.C41() : iC41;
        1PX r2 = new 1PX(Integer.valueOf(iBEe));
        i6 = (i5 & 1024) != 0 ? 35 : i6;
        r13 = (i5 & 2048) != 0 ? null : r13;
        r14 = (i5 & 4096) != 0 ? null : r14;
        4HX.A1O(fbUserSession, migColorScheme, c4677MYz);
        csz.A0h(function4);
        csz.A0i(function3);
        this.A04 = fbUserSession;
        this.A08 = c2485Lct;
        this.A0A = migColorScheme;
        this.A09 = c4677MYz;
        this.A0B = function4;
        this.A0C = function3;
        this.A00 = iBEe;
        this.A02 = iCzP;
        this.A03 = iC41;
        this.A06 = r2;
        this.A01 = i6;
        this.A05 = r13;
        this.A07 = r14;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x010f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0113  */
    /* JADX WARN: Code duplicated, block: B:42:0x0191  */
    /* JADX WARN: Code duplicated, block: B:43:0x0198  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ad  */
    private final 2JV A03(65P r51, boolean z) {
        Drawable drawableA0B;
        String str;
        String strA0o;
        TextUtils.TruncateAt truncateAt;
        Integer num;
        int iIntValue;
        2JS r11;
        20X r10;
        9BM r13;
        long jA0C;
        ArrayList arrayListA0z;
        Integer num2;
        int iA00;
        Integer num3;
        int iA01;
        String str2;
        1zx r1;
        C4677MYz c4677MYz = this.A09;
        boolean z2 = c4677MYz.A0C;
        C2485Lct c2485Lct = this.A08;
        1i4 r2 = c2485Lct.A01;
        if (r2 == null || (r1 = this.A05) == null) {
            drawableA0B = null;
            if (!z2) {
                str = c2485Lct.A05;
            }
            Float f = c4677MYz.A08;
            1Rt r4 = f != null ? 2H1.A0B(1Rt.A02, Fv3.A03(f.floatValue())) : null;
            if (z2) {
                str2 = c2485Lct.A03;
                if (str2.length() > 0) {
                    strA0o = 0SF.A0o(str2, "  ", c2485Lct.A07);
                } else {
                    strA0o = c2485Lct.A07;
                }
            } else {
                strA0o = c2485Lct.A07;
            }
            20V r12 = c4677MYz.A07;
            2QF r14 = c4677MYz.A06;
            MigColorScheme migColorScheme = this.A0A;
            truncateAt = c4677MYz.A05;
            if (truncateAt == null) {
                truncateAt = TextUtils.TruncateAt.END;
            }
            num = c4677MYz.A0A;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = Integer.MAX_VALUE;
            }
            2QO r3 = new 2QO(Layout.Alignment.ALIGN_NORMAL, truncateAt, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r14, (5Dq) null, r12, migColorScheme, (4Yd) null, (4Yc) null, strA0o, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, iIntValue, 0, -1, true, false, true, false, false, false, false);
            r11 = 2JS.A04;
            r10 = 1Rt.A02;
            r13 = 1Oi.A01(r51.BMg());
            if (z) {
                2J8 r5 = 2J8.A02;
                r13.A06(r5, 0.25f);
                r13.A07(r5, this.A03);
                r13.A02(r51.Fzs(2ZT.A0C(r51, c4677MYz.A01)));
            }
            1Rt r15 = Fv6.A0K(2QL.A00(r13.A01(), r10), this.A01);
            if (drawableA0B != null) {
                num3 = c4677MYz.A09;
                if (num3 != null) {
                    iA01 = num3.intValue();
                } else {
                    iA01 = 2QH.A07.A00();
                }
                jA0C = Fv3.A04(iA01);
            } else {
                jA0C = 2ZT.A0C(r51, c4677MYz.A04);
            }
            long jA0C2 = 2ZT.A0C(r51, c4677MYz.A04);
            Integer num4 = c4677MYz.A0B;
            1Rt r16 = 2H1.A0w(r15, 1S9.A06(jA0C), 1S9.A06(2ZT.A0C(r51, 18n.A01(num4))), 1S9.A06(jA0C2), 1S9.A06(2ZT.A0C(r51, 4HW.A04(num4, 0)))).A00(r4);
            arrayListA0z = 001.A0z();
            if (drawableA0B != null) {
                num2 = c4677MYz.A09;
                if (num2 != null) {
                    iA00 = num2.intValue();
                } else {
                    iA00 = 2QH.A07.A00();
                }
                Fv7.A18(drawableA0B, 2H1.A0M(20Y.A0E(r10, c4677MYz.A00), Fv7.A0x(iA00)), arrayListA0z, true);
            }
            if (str != null && str.length() != 0) {
                CallerContext callerContextA0A = CallerContext.A0A("HScrollPillComponent");
                2Qt r6 = 2Qt.A01;
                2Qr r7 = new 2Qr(2Qp.A0i);
                r7.A08(r6);
                2Qp r8 = Fv3.A0J(r7, 8f6.A05);
                8f2 r9 = AbstractC1601L6u.A0J(r51);
                r9.A24(09E.A04(str));
                r9.A0R(0.0f);
                r9.A0O(c4677MYz.A00);
                r9.A26(r8);
                r9.A28(callerContextA0A);
                r9.A0S(16.0f);
                r9.A1X(r11);
                r9.A0m(ANR.A01(2QH.A07));
                ANS.A1B(r9, arrayListA0z);
            }
            arrayListA0z.add(r3);
            return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r11, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        drawableA0B = r1.A0B(r2, c4677MYz.A02);
        str = null;
        Float f2 = c4677MYz.A08;
        if (f2 != null) {
        }
        if (z2) {
            str2 = c2485Lct.A03;
            if (str2.length() > 0) {
                strA0o = 0SF.A0o(str2, "  ", c2485Lct.A07);
            } else {
                strA0o = c2485Lct.A07;
            }
        } else {
            strA0o = c2485Lct.A07;
        }
        20V r17 = c4677MYz.A07;
        2QF r18 = c4677MYz.A06;
        MigColorScheme migColorScheme2 = this.A0A;
        truncateAt = c4677MYz.A05;
        if (truncateAt == null) {
            truncateAt = TextUtils.TruncateAt.END;
        }
        num = c4677MYz.A0A;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        2QO r19 = new 2QO(Layout.Alignment.ALIGN_NORMAL, truncateAt, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r18, (5Dq) null, r17, migColorScheme2, (4Yd) null, (4Yc) null, strA0o, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, iIntValue, 0, -1, true, false, true, false, false, false, false);
        r11 = 2JS.A04;
        r10 = 1Rt.A02;
        r13 = 1Oi.A01(r51.BMg());
        if (z) {
            2J8 r20 = 2J8.A02;
            r13.A06(r20, 0.25f);
            r13.A07(r20, this.A03);
            r13.A02(r51.Fzs(2ZT.A0C(r51, c4677MYz.A01)));
        }
        1Rt r110 = Fv6.A0K(2QL.A00(r13.A01(), r10), this.A01);
        if (drawableA0B != null) {
            num3 = c4677MYz.A09;
            if (num3 != null) {
                iA01 = num3.intValue();
            } else {
                iA01 = 2QH.A07.A00();
            }
            jA0C = Fv3.A04(iA01);
        } else {
            jA0C = 2ZT.A0C(r51, c4677MYz.A04);
        }
        long jA0C3 = 2ZT.A0C(r51, c4677MYz.A04);
        Integer num5 = c4677MYz.A0B;
        1Rt r111 = 2H1.A0w(r110, 1S9.A06(jA0C), 1S9.A06(2ZT.A0C(r51, 18n.A01(num5))), 1S9.A06(jA0C3), 1S9.A06(2ZT.A0C(r51, 4HW.A04(num5, 0)))).A00(r4);
        arrayListA0z = 001.A0z();
        if (drawableA0B != null) {
            num2 = c4677MYz.A09;
            if (num2 != null) {
                iA00 = num2.intValue();
            } else {
                iA00 = 2QH.A07.A00();
            }
            Fv7.A18(drawableA0B, 2H1.A0M(20Y.A0E(r10, c4677MYz.A00), Fv7.A0x(iA00)), arrayListA0z, true);
        }
        if (str != null) {
            CallerContext callerContextA0A2 = CallerContext.A0A("HScrollPillComponent");
            2Qt r21 = 2Qt.A01;
            2Qr r22 = new 2Qr(2Qp.A0i);
            r22.A08(r21);
            2Qp r23 = Fv3.A0J(r22, 8f6.A05);
            8f2 r24 = AbstractC1601L6u.A0J(r51);
            r24.A24(09E.A04(str));
            r24.A0R(0.0f);
            r24.A0O(c4677MYz.A00);
            r24.A26(r23);
            r24.A28(callerContextA0A2);
            r24.A0S(16.0f);
            r24.A1X(r11);
            r24.A0m(ANR.A01(2QH.A07));
            ANS.A1B(r24, arrayListA0z);
        }
        arrayListA0z.add(r19);
        return new 2JV(r111, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r11, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r53) {
        2IP r15;
        20X r3 = Fv3.A0S(r53, 0);
        1Rt r40 = 2QR.A03(20Y.A0W(L8W.A00(2QR.A07(r3, L8W.A03(this, 71), 0.0f, 0.0f), this, 72), L8W.A03(this, 73)), L8W.A03(this, 74));
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A08.A06;
        if (str == null || str.length() == 0) {
            r15 = A03(r53, true);
        } else {
            1Rt r42 = 2QR.A07(r3, L8W.A03(this, 70), 0.0f, 0.0f);
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(A03(r53, false));
            C4677MYz c4677MYz = this.A09;
            20V r9 = c4677MYz.A07;
            2QF r18 = 2QF.A0B;
            MigColorScheme migColorScheme = this.A0A;
            int i = c4677MYz.A04;
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0e(r3, 4HX.A0S(r53, i), 4HX.A0S(r53, i)), (2Qs) null, 2QN.A04, r18, (5Dq) null, r9, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            r15 = new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        }
        C4677MYz c4677MYz2 = this.A09;
        long jA03 = Fv3.A03(Fv5.A03(r53, c4677MYz2.A01));
        MigColorScheme migColorScheme2 = this.A0A;
        arrayListA0z.add(new 8ep((Drawable) null, r15, this.A06, 20Y.A02(this.A07, r3), 1S9.A06(jA03), 1S9.A06(((long) Fv5.A03(r53, c4677MYz2.A03)) | 9221401712017801216L), (1S9) null, (1S9) null, 1S9.A06(9221401712017801216L), (String) null, -1, Integer.MIN_VALUE, migColorScheme2.FZ9(new 4av(migColorScheme2.B7b(), 0)), 50331648, true, false, false, false, false));
        return new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
