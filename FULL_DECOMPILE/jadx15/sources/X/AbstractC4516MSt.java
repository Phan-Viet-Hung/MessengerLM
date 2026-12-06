package X;

/* JADX INFO: renamed from: X.MSt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4516MSt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final int A00(2Gk r3, MQA mqa) throws 0Up {
        float f;
        csz.A0n(r3);
        csz.A0o(mqa);
        2RE r2 = AbstractC1602L6v.A0x(r3.A0D).G1M(mqa.A0A);
        2RC r1 = r2.A02;
        if (r1 instanceof 2RC) {
            f = r1.A00;
        } else {
            if (!(r1 instanceof C1662L9d)) {
                throw 18k.A1A();
            }
            f = r2.A00 * ((C1662L9d) r1).A00;
        }
        return r3.Fzs(2J6.A0b(f)) * mqa.A04;
    }
}
