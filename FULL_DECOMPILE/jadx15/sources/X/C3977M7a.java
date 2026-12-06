package X;

/* JADX INFO: renamed from: X.M7a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3977M7a extends AbstractC4347MLs {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3977M7a) {
                C3977M7a c3977M7a = (C3977M7a) obj;
                if (!csz.areEqual(this.A02, c3977M7a.A02) || !csz.areEqual(this.A01, c3977M7a.A01) || !csz.areEqual(this.A00, c3977M7a.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 002.A06(this.A01, 18k.A0A(this.A02)));
    }

    public String toString() {
        return 0SF.A1E("IGCoachSuggestedPromptEntity(text=", this.A02, ", prompt=", this.A01, ", key=", this.A00, ")");
    }
}
