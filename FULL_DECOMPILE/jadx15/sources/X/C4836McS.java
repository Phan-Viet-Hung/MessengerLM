package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4836McS {
    public C4778MbV A00;
    public C4778MbV A01;
    public ImageAspectRatio A02;
    public CharSequence A03;
    public String A04;
    public String A05;
    public List A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public static final C4836McS A00(C4778MbV c4778MbV, C4778MbV c4778MbV2, ImageAspectRatio imageAspectRatio, CharSequence charSequence, String str, String str2, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        csz.A0n(charSequence);
        csz.A0i(list);
        csz.A0j(imageAspectRatio);
        csz.A0e(str2);
        C4836McS c4836McS = new C4836McS();
        c4836McS.A03 = charSequence;
        c4836McS.A08 = z;
        c4836McS.A09 = z2;
        c4836McS.A00 = c4778MbV;
        c4836McS.A01 = c4778MbV2;
        c4836McS.A06 = list;
        c4836McS.A02 = imageAspectRatio;
        c4836McS.A04 = str;
        c4836McS.A07 = z3;
        c4836McS.A0B = z4;
        c4836McS.A0A = z5;
        c4836McS.A05 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4836McS;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4836McS) {
                C4836McS c4836McS = (C4836McS) obj;
                if (!csz.areEqual(this.A03, c4836McS.A03) || this.A08 != c4836McS.A08 || this.A09 != c4836McS.A09 || !csz.areEqual(this.A00, c4836McS.A00) || !csz.areEqual(this.A01, c4836McS.A01) || !csz.areEqual(this.A06, c4836McS.A06) || this.A02 != c4836McS.A02 || !csz.areEqual(this.A04, c4836McS.A04) || this.A07 != c4836McS.A07 || this.A0B != c4836McS.A0B || this.A0A != c4836McS.A0A || !csz.areEqual(this.A05, c4836McS.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A05, 2n6.A03(this.A0A, 2n6.A03(this.A0B, 2n6.A03(this.A07, (002.A05(this.A02, 002.A05(this.A06, (((2n6.A03(this.A09, 2n6.A03(this.A08, 18k.A07(this.A03))) + 002.A04(this.A00)) * 31) + 002.A04(this.A01)) * 31)) + 4HW.A07(this.A04)) * 31))));
    }

    public String toString() {
        CharSequence charSequence = this.A03;
        boolean z = this.A08;
        boolean z2 = this.A09;
        C4778MbV c4778MbV = this.A00;
        C4778MbV c4778MbV2 = this.A01;
        List list = this.A06;
        ImageAspectRatio imageAspectRatio = this.A02;
        String str = this.A04;
        boolean z3 = this.A07;
        boolean z4 = this.A0B;
        boolean z5 = this.A0A;
        String str2 = this.A05;
        StringBuilder sbA0t = 001.A0t(charSequence, "CanvasCreationUiState(currentPrompt=");
        sbA0t.append(", isKeyboardVisible=");
        sbA0t.append(z);
        sbA0t.append(", isNullState=");
        sbA0t.append(z2);
        sbA0t.append(", generatedResult=");
        sbA0t.append(c4778MbV);
        sbA0t.append(", previousResult=");
        sbA0t.append(c4778MbV2);
        sbA0t.append(", suggestions=");
        sbA0t.append(list);
        AbstractC1604L6x.A1K(sbA0t, imageAspectRatio);
        sbA0t.append(", actionButtonText=");
        sbA0t.append(str);
        sbA0t.append(", hasGenerationError=");
        sbA0t.append(z3);
        sbA0t.append(", shouldFocusTextInput=");
        sbA0t.append(z4);
        sbA0t.append(", isQuotaExhausted=");
        sbA0t.append(z5);
        return 4HX.A0l(", placeholderText=", str2, sbA0t);
    }
}
