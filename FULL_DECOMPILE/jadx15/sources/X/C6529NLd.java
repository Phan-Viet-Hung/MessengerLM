package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6529NLd extends Vuw implements Function0 {
    public final /* synthetic */ Drawable $backgroundDrawable$inlined;
    public final /* synthetic */ float $heightDip$inlined;
    public final /* synthetic */ 1G5 $leftAddOn$inlined;
    public final /* synthetic */ 1kA $perfLogger$inlined;
    public final /* synthetic */ 1G5 $rightAddOnBuilder$inlined;
    public final /* synthetic */ 3DF $secondaryImageBuilder$inlined;
    public final /* synthetic */ 1Jx $textLabel$inlined;
    public final /* synthetic */ boolean $useComponentHostOptimization$inlined;
    public final /* synthetic */ AbstractC1833LGz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6529NLd(Drawable drawable, AbstractC1833LGz abstractC1833LGz, 1kA r4, 3DF r5, 1Jx r6, 1G5 r7, 1G5 r8, float f, boolean z) {
        super(0);
        this.this$0 = abstractC1833LGz;
        this.$useComponentHostOptimization$inlined = z;
        this.$perfLogger$inlined = r4;
        this.$backgroundDrawable$inlined = drawable;
        this.$leftAddOn$inlined = r7;
        this.$textLabel$inlined = r6;
        this.$rightAddOnBuilder$inlined = r8;
        this.$secondaryImageBuilder$inlined = r5;
        this.$heightDip$inlined = f;
    }

    public final Object invoke() {
        69D r0;
        Object objG0G;
        5T1 r4 = AbstractC4916Mdl.A01(((LH3) this.this$0).A02, "FDSButton");
        r4.A1X(this.this$0.A06.alignSelf);
        ((2Ik) r4).A02 = 2JS.A07;
        ((2Ik) r4).A03 = 2JS.A04;
        ((2Ik) r4).A04 = 2JR.A03;
        if (this.$useComponentHostOptimization$inlined) {
            NTL ntl = this.$perfLogger$inlined.A00;
            if (ntl.E2A()) {
                2Ib r5 = 2IW.A00(((LH3) this.this$0).A02);
                AbstractC1602L6v.A1B(this.$backgroundDrawable$inlined, ImageView.ScaleType.FIT_CENTER, r5, true);
                r5.A0L();
                r5.A1a(2J8.A02, 0.0f);
                objG0G = r5;
            } else {
                objG0G = ntl.G0G("render_button_background_image", C6569NMr.A03(this.$backgroundDrawable$inlined, this.this$0, 16));
            }
            r4.A26((3DF) objG0G);
        } else {
            r4.A1D(this.$backgroundDrawable$inlined);
        }
        r4.A26((3DF) this.$leftAddOn$inlined.element);
        r4.A27(this.$textLabel$inlined);
        r4.A26((3DF) this.$rightAddOnBuilder$inlined.element);
        r4.A26(this.$secondaryImageBuilder$inlined);
        AbstractC1833LGz abstractC1833LGz = this.this$0;
        String str = abstractC1833LGz.A09;
        1PS r2 = ((LH3) abstractC1833LGz).A02;
        if (str == null) {
            r0 = 69D.A0l;
        } else {
            r0 = abstractC1833LGz.A04 == MDy.A04 ? 69D.A0J : 69D.A0H;
        }
        r4.A0p(AbstractC4861Mcs.A00(r0, r2));
        r4.A0U(this.$heightDip$inlined);
        r4.A0S(this.$heightDip$inlined);
        r4.A1c(2J8.A0A, Math.max(0.0f, AbstractC1600L6t.A00(44.0f, this.$heightDip$inlined)));
        AbstractC1833LGz abstractC1833LGz2 = this.this$0;
        r4.A0Q(abstractC1833LGz2.A06.flexGrow);
        r4.A1x(abstractC1833LGz2.A0B);
        r4.A0R(0.0f);
        return r4;
    }
}
