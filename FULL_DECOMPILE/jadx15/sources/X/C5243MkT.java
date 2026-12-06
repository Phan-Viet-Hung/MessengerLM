package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.service.model.ImagineError;

/* JADX INFO: renamed from: X.MkT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5243MkT {
    public final C4840McX A00;
    public final C5160Mhz A01;
    public final ImagineError A02;
    public final Integer A03;
    public final boolean A04;
    public final boolean A05;

    public C5243MkT(C4840McX c4840McX, C5160Mhz c5160Mhz, ImagineError imagineError, Integer num, boolean z, boolean z2) {
        this.A00 = c4840McX;
        this.A03 = num;
        this.A02 = imagineError;
        this.A04 = z;
        this.A01 = c5160Mhz;
        this.A05 = z2;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "SUCCESS";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "ERROR";
            case 3:
                return "EDITING";
            default:
                return "GENERATING";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5243MkT) {
                C5243MkT c5243MkT = (C5243MkT) obj;
                if (!csz.areEqual(this.A00, c5243MkT.A00) || this.A03 != c5243MkT.A03 || !csz.areEqual(this.A02, c5243MkT.A02) || this.A04 != c5243MkT.A04 || !csz.areEqual(this.A01, c5243MkT.A01) || this.A05 != c5243MkT.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = 002.A04(this.A00) * 31;
        Integer num = this.A03;
        return 2n6.A02(this.A05, (2n6.A03(this.A04, (AbstractC1603L6w.A05(num, A00(num), iA04) + 002.A04(this.A02)) * 31) + 18l.A04(this.A01)) * 31);
    }

    public String toString() {
        C4840McX c4840McX = this.A00;
        Integer num = this.A03;
        ImagineError imagineError = this.A02;
        boolean z = this.A04;
        C5160Mhz c5160Mhz = this.A01;
        boolean z2 = this.A05;
        StringBuilder sbA0t = 001.A0t(c4840McX, "ImagineCanvasGeneratedMediaWithStatus(image=");
        sbA0t.append(", status=");
        sbA0t.append(A00(num));
        sbA0t.append(", error=");
        sbA0t.append(imagineError);
        sbA0t.append(", hideWhileGenerating=");
        sbA0t.append(z);
        sbA0t.append(", restyleSuggestion=");
        sbA0t.append(c5160Mhz);
        return 7Bt.A0w(", isAnimateResult=", sbA0t, z2);
    }

    public C5243MkT() {
        this(null, null, null, 0Rv.A00, true, false);
    }
}
