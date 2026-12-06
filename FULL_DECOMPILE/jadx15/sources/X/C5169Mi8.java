package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mi8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5169Mi8 {
    public float A00;
    public NRJ A01;
    public NRK A02;
    public ImageAspectRatio A03;
    public ImagineGeneratedMedia A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public static /* synthetic */ C5169Mi8 A01(NRJ nrj, NRK nrk, C5169Mi8 c5169Mi8, ImagineGeneratedMedia imagineGeneratedMedia, String str, String str2, String str3, float f, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        NRK nrk2 = nrk;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        float f2 = f;
        boolean z7 = z;
        boolean z8 = z2;
        boolean z9 = z3;
        boolean z10 = z4;
        boolean z11 = z5;
        boolean z12 = z6;
        if ((i & 1) != 0) {
            imagineGeneratedMedia2 = c5169Mi8.A04;
        }
        if ((i & 2) != 0) {
            nrj = c5169Mi8.A01;
        }
        if ((i & 4) != 0) {
            str4 = c5169Mi8.A05;
        }
        List list = c5169Mi8.A08;
        if ((i & 16) != 0) {
            f2 = c5169Mi8.A00;
        }
        if ((i & 32) != 0) {
            z7 = c5169Mi8.A0I;
        }
        if ((i & 64) != 0) {
            z8 = c5169Mi8.A0G;
        }
        if ((i & 128) != 0) {
            z9 = c5169Mi8.A09;
        }
        if ((i & 256) != 0) {
            z10 = c5169Mi8.A0J;
        }
        if ((i & 512) != 0) {
            str5 = c5169Mi8.A06;
        }
        if ((i & 1024) != 0) {
            nrk2 = c5169Mi8.A02;
        }
        boolean z13 = c5169Mi8.A0B;
        boolean z14 = c5169Mi8.A0H;
        boolean z15 = c5169Mi8.A0D;
        boolean z16 = c5169Mi8.A0E;
        ImageAspectRatio imageAspectRatio = c5169Mi8.A03;
        boolean z17 = c5169Mi8.A0A;
        boolean z18 = c5169Mi8.A0K;
        if ((i & 262144) != 0) {
            z11 = c5169Mi8.A0C;
        }
        if ((i & 524288) != 0) {
            z12 = c5169Mi8.A0F;
        }
        if ((i & 1048576) != 0) {
            str6 = c5169Mi8.A07;
        }
        csz.A0o(nrj);
        csz.A0m(str5);
        csz.A0q(imageAspectRatio, 15);
        C5169Mi8 c5169Mi9 = new C5169Mi8();
        c5169Mi9.A04 = imagineGeneratedMedia2;
        c5169Mi9.A01 = nrj;
        c5169Mi9.A05 = str4;
        c5169Mi9.A08 = list;
        c5169Mi9.A00 = f2;
        c5169Mi9.A0I = z7;
        c5169Mi9.A0G = z8;
        c5169Mi9.A09 = z9;
        c5169Mi9.A0J = z10;
        c5169Mi9.A06 = str5;
        c5169Mi9.A02 = nrk2;
        c5169Mi9.A0B = z13;
        c5169Mi9.A0H = z14;
        c5169Mi9.A0D = z15;
        c5169Mi9.A0E = z16;
        c5169Mi9.A03 = imageAspectRatio;
        c5169Mi9.A0A = z17;
        c5169Mi9.A0K = z18;
        c5169Mi9.A0C = z11;
        c5169Mi9.A0F = z12;
        c5169Mi9.A07 = str6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5169Mi9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5169Mi8) {
                C5169Mi8 c5169Mi8 = (C5169Mi8) obj;
                if (!csz.areEqual(this.A04, c5169Mi8.A04) || !csz.areEqual(this.A01, c5169Mi8.A01) || !csz.areEqual(this.A05, c5169Mi8.A05) || !csz.areEqual(this.A08, c5169Mi8.A08) || Float.compare(this.A00, c5169Mi8.A00) != 0 || this.A0I != c5169Mi8.A0I || this.A0G != c5169Mi8.A0G || this.A09 != c5169Mi8.A09 || this.A0J != c5169Mi8.A0J || !csz.areEqual(this.A06, c5169Mi8.A06) || !csz.areEqual(this.A02, c5169Mi8.A02) || this.A0B != c5169Mi8.A0B || this.A0H != c5169Mi8.A0H || this.A0D != c5169Mi8.A0D || this.A0E != c5169Mi8.A0E || this.A03 != c5169Mi8.A03 || this.A0A != c5169Mi8.A0A || this.A0K != c5169Mi8.A0K || this.A0C != c5169Mi8.A0C || this.A0F != c5169Mi8.A0F || !csz.areEqual(this.A07, c5169Mi8.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A0F, 2n6.A03(this.A0C, 2n6.A03(this.A0K, 2n6.A03(this.A0A, 002.A05(this.A03, 2n6.A03(this.A0E, 2n6.A03(this.A0D, 2n6.A03(this.A0H, 2n6.A03(this.A0B, (002.A06(this.A06, 2n6.A03(this.A0J, 2n6.A03(this.A09, 2n6.A03(this.A0G, 2n6.A03(this.A0I, 18o.A01((((002.A05(this.A01, 002.A04(this.A04) * 31) + 18o.A03(this.A05)) * 31) + 002.A04(this.A08)) * 31, this.A00)))))) + 002.A04(this.A02)) * 31))))))))) + 4HW.A07(this.A07);
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A04;
        NRJ nrj = this.A01;
        String str = this.A05;
        List list = this.A08;
        float f = this.A00;
        boolean z = this.A0I;
        boolean z2 = this.A0G;
        boolean z3 = this.A09;
        boolean z4 = this.A0J;
        String str2 = this.A06;
        NRK nrk = this.A02;
        boolean z5 = this.A0B;
        boolean z6 = this.A0H;
        boolean z7 = this.A0D;
        boolean z8 = this.A0E;
        ImageAspectRatio imageAspectRatio = this.A03;
        boolean z9 = this.A0A;
        boolean z10 = this.A0K;
        boolean z11 = this.A0C;
        boolean z12 = this.A0F;
        String str3 = this.A07;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "ImagineEditLandingPageUiState(currentMedia=");
        sbA0t.append(", editState=");
        sbA0t.append(nrj);
        sbA0t.append(", currentEditSuggestion=");
        sbA0t.append(str);
        sbA0t.append(", suggestionsList=");
        sbA0t.append(list);
        sbA0t.append(", trueAspectRatio=");
        sbA0t.append(f);
        sbA0t.append(", isUndoAvailable=");
        sbA0t.append(z);
        sbA0t.append(", isRedoAvailable=");
        sbA0t.append(z2);
        sbA0t.append(", actionButtonEnabled=");
        sbA0t.append(z3);
        sbA0t.append(", reportButtonEnabled=");
        sbA0t.append(z4);
        sbA0t.append(", promptBarPlaceholder=");
        sbA0t.append(str2);
        sbA0t.append(", lastAction=");
        sbA0t.append(nrk);
        sbA0t.append(", isAnimateEnabled=");
        sbA0t.append(z5);
        sbA0t.append(", isRegenerateEnabled=");
        sbA0t.append(z6);
        sbA0t.append(", isEditBackdropMode=");
        sbA0t.append(z7);
        sbA0t.append(", isEmuEditEnabled=");
        sbA0t.append(z8);
        AbstractC1604L6x.A1K(sbA0t, imageAspectRatio);
        sbA0t.append(", isAddMeEnabled=");
        sbA0t.append(z9);
        sbA0t.append(7Bq.A00(662));
        sbA0t.append(z10);
        sbA0t.append(", isBaseScreen=");
        sbA0t.append(z11);
        sbA0t.append(", isPromptBarEnabled=");
        sbA0t.append(z12);
        return 4HX.A0l(", promptBarText=", str3, sbA0t);
    }
}
