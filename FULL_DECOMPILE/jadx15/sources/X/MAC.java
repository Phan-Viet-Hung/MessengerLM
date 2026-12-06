package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MAC extends MJM {
    public Boolean A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MAC) {
                MAC mac = (MAC) obj;
                if (!csz.areEqual(this.A00, mac.A00) || this.A01 != mac.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 002.A04(this.A00) * 31);
    }

    public String toString() {
        Boolean bool = this.A00;
        return 7Bt.A0w(", voiceSelectorShown=", 001.A0t(bool, "Completed(microphonePermissionGranted="), this.A01);
    }
}
