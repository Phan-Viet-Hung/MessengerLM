package X;

/* JADX INFO: renamed from: X.N7d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6225N7d implements InterfaceC6700NRu {
    public int A00;
    public C4768MbL A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6225N7d) {
                C6225N7d c6225N7d = (C6225N7d) obj;
                if (this.A00 != c6225N7d.A00 || !csz.areEqual(this.A01, c6225N7d.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", suggestion=", 001.A0s(this.A00, "Populated(index="));
    }
}
