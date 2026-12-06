package X;

/* JADX INFO: renamed from: X.Mkf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5253Mkf {
    public static final NS1 A00(65P r1) {
        csz.A0n(r1);
        Object objA0L = r1.BMg().A0L(NS1.class);
        if (objA0L != null) {
            return (NS1) objA0L;
        }
        throw 001.A0P();
    }

    public static InterfaceC7005Nba A01(65P r0) {
        return C5205Mjh.A00(A00(r0));
    }

    public static final Object A02(2Gk r3, NSW nsw) {
        csz.A0q(nsw, 1);
        NS1 ns1A00 = A00(r3);
        r3.A09(213583577, 0);
        try {
            return C6571NMt.A00(r3, ns1A00, nsw, new Object[]{nsw, ns1A00}, 75);
        } finally {
            r3.A07();
        }
    }

    public static boolean A03(65P r0) {
        return A00(r0).DwR();
    }
}
