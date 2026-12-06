package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: X.LqG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3264LqG extends 1NX {
    public static final List A02;
    public static final String[] A03;
    public int A00;
    public int A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    static {
        List listAsList = Arrays.asList(2132475935, 2132475936, 2132475937, 2132475938);
        A02 = listAsList;
        ArrayList arrayListA02 = 39B.A02(listAsList);
        int i = 0;
        for (Object obj : listAsList) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            Dhg.A1I(obj);
            arrayListA02.add(0SF.A0V("image_transition_key_", i));
            i = i2;
        }
        A03 = 001.A1b(arrayListA02, 0);
    }

    public 1Jx render(2Gk r23) {
        csz.A0q(r23, 0);
        r23.A09(-801190898, 0);
        try {
            2Vu r9 = Fv5.A0H(r23, new Fwz(38));
            2mZ r4 = new 2mZ(new AccelerateDecelerateInterpolator(), 300);
            r23.A09(-801190897, 0);
            String[] strArr = A03;
            2mN r1 = 1QY.A08((String[]) Arrays.copyOf(strArr, strArr.length));
            r1.A04(2ae.A05);
            r1.A01(0.4f);
            r1.A02(0.4f);
            ((3DM) r1).A02 = r4;
            float fA01 = Fv6.A01(r1, 2ae.A00);
            r1.A02(fA01);
            ((3DM) r1).A02 = r4;
            2mc.A00(r23, r1);
            r23.A07();
            r23.A09(-801190896, 0);
            2Vw.A00(r23, new Fvy(r9, 37), new Object[]{r9.getValue()});
            20X r11 = Fv3.A0R(r23);
            ArrayList arrayListA0z = 001.A0z();
            1PS r8 = r23.A0D;
            int[] iArr = {Fv5.A01(1js.A0D, r8), 2ZT.A00(r23, 2132345364)};
            GradientDrawable gradientDrawableA08 = Fv4.A08(1);
            gradientDrawableA08.setGradientType(0);
            gradientDrawableA08.setOrientation(GradientDrawable.Orientation.BR_TL);
            gradientDrawableA08.setColors(iArr);
            int i = (int) (this.A01 * Fv5.A0A(r8).density);
            gradientDrawableA08.setSize(i, i);
            1Rt r0 = 2QL.A04(2H1.A0I(2QL.A06(r11), Fv7.A0x(this.A00)));
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
            Fv5.A19(gradientDrawableA08, scaleType, r0, arrayListA0z, true);
            Drawable drawableA0F = 2ZT.A0F(r23, 7Bt.A0A(A02, Fv7.A04(r9)));
            Float fValueOf = Float.valueOf(fA01);
            Fv5.A19(drawableA0F, scaleType, 4bK.A01(r8, 2H1.A0I(Fv7.A0X(2QL.A0Q(r11, (1S9) null, fValueOf, fValueOf, (Float) null), this.A01), Fv7.A0x(this.A00)), 002.A0N("image_transition_key_", r9.getValue())), arrayListA0z, true);
            return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
