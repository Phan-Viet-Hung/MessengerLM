package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOO {
    public EnumC4101MBv A00;
    public String A01;
    public Yod A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOO) {
                MOO moo = (MOO) obj;
                if (!csz.areEqual(this.A01, moo.A01) || this.A00 != moo.A00 || !this.A02.equals(moo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A00, 18k.A0A(this.A01)));
    }

    public String toString() {
        String str = this.A01;
        EnumC4101MBv enumC4101MBv = this.A00;
        Yod yod = this.A02;
        StringBuilder sbA0w = 001.A0w("StepParams(title=", str);
        sbA0w.append(", state=");
        sbA0w.append(enumC4101MBv);
        return 18n.A0U(yod, ", actions=", sbA0w);
    }
}
