package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP0 {
    public ImageAspectRatio A00;
    public NRY A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP0) {
                MP0 mp0 = (MP0) obj;
                if (!csz.areEqual(this.A01, mp0.A01) || this.A00 != mp0.A00 || !csz.areEqual(this.A02, mp0.A02) || this.A03 != mp0.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A06(this.A02, 002.A05(this.A00, 18k.A07(this.A01))));
    }

    public String toString() {
        NRY nry = this.A01;
        ImageAspectRatio imageAspectRatio = this.A00;
        String str = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0t = 001.A0t(nry, "ImagineLandingPageUiState(suggestions=");
        AbstractC1604L6x.A1K(sbA0t, imageAspectRatio);
        sbA0t.append(", promptBarPlaceholder=");
        sbA0t.append(str);
        return 7Bt.A0w(", alwaysShowPromptBarGenerateButton=", sbA0t, z);
    }
}
