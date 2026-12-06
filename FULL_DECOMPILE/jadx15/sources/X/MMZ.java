package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMZ {
    public LGO A00;
    public 9A6 A01;
    public boolean A02;
    public int A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final int A00(View view) throws 0Up {
        LGO lgo;
        int i;
        int i2 = this.A03;
        if (i2 != 0 || (lgo = this.A00) == null) {
            return i2;
        }
        switch (lgo.A02.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                i = 255;
                this.A03 = i;
                return i;
            case 5:
                i = 0;
                if (view != null) {
                    C5036Mfn c5036Mfn = lgo.A00;
                    if (c5036Mfn == null) {
                        c5036Mfn = new C5036Mfn(lgo.A05);
                        lgo.A00 = c5036Mfn;
                    }
                    SlB slB = (SlB) 19I.A0F(c5036Mfn.A01);
                    if (slB != null) {
                        double dMax = (float) Math.max(AbstractC1600L6t.A02(view) / slB.A06(), AbstractC1600L6t.A03(view) / slB.A05());
                        if (dMax >= 0.2d) {
                            i = 13;
                            if (dMax <= 0.4d) {
                                i = 26;
                            }
                        }
                    }
                }
                this.A03 = i;
                return i;
            case 4:
                i = 38;
                this.A03 = i;
                return i;
            default:
                throw 18k.A1A();
        }
    }

    public final 9A6 A01() {
        LGO lgo;
        9A6 r1 = this.A01;
        if (r1 != null || (lgo = this.A00) == null) {
            return r1;
        }
        9A6 r0 = lgo.A00();
        this.A01 = r0;
        return r0;
    }
}
