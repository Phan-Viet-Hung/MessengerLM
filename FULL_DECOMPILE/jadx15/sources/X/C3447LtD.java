package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LtD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3447LtD extends 1NX {
    public static final L7W A0A = new L7W(1);
    public static final L7W A0B = new L7W(2);
    public FbUserSession A00;
    public 1Jx A01;
    public 1Rt A02;
    public 4wS A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public CharSequence A06;
    public Integer A07;
    public String A08;
    public Function0 A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:17:0x00df  */
    /* JADX WARN: Code duplicated, block: B:20:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:22:0x0179  */
    /* JADX WARN: Code duplicated, block: B:24:0x0181  */
    /* JADX WARN: Code duplicated, block: B:27:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x018d  */
    /* JADX WARN: Code duplicated, block: B:34:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x01e7  */
    public 1Jx render(2Gk r52) throws 0Up {
        Tjx tjx;
        1Rt r6;
        2JS r39;
        ArrayList arrayListA0v;
        ArrayList arrayListA0z;
        TextUtils.TruncateAt truncateAt;
        Layout.Alignment alignment;
        5dD r12;
        2QN r16;
        Integer num;
        20V r19;
        int iIntValue;
        2QF r17;
        csz.A0q(r52, 0);
        r52.A09(1774357118, 0);
        try {
            Context context = r52.A0D.A0B;
            float fA00 = 18m.A00(context);
            MigColorScheme migColorScheme = this.A04;
            int iA05 = 1xk.A05(migColorScheme.FZ9(3Gp.A03), migColorScheme.DCs());
            r52.A09(1495039252, 0);
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) 2Gp.A00(r52, new C6513NKn(fA00, iA05, 2), new Object[]{Float.valueOf(fA00), Integer.valueOf(iA05)});
                r52.A07();
                r52.A07();
                4wS r9 = this.A03;
                if (!r9.A00()) {
                    tjx = null;
                    if (this.A01 == null) {
                        if (this.A08.length() == 0) {
                            return null;
                        }
                    }
                    1Rt r11 = this.A02;
                    int iDCs = this.A04.DCs();
                    float fA01 = 18m.A00(context) * 42.0f;
                    PaintDrawable paintDrawable = new PaintDrawable();
                    paintDrawable.setShape(new RectShape());
                    paintDrawable.setShaderFactory(new C1689LAf(fA01, iDCs, iDCs & 16777215));
                    r6 = Fv6.A0S(20Y.A02(paintDrawable, r11), 2J6.A0H());
                    if (this.A09 != null) {
                        r6 = 2Jv.A07(20Y.A0f(C6610NOh.A00(r6, this, 130), true), this.A05);
                    }
                    r39 = 2JS.A04;
                    arrayListA0v = ANS.A0v(tjx);
                    if (this.A08.length() != 0) {
                        2JR r46 = 2JR.A03;
                        1Rt r1 = 20Y.A02(gradientDrawable, 2H1.A0m(2H1.A0B(1Rt.A02, 2J6.A0d(136)), Fv5.A0l(), Fv5.A0t()));
                        L7W l7w = A0B;
                        1Rt r41 = 20Y.A08(l7w, Fv7.A0R(l7w, r1), 2J6.A0d(3));
                        arrayListA0z = 001.A0z();
                        String str = this.A08;
                        20V r110 = 20V.A0D;
                        2QF r18 = 2QF.A0B;
                        MigColorScheme migColorScheme2 = this.A04;
                        truncateAt = TextUtils.TruncateAt.END;
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        r12 = 1VA.A03;
                        r16 = 2QN.A04;
                        arrayListA0z.add(new 2QO(alignment, truncateAt, r12, (5nA) null, (1Rt) null, (2Qs) null, r16, r18, (5Dq) null, r110, migColorScheme2, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        if (this.A06.length() != 0) {
                            CharSequence charSequence = this.A06;
                            num = this.A07;
                            if (num == 0Rv.A0C) {
                                r19 = 20V.A03;
                            } else {
                                r19 = 20V.A02;
                            }
                            iIntValue = num.intValue();
                            if (iIntValue != 0) {
                                r17 = 2QF.A0D;
                            } else if (iIntValue != 1) {
                                r17 = 2QF.A09;
                            } else {
                                if (iIntValue == 2) {
                                    throw 18k.A1A();
                                }
                                r17 = 2QF.A08;
                            }
                            arrayListA0z.add(new 2QO(alignment, truncateAt, r12, (5nA) null, (1Rt) null, (2Qs) null, r16, r17, (5Dq) null, r19, this.A04, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        }
                        arrayListA0v.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, r39, r46, (5tT) null, (String) null, arrayListA0z, false));
                    }
                    return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r39, (2JR) null, (5tT) null, (String) null, arrayListA0v, false);
                }
                Tzp tzp = Tjx.A04;
                tjx = new Tjx(this.A00, AbstractC1603L6w.A0F(1Rt.A02), r9, 72.0f);
                1Rt r10 = 2H1.A0a(1Rt.A02, Fv5.A0s(), Fv6.A0u(-6));
                long jA07 = 2J6.A07();
                L7W l7w2 = A0A;
                1Rt r13 = Fv7.A0R(l7w2, Fv8.A0P(20Y.A08(l7w2, r10, jA07), 72.0f));
                ArrayList arrayListA0z2 = 001.A0z();
                1Jx r2 = this.A01;
                if (r2 != null) {
                    arrayListA0z2.add(r2);
                }
                if (tjx != null) {
                    arrayListA0z2.add(tjx);
                }
                tjx = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                1Rt r14 = this.A02;
                int iDCs2 = this.A04.DCs();
                float fA02 = 18m.A00(context) * 42.0f;
                PaintDrawable paintDrawable2 = new PaintDrawable();
                paintDrawable2.setShape(new RectShape());
                paintDrawable2.setShaderFactory(new C1689LAf(fA02, iDCs2, iDCs2 & 16777215));
                r6 = Fv6.A0S(20Y.A02(paintDrawable2, r14), 2J6.A0H());
                if (this.A09 != null) {
                    r6 = 2Jv.A07(20Y.A0f(C6610NOh.A00(r6, this, 130), true), this.A05);
                }
                r39 = 2JS.A04;
                arrayListA0v = ANS.A0v(tjx);
                if (this.A08.length() != 0) {
                    2JR r47 = 2JR.A03;
                    1Rt r3 = 20Y.A02(gradientDrawable, 2H1.A0m(2H1.A0B(1Rt.A02, 2J6.A0d(136)), Fv5.A0l(), Fv5.A0t()));
                    L7W l7w3 = A0B;
                    1Rt r42 = 20Y.A08(l7w3, Fv7.A0R(l7w3, r3), 2J6.A0d(3));
                    arrayListA0z = 001.A0z();
                    String str2 = this.A08;
                    20V r111 = 20V.A0D;
                    2QF r112 = 2QF.A0B;
                    MigColorScheme migColorScheme3 = this.A04;
                    truncateAt = TextUtils.TruncateAt.END;
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    r12 = 1VA.A03;
                    r16 = 2QN.A04;
                    arrayListA0z.add(new 2QO(alignment, truncateAt, r12, (5nA) null, (1Rt) null, (2Qs) null, r16, r112, (5Dq) null, r111, migColorScheme3, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                    if (this.A06.length() != 0) {
                        CharSequence charSequence2 = this.A06;
                        num = this.A07;
                        if (num == 0Rv.A0C) {
                            r19 = 20V.A03;
                        } else {
                            r19 = 20V.A02;
                        }
                        iIntValue = num.intValue();
                        if (iIntValue != 0) {
                            r17 = 2QF.A0D;
                        } else if (iIntValue != 1) {
                            r17 = 2QF.A09;
                        } else {
                            if (iIntValue == 2) {
                                throw 18k.A1A();
                            }
                            r17 = 2QF.A08;
                        }
                        arrayListA0z.add(new 2QO(alignment, truncateAt, r12, (5nA) null, (1Rt) null, (2Qs) null, r16, r17, (5Dq) null, r19, this.A04, (4Yd) null, (4Yc) null, charSequence2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                    }
                    arrayListA0v.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r39, r47, (5tT) null, (String) null, arrayListA0z, false));
                }
                return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r39, (2JR) null, (5tT) null, (String) null, arrayListA0v, false);
            } catch (Throwable th) {
                r52.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r52.A07();
            throw th2;
        }
    }
}
