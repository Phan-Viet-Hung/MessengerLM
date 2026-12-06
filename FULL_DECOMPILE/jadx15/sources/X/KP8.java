package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP8 implements InterfaceC0688Ko1 {
    public final AF4 A00;
    public final JGK A01;

    public KP8(AF4 af4, JGK jgk) {
        2nh.A06(af4, "listItem");
        this.A00 = af4;
        this.A01 = jgk;
    }

    @Override // X.InterfaceC0688Ko1
    public JGK DTa() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KP8) {
                KP8 kp8 = (KP8) obj;
                if (!this.A00.equals(kp8.A00) || this.A01 != kp8.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2nh.A03(this.A00);
        return (iA03 * 31) + 18o.A02(this.A01);
    }
}
