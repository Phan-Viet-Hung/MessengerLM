package X;

/* JADX INFO: renamed from: X.M4y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3933M4y extends AbstractC4266MIp {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3933M4y) {
                C3933M4y c3933M4y = (C3933M4y) obj;
                if (!csz.areEqual(this.A00, c3933M4y.A00) || !csz.areEqual(this.A01, c3933M4y.A01)) {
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
        return AbstractC1600L6t.A12("MEmuOnboarding(prompt=", this.A00, ", trigger=", this.A01);
    }
}
