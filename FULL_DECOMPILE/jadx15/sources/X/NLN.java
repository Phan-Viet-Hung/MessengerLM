package X;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLN extends Vuw implements Function0 {
    public final /* synthetic */ C2507LdI $contentProtection$inlined;
    public final /* synthetic */ C4439MPo $context$inlined;
    public final /* synthetic */ CharSequence $processedText$inlined;
    public final /* synthetic */ int $textSizePx$inlined;
    public final /* synthetic */ float $textSizeSp$inlined;
    public final /* synthetic */ Typeface $typeface$inlined;
    public final /* synthetic */ C1826LGs this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLN(Typeface typeface, C4439MPo c4439MPo, C2507LdI c2507LdI, C1826LGs c1826LGs, CharSequence charSequence, float f, int i) {
        super(0);
        this.this$0 = c1826LGs;
        this.$processedText$inlined = charSequence;
        this.$contentProtection$inlined = c2507LdI;
        this.$context$inlined = c4439MPo;
        this.$typeface$inlined = typeface;
        this.$textSizePx$inlined = i;
        this.$textSizeSp$inlined = f;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    public final Object invoke() {
        boolean z;
        2RU r2 = 1Rq.A04(((LH3) this.this$0).A02, 0);
        r2.A2K(this.$processedText$inlined);
        if (this.this$0.A0A) {
            r2.A2F(this.$textSizePx$inlined);
        } else {
            r2.A2A(this.$textSizeSp$inlined);
        }
        r2.A2M(false);
        if (this.this$0.A04.A0G) {
            z = this.$contentProtection$inlined.A03 <= 1.0f;
        }
        r2.A2L(z);
        1Rq r3 = r2.A01;
        r3.A0A = 0;
        r3.A0D = this.$context$inlined.A00(1js.A0E);
        r2.A2H(this.$typeface$inlined);
        C1826LGs c1826LGs = this.this$0;
        C4439MPo c4439MPo = this.$context$inlined;
        csz.A0n(c4439MPo);
        MZ1 mz1 = c1826LGs.A04;
        1js r1 = 1js.A1h;
        C5224Mk3 c5224Mk3 = mz1.A06;
        r2.A2C(c5224Mk3 == null ? c4439MPo.A00(r1) : c4439MPo.A01(c5224Mk3));
        MZ1 mz2 = this.this$0.A04;
        MR1.A00(mz2, r2, r3);
        r3.A0K = ((3DF) r2).A03.A03(mz2.A03);
        MZ1 mz3 = this.this$0.A04;
        r3.A0a = mz3.A0A;
        r3.A0W = mz3.A07;
        return r2;
    }
}
