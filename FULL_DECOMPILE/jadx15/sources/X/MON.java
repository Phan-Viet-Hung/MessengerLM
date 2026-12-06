package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MON {
    public EnumC4101MBv A00;
    public String A01;
    public Yod A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MON) {
                MON mon = (MON) obj;
                if (!csz.areEqual(this.A01, mon.A01) || !csz.areEqual(this.A02, mon.A02) || this.A00 != mon.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A00, 002.A05(this.A02, 18k.A0A(this.A01)));
    }

    public String toString() {
        String str = this.A01;
        Yod yod = this.A02;
        EnumC4101MBv enumC4101MBv = this.A00;
        StringBuilder sbA0w = 001.A0w("ActionParams(action=", str);
        sbA0w.append(", sources=");
        sbA0w.append(yod);
        sbA0w.append(", state=");
        sbA0w.append(enumC4101MBv);
        sbA0w.append(", actionType=");
        return AbstractC1602L6v.A16("null", sbA0w);
    }
}
