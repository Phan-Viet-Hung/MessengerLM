package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL5 extends Vuw implements Function0 {
    public final /* synthetic */ 1PS $context$inlined;
    public final /* synthetic */ 1kA $perfLogger$inlined;
    public final /* synthetic */ MDL $ringAddOn$inlined;
    public final /* synthetic */ int $ringPaddingColor$inlined;
    public final /* synthetic */ float $ringStrokeDip$inlined;
    public final /* synthetic */ int $sizeDip$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL5(1kA r2, MDL mdl, 1PS r4, float f, int i, int i2) {
        super(0);
        this.$ringAddOn$inlined = mdl;
        this.$perfLogger$inlined = r2;
        this.$sizeDip$inlined = i;
        this.$context$inlined = r4;
        this.$ringStrokeDip$inlined = f;
        this.$ringPaddingColor$inlined = i2;
    }

    public final Object invoke() {
        NTL ntl;
        huL c6522NKw;
        String str;
        MDL mdl = this.$ringAddOn$inlined;
        if (mdl != null) {
            ntl = this.$perfLogger$inlined.A00;
            if (ntl.E2A()) {
                return new LAP(AbstractC1831LGx.A01(mdl, this.$context$inlined), this.$context$inlined.A0E.A03(this.$ringStrokeDip$inlined), this.$ringPaddingColor$inlined);
            }
            c6522NKw = new huL(this.$context$inlined, mdl, this.$ringStrokeDip$inlined, this.$ringPaddingColor$inlined, 0);
            str = "profile_photo_ring_drawable_with_addon";
        } else {
            if (this.$sizeDip$inlined < EnumC4133MDc.SIZE_96.sizeDip) {
                return null;
            }
            ntl = this.$perfLogger$inlined.A00;
            if (ntl.E2A()) {
                return new LAP(0, this.$context$inlined.A0E.A03(this.$ringStrokeDip$inlined), this.$ringPaddingColor$inlined);
            }
            c6522NKw = new C6522NKw(this.$context$inlined, this.$ringStrokeDip$inlined, this.$ringPaddingColor$inlined, 0);
            str = "profile_photo_default_ring_creation";
        }
        return ntl.G0G(str, c6522NKw);
    }
}
