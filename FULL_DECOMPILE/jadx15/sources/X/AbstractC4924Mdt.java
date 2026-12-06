package X;

import android.graphics.PointF;

/* JADX INFO: renamed from: X.Mdt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4924Mdt {
    public static final float A00(float f) {
        while (true) {
            float fA01 = ((float) 1KD.A01.A01(-0.2d, 0.2d)) + f;
            if (0.15f <= fA01 && fA01 <= 0.65f) {
                return fA01;
            }
        }
    }

    public static final PointF A01(PointF pointF) {
        while (true) {
            float f = pointF.x;
            1KD r8 = 1KD.A01;
            PointF pointF2 = new PointF(f + ((float) r8.A01(-0.3d, 0.3d)), pointF.y + ((float) r8.A01(-0.3d, 0.3d)));
            float f2 = pointF2.x;
            if (0.1f <= f2 && f2 <= 0.9f) {
                float f3 = pointF2.y;
                if (0.2f <= f3 && f3 <= 0.8f) {
                    return pointF2;
                }
            }
        }
    }
}
