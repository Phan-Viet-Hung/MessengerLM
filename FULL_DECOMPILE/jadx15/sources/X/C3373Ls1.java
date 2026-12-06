package X;

import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ls1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3373Ls1 extends 1NX {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public MigColorScheme A05;

    public static final GradientDrawable A03(65P r6, C3373Ls1 c3373Ls1) {
        int iA06 = 1xk.A06(-16777216, (int) ((c3373Ls1.A01 / 100.0f) * 255.0f));
        float f = c3373Ls1.A02;
        int[] iArr = {0, 0, iA06};
        float[] fArr = {0.0f, (f - c3373Ls1.A00) / f, 1.0f};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setCornerRadius(Fv4.A02(r6, c3373Ls1.A03));
        if (Build.VERSION.SDK_INT >= 29) {
            gradientDrawable.setColors(iArr, fArr);
        } else {
            gradientDrawable.setColors(iArr);
        }
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        r28.A09(1724941625, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r28, C1664L9f.A03(r28, this, 4), new Object[]{this.A05});
            20X r1 = 1Rt.A02;
            Float fA0i = ANR.A0i();
            1Rt r5 = 2QL.A0Q(r1, (1S9) null, (Float) null, fA0i, (Float) null);
            2JS r10 = 2JS.A06;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2IP(20Y.A02(gradientDrawableA09, Fv6.A0J(Fv5.A0P(2QL.A0Q(r1, (1S9) null, (Float) null, fA0i, (Float) null), this.A04), this.A02)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
