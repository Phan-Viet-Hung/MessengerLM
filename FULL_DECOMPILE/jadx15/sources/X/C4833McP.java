package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.McP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4833McP {
    public final int A00;
    public final ImageAspectRatio A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C4833McP(ImageAspectRatio imageAspectRatio, String str, String str2, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        Boolean bool;
        boolean z7;
        csz.A0k(str2);
        this.A04 = list;
        this.A00 = i;
        this.A01 = imageAspectRatio;
        this.A06 = z;
        this.A09 = z2;
        this.A08 = z3;
        this.A03 = str;
        this.A02 = str2;
        this.A05 = z4;
        this.A0A = z5;
        boolean z8 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z6 = false;
                    break;
                } else if (AbstractC1600L6t.A0g(it).A02 == 0Rv.A00) {
                    z6 = true;
                    break;
                }
            }
        } else {
            z6 = false;
            break;
        }
        List list2 = this.A04;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z7 = true;
                    break;
                }
                ImagineGeneratedMedia imagineGeneratedMedia = AbstractC1600L6t.A0g(it2).A01;
                if (imagineGeneratedMedia != null && (bool = imagineGeneratedMedia.A05) != null && !bool.booleanValue()) {
                    z7 = false;
                    break;
                }
            }
        } else {
            z7 = true;
            break;
        }
        if (!z6 && z7) {
            z8 = true;
        }
        this.A07 = z8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4833McP) {
                C4833McP c4833McP = (C4833McP) obj;
                if (!this.A04.equals(c4833McP.A04) || this.A00 != c4833McP.A00 || this.A01 != c4833McP.A01 || this.A06 != c4833McP.A06 || this.A09 != c4833McP.A09 || this.A08 != c4833McP.A08 || !csz.areEqual(this.A03, c4833McP.A03) || !this.A02.equals(c4833McP.A02) || this.A05 != c4833McP.A05 || this.A0A != c4833McP.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0A, 2n6.A03(this.A05, 002.A06(this.A02, 002.A06(this.A03, 2n6.A03(this.A08, 2n6.A03(this.A09, 2n6.A03(this.A06, 002.A05(this.A01, (18k.A07(this.A04) + this.A00) * 31))))))));
    }

    public String toString() {
        List list = this.A04;
        int i = this.A00;
        ImageAspectRatio imageAspectRatio = this.A01;
        boolean z = this.A06;
        boolean z2 = this.A09;
        boolean z3 = this.A08;
        String str = this.A03;
        String str2 = this.A02;
        boolean z4 = this.A05;
        boolean z5 = this.A0A;
        StringBuilder sbA0t = 001.A0t(list, "ImagineResultsUiState(images=");
        sbA0t.append(", numImagesPerPage=");
        sbA0t.append(i);
        AbstractC1604L6x.A1K(sbA0t, imageAspectRatio);
        sbA0t.append(", fadeImages=");
        sbA0t.append(z);
        sbA0t.append(", roundResultCorners=");
        sbA0t.append(z2);
        sbA0t.append(", promptBarEnabled=");
        sbA0t.append(z3);
        sbA0t.append(", promptBarText=");
        sbA0t.append(str);
        sbA0t.append(", promptBarPlaceholderText=");
        sbA0t.append(str2);
        sbA0t.append(", alwaysShowPromptBarGenerateButton=");
        sbA0t.append(z4);
        return 7Bt.A0w(", showSaveInLongPress=", sbA0t, z5);
    }
}
