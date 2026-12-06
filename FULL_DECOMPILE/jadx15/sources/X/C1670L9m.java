package X;

import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.L9m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1670L9m extends 1Nm {
    public static final int[] A07 = {-16777216};

    @Comparable(type = 0)
    @Prop(resType = iHq.A07)
    public float A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A04)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A02;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A01)
    public boolean A05;

    @Comparable(type = TonePalette.NEUTRAL_VARIANT)
    @Prop(resType = iHq.A09)
    public int[] A06;

    public C1670L9m() {
        super("DeterminateProgressBar");
        this.A06 = A07;
        this.A01 = -1;
        this.A04 = "progress";
        this.A02 = -7829368;
    }

    public static C1669L9l A04(1PS r2) {
        return new C1669L9l(new C1670L9m(), r2);
    }

    public 1Jx A0w(1PS r21) {
        float f = this.A00;
        boolean z = this.A05;
        int i = this.A02;
        int iA00 = this.A01;
        int[] iArr = this.A06;
        String str = this.A04;
        2QA r5 = this.A03;
        csz.A0q(r21, 0);
        csz.A0i(iArr);
        csz.A0j(str);
        if (iA00 == -1) {
            iA00 = AbstractC4456MQh.A00(r21.A0B, 10.0f);
        }
        float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        if (iArr.length == 1) {
            gradientDrawable.setColor(iArr[0]);
        }
        if (z) {
            gradientDrawable.setCornerRadius(AbstractC1600L6t.A01(iA00));
        }
        int[] iArr2 = {i};
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, iArr2);
        gradientDrawable2.setColor(iArr2[0]);
        if (z) {
            gradientDrawable2.setCornerRadius(AbstractC1600L6t.A01(iA00));
        }
        20X r8 = 1Rt.A02;
        1Rt r9 = 2Jv.A07(20Y.A02(gradientDrawable2, 4HX.A0L(r8, iA00)), 8sO.A05(r21, Integer.valueOf(Math.round(100.0f * fMax)), 2132017928));
        ArrayList arrayListA0z = 001.A0z();
        Fv7.A18(gradientDrawable, 4bK.A02(r21, 2QL.A0Q(r8, (1S9) null, Float.valueOf(fMax), (Float) null, (Float) null), str), arrayListA0z, true);
        if (r5 == null) {
            r5 = AbstractC1600L6t.A0P();
        }
        arrayListA0z.add(r5);
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1QY A0z(1PS r3) {
        String str = this.A04;
        csz.A0o(str);
        2mN r1 = 1QY.A07(str);
        r1.A04(2ae.A08);
        return r1;
    }

    public final Object[] getProps() {
        return new Object[]{this.A06, Integer.valueOf(this.A01), this.A04, Integer.valueOf(this.A02), Float.valueOf(this.A00), Boolean.valueOf(this.A05), this.A03, null};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        C1670L9m c1670L9mMakeShallowCopy = super/*X.1Jx*/.makeShallowCopy();
        c1670L9mMakeShallowCopy.A03 = Fv7.A0P(c1670L9mMakeShallowCopy.A03);
        return c1670L9mMakeShallowCopy;
    }
}
