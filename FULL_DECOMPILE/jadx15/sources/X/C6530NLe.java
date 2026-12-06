package X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6530NLe extends Vuw implements Function0 {
    public final /* synthetic */ 1PS $context$inlined;
    public final /* synthetic */ int $parentBackgroundColor$inlined;
    public final /* synthetic */ 1kA $perfLogger$inlined;
    public final /* synthetic */ 3DF $profilePhoto$inlined;
    public final /* synthetic */ MDL $ringAddOn$inlined;
    public final /* synthetic */ float $ringStrokeDip$inlined;
    public final /* synthetic */ int $ringTokenSizeDip$inlined;
    public final /* synthetic */ int $sizeDip$inlined;
    public final /* synthetic */ EnumC4154MDx $style$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6530NLe(1kA r2, MDL mdl, EnumC4154MDx enumC4154MDx, 3DF r5, 1PS r6, float f, int i, int i2, int i3) {
        super(0);
        this.$style$inlined = enumC4154MDx;
        this.$profilePhoto$inlined = r5;
        this.$ringTokenSizeDip$inlined = i;
        this.$parentBackgroundColor$inlined = i2;
        this.$perfLogger$inlined = r2;
        this.$ringAddOn$inlined = mdl;
        this.$sizeDip$inlined = i3;
        this.$context$inlined = r6;
        this.$ringStrokeDip$inlined = f;
    }

    public final Object invoke() {
        Object objG0G;
        Object objG0G2;
        if (this.$style$inlined != EnumC4154MDx.A03) {
            int i = this.$ringTokenSizeDip$inlined;
            int i2 = EnumC4133MDc.SIZE_96.sizeDip;
            int i3 = i >= i2 ? this.$parentBackgroundColor$inlined : 0;
            1kA r3 = this.$perfLogger$inlined;
            NTL ntl = r3.A00;
            if (ntl.E2A()) {
                MDL mdl = this.$ringAddOn$inlined;
                if (mdl != null) {
                    objG0G = new LAP(AbstractC1831LGx.A01(mdl, this.$context$inlined), this.$context$inlined.A0E.A03(this.$ringStrokeDip$inlined), i3);
                } else {
                    objG0G = this.$sizeDip$inlined < i2 ? null : new LAP(0, this.$context$inlined.A0E.A03(this.$ringStrokeDip$inlined), i3);
                }
            } else {
                objG0G = ntl.G0G("profile_photo_ring_drawable_creation", new NL5(r3, this.$ringAddOn$inlined, this.$context$inlined, this.$ringStrokeDip$inlined, this.$sizeDip$inlined, i3));
            }
            Drawable drawable = (Drawable) objG0G;
            if (drawable != null) {
                NTL ntl2 = this.$perfLogger$inlined.A00;
                if (ntl2.E2A()) {
                    2pS r1 = 2pQ.A00(this.$context$inlined, 0);
                    ((2Ik) r1).A04 = 2JR.A03;
                    ((2Ik) r1).A03 = 2JS.A04;
                    r1.A26(this.$profilePhoto$inlined);
                    r1.A1D(drawable);
                    r1.A0f(this.$sizeDip$inlined);
                    r1.A0S(this.$sizeDip$inlined);
                    objG0G2 = r1;
                } else {
                    objG0G2 = ntl2.G0G("profile_photo_ring_column_creation", new NMO(this.$sizeDip$inlined, 0, drawable, this.$profilePhoto$inlined, this.$context$inlined));
                }
                csz.A0c(objG0G2);
                return objG0G2;
            }
        }
        return this.$profilePhoto$inlined;
    }
}
