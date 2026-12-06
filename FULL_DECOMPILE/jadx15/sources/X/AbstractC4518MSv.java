package X;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;

/* JADX INFO: renamed from: X.MSv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4518MSv {
    public static final ShapeDrawable A00(int i) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        float[] fArr = new float[8];
        int i2 = 0;
        do {
            fArr[i2] = 999.0f;
            i2++;
        } while (i2 < 8);
        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        AbstractC1600L6t.A1M(shapeDrawable, i);
        return shapeDrawable;
    }
}
