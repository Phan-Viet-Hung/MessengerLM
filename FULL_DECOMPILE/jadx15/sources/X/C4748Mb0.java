package X;

/* JADX INFO: renamed from: X.Mb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4748Mb0 {
    public final NSX A00;
    public final String A01;

    public C4748Mb0(NSX nsx, String str) {
        this.A00 = nsx;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4748Mb0) {
                C4748Mb0 c4748Mb0 = (C4748Mb0) obj;
                if (!this.A00.equals(c4748Mb0.A00) || !csz.areEqual(this.A01, c4748Mb0.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 18o.A03(this.A01);
    }

    public String toString() {
        return 4HX.A0l(", message=", this.A01, 001.A0t(this.A00, "NavigationError(code="));
    }
}
