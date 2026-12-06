package X;

import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Mz6 implements 655 {
    public final /* synthetic */ float A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ C3591LvY A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ 1xf A04;

    public Mz6(2Vu r1, C3591LvY c3591LvY, String str, 1xf r4, float f) {
        this.A04 = r4;
        this.A01 = r1;
        this.A03 = str;
        this.A02 = c3591LvY;
        this.A00 = f;
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        if (th instanceof CancellationException) {
            return;
        }
        C3591LvY.A03(th);
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Drawable drawable = (Drawable) obj;
        csz.A0n(drawable);
        if (this.A04.element) {
            return;
        }
        2Vu r5 = this.A01;
        String str = this.A03;
        C3591LvY c3591LvY = this.A02;
        float f = this.A00;
        4q7 r1 = new 4q7(drawable);
        r1.A04(0Rv.A01);
        r1.Fmw(f);
        r5.A02(02y.A00(str, r1));
        C5326MmW c5326MmW = c3591LvY.A05;
        if (c5326MmW != null) {
            c5326MmW.A09();
        }
    }
}
