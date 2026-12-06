package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N61 implements InterfaceC7007Nbc {
    public final N6B A00;
    public final N6B A01;
    public final boolean A02;

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public N61(N6B n6b, N6B n6b2) {
        boolean z;
        this.A00 = n6b;
        this.A01 = n6b2;
        if (n6b.A01) {
            z = true;
        } else {
            z = false;
            if (n6b2 != null && n6b2.A01) {
                z = true;
            }
        }
        this.A02 = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "thinking_step";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A02;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N61) {
                N61 n61 = (N61) obj;
                if (!this.A00.equals(n61.A00) || !csz.areEqual(this.A01, n61.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 002.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", subtext=", 001.A0t(this.A00, "ThinkingStepSectionContent(header="));
    }
}
