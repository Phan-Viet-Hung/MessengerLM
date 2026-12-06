package X;

import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMA extends Vuw implements Function0 {
    public final int $t;
    public final float A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMA(float f, int i) {
        super(0);
        this.$t = i;
        this.A00 = f;
    }

    public static AU3 A00(2Gk r1, Object[] objArr, float f, int i) {
        AU3 au3 = (AU3) 2Gp.A00(r1, new NMA(f, i), objArr);
        r1.A07();
        return au3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                float f = this.A00;
                C1714LBg c1714LBg = new C1714LBg();
                c1714LBg.A00 = f;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c1714LBg;
            case TonePalette.NEUTRAL /* 1 */:
                7et r3 = new 7et();
                7eu r2 = r3.A00;
                r2.A06 = 0;
                r3.A01(1.0f);
                r3.A03(0.5f);
                r2.A03 = 0.0f;
                r2.A0E = 400L;
                r3.A05(20T.A02(((this.A00 * 2.0f) / 100.0f) * 1000.0f));
                r2.A0H = true;
                return r3.A00();
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Qr r4 = HqC.A0K();
                r4.A0c = true;
                Fv3.A1M(r4, this.A00 * 10.0f);
                return Fv3.A0I(r4);
            case 3:
            case 4:
                return Fv6.A0H(this.A00);
            case 5:
                return new C1720LBm(Dhg.A02(24.0f, this.A00), 4);
            case 6:
                return AbstractC1600L6t.A0t(260.0f, this.A00);
            case 7:
                return ANT.A0U((int) this.A00);
            case 8:
            case 9:
                return Float.valueOf(this.A00);
            case 10:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                float f2 = this.A00;
                gradientDrawableA09.setShape(0);
                gradientDrawableA09.setColor(-16777216);
                gradientDrawableA09.setCornerRadius(f2);
                return gradientDrawableA09;
            case 11:
                float f3 = this.A00;
                return 8f6.A01(f3, f3, f3, f3);
            case 12:
                float f4 = this.A00;
                return 8f6.A01(f4, f4, 0.0f, 0.0f);
            case 13:
                return new G2g(0Rv.A00, this.A00);
            default:
                AU4 au4 = AU3.A00;
                long jA03 = Fv3.A03(this.A00);
                AU3 au3 = AU4.A00;
                return new AU6(jA03);
        }
    }
}
