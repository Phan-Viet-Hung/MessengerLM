package X;

import android.graphics.Path;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MU3 {
    public static final Path A00(float f, float f2, float f3) {
        Path pathA0G = AbstractC1600L6t.A0G();
        float f4 = (27.0f * f3) + f;
        float f5 = f2 + (14.2925f * f3);
        pathA0G.moveTo(f4, f5);
        float f6 = (31.5f * f3) + f2;
        pathA0G.cubicTo(f4, (19.3261f * f3) + f2, (24.5026f * f3) + f, (23.6718f * f3) + f2, (15.0f * f3) + f, f6);
        float f7 = (33.0f * f3) + f2;
        pathA0G.cubicTo((14.2f * f3) + f, f7, (12.8f * f3) + f, f7, f + (12.0f * f3), f6);
        float f8 = (0.0f * f3) + f;
        pathA0G.cubicTo((2.49691f * f3) + f, (23.7078f * f3) + f2, f8, (19.5354f * f3) + f2, f8, f5);
        float f9 = (6.67511f * f3) + f2;
        float f10 = (0.5f * f3) + f2;
        pathA0G.cubicTo(f8, f9, (6.04416f * f3) + f, f10, f + (13.5f * f3), f10);
        pathA0G.cubicTo(f + (f3 * 20.9558f), f10, f4, f9, f4, f5);
        pathA0G.close();
        return pathA0G;
    }
}
