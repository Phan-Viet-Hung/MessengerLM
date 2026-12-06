package X;

/* JADX INFO: renamed from: X.MNt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4392MNt {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4392MNt) {
                C4392MNt c4392MNt = (C4392MNt) obj;
                if (!csz.areEqual(this.A00, c4392MNt.A00) || !csz.areEqual(this.A01, c4392MNt.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A00) + 18o.A03(this.A01);
    }

    public String toString() {
        return AbstractC1600L6t.A12("PendingToolCall(toolCallId=", this.A00, ", toolName=", this.A01);
    }
}
