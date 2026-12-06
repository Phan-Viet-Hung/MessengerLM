package X;

/* JADX INFO: renamed from: X.MNq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4389MNq {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4389MNq) {
                C4389MNq c4389MNq = (C4389MNq) obj;
                if (!csz.areEqual(this.A00, c4389MNq.A00) || !csz.areEqual(this.A01, c4389MNq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return 0SF.A0o("ConversationStarterArgument(key=", this.A00, ", value=<redacted>)");
    }
}
