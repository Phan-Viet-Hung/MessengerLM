package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6173N5d implements InterfaceC7007Nbc {
    public C4380MNh A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "local_media";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return true;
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
            if (obj instanceof C6173N5d) {
                C6173N5d c6173N5d = (C6173N5d) obj;
                if (!csz.areEqual(this.A02, c6173N5d.A02) || !csz.areEqual(this.A01, c6173N5d.A01) || !csz.areEqual(this.A03, c6173N5d.A03) || !csz.areEqual(this.A00, c6173N5d.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A03, 002.A06(this.A01, 18k.A0A(this.A02))) + 002.A04(this.A00);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        String str3 = this.A03;
        C4380MNh c4380MNh = this.A00;
        StringBuilder sbA0w = 001.A0w("LocalMediaSectionContent(localIdentifier=", str);
        sbA0w.append(", deviceId=");
        sbA0w.append(str2);
        sbA0w.append(", mediaType=");
        sbA0w.append(str3);
        return 18n.A0U(c4380MNh, ", cta=", sbA0w);
    }
}
