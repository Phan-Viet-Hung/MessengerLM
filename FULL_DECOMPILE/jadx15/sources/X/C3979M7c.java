package X;

/* JADX INFO: renamed from: X.M7c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3979M7c extends AbstractC4347MLs {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3979M7c) {
                C3979M7c c3979M7c = (C3979M7c) obj;
                if (!csz.areEqual(this.A00, c3979M7c.A00) || !csz.areEqual(this.A02, c3979M7c.A02) || !csz.areEqual(this.A03, c3979M7c.A03) || !csz.areEqual(this.A01, c3979M7c.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A03, 002.A06(this.A02, 18k.A0A(this.A00))));
    }

    public String toString() {
        return 0SF.A1H("TopicLinkEntity(entity=", this.A00, ", prompt=", this.A02, ", promptId=", this.A03, ", key=", this.A01, ")");
    }
}
