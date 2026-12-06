package X;

import androidx.lifecycle.AndroidViewModel;
import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCn extends AndroidViewModel {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public File A05;
    public 5zU A06;
    public 5Jf A07;
    public Fuj A08;
    public Yoq A09;
    public Fuk A0A;
    public boolean A0B;

    public static final void A00(LCn lCn) {
        Object value;
        C4810Mc2 c4810Mc2;
        long j;
        long j2 = lCn.A04;
        boolean z = false;
        boolean zA0p = 002.A0p((j2 > lCn.A00 ? 1 : (j2 == lCn.A00 ? 0 : -1)));
        if (j2 < lCn.A01 && !lCn.A0B) {
            z = true;
            lCn.A0B = true;
        }
        if (zA0p || z) {
            Yoq yoq = lCn.A09;
            do {
                value = yoq.getValue();
                c4810Mc2 = (C4810Mc2) value;
                j = lCn.A01;
            } while (!yoq.AYl(value, C4810Mc2.A00(c4810Mc2.A04, c4810Mc2.A01, c4810Mc2.A00, c4810Mc2.A02, j, c4810Mc2.A05)));
            long j3 = lCn.A01;
            if (j3 < lCn.A00) {
                lCn.A01 = j3 + 1;
            }
        }
    }

    public final void A01() {
        Object value;
        C4810Mc2 c4810Mc2;
        Yoq yoq = this.A09;
        do {
            value = yoq.getValue();
            c4810Mc2 = (C4810Mc2) value;
        } while (!yoq.AYl(value, C4810Mc2.A00(c4810Mc2.A04, c4810Mc2.A01, c4810Mc2.A00, c4810Mc2.A02, 0L, c4810Mc2.A05)));
    }

    public void onCleared() {
        5Jf r1 = this.A07;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A07 = null;
        this.A05 = null;
    }
}
