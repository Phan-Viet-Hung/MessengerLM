package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2U implements NRK {
    public int A00;
    public ImagineGeneratedMedia A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2U) {
                N2U n2u = (N2U) obj;
                if (!csz.areEqual(this.A01, n2u.A01) || this.A02 != n2u.A02 || this.A00 != n2u.A00 || this.A03 != n2u.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (2n6.A03(this.A02, 18k.A07(this.A01)) + this.A00) * 31);
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A01;
        boolean z = this.A02;
        int i = this.A00;
        boolean z2 = this.A03;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "Select(selectedImage=");
        sbA0t.append(", isEdited=");
        sbA0t.append(z);
        AbstractC1603L6w.A1U(sbA0t, i);
        return 7Bt.A0w(", isRegenerated=", sbA0t, z2);
    }
}
