package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MuY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5726MuY implements 65P {
    public 1PS A00;
    public 8em A01;
    public List A02;

    public final void A00(1Jx r4, Object obj) {
        List list = this.A02;
        C6029Mzd c6029Mzd = new C6029Mzd();
        c6029Mzd.A00 = r4;
        c6029Mzd.A01 = obj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c6029Mzd);
    }

    public 1PS BMg() {
        return this.A00;
    }

    public /* bridge */ 1PW Ctt() {
        return this.A00.A0E;
    }

    public /* bridge */ int Fzs(long j) {
        return AbstractC1602L6v.A0B(this.A00, j);
    }
}
