package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MmK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5317MmK {
    public float A00;
    public NRJ A01;
    public NRK A02;
    public ImagineGeneratedMedia A03;
    public ImagineGeneratedMedia A04;
    public EnumC4208MGa A05;
    public Integer A06;
    public String A07;
    public List A08;
    public java.util.Map A09;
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
    public boolean A0L;

    public C5317MmK() {
        N2F n2f = N2F.A00;
        Integer num = 0Rv.A01;
        QJa qJa = QJa.A00;
        4NT r2 = 4NS.A0N();
        this.A03 = null;
        this.A04 = null;
        this.A01 = n2f;
        this.A0I = true;
        this.A06 = num;
        this.A08 = qJa;
        this.A07 = null;
        this.A05 = null;
        this.A09 = r2;
        this.A00 = 1.0f;
        this.A0K = true;
        this.A0G = false;
        this.A0E = false;
        this.A0A = true;
        this.A0H = true;
        this.A0B = true;
        this.A0F = false;
        this.A0D = true;
        this.A02 = null;
        this.A0C = true;
        this.A0J = false;
        this.A0L = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C5317MmK A01(NRJ nrj, NRK nrk, C5317MmK c5317MmK, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, EnumC4208MGa enumC4208MGa, Integer num, String str, List list, java.util.Map map, float f, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        NRK nrk2 = nrk;
        ImagineGeneratedMedia imagineGeneratedMedia3 = imagineGeneratedMedia;
        ImagineGeneratedMedia imagineGeneratedMedia4 = imagineGeneratedMedia2;
        EnumC4208MGa enumC4208MGa2 = enumC4208MGa;
        Integer num2 = num;
        String str2 = str;
        List list2 = list;
        java.util.Map map2 = map;
        float f2 = f;
        boolean z8 = z;
        boolean z9 = z2;
        boolean z10 = z3;
        boolean z11 = z4;
        boolean z12 = z5;
        boolean z13 = z6;
        boolean z14 = z7;
        if ((i & 1) != 0) {
            imagineGeneratedMedia3 = c5317MmK.A03;
        }
        if ((i & 2) != 0) {
            imagineGeneratedMedia4 = c5317MmK.A04;
        }
        if ((i & 4) != 0) {
            nrj = c5317MmK.A01;
        }
        if ((i & 8) != 0) {
            z8 = c5317MmK.A0I;
        }
        if ((i & 16) != 0) {
            num2 = c5317MmK.A06;
        }
        if ((i & 32) != 0) {
            list2 = c5317MmK.A08;
        }
        if ((i & 64) != 0) {
            str2 = c5317MmK.A07;
        }
        if ((i & 128) != 0) {
            enumC4208MGa2 = c5317MmK.A05;
        }
        if ((i & 256) != 0) {
            map2 = c5317MmK.A09;
        }
        if ((i & 512) != 0) {
            f2 = c5317MmK.A00;
        }
        boolean z15 = c5317MmK.A0K;
        if ((i & 2048) != 0) {
            z9 = c5317MmK.A0G;
        }
        if ((i & 4096) != 0) {
            z10 = c5317MmK.A0E;
        }
        if ((i & 8192) != 0) {
            z11 = c5317MmK.A0A;
        }
        if ((i & 16384) != 0) {
            z12 = c5317MmK.A0H;
        }
        boolean z16 = c5317MmK.A0B;
        if ((i & 65536) != 0) {
            z13 = c5317MmK.A0F;
        }
        if ((i & 131072) != 0) {
            z14 = c5317MmK.A0D;
        }
        if ((i & 262144) != 0) {
            nrk2 = c5317MmK.A02;
        }
        boolean z17 = c5317MmK.A0C;
        boolean z18 = c5317MmK.A0J;
        boolean z19 = c5317MmK.A0L;
        csz.A0f(nrj);
        csz.A0i(list2);
        csz.A0l(map2);
        C5317MmK c5317MmK2 = new C5317MmK();
        c5317MmK2.A03 = imagineGeneratedMedia3;
        c5317MmK2.A04 = imagineGeneratedMedia4;
        c5317MmK2.A01 = nrj;
        c5317MmK2.A0I = z8;
        c5317MmK2.A06 = num2;
        c5317MmK2.A08 = list2;
        c5317MmK2.A07 = str2;
        c5317MmK2.A05 = enumC4208MGa2;
        c5317MmK2.A09 = map2;
        c5317MmK2.A00 = f2;
        c5317MmK2.A0K = z15;
        c5317MmK2.A0G = z9;
        c5317MmK2.A0E = z10;
        c5317MmK2.A0A = z11;
        c5317MmK2.A0H = z12;
        c5317MmK2.A0B = z16;
        c5317MmK2.A0F = z13;
        c5317MmK2.A0D = z14;
        c5317MmK2.A02 = nrk2;
        c5317MmK2.A0C = z17;
        c5317MmK2.A0J = z18;
        c5317MmK2.A0L = z19;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5317MmK2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5317MmK) {
                C5317MmK c5317MmK = (C5317MmK) obj;
                if (!csz.areEqual(this.A03, c5317MmK.A03) || !csz.areEqual(this.A04, c5317MmK.A04) || !csz.areEqual(this.A01, c5317MmK.A01) || this.A0I != c5317MmK.A0I || this.A06 != c5317MmK.A06 || !csz.areEqual(this.A08, c5317MmK.A08) || !csz.areEqual(this.A07, c5317MmK.A07) || this.A05 != c5317MmK.A05 || !csz.areEqual(this.A09, c5317MmK.A09) || Float.compare(this.A00, c5317MmK.A00) != 0 || this.A0K != c5317MmK.A0K || this.A0G != c5317MmK.A0G || this.A0E != c5317MmK.A0E || this.A0A != c5317MmK.A0A || this.A0H != c5317MmK.A0H || this.A0B != c5317MmK.A0B || this.A0F != c5317MmK.A0F || this.A0D != c5317MmK.A0D || !csz.areEqual(this.A02, c5317MmK.A02) || this.A0C != c5317MmK.A0C || this.A0J != c5317MmK.A0J || this.A0L != c5317MmK.A0L) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String strA00;
        int iA08;
        int iA03 = 2n6.A03(this.A0I, 002.A05(this.A01, ((002.A04(this.A03) * 31) + 002.A04(this.A04)) * 31));
        Integer num = this.A06;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case TonePalette.NEUTRAL /* 1 */:
                    strA00 = "LOADING";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    strA00 = "ERROR";
                    break;
                default:
                    strA00 = Nc0.A00(52);
                    break;
            }
            iA08 = Dhj.A08(strA00, iIntValue);
        }
        return 2n6.A02(this.A0L, 2n6.A03(this.A0J, 2n6.A03(this.A0C, (2n6.A03(this.A0D, 2n6.A03(this.A0F, 2n6.A03(this.A0B, 2n6.A03(this.A0H, 2n6.A03(this.A0A, 2n6.A03(this.A0E, 2n6.A03(this.A0G, 2n6.A03(this.A0K, 18o.A01(002.A05(this.A09, (((002.A05(this.A08, (iA03 + iA08) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A05)) * 31), this.A00))))))))) + 18l.A04(this.A02)) * 31)));
    }

    public String toString() {
        String strA00;
        ImagineGeneratedMedia imagineGeneratedMedia = this.A03;
        ImagineGeneratedMedia imagineGeneratedMedia2 = this.A04;
        NRJ nrj = this.A01;
        boolean z = this.A0I;
        Integer num = this.A06;
        List list = this.A08;
        String str = this.A07;
        EnumC4208MGa enumC4208MGa = this.A05;
        java.util.Map map = this.A09;
        float f = this.A00;
        boolean z2 = this.A0K;
        boolean z3 = this.A0G;
        boolean z4 = this.A0E;
        boolean z5 = this.A0A;
        boolean z6 = this.A0H;
        boolean z7 = this.A0B;
        boolean z8 = this.A0F;
        boolean z9 = this.A0D;
        NRK nrk = this.A02;
        boolean z10 = this.A0C;
        boolean z11 = this.A0J;
        boolean z12 = this.A0L;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "EditCanvasLandingPageUiState(currentMedia=");
        sbA0t.append(", parentMedia=");
        sbA0t.append(imagineGeneratedMedia2);
        sbA0t.append(", editScreenState=");
        sbA0t.append(nrj);
        sbA0t.append(", showCanvasFooter=");
        sbA0t.append(z);
        sbA0t.append(", canvasFooterLayoutType=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    strA00 = "LOADING";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    strA00 = "ERROR";
                    break;
                default:
                    strA00 = Nc0.A00(52);
                    break;
            }
        } else {
            strA00 = "null";
        }
        sbA0t.append(strA00);
        sbA0t.append(", suggestionPills=");
        sbA0t.append(list);
        AbstractC1604L6x.A0z(enumC4208MGa, map, str, sbA0t);
        sbA0t.append(", trueAspectRatio=");
        sbA0t.append(f);
        sbA0t.append(", showHeaderButtons=");
        sbA0t.append(z2);
        sbA0t.append(", isUndoAvailable=");
        sbA0t.append(z3);
        sbA0t.append(", isRedoAvailable=");
        sbA0t.append(z4);
        sbA0t.append(", actionButtonEnabled=");
        sbA0t.append(z5);
        sbA0t.append(", reportButtonEnabled=");
        sbA0t.append(z6);
        sbA0t.append(", isAnimateEnabled=");
        sbA0t.append(z7);
        sbA0t.append(", isRegenerateEnabled=");
        sbA0t.append(z8);
        sbA0t.append(", isPromptBarEnabled=");
        sbA0t.append(z9);
        sbA0t.append(", lastAction=");
        sbA0t.append(nrk);
        sbA0t.append(", isPillBarEnabled=");
        sbA0t.append(z10);
        sbA0t.append(", showDescribeTile=");
        sbA0t.append(z11);
        return 7Bt.A0w(", showUploadTile=", sbA0t, z12);
    }
}
