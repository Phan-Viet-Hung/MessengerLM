package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M77 extends MJ2 {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M77) {
                M77 m77 = (M77) obj;
                if (!csz.areEqual(this.A00, m77.A00) || !csz.areEqual(this.A01, m77.A01)) {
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
        return AbstractC1600L6t.A12("Success(prompt=", this.A00, ", response=", this.A01);
    }
}
