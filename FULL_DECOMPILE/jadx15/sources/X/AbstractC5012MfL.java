package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MfL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5012MfL {
    public static final int A00;
    public static final 1cg A01;
    public static final List A04;
    public static final List A05;
    public static final C4974Mei A03 = C4974Mei.A00;
    public static final C4973Meh A02 = C4973Meh.A00;

    static {
        List listAsList = Arrays.asList(new C4635MXj(12, Arrays.asList(40, 44)), new C4635MXj(12, Arrays.asList(40, 40, 40)), new C4635MXj(12, Arrays.asList(40, 40)));
        A04 = listAsList;
        A05 = Arrays.asList(new C4635MXj(8, Arrays.asList(40, 48)), new C4635MXj(12, Arrays.asList(40, 36, 40)), new C4635MXj(8, Arrays.asList(40, 40)));
        Iterator it = listAsList.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((C4635MXj) it.next()).A01.size();
        }
        A00 = size;
        1cf r1 = new 1cf();
        r1.A01 = false;
        r1.A00 = true;
        A01 = r1.A00();
    }

    public static final LayerDrawable A00(Drawable[] drawableArr, int i) {
        2pX r1 = new 2pX(2);
        r1.A02(drawableArr);
        GradientDrawable gradientDrawableA0A = Fv7.A0A();
        gradientDrawableA0A.setStroke(i, 436207616);
        ArrayList arrayList = r1.A00;
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[AbstractC1600L6t.A0A(gradientDrawableA0A, arrayList)]));
        Iterator it = new 1L5(0, drawableArr.length - 1).iterator();
        while (it.hasNext()) {
            layerDrawable.setLayerInset(18k.A06(it), i, i, i, i);
        }
        return layerDrawable;
    }
}
