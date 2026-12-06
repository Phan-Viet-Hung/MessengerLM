package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0X implements NR7 {
    public InterfaceC6707NSb A00;
    public MQI A01;

    public static MQI A00(AbstractC1735LCe abstractC1735LCe) {
        return ((N0U) abstractC1735LCe.A0D()).A01.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N0X) {
                N0X n0x = (N0X) obj;
                if (!this.A00.equals(n0x.A00) || !this.A01.equals(n0x.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", params=", 001.A0t(this.A00, "VoiceCardArgs(foaUserSession="));
    }
}
