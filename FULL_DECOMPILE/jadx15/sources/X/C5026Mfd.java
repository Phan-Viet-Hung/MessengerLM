package X;

import android.content.res.Resources;

/* JADX INFO: renamed from: X.Mfd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5026Mfd {
    public int A00;
    public int A01;
    public static final 1L5 A03 = new 1L5(12, 32);
    public static final 1L5 A02 = new 1L5(720, 980);

    public C5026Mfd(Resources resources) {
        int iA03 = 4al.A03(resources, resources.getDisplayMetrics().heightPixels);
        if (iA03 < 720) {
            iA03 = 720;
        } else if (iA03 > 980) {
            iA03 = 980;
        }
        1L5 r2 = A02;
        1L5 r1 = A03;
        int i = ((5lX) r2).A01;
        int i2 = ((5lX) r2).A00;
        float f = i - i2;
        int i3 = ((5lX) r1).A01;
        int i4 = ((5lX) r1).A00;
        int iA02 = 4al.A02(resources, i4 + ((int) ((iA03 - i2) / (f / (i3 - i4)))));
        this.A01 = iA02;
        this.A00 = iA02 * 2;
    }
}
