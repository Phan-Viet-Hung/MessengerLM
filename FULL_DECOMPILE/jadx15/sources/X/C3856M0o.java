package X;

/* JADX INFO: renamed from: X.M0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3856M0o extends MIQ {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3856M0o) {
                C3856M0o c3856M0o = (C3856M0o) obj;
                if (!csz.areEqual(this.A01, c3856M0o.A01) || !csz.areEqual(this.A00, c3856M0o.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 18k.A0A(this.A01));
    }
}
