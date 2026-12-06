package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLE extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLE(int i, int i2, int i3, int i4, float f, float f2) {
        super(0);
        this.$t = i4;
        if (i4 != 0) {
            this.A02 = i;
            this.A00 = f;
            this.A01 = f2;
            this.A04 = i2;
            this.A03 = i3;
        } else {
            this.A03 = i;
            this.A01 = f;
            this.A00 = f2;
            this.A04 = i2;
            this.A02 = i3;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        int i4 = this.$t;
        9A6 r6 = Fv3.A0Z();
        if (i4 != 0) {
            i = this.A02;
            f = this.A00;
            f2 = this.A01;
            i2 = this.A04;
            i3 = this.A03;
        } else {
            i = this.A03;
            f = this.A01;
            f2 = this.A00;
            i2 = this.A04;
            i3 = this.A02;
        }
        r6.setColor(i);
        float[] fArrA1b = AbstractC1600L6t.A1b(f, 8);
        fArrA1b[1] = f;
        fArrA1b[2] = f;
        fArrA1b[3] = f;
        Fv8.A1T(fArrA1b, f2);
        r6.setCornerRadii(fArrA1b);
        r6.setStroke(i2, i3);
        return r6;
    }
}
