package X;

import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LqW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3280LqW extends 1NX {
    public int A00;
    public 1Rt A01;
    public List A02;

    public C3280LqW() {
        QJa qJa = QJa.A00;
        20X r1 = 1Rt.A02;
        this.A02 = qJa;
        this.A00 = 0;
        this.A01 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r22) throws 0S4 {
        csz.A0q(r22, 0);
        List list = this.A02;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = 0;
        02y[] r6 = {02y.A00(new 2CW(2t1.class), new 2t1())};
        2JS r15 = 2JS.A04;
        1Rt r10 = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            1Jx r1 = (1Jx) obj;
            if (i != 0) {
                2Ib r2 = Fv4.A0Y(r1, r22.A0D);
                r2.A1d(2J8.A08, this.A00);
                Fv4.A1L(r2, arrayListA0z);
            } else if (r1 != null) {
                arrayListA0z.add(r1);
            }
            i = i2;
        }
        return Fv3.A0Y(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r6);
    }
}
