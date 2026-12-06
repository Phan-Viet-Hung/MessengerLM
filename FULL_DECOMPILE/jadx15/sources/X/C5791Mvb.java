package X;

import android.view.View;

/* JADX INFO: renamed from: X.Mvb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5791Mvb implements Q9h {
    public long A00;
    public long A01;
    public 19I A02;
    public Q9h A03;

    public void onClick(View view) {
        csz.A0n(view);
        long jA01 = 19I.A01(this.A02);
        long j = this.A00;
        if (j == -1 || jA01 - j >= this.A01) {
            this.A00 = jA01;
            this.A03.onClick(view);
        }
    }
}
