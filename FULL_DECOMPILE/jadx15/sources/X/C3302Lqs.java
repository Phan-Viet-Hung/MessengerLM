package X;

/* JADX INFO: renamed from: X.Lqs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3302Lqs extends 1NX {
    public static final 2Qp A03;
    public static final 2Qp A04;
    public 1Rt A00;
    public String A01;
    public boolean A02;

    static {
        2Qr r3 = new 2Qr(2Qp.A0i);
        r3.A0W = true;
        r3.A0I = new 5ff(1, false);
        2Qp r0 = AbstractC1601L6u.A0L(2Qt.A05, r3);
        A04 = r0;
        2Qr r1 = new 2Qr(r0);
        r1.A0I = 5ff.A02;
        A03 = Fv3.A0I(r1);
    }

    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        String str = this.A01;
        if (str == null || str.length() <= 0) {
            return new 2IP(this.A00, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        }
        Fqo fqoA04 = 8f3.A04(str, (java.util.Map) null);
        8f2 r1 = Fv3.A0G(r12);
        r1.A27(fqoA04);
        r1.A26(this.A02 ? A04 : A03);
        r1.A28("GadgetPetSprite");
        2Ii.A00(r1, this.A00);
        return Fv5.A0C(r1);
    }
}
