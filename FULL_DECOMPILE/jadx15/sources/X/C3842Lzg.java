package X;

/* JADX INFO: renamed from: X.Lzg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3842Lzg extends MIL {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3842Lzg) {
                C3842Lzg c3842Lzg = (C3842Lzg) obj;
                if (!csz.areEqual(this.A00, c3842Lzg.A00) || !csz.areEqual(this.A01, c3842Lzg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }
}
