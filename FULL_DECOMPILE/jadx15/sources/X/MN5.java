package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MN5 {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MN5) {
                MN5 mn5 = (MN5) obj;
                if (!csz.areEqual(this.A01, mn5.A01) || this.A00 != mn5.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A01) + this.A00;
    }

    public String toString() {
        return 0SF.A0K(this.A00, "Key(agsl=", this.A01, ", passes=", ")");
    }
}
