package X;

import app.hushmessenger.extension.TonePalette;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL3 extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL3(int i, int i2, int i3, int i4, float f) {
        super(0);
        this.$t = i4;
        switch (i4) {
            case 0:
                this.A01 = i;
                this.A03 = i2;
                this.A00 = f;
                this.A02 = i3;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                this.A03 = i;
                this.A00 = f;
                this.A02 = i2;
                this.A01 = i3;
                break;
            default:
                this.A02 = i;
                this.A03 = i2;
                this.A00 = f;
                this.A01 = i3;
                break;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                int i = this.A01;
                int i2 = this.A03;
                float f = this.A00;
                LAF laf = new LAF(i, i2, f);
                int i3 = this.A02;
                return Arrays.asList(laf, new LAF(i3, i2, f), new LAF(i3, i2, f));
            case TonePalette.NEUTRAL /* 1 */:
                9A6 r4 = Fv6.A0j();
                int i4 = this.A03;
                float f2 = this.A00;
                int i5 = this.A02;
                int i6 = this.A01;
                r4.setColor(i4);
                r4.setCornerRadius(f2);
                r4.setStroke(i5, i6);
                return r4;
            default:
                int i7 = this.A02;
                int i8 = this.A03;
                int i9 = (int) (((i7 + ((i8 + i8) * 2)) * this.A00) + this.A01);
                C3818LzF c3818LzF = new C3818LzF();
                c3818LzF.A00 = i9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3818LzF;
        }
    }
}
