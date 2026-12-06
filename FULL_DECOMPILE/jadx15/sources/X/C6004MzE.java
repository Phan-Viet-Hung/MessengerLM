package X;

/* JADX INFO: renamed from: X.MzE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6004MzE implements InterfaceC6676NQw {
    public Long A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6004MzE) {
                C6004MzE c6004MzE = (C6004MzE) obj;
                if (!csz.areEqual(this.A00, c6004MzE.A00) || !csz.areEqual(this.A01, c6004MzE.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 4HX.A0l(", shareMessageId=", this.A01, 001.A0t(this.A00, "Messenger(threadFbId="));
    }
}
