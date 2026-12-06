package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mzw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6048Mzw implements NT1 {
    public Drawable A00;
    public Integer A01;
    public Function0 A02;
    public boolean A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NT1
    public Integer DXL() throws 0Up {
        switch (this.A01.intValue()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
                return 0Rv.A00;
            default:
                throw 18k.A1A();
        }
    }

    @Override // X.NT1
    public /* bridge */ /* synthetic */ Object DYe(NT0 nt0) {
        return new C3678Lwy(this.A00, ImageView.ScaleType.CENTER_CROP, C6609NOg.A00(20Y.A0b(2QL.A04(AbstractC1602L6v.A0b(1Rt.A02)), this.A03), this, 48));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6048Mzw) {
                C6048Mzw c6048Mzw = (C6048Mzw) obj;
                if (!csz.areEqual(this.A00, c6048Mzw.A00) || this.A01 != c6048Mzw.A01 || this.A03 != c6048Mzw.A03 || !csz.areEqual(this.A02, c6048Mzw.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A00);
        Integer num = this.A01;
        return 18k.A08(this.A02, 2n6.A03(this.A03, AbstractC1603L6w.A05(num, MUW.A00(num), iA07)));
    }

    public String toString() {
        String strA0j = 001.A0j(")", 001.A0t(this.A00, "CachedDrawable(wrappedDrawable="));
        Integer num = this.A01;
        boolean z = this.A03;
        Function0 function0 = this.A02;
        StringBuilder sbA0w = 001.A0w("MetaAiStartAddOn(startDrawable=", strA0j);
        sbA0w.append(", visibilityRule=");
        sbA0w.append(num != null ? MUW.A00(num) : "null");
        sbA0w.append(", isClickable=");
        sbA0w.append(z);
        AbstractC1604L6x.A1J(sbA0w, function0);
        return 001.A0j(")", sbA0w);
    }
}
