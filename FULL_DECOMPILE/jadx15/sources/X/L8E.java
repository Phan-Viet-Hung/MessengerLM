package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.ShapeDrawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8E extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public PointF A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public PointF A01;

    @Comparable(type = TonePalette.NEUTRAL_VARIANT)
    @Prop(resType = iHq.A09)
    public int[] A02;

    public L8E() {
        super("LinearGradient");
    }

    public static L8F A04(1PS r2) {
        return new L8F(new L8E(), r2);
    }

    public void A0s(1PS r6, 1Oh r7, Object obj) {
        ShapeDrawable shapeDrawable = (ShapeDrawable) obj;
        int[] iArr = this.A02;
        PointF pointF = this.A01;
        PointF pointF2 = this.A00;
        csz.A0o(shapeDrawable);
        csz.A0f(iArr);
        if (pointF == null) {
            pointF = new PointF(0.0f, 0.0f);
        }
        if (pointF2 == null) {
            pointF2 = new PointF(0.0f, 1.0f);
        }
        shapeDrawable.setShaderFactory(new L8G(pointF, pointF2, iArr));
    }

    public 2Gc getMountType() {
        return 2Gc.A01;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                L8E l8e = (L8E) r5;
                if (Arrays.equals(this.A02, l8e.A02)) {
                    PointF pointF = this.A00;
                    PointF pointF2 = l8e.A00;
                    if (pointF != null) {
                        if (pointF.equals(pointF2)) {
                        }
                    } else if (pointF2 != null) {
                        return false;
                    }
                    if (Arrays.equals((float[]) null, (float[]) null)) {
                        PointF pointF3 = this.A01;
                        PointF pointF4 = l8e.A01;
                        if (pointF3 != null) {
                            if (!pointF3.equals(pointF4)) {
                                return false;
                            }
                        } else if (pointF4 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean isPureRender() {
        return true;
    }

    public Object onCreateMountContent(Context context) {
        return new L8H();
    }
}
