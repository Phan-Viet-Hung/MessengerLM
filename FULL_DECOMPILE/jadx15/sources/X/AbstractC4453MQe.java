package X;

/* JADX INFO: renamed from: X.MQe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4453MQe {
    public static 2RE A00(6Va r6, NS1 ns1) {
        Integer num;
        if (ns1 instanceof C2526LeA) {
            num = 0Rv.A00;
        } else {
            if (!(ns1 instanceof 65v)) {
                throw new RuntimeException(002.A0N("Unrecognized theme config: ", 18k.A1D(ns1.getClass())));
            }
            num = 0Rv.A0C;
        }
        4MF r3 = 4MF.A00(4sq.A00((4MG) null, 0Rv.A00));
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return AbstractC1652L8t.A00(AbstractC5250Mkc.A03(ns1)).G1L(r6.tokens.A01);
        }
        if (iIntValue == 1) {
            return 8vR.A01.A0E(r6.tokens.A00, r3.A01);
        }
        return 1hP.A01(ns1 instanceof 65v ? ((65v) ns1).A00 : 1hW.A02).G1K(r6.tokens.A02);
    }
}
