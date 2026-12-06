package X;

/* JADX INFO: renamed from: X.Mzd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6029Mzd implements NR0 {
    public 1Jx A00;
    public Object A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6029Mzd) {
                C6029Mzd c6029Mzd = (C6029Mzd) obj;
                if (!csz.areEqual(this.A00, c6029Mzd.A00) || !csz.areEqual(this.A01, c6029Mzd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 002.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", id=", 001.A0t(this.A00, "Child(component="));
    }
}
