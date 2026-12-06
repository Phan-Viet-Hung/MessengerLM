package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6172N5c implements InterfaceC7007Nbc {
    public String A00;
    public String A01;
    public List A02;
    public boolean A03;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return this.A00;
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A03;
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
            if (obj instanceof C6172N5c) {
                C6172N5c c6172N5c = (C6172N5c) obj;
                if (!csz.areEqual(this.A01, c6172N5c.A01) || !csz.areEqual(this.A02, c6172N5c.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 18o.A03(this.A01) * 31);
    }

    public String toString() {
        return 18n.A0U(this.A02, ", items=", 001.A0w("SelectableTextSectionContent(title=", this.A01));
    }
}
