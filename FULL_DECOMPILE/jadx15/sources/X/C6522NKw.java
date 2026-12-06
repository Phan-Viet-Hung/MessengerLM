package X;

import android.text.SpannableString;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NKw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6522NKw extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final int A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6522NKw(Object obj, float f, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A02 = obj;
        this.A00 = f;
        this.A01 = i;
    }

    public final Object invoke() {
        int i;
        float f;
        boolean z;
        float f2;
        float f3;
        switch (this.$t) {
            case 0:
                return new LAP(0, ((1PS) this.A02).A0E.A03(this.A00), this.A01);
            case TonePalette.NEUTRAL /* 1 */:
                String str = ((C2996Llw) this.A02).A04.A08;
                float f4 = this.A00;
                csz.A0q(str, 0);
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str);
                LB7 lb7 = new LB7();
                lb7.A00 = f4;
                AbstractC1603L6w.A13(spannableStringA0I, lb7);
                int i2 = this.A01;
                csz.A0q(spannableStringA0I, 0);
                SpannableString spannableStringA0I2 = AbstractC1600L6t.A0I(spannableStringA0I);
                C5428Mpj c5428Mpj = new C5428Mpj();
                c5428Mpj.A00 = i2;
                AbstractC1603L6w.A13(spannableStringA0I2, c5428Mpj);
                return spannableStringA0I2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                SpannableString spannableStringA0I3 = AbstractC1600L6t.A0I(((C3078LnG) this.A02).A06.A08);
                float f5 = this.A00;
                int i3 = this.A01;
                LB9 lb9 = new LB9();
                lb9.A01 = f5;
                lb9.A00 = -0.015999999f;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                spannableStringA0I3.setSpan(lb9, 0, spannableStringA0I3.length(), 18);
                C5427Mpi c5427Mpi = new C5427Mpi();
                c5427Mpi.A00 = i3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                spannableStringA0I3.setSpan(c5427Mpi, 0, spannableStringA0I3.length(), 18);
                return spannableStringA0I3;
            case 3:
                i = this.A01;
                f = this.A00;
                z = ((C3046Lmk) this.A02).A06;
                f2 = 18.0f;
                f3 = 4.0f;
                return MSA.A00(f2, f3, f, i, z);
            case 4:
                i = this.A01;
                f = this.A00;
                z = ((C3046Lmk) this.A02).A06;
                f2 = 4.0f;
                f3 = 18.0f;
                return MSA.A00(f2, f3, f, i, z);
            case 5:
                i = this.A01;
                f = this.A00;
                z = ((C2946Ll8) this.A02).A04;
                f2 = 18.0f;
                f3 = 4.0f;
                return MSA.A00(f2, f3, f, i, z);
            case 6:
                i = this.A01;
                f = this.A00;
                z = ((C2946Ll8) this.A02).A04;
                f2 = 4.0f;
                f3 = 18.0f;
                return MSA.A00(f2, f3, f, i, z);
            default:
                return AbstractC1600L6t.A0t(this.A01 - this.A00, ((C3476Ltg) this.A02).A00);
        }
    }
}
