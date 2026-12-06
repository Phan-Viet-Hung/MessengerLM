package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* JADX INFO: renamed from: X.M5j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3944M5j extends AbstractC4346MLr {
    public final float A00;
    public final NRJ A01;
    public final AbstractC4271MIu A02;
    public final NRK A03;
    public final ImagineGeneratedMedia A04;
    public final String A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    @NeverInline
    public C3944M5j(NRJ nrj, AbstractC4271MIu abstractC4271MIu, NRK nrk, ImagineGeneratedMedia imagineGeneratedMedia, String str, List list, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A04 = imagineGeneratedMedia;
        this.A05 = str;
        this.A09 = z;
        this.A08 = z2;
        this.A02 = abstractC4271MIu;
        this.A01 = nrj;
        this.A03 = nrk;
        this.A07 = z3;
        this.A00 = f;
        this.A0A = z4;
        this.A06 = list;
    }

    public static boolean A00(C3944M5j c3944M5j, Object obj, Yoq yoq, float f) {
        ImagineGeneratedMedia imagineGeneratedMedia = c3944M5j.A04;
        String str = c3944M5j.A05;
        boolean z = c3944M5j.A09;
        boolean z2 = c3944M5j.A08;
        AbstractC4271MIu abstractC4271MIu = c3944M5j.A02;
        NRJ nrj = c3944M5j.A01;
        NRK nrk = c3944M5j.A03;
        boolean z3 = c3944M5j.A07;
        boolean z4 = c3944M5j.A0A;
        List list = c3944M5j.A06;
        csz.A0h(abstractC4271MIu);
        csz.A0i(nrj);
        return yoq.AYl(obj, new C3944M5j(nrj, abstractC4271MIu, nrk, imagineGeneratedMedia, str, list, f, z, z2, z3, z4));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3944M5j) {
                C3944M5j c3944M5j = (C3944M5j) obj;
                if (!csz.areEqual(this.A04, c3944M5j.A04) || !csz.areEqual(this.A05, c3944M5j.A05) || this.A09 != c3944M5j.A09 || this.A08 != c3944M5j.A08 || !csz.areEqual(this.A02, c3944M5j.A02) || !csz.areEqual(this.A01, c3944M5j.A01) || !csz.areEqual(this.A03, c3944M5j.A03) || this.A07 != c3944M5j.A07 || Float.compare(this.A00, c3944M5j.A00) != 0 || this.A0A != c3944M5j.A0A || !csz.areEqual(this.A06, c3944M5j.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A0A, 18o.A01(2n6.A03(this.A07, (002.A05(this.A01, 002.A05(this.A02, 2n6.A03(this.A08, 2n6.A03(this.A09, ((002.A04(this.A04) * 31) + 18o.A03(this.A05)) * 31)))) + 002.A04(this.A03)) * 31), this.A00)) + 18l.A04(this.A06);
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A04;
        String str = this.A05;
        boolean z = this.A09;
        boolean z2 = this.A08;
        AbstractC4271MIu abstractC4271MIu = this.A02;
        NRJ nrj = this.A01;
        NRK nrk = this.A03;
        boolean z3 = this.A07;
        float f = this.A00;
        boolean z4 = this.A0A;
        List list = this.A06;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "EditScreen(currentMedia=");
        sbA0t.append(", currentEditSuggestion=");
        sbA0t.append(str);
        sbA0t.append(", isUndoAvailable=");
        sbA0t.append(z);
        sbA0t.append(", isRedoAvailable=");
        sbA0t.append(z2);
        sbA0t.append(", navigationState=");
        sbA0t.append(abstractC4271MIu);
        sbA0t.append(", screenState=");
        sbA0t.append(nrj);
        sbA0t.append(", lastAction=");
        sbA0t.append(nrk);
        sbA0t.append(", actionButtonEnabled=");
        sbA0t.append(z3);
        sbA0t.append(", trueAspectRatio=");
        sbA0t.append(f);
        sbA0t.append(", reportButtonEnabled=");
        sbA0t.append(z4);
        return 18n.A0U(list, ", suggestionsList=", sbA0t);
    }

    public C3944M5j() {
        this(N2F.A00, C3937M5c.A00, null, null, null, null, 1.0f, false, false, true, true);
    }
}
