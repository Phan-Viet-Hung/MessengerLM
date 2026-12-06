package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;

/* JADX INFO: renamed from: X.Mc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4809Mc1 {
    public ImageAspectRatio A00;
    public NRW A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public static C4809Mc1 A00(ImageAspectRatio imageAspectRatio, NRW nrw, String str, String str2, boolean z) {
        C4809Mc1 c4809Mc1 = new C4809Mc1();
        c4809Mc1.A01 = nrw;
        c4809Mc1.A00 = imageAspectRatio;
        c4809Mc1.A02 = str;
        c4809Mc1.A03 = str2;
        c4809Mc1.A04 = z;
        return c4809Mc1;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4809Mc1) {
                C4809Mc1 c4809Mc1 = (C4809Mc1) obj;
                if (!csz.areEqual(this.A01, c4809Mc1.A01) || this.A00 != c4809Mc1.A00 || !csz.areEqual(this.A02, c4809Mc1.A02) || !csz.areEqual(this.A03, c4809Mc1.A03) || this.A04 != c4809Mc1.A04 || this.A05 != c4809Mc1.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, 2n6.A03(this.A04, 002.A06(this.A03, 002.A06(this.A02, 002.A05(this.A00, 18k.A07(this.A01))))));
    }

    public String toString() {
        NRW nrw = this.A01;
        ImageAspectRatio imageAspectRatio = this.A00;
        String str = this.A02;
        String str2 = this.A03;
        boolean z = this.A04;
        boolean z2 = this.A05;
        StringBuilder sbA0t = 001.A0t(nrw, "CanvasIcebreakerUiState(suggestions=");
        AbstractC1604L6x.A1K(sbA0t, imageAspectRatio);
        sbA0t.append(", promptBarPlaceholder=");
        sbA0t.append(str);
        sbA0t.append(", promptBarText=");
        sbA0t.append(str2);
        sbA0t.append(", alwaysShowPromptBarGenerateButton=");
        sbA0t.append(z);
        return 7Bt.A0w(", isUpsellBannerVisible=", sbA0t, z2);
    }
}
