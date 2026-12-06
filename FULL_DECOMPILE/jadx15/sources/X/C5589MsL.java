package X;

import android.view.View;

/* JADX INFO: renamed from: X.MsL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5589MsL implements Yak {
    public int A00;
    public Yak A01;

    public int Ceh(View view, int i) {
        csz.A0n(view);
        return Math.min(i - this.A00, this.A01.Ceh(view, i));
    }
}
