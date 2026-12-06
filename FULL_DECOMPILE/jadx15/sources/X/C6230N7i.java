package X;

/* JADX INFO: renamed from: X.N7i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6230N7i implements InterfaceC6719NSn {
    public MBD A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // X.InterfaceC6719NSn
    public String DFP() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6230N7i) {
                C6230N7i c6230N7i = (C6230N7i) obj;
                if (!csz.areEqual(this.A03, c6230N7i.A03) || !csz.areEqual(this.A01, c6230N7i.A01) || !csz.areEqual(this.A02, c6230N7i.A02) || this.A00 != c6230N7i.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, (((18k.A0A(this.A03) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A01;
        String str3 = this.A02;
        MBD mbd = this.A00;
        StringBuilder sbA0w = 001.A0w("SuggestedPrompt(text=", str);
        AbstractC1604L6x.A16(", pillType=", str2, str3, sbA0w);
        return 18n.A0U(mbd, ", suggestedPromptType=", sbA0w);
    }
}
