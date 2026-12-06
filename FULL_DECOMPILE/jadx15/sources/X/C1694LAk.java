package X;

import android.graphics.drawable.ShapeDrawable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: X.LAk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1694LAk extends ShapeDrawable implements 66x {
    public float A00;
    public int A01;
    public Integer A02;
    public boolean A03;
    public static final float[] A05 = {0.0f, 0.1179f, 0.2138f, 0.2912f, 0.3534f, 0.4037f, 0.4456f, 0.4824f, 0.5176f, 0.5544f, 0.5963f, 0.6466f, 0.7088f, 0.7862f, 0.8821f, 1.0f};
    public static final List A04 = Arrays.asList(ANR.A0i(), Float.valueOf(0.00838519f), Float.valueOf(0.0324148f), Float.valueOf(0.0704f), Float.valueOf(0.120652f), Float.valueOf(0.181481f), Float.valueOf(0.2512f), Float.valueOf(0.328119f), Float.valueOf(0.410548f), Float.valueOf(0.4968f), Float.valueOf(0.585185f), Float.valueOf(0.674015f), Float.valueOf(0.7616f), Float.valueOf(0.846252f), Float.valueOf(0.926281f), 7Bs.A0d());

    /* JADX INFO: renamed from: Dxr, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(66x r4) {
        csz.A0q(r4, 0);
        if (!(r4 instanceof C1694LAk)) {
            return false;
        }
        C1694LAk c1694LAk = (C1694LAk) r4;
        return this.A02 == c1694LAk.A02 && this.A00 == c1694LAk.A00 && this.A01 == c1694LAk.A01 && this.A03 == c1694LAk.A03;
    }
}
