package X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3459LtP extends 1NX {
    public int A00;
    public Hf7 A01;
    public InterfaceC6707NSb A02;
    public C4713MaP A03;
    public N6E A04;
    public Float A05;
    public Float A06;
    public java.util.Map A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public static final Integer A0B = 0Rv.A0L;
    public static final Set A0D = Dhi.A0s();
    public static final String A0C = 3C9.A0F(" ", 200);

    public 1Jx render(2Gk r45) {
        Float fValueOf;
        String str;
        csz.A0q(r45, 0);
        r45.A09(-467967438, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(123);
            Object[] objArr = 1OA.A00;
            2Vu r37 = Fv5.A0I(r45, c6564NMmA05, objArr);
            r45.A09(-467967437, 0);
            2Vu r10 = C6564NMm.A02(r45, objArr, 124);
            r45.A09(-467967436, 0);
            2Vu r38 = C6564NMm.A02(r45, objArr, 125);
            N6E n6e = this.A04;
            Integer num = n6e.A05;
            Integer num2 = 0Rv.A00;
            boolean zA1W = 001.A1W(num, num2);
            r45.A09(-467967435, 0);
            2Vw.A00(r45, new Fd7(6, r10, zA1W), new Object[]{Boolean.valueOf(zA1W)});
            r45.A07();
            r45.A09(-467967434, 0);
            Function1 function1A02 = C6612NOj.A02(r45, this, 120);
            r45.A09(-467967433, 0);
            1Rt r8 = (1Rt) C6571NMt.A00(r45, function1A02, this, new Object[]{Boolean.valueOf(this.A09), function1A02}, 145);
            r45.A07();
            N6F n6f = n6e.A01;
            Float fValueOf2 = null;
            C5152Mhr c5152Mhr = n6f != null ? n6f.A06 : null;
            Float f = this.A05;
            if (c5152Mhr != null) {
                fValueOf = Float.valueOf(c5152Mhr.A01);
                fValueOf2 = Float.valueOf(c5152Mhr.A00);
            } else {
                fValueOf = null;
            }
            float fA02 = AbstractC5346Mmq.A02(r45, MGW.A0G);
            if (f != null) {
                fA02 = f.floatValue();
            } else if (fValueOf != null && fValueOf2 != null) {
                float fFloatValue = fValueOf.floatValue();
                if (fFloatValue > 0.0f) {
                    float fFloatValue2 = fValueOf2.floatValue();
                    if (fFloatValue2 > 0.0f) {
                        fA02 = fFloatValue / fFloatValue2;
                    }
                }
            }
            float fA03 = AbstractC5346Mmq.A02(r45, MGW.A0H);
            20X r5 = 1Rt.A02;
            1Rt r4 = AbstractC1604L6x.A0I(r5, 100.0f, fA02);
            if (this.A0A) {
                r4 = 2H1.A0L(r4, Fv7.A0w(fA03));
            }
            1Rt r9 = C6612NOj.A01(AbstractC1601L6u.A0V(r5, r8, r4), this, 121);
            if (num == 0Rv.A0C) {
                1Rt r6 = 2H1.A08(r5, 100.0f);
                if (this.A0A) {
                    r6 = 2H1.A0L(r6, Fv7.A0w(fA03));
                }
                float fA04 = AbstractC1602L6v.A04(r45, AbstractC5346Mmq.A07(r45, MGT.A0M));
                GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                AbstractC5346Mmq.A0O(gradientDrawableA08, r45, MGY.A2v);
                gradientDrawableA08.setCornerRadius(fA04);
                1Rt r33 = 2H1.A0m(20Y.A02(gradientDrawableA08, r6), 1S9.A06(2J6.A0A()), Fv5.A0o());
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, 2ZT.A0I(r45, 2132029391), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (num == num2) {
                if (4HX.A1X(r10)) {
                    return new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A0l, GqK.A00, 2ZT.A0I(r45, 2132029391), null, null, null, null, null, 0, 0, 0, false, false, false, false);
                }
                String str2 = n6e.A09;
                if (str2 == null) {
                    str2 = "";
                }
                float fA05 = AbstractC1602L6v.A04(r45, AbstractC5346Mmq.A07(r45, MGT.A0M));
                ArrayList arrayListA0z2 = 001.A0z();
                int i = 0;
                1Rt r3 = 2QL.A0E(2QL.A06(r5), Fv8.A0o());
                Float fValueOf3 = Float.valueOf(100.0f);
                1Rt r28 = Fv5.A0Q(r3, 100.0f);
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(new 2JV(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                float[] fArr = new float[8];
                do {
                    fArr[i] = fA05;
                    i++;
                } while (i < 8);
                AbstractC1601L6u.A1U(fValueOf3, arrayListA0z3, fArr);
                ArrayList arrayListA10 = Fv5.A10(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2);
                arrayListA10.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A3c, MGV.A05, GqK.A00, A0C, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z2.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
                csz.A0q(str2, 1);
                C3289Lqf c3289Lqf = new C3289Lqf();
                c3289Lqf.A01 = num2;
                c3289Lqf.A02 = str2;
                c3289Lqf.A00 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3289Lqf);
                return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            Drawable drawable = (Drawable) r38.getValue();
            if (drawable != null) {
                Float f2 = this.A06;
                1Rt r11 = Fv7.A0R(new G2i(f2 != null ? Fv5.A02(r45, f2.floatValue()) : (int) AbstractC5346Mmq.A00(r45, MGT.A0O)), r9);
                ArrayList arrayListA0z4 = 001.A0z();
                AbstractC1600L6t.A1L(drawable, ImageView.ScaleType.CENTER_CROP, Fv5.A0Q(r5, 100.0f), arrayListA0z4);
                return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
            }
            csz.A0t(n6f, "null cannot be cast to non-null type com.meta.metaai.shared.coreux.model.RichResponseModel.RichResponseSectionContent.RichResponseMediaImagesContent");
            1F2 r40 = AbstractC1603L6w.A0u();
            String strA00 = C5152Mhr.A00(n6f.A06);
            if (strA00 == null) {
                strA00 = "";
            }
            Uri uriA04 = 09E.A04(strA00);
            Context applicationContext = r45.A0D.A0B.getApplicationContext();
            Float f3 = this.A06;
            int iA02 = f3 != null ? Fv5.A02(r45, f3.floatValue()) : (int) AbstractC5346Mmq.A00(r45, MGT.A0O);
            G2i g2i = new G2i(iA02);
            boolean zA0P = AbstractC5346Mmq.A0P(r45, MGU.A0j);
            Function1 function1 = this.A08;
            if (function1 != null && (str = (String) AbstractC1601L6u.A10(function1, this.A00)) != null) {
                r9 = 2Jv.A07(r9, str);
            }
            int iFzs = r45.Fzs(AbstractC5346Mmq.A08(r45, MGW.A0I));
            int iFzs2 = r45.Fzs(AbstractC5346Mmq.A08(r45, MGW.A0L));
            1Rt r34 = 20Y.A0d(Fv4.A0M(g2i, r9), true);
            ArrayList arrayListA0z5 = 001.A0z();
            1Rt r26 = Fv5.A0Q(r5, 100.0f);
            java.util.Map map = this.A07;
            csz.A0q(map, 0);
            arrayListA0z5.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, new C5637Mt7(applicationContext, r45, r37, r38, n6f, r40, zA0P), (8f6) null, 8f3.A03(uriA04, 4NS.A0B(map, 39C.A04("meta_ai_max_width", Integer.valueOf(iFzs2), 4HX.A0v("meta_ai_max_height", iFzs)))), (5Tr) null, r26, "MetaAIImagineResultComponent", 0, true, AbstractC5346Mmq.A0P(r45, MGU.A0X), false, false));
            int i2 = 0;
            boolean z = n6f.A01 == num2 && 18k.A1Y(18k.A0Z(this.A02), 36319677975706647L);
            if (4HX.A1X(r37) || z) {
                1Rt r13 = Fv5.A0Q(AbstractC1603L6w.A0F(r5), 100.0f);
                ArrayList arrayListA0z6 = 001.A0z();
                Float fValueOf4 = Float.valueOf(100.0f);
                float[] fArr2 = new float[8];
                do {
                    fArr2[i2] = iA02;
                    i2++;
                } while (i2 < 8);
                AbstractC1601L6u.A1U(fValueOf4, arrayListA0z6, fArr2);
                arrayListA0z5.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            }
            return new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
