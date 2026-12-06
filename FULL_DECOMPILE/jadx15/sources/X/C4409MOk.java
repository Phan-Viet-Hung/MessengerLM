package X;

/* JADX INFO: renamed from: X.MOk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4409MOk {
    public int A00;
    public int A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4409MOk) {
                C4409MOk c4409MOk = (C4409MOk) obj;
                if (!csz.areEqual(this.A03, c4409MOk.A03) || this.A01 != c4409MOk.A01 || !csz.areEqual(this.A02, c4409MOk.A02) || this.A00 != c4409MOk.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A0A(this.A03) + this.A01) * 31) + 18o.A03(this.A02)) * 31) + this.A00;
    }

    public String toString() {
        String str = this.A03;
        int i = this.A01;
        String str2 = this.A02;
        int i2 = this.A00;
        StringBuilder sbA0w = 001.A0w("ArenaFoaPickOutcome(label=", str);
        sbA0w.append(", probabilityBps=");
        sbA0w.append(i);
        AbstractC1604L6x.A1O(sbA0w, str2);
        return AbstractC1604L6x.A0j(", color=", sbA0w, i2);
    }
}
