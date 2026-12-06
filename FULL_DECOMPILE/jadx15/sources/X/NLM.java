package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLM extends Vuw implements Function0 {
    public final /* synthetic */ C4439MPo $context$inlined;
    public final /* synthetic */ 1kA $perfLogger$inlined;
    public final /* synthetic */ C1829LGv $textLayout$inlined;
    public final /* synthetic */ float $verticalSpacing$inlined;
    public final /* synthetic */ boolean $useDenseContentBottomMargin$inlined = false;
    public final /* synthetic */ MIA $bottomAddOn$inlined = null;
    public final /* synthetic */ MIA $additionalBottomAddOn$inlined = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLM(C4439MPo c4439MPo, 1kA r4, C1829LGv c1829LGv, float f) {
        super(0);
        this.$textLayout$inlined = c1829LGv;
        this.$verticalSpacing$inlined = f;
        this.$perfLogger$inlined = r4;
        this.$context$inlined = c4439MPo;
    }

    public final Object invoke() {
        Object objG0G;
        C1829LGv c1829LGv = this.$textLayout$inlined;
        c1829LGv.AAd(2JS.A04);
        c1829LGv.A0L(2J8.A09, this.$verticalSpacing$inlined);
        c1829LGv.A0L(2J8.A03, this.$useDenseContentBottomMargin$inlined ? 8.0f : this.$verticalSpacing$inlined);
        c1829LGv.A0F();
        LH3.A08(c1829LGv).A0R(1.0f);
        ((2Ik) c1829LGv.A0G).A04 = 2JR.A03;
        NTL ntl = this.$perfLogger$inlined.A00;
        Object objG0G2 = null;
        if (ntl.E2A()) {
            objG0G = null;
        } else {
            objG0G = ntl.G0G("render_content_bottom_addon", new NMG(this.$context$inlined, this.$verticalSpacing$inlined, 0));
        }
        c1829LGv.A0b((3DF) objG0G);
        NTL ntl2 = this.$perfLogger$inlined.A00;
        if (!ntl2.E2A()) {
            objG0G2 = ntl2.G0G("render_content_additional_bottom_addon", new NMG(this.$context$inlined, this.$verticalSpacing$inlined, 1));
        }
        c1829LGv.A0b((3DF) objG0G2);
        return c1829LGv.ASx(this.$context$inlined);
    }
}
