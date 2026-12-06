package X;

import androidx.lifecycle.LiveData;

/* JADX INFO: renamed from: X.LiW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2784LiW extends 1NX {
    public LiveData A00;
    public 1Jx A01;
    public 1Jx A02;

    public 1Jx render(2Gk r4) {
        csz.A0q(r4, 0);
        r4.A09(983400551, 0);
        try {
            2Vu r2 = Fv5.A0H(r4, L7G.A03(this, 57));
            r4.A09(983400552, 0);
            C1664L9f.A04(r4, r2, this, new Object[]{this.A00}, 90);
            r4.A07();
            return Fv7.A1b(r2) ? this.A01 : this.A02;
        } catch (Throwable th) {
            r4.A07();
            throw th;
        }
    }
}
