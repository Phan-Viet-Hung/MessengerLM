package X;

import android.content.Context;
import android.util.LruCache;

/* JADX INFO: renamed from: X.Mea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4966Mea {
    public static final LruCache A00 = new LruCache(100);

    public static final 9A6 A00(1PS r10, float[] fArr) {
        9A6 r6 = Fv3.A0Z();
        Context context = r10.A0B;
        float fA00 = 0AL.A00(context, fArr[0]);
        float fA01 = 0AL.A00(context, fArr[1]);
        AbstractC1603L6w.A10(r6, new float[]{fA00, fA00, fA01, fA01, 0.0f, 0.0f, 0.0f, 0.0f}, 0AL.A00(context, fArr[2]), 0AL.A00(context, fArr[3]));
        return r6;
    }
}
