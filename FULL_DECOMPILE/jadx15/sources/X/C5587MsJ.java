package X;

import android.view.View;

/* JADX INFO: renamed from: X.MsJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5587MsJ implements Yak {
    public int A00;
    public int A01;

    public int Ceh(View view, int i) {
        csz.A0n(view);
        int measuredHeight = view.getMeasuredHeight();
        int i2 = this.A00;
        return measuredHeight < i2 ? view.getMeasuredHeight() : (int) Math.min(i2, i - this.A01);
    }
}
