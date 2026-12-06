package X;

import android.R;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5263Mkp {
    public static final 2J8[] A00 = {2J8.A08, 2J8.A09, 2J8.A04, 2J8.A03};

    public static Drawable A00(Drawable drawable, int[] iArr, int i, int i2) {
        LAW law;
        if (iArr == null || (iArr[0] <= 0 && iArr[1] <= 0 && iArr[2] <= 0 && iArr[3] <= 0)) {
            law = null;
        } else {
            law = new LAW();
            Paint paintA0F = AbstractC1600L6t.A0F(5);
            law.A01 = paintA0F;
            law.A03 = new Path[]{AbstractC1600L6t.A0G(), AbstractC1600L6t.A0G(), AbstractC1600L6t.A0G(), AbstractC1600L6t.A0G()};
            paintA0F.setColor(i);
            law.A02 = iArr;
            law.A00 = i2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (drawable == null) {
            if (law != null) {
                return law;
            }
            return null;
        }
        if (law == null) {
            return drawable;
        }
        Drawable[] drawableArr = {drawable, law};
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        3Oa r1 = new 3Oa();
        ((T57) r1).A00 = layerDrawable;
        layerDrawable.setCallback(r1);
        r1.A00 = drawableArr;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.Lz5, X.T57, android.graphics.drawable.Drawable, android.graphics.drawable.Drawable$Callback] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.graphics.drawable.Drawable, android.graphics.drawable.StateListDrawable] */
    public static Drawable A01(int[] iArr, int i, int i2, int i3) {
        ?? r1;
        if (i != 0) {
            ?? stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, Fv3.A08(i));
            ?? c3808Lz5 = new C3808Lz5();
            ((T57) c3808Lz5).A00 = stateListDrawable;
            stateListDrawable.setCallback(c3808Lz5);
            c3808Lz5.A00 = i;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r1 = c3808Lz5;
        } else {
            r1 = 0;
        }
        return A00(r1, iArr, i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    public static void A02(3DF r12, 1PS r13, int[] iArr, int[] iArr2, int[] iArr3) {
        if (iArr2[0] == 0 && iArr2[1] == 0 && iArr2[2] == 0 && iArr2[3] == 0) {
            return;
        }
        9BM r4 = 1Oi.A01(r13);
        int i = 0;
        boolean z = true;
        int i2 = -1;
        do {
            2J8 r10 = A00[i];
            int i3 = iArr2[i];
            if (i3 != Integer.MIN_VALUE) {
                int i4 = iArr[i];
                if (i2 == -1) {
                    i2 = i3;
                }
                if (z) {
                    z = i3 == i2;
                }
                r4.A07(r10, i4);
                r4.A08(r10, i3);
            }
            i++;
        } while (i < 4);
        if (iArr3 != null && z) {
            r4.A05(0, iArr3[0]);
            r4.A05(1, iArr3[1]);
            r4.A05(3, iArr3[3]);
            r4.A05(2, iArr3[2]);
        }
        r12.A1H(r4.A01());
    }
}
