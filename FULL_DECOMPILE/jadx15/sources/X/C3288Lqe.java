package X;

import android.widget.ImageView;

/* JADX INFO: renamed from: X.Lqe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3288Lqe extends 1NX {
    public final 7HS A00;
    public final Integer A01;
    public final 1Rt A02;

    public C3288Lqe(1Rt r1, 7HS r2, Integer num) {
        csz.A0n(r2);
        this.A00 = r2;
        this.A01 = num;
        this.A02 = r1;
    }

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        r5.A09(-1016752468, 0);
        try {
            return new C3678Lwy(AbstractC5189MiZ.A00(r5, C6570NMs.A00(r5, this, 163), new Object[]{this.A00, this.A01}), ImageView.ScaleType.CENTER_CROP, this.A02);
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
