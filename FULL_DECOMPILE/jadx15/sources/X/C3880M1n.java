package X;

/* JADX INFO: renamed from: X.M1n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3880M1n extends MIW {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3880M1n) {
                C3880M1n c3880M1n = (C3880M1n) obj;
                if (!csz.areEqual(this.A02, c3880M1n.A02) || !csz.areEqual(this.A00, c3880M1n.A00) || !csz.areEqual(this.A01, c3880M1n.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A00, 18k.A0A(this.A02)));
    }
}
