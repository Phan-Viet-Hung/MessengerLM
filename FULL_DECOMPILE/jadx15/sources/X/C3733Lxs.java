package X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.Lxs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3733Lxs extends 1Nm {
    public static final StyleSpan A0D = AbstractC1600L6t.A0J(0);
    public static final CallerContext A0E = CallerContext.A0A("FigCardHeaderComponentSpec");

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Uri A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Uri A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A07;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A08;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A09;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A0A;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0C;

    public C3733Lxs() {
        super("FigCardHeaderComponent");
        this.A00 = 0;
        this.A0B = true;
        this.A0C = true;
        this.A02 = -15173646;
    }

    public 1Jx A0w(1PS r32) {
        SpannableString spannableStringValueOf;
        float f;
        1Jx r9;
        2KG r12;
        FbUserSession fbUserSession = this.A07;
        CharSequence charSequence = this.A0A;
        Drawable drawable = this.A04;
        int iA01 = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        Drawable drawable2 = this.A03;
        Uri uri = this.A05;
        boolean z = this.A0C;
        boolean z2 = this.A0B;
        5nA r0 = this.A08;
        boolean zA1Q = 18m.A1Q(r32, fbUserSession);
        csz.A0q(charSequence, 2);
        190.A03(131401);
        190.A03(131115);
        if (iA01 == -15173646) {
            iA01 = Fv5.A01(1js.A01, r32);
        }
        int length = charSequence.length();
        if (i > 0) {
            spannableStringValueOf = AbstractC1600L6t.A0I(18n.A0X(" • ", 18m.A0m(charSequence), i));
        } else {
            spannableStringValueOf = SpannableString.valueOf(charSequence);
            csz.A0a(spannableStringValueOf);
        }
        Context context = r32.A0B;
        spannableStringValueOf.setSpan(new W0s(1ms.A00(context, 0Rv.A0C), "sans-serif"), 0, length, 33);
        int i3 = length + 1;
        int length2 = spannableStringValueOf.length();
        if (i3 < length2) {
            spannableStringValueOf.setSpan(new ForegroundColorSpan(Fv5.A01(1js.A2S, r32)), i3, length2, 33);
            spannableStringValueOf.setSpan(A0D, i3, length2, 33);
            spannableStringValueOf.setSpan(new W0s(1ms.A00(context, 0Rv.A01), "sans-serif"), i3, length2, 33);
        }
        ArrayList arrayListA0z = 001.A0z();
        20X r3 = 1Rt.A02;
        1Rt r14 = AbstractC5343Mmn.A0F(1js.A2N, r32, 2H1.A0C(2H1.A0h(2QL.A0Q(r3, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), Fv6.A0r(), Fv7.A0w(i2 > 0 ? 0 : 12)), 2J6.A0N()));
        if (drawable != null) {
            int iA02 = Fv5.A01(1js.A09, r32);
            f = 8.0f;
            2KG r13 = AbstractC1601L6u.A0I(drawable, r32);
            r13.A23(iA02);
            r13.A00.A03 = null;
            r13.A0R(0.0f);
            r13.A0f(24.0f);
            r13.A0S(24.0f);
            r13.A1Z(2J8.A02, 4.0f);
            r13.A0m(8.0f);
            ColorFilter colorFilterA00 = 2KU.A00(iA01);
            ShapeDrawable shapeDrawableA0B = Fv7.A0B();
            shapeDrawableA0B.setColorFilter(colorFilterA00);
            r13.A1D(shapeDrawableA0B);
            arrayListA0z.add(r13.A22());
        } else {
            f = 8.0f;
        }
        if (i2 == zA1Q || i2 != 4) {
            r9 = null;
        } else {
            int iA03 = Fv5.A01(1js.A29, r32);
            CallerContext callerContext = A0E;
            if (drawable2 != null) {
                r12 = 2KB.A04(r32);
                r12.A26(drawable2);
                r12.A23(iA03);
                r12.A00.A03 = null;
            } else if (uri != null) {
                r12 = 8f0.A05(r32);
                2Qr r10 = new 2Qr(2Qp.A0i);
                r10.A05 = 2KU.A00(iA03);
                ANS.A1A(r12, r10);
                r12.A28(callerContext);
                r12.A24(uri);
            } else {
                r12 = 2IW.A00(r32);
                r12.A24(new TiO());
            }
            r12.A0R(0.0f);
            2J8 r11 = 2J8.A02;
            r12.A1c(r11, 4.0f);
            r12.A1Z(r11, 10.0f);
            r12.A1Y(2J8.A07, 2.0f);
            r12.A1I(r0);
            Fv3.A1N(r12);
            r12.A1m((CharSequence) null);
            r12.A1E(((3DF) r12).A03.A00.getDrawable(2132541947));
            r9 = r12.A22();
        }
        1Rt r1 = 20Y.A0f(r14, zA1Q);
        2JS r24 = 2JS.A07;
        2JS r25 = 2JS.A04;
        1Rt r20 = r3.A00(r1);
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator itA0p = Fv4.A0p(arrayListA0z);
        while (itA0p.hasNext()) {
            Fv7.A1Y(arrayListA0z2, itA0p);
        }
        2RU r15 = 1Rq.A04(r32, 2132870108);
        r15.A2L(false);
        r15.A2K(spannableStringValueOf);
        r15.A2B(2);
        r15.A2M(false);
        r15.A2I(TextUtils.TruncateAt.END);
        r15.A0Q(1.0f);
        r15.A0R(1.0f);
        r15.A0k(f);
        r15.A0m(2.0f);
        Fv6.A1a(r15.A24(), r9, arrayListA0z2);
        if (z) {
            2Ib r2 = AbstractC1604L6x.A0M(r32, zA1Q ? 1 : 0);
            r2.A0L();
            r2.A0r(0.0f);
            r2.A1a(2J8.A06, 0.0f);
            r2.A1a(2J8.A07, 0.0f);
            Fv4.A1L(r2, arrayListA0z2);
        }
        if (z2) {
            2Ib r4 = AbstractC1604L6x.A0M(r32, zA1Q ? 1 : 0);
            r4.A0L();
            r4.A1a(2J8.A03, 0.0f);
            r4.A1a(2J8.A06, 0.0f);
            r4.A1a(2J8.A07, 0.0f);
            Fv4.A1L(r4, arrayListA0z2);
        }
        return new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, r24, r25, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        return new Object[]{this.A08, null, this.A03, this.A09, Integer.valueOf(this.A00), this.A05, Integer.valueOf(this.A01), this.A07, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A04, Integer.valueOf(this.A02), this.A06, this.A0A};
    }
}
