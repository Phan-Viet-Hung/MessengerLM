package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6542NLq extends Vuw implements Function0 {
    public final /* synthetic */ boolean $addStartMargin$inlined;
    public final /* synthetic */ 9A6 $backgroundDrawable$inlined;
    public final /* synthetic */ String $contentDescription$inlined;
    public final /* synthetic */ boolean $isSelected$inlined;
    public final /* synthetic */ EnumC4092MBm $overlayType$inlined;
    public final /* synthetic */ 1kA $perfLogger$inlined;
    public final /* synthetic */ 2Vu $reactionAvailable$inlined;
    public final /* synthetic */ C2397LbK $tab$inlined;
    public final /* synthetic */ C2396LbJ $tabColors$inlined;
    public final /* synthetic */ 4MF $themeUtil$inlined;
    public final /* synthetic */ 65P $this_createTabItem$inlined;
    public final /* synthetic */ C3622Lw3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6542NLq(4MF r2, 1kA r3, EnumC4092MBm enumC4092MBm, C2396LbJ c2396LbJ, C2397LbK c2397LbK, C3622Lw3 c3622Lw3, 65P r8, 2Vu r9, 9A6 r10, String str, boolean z, boolean z2) {
        super(0);
        this.$themeUtil$inlined = r2;
        this.$backgroundDrawable$inlined = r10;
        this.$this_createTabItem$inlined = r8;
        this.$tab$inlined = c2397LbK;
        this.$contentDescription$inlined = str;
        this.$overlayType$inlined = enumC4092MBm;
        this.$isSelected$inlined = z;
        this.$addStartMargin$inlined = z2;
        this.this$0 = c3622Lw3;
        this.$tabColors$inlined = c2396LbJ;
        this.$perfLogger$inlined = r3;
        this.$reactionAvailable$inlined = r9;
    }

    public final Object invoke() {
        1Rt r5 = 20Y.A02(this.$backgroundDrawable$inlined, 2H1.A0V(2H1.A0U(1Rt.A02, AbstractC1603L6w.A0W(this.$themeUtil$inlined, 69D.A1B)), AbstractC1603L6w.A0W(this.$themeUtil$inlined, 69D.A1C)));
        if (this.$addStartMargin$inlined) {
            r5 = 2H1.A0I(r5, AbstractC1603L6w.A0W(this.$themeUtil$inlined, 69D.A1D));
        }
        2JV r4 = new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, Fv3.A10(C3622Lw3.A05(this.$tabColors$inlined.A02, this.$tab$inlined.A01, this.$isSelected$inlined), Fv3.A0a()), false);
        65P r12 = this.$this_createTabItem$inlined;
        C5087Mgl c5087Mgl = new C5087Mgl(this.$contentDescription$inlined, null, this.$tab$inlined.A02);
        C5621Msr c5621MsrA00 = C5621Msr.A00(this.$themeUtil$inlined, this.$this_createTabItem$inlined);
        return AbstractC4864Mcv.A00(null, new C5208Mjk(this.$overlayType$inlined), c5087Mgl, c5621MsrA00, new C5022MfV(C5623Mst.A00, 0Rv.A0C), r4, r12, "android.widget.TabWidget", QJa.A00, null, this.$isSelected$inlined);
    }
}
