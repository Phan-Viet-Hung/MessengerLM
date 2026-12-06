package X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lxr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3732Lxr extends 1Nm {
    public static final iI4 A08 = iI4.A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public iMh A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public iI4 A04;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A07;

    public C3732Lxr() {
        super("FigCardFooterComponent");
        this.A00 = 0;
        this.A07 = true;
        this.A01 = 0;
        this.A04 = A08;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:38:0x0108  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x004a, please report this as an issue */
    public 1Jx A0w(1PS r29) {
        boolean z;
        ArrayList arrayListA0z;
        3DF r0;
        3DF r1;
        FbUserSession fbUserSession = this.A02;
        CharSequence string = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        iI4 ii4 = this.A04;
        iMh imh = this.A03;
        boolean z2 = this.A07;
        boolean z3 = this.A06;
        boolean zA1Q = 18m.A1Q(r29, fbUserSession);
        csz.A0i(ii4);
        if (string != null && string.length() != 0 && (i == zA1Q || i == 2)) {
            ((0KK) 195.A02(164757)).Fv1("FDS CL", "SEE_ALL and SEE_MORE card footer types should not include a 'title'");
        }
        if (imh == null || !(i == zA1Q || i == 2)) {
            z = true;
            if (i != 0) {
            }
            CharSequence charSequence = "";
            if (i != 0) {
                if (string != null) {
                }
                2JS r21 = 2JS.A07;
                2JS r22 = 2JS.A04;
                2JR r23 = 2JR.A03;
                1Rt r17 = Fv7.A0a(2H1.A09(Fv6.A0O(2QL.A0Q(20Y.A02(8sO.A02(r29, 2132541961), 1Rt.A02), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 2J6.A0U()), 8sO.A01(r29, 2132410394)), charSequence);
                arrayListA0z = 001.A0z();
                if (z2) {
                    2Ib r2 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
                    r2.A0L();
                    r2.A0r(0.0f);
                    r2.A0s(0.0f);
                    r2.A1a(2J8.A04, 0.0f);
                    Fv4.A1L(r2, arrayListA0z);
                }
                if (z3) {
                    2Ib r3 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
                    r3.A0L();
                    r3.A1a(2J8.A03, 0.0f);
                    r3.A0s(0.0f);
                    r3.A1a(2J8.A04, 0.0f);
                    Fv4.A1L(r3, arrayListA0z);
                }
                if (z && (r1 = iNe.A00(imh, ii4, r29, i, i2)) != null) {
                    AbstractC1602L6v.A1I(r1, arrayListA0z);
                }
                2RU r4 = 1Rq.A04(r29, ii4 == iI4.A03 ? 2132870052 : 2132870060);
                r4.A2L(false);
                r4.A2K(charSequence);
                r4.A26();
                r4.A2J(2QN.A03);
                r4.A01.A0e = zA1Q;
                r4.A2M(false);
                r4.A2I(TextUtils.TruncateAt.END);
                r4.A0R(0.0f);
                r4.A0Q(0.0f);
                r4.A2D(0);
                r4.A10(2132410394);
                r4.A11(4);
                Fv3.A1S(r4, arrayListA0z);
                if (!z && (r0 = iNe.A00(imh, ii4, r29, i, i2)) != null) {
                    AbstractC1602L6v.A1I(r0, arrayListA0z);
                }
                return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, r21, r22, r23, (5tT) null, (String) null, arrayListA0z, false);
            }
            string = r29.A0B.getString(i != zA1Q ? 2132023822 : 2132023821);
            charSequence = string;
            2JS r24 = 2JS.A07;
            2JS r25 = 2JS.A04;
            2JR r26 = 2JR.A03;
            1Rt r18 = Fv7.A0a(2H1.A09(Fv6.A0O(2QL.A0Q(20Y.A02(8sO.A02(r29, 2132541961), 1Rt.A02), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 2J6.A0U()), 8sO.A01(r29, 2132410394)), charSequence);
            arrayListA0z = 001.A0z();
            if (z2) {
                2Ib r5 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
                r5.A0L();
                r5.A0r(0.0f);
                r5.A0s(0.0f);
                r5.A1a(2J8.A04, 0.0f);
                Fv4.A1L(r5, arrayListA0z);
            }
            if (z3) {
                2Ib r6 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
                r6.A0L();
                r6.A1a(2J8.A03, 0.0f);
                r6.A0s(0.0f);
                r6.A1a(2J8.A04, 0.0f);
                Fv4.A1L(r6, arrayListA0z);
            }
            if (z) {
                AbstractC1602L6v.A1I(r1, arrayListA0z);
            }
            2RU r7 = 1Rq.A04(r29, ii4 == iI4.A03 ? 2132870052 : 2132870060);
            r7.A2L(false);
            r7.A2K(charSequence);
            r7.A26();
            r7.A2J(2QN.A03);
            r7.A01.A0e = zA1Q;
            r7.A2M(false);
            r7.A2I(TextUtils.TruncateAt.END);
            r7.A0R(0.0f);
            r7.A0Q(0.0f);
            r7.A2D(0);
            r7.A10(2132410394);
            r7.A11(4);
            Fv3.A1S(r7, arrayListA0z);
            if (!z) {
                AbstractC1602L6v.A1I(r0, arrayListA0z);
            }
            return new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, r24, r25, r26, (5tT) null, (String) null, arrayListA0z, false);
        }
        imh = null;
        z = false;
        CharSequence charSequence2 = "";
        if (i != 0) {
            if (string != null) {
            }
            2JS r27 = 2JS.A07;
            2JS r28 = 2JS.A04;
            2JR r210 = 2JR.A03;
            1Rt r19 = Fv7.A0a(2H1.A09(Fv6.A0O(2QL.A0Q(20Y.A02(8sO.A02(r29, 2132541961), 1Rt.A02), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 2J6.A0U()), 8sO.A01(r29, 2132410394)), charSequence2);
            arrayListA0z = 001.A0z();
            if (z2) {
                2Ib r8 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
                r8.A0L();
                r8.A0r(0.0f);
                r8.A0s(0.0f);
                r8.A1a(2J8.A04, 0.0f);
                Fv4.A1L(r8, arrayListA0z);
            }
            if (z3) {
                2Ib r9 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
                r9.A0L();
                r9.A1a(2J8.A03, 0.0f);
                r9.A0s(0.0f);
                r9.A1a(2J8.A04, 0.0f);
                Fv4.A1L(r9, arrayListA0z);
            }
            if (z) {
                AbstractC1602L6v.A1I(r1, arrayListA0z);
            }
            2RU r10 = 1Rq.A04(r29, ii4 == iI4.A03 ? 2132870052 : 2132870060);
            r10.A2L(false);
            r10.A2K(charSequence2);
            r10.A26();
            r10.A2J(2QN.A03);
            r10.A01.A0e = zA1Q;
            r10.A2M(false);
            r10.A2I(TextUtils.TruncateAt.END);
            r10.A0R(0.0f);
            r10.A0Q(0.0f);
            r10.A2D(0);
            r10.A10(2132410394);
            r10.A11(4);
            Fv3.A1S(r10, arrayListA0z);
            if (!z) {
                AbstractC1602L6v.A1I(r0, arrayListA0z);
            }
            return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, r27, r28, r210, (5tT) null, (String) null, arrayListA0z, false);
        }
        string = r29.A0B.getString(i != zA1Q ? 2132023822 : 2132023821);
        charSequence2 = string;
        2JS r211 = 2JS.A07;
        2JS r212 = 2JS.A04;
        2JR r213 = 2JR.A03;
        1Rt r110 = Fv7.A0a(2H1.A09(Fv6.A0O(2QL.A0Q(20Y.A02(8sO.A02(r29, 2132541961), 1Rt.A02), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 2J6.A0U()), 8sO.A01(r29, 2132410394)), charSequence2);
        arrayListA0z = 001.A0z();
        if (z2) {
            2Ib r11 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
            r11.A0L();
            r11.A0r(0.0f);
            r11.A0s(0.0f);
            r11.A1a(2J8.A04, 0.0f);
            Fv4.A1L(r11, arrayListA0z);
        }
        if (z3) {
            2Ib r12 = AbstractC1604L6x.A0M(r29, zA1Q ? 1 : 0);
            r12.A0L();
            r12.A1a(2J8.A03, 0.0f);
            r12.A0s(0.0f);
            r12.A1a(2J8.A04, 0.0f);
            Fv4.A1L(r12, arrayListA0z);
        }
        if (z) {
            AbstractC1602L6v.A1I(r1, arrayListA0z);
        }
        2RU r13 = 1Rq.A04(r29, ii4 == iI4.A03 ? 2132870052 : 2132870060);
        r13.A2L(false);
        r13.A2K(charSequence2);
        r13.A26();
        r13.A2J(2QN.A03);
        r13.A01.A0e = zA1Q;
        r13.A2M(false);
        r13.A2I(TextUtils.TruncateAt.END);
        r13.A0R(0.0f);
        r13.A0Q(0.0f);
        r13.A2D(0);
        r13.A10(2132410394);
        r13.A11(4);
        Fv3.A1S(r13, arrayListA0z);
        if (!z) {
            AbstractC1602L6v.A1I(r0, arrayListA0z);
        }
        return new 2JV(r110, (1S9) null, (1S9) null, (1S9) null, r211, r212, r213, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), null, this.A02, Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), this.A05, 18l.A0X(), Integer.valueOf(this.A01), this.A04};
    }
}
