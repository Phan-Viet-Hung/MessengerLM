package X;

import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;

/* JADX INFO: renamed from: X.Mbs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4801Mbs {
    public final InterfaceC6707NSb A00;
    public final ImagineMEmuParams A01;
    public final 0V3 A02;
    public final 0V3 A03;
    public final 0V3 A04;

    public C4801Mbs(InterfaceC6707NSb interfaceC6707NSb, ImagineMEmuParams imagineMEmuParams) {
        csz.A0o(imagineMEmuParams);
        this.A00 = interfaceC6707NSb;
        this.A01 = imagineMEmuParams;
        this.A04 = 0Uz.A01(C6558NMg.A02(this, 70));
        this.A02 = 0Uz.A01(C6558NMg.A02(this, 68));
        this.A03 = 0Uz.A01(C6558NMg.A02(this, 69));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4801Mbs) {
                C4801Mbs c4801Mbs = (C4801Mbs) obj;
                if (!this.A00.equals(c4801Mbs.A00) || !this.A01.equals(c4801Mbs.A01)) {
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
        return 18n.A0U(this.A01, ", params=", 001.A0t(this.A00, "MEmuOnboardingFeatureLevelGating(session="));
    }
}
