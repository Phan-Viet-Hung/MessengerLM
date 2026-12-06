package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;

/* JADX INFO: renamed from: X.MPr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4442MPr {
    public ImageAspectRatio A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public boolean A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4442MPr) {
                C4442MPr c4442MPr = (C4442MPr) obj;
                if (!csz.areEqual(this.A03, c4442MPr.A03) || !csz.areEqual(this.A02, c4442MPr.A02) || !csz.areEqual(this.A04, c4442MPr.A04) || this.A00 != c4442MPr.A00 || !csz.areEqual(this.A01, c4442MPr.A01) || this.A05 != c4442MPr.A05 || this.A06 != c4442MPr.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, 2n6.A03(this.A05, 002.A06(this.A01, 002.A05(this.A00, 002.A05(this.A04, 002.A06(this.A02, 18k.A0A(this.A03)))))));
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A02;
        List list = this.A04;
        ImageAspectRatio imageAspectRatio = this.A00;
        String str3 = this.A01;
        boolean z = this.A05;
        boolean z2 = this.A06;
        StringBuilder sbA0w = 001.A0w("ImagineTopicalResultsUiState(title=", str);
        AbstractC1604L6x.A1Q(sbA0w, str2);
        sbA0w.append(", images=");
        sbA0w.append(list);
        AbstractC1604L6x.A1K(sbA0w, imageAspectRatio);
        sbA0w.append(", promptBarPlaceholderText=");
        sbA0w.append(str3);
        sbA0w.append(", alwaysShowPromptBarGenerateButton=");
        sbA0w.append(z);
        return 7Bt.A0w(", showLongPressTooltip=", sbA0w, z2);
    }
}
