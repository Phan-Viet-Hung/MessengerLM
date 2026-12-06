package X;

/* JADX INFO: renamed from: X.Mcy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4867Mcy {
    public static final float A00(Float f, float f2, float f3) {
        if (f == null || csz.A16(f, 0.0f)) {
            return f2;
        }
        float fFloatValue = f.floatValue();
        return f3 >= fFloatValue ? (f2 / f3) * fFloatValue : f2;
    }

    public static final float A01(Float f, float f2, float f3) {
        if (f == null || csz.A16(f, 0.0f)) {
            return f2;
        }
        float fFloatValue = f.floatValue();
        return f3 >= fFloatValue ? (f2 / f3) * fFloatValue : f2;
    }
}
