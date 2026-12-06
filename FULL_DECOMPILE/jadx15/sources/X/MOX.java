package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOX {
    public C5168Mi7 A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOX) {
                MOX mox = (MOX) obj;
                if (!csz.areEqual(this.A02, mox.A02) || !csz.areEqual(this.A00, mox.A00) || !csz.areEqual(this.A01, mox.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A00, 18k.A0A(this.A02)) + 18o.A03(this.A01);
    }

    public String toString() {
        String str = this.A02;
        C5168Mi7 c5168Mi7 = this.A00;
        String str2 = this.A01;
        StringBuilder sbA0w = 001.A0w("StackParams(screenName=", str);
        sbA0w.append(", bottomSheetParams=");
        sbA0w.append(c5168Mi7);
        return 4HX.A0l(", fromScreenName=", str2, sbA0w);
    }
}
