package X;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEX implements InterfaceC6732NTa {
    public Uri A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public List A05;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "artifact_confirmation";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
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
            if (obj instanceof NEX) {
                NEX nex = (NEX) obj;
                if (!csz.areEqual(this.A01, nex.A01) || !csz.areEqual(this.A03, nex.A03) || !csz.areEqual(this.A02, nex.A02) || !csz.areEqual(this.A04, nex.A04) || !csz.areEqual(this.A00, nex.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A04, (002.A06(this.A03, 18o.A03(this.A01) * 31) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A03;
        String str3 = this.A02;
        List list = this.A04;
        Uri uri = this.A00;
        StringBuilder sbA0v = 001.A0v("ArtifactConfirmationSectionContent(headerTitle=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        AbstractC1604L6x.A1Q(sbA0v, str3);
        sbA0v.append(", ctas=");
        sbA0v.append(list);
        return 18n.A0U(uri, ", headerImageUri=", sbA0v);
    }
}
