package X;

import com.facebook.common.stringformat.StringFormatUtil;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6544NLs extends Vuw implements Function0 {
    public final /* synthetic */ boolean $addStartMargin$inlined;
    public final /* synthetic */ 9A6 $backgroundDrawable$inlined;
    public final /* synthetic */ boolean $isSelected$inlined;
    public final /* synthetic */ int $itemPosition$inlined;
    public final /* synthetic */ 1kA $perfLogger$inlined;
    public final /* synthetic */ 2Vu $reactionAvailable$inlined;
    public final /* synthetic */ fum $stateListDrawableFactory$inlined;
    public final /* synthetic */ C2397LbK $tab$inlined;
    public final /* synthetic */ 4MF $themeUtil$inlined;
    public final /* synthetic */ 65P $this_createTabItem$inlined;
    public final /* synthetic */ int $totalItemCount$inlined;
    public final /* synthetic */ boolean $useStateListDrawable$inlined;
    public final /* synthetic */ C3622Lw3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6544NLs(4MF r2, 1kA r3, C2397LbK c2397LbK, C3622Lw3 c3622Lw3, 65P r6, 2Vu r7, 9A6 r8, fum fumVar, int i, int i2, boolean z, boolean z2, boolean z3) {
        super(0);
        this.this$0 = c3622Lw3;
        this.$isSelected$inlined = z;
        this.$perfLogger$inlined = r3;
        this.$this_createTabItem$inlined = r6;
        this.$tab$inlined = c2397LbK;
        this.$itemPosition$inlined = i;
        this.$totalItemCount$inlined = i2;
        this.$useStateListDrawable$inlined = z2;
        this.$backgroundDrawable$inlined = r8;
        this.$themeUtil$inlined = r2;
        this.$addStartMargin$inlined = z3;
        this.$reactionAvailable$inlined = r7;
        this.$stateListDrawableFactory$inlined = fumVar;
    }

    public final Object invoke() {
        C2396LbJ c2396LbJA04 = C3622Lw3.A04(this.$perfLogger$inlined, this.this$0, this.$isSelected$inlined);
        EnumC4092MBm enumC4092MBmA03 = C3622Lw3.A03(this.this$0);
        65P r6 = this.$this_createTabItem$inlined;
        C2397LbK c2397LbK = this.$tab$inlined;
        String str = c2397LbK.A01;
        String str2 = c2397LbK.A00;
        int i = this.$itemPosition$inlined;
        int i2 = this.$totalItemCount$inlined;
        if (str2 != null) {
            str = str2;
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s", str, Fv5.A0y(r6, AbstractC1600L6t.A0x(i), Integer.valueOf(i2), 2132023784));
        csz.A0p(strLocaleSafe);
        if (this.$useStateListDrawable$inlined) {
            65P r14 = this.$this_createTabItem$inlined;
            C2397LbK c2397LbK2 = this.$tab$inlined;
            boolean z = this.$isSelected$inlined;
            9A6 r7 = this.$backgroundDrawable$inlined;
            4MF r9 = this.$themeUtil$inlined;
            boolean z2 = this.$addStartMargin$inlined;
            1kA r10 = this.$perfLogger$inlined;
            2Vu r15 = this.$reactionAvailable$inlined;
            C3622Lw3 c3622Lw3 = this.this$0;
            YVX yvx = new YVX(0, r9, c2397LbK2, c3622Lw3, r14, z);
            L95 l95 = new L95(0, r9, r14, c3622Lw3);
            return AbstractC4866Mcx.A01(r9, r10, enumC4092MBmA03, c2396LbJA04, c2397LbK2, r14, r15, r7, strLocaleSafe, C6569NMr.A03(r14, c3622Lw3, 28), C6557NMf.A02(c3622Lw3, 101), L8U.A00(c2397LbK2, r9, c3622Lw3, r14, 6), l95, this.$stateListDrawableFactory$inlined, yvx, z, z2);
        }
        1kA r11 = this.$perfLogger$inlined;
        NTL ntl = r11.A00;
        if (!ntl.E2A()) {
            4MF r8 = this.$themeUtil$inlined;
            9A6 r12 = this.$backgroundDrawable$inlined;
            65P r13 = this.$this_createTabItem$inlined;
            return ntl.G0G("sub_navigation_bar_create_pressed_state_tab", new C6542NLq(r8, r11, enumC4092MBmA03, c2396LbJA04, this.$tab$inlined, this.this$0, r13, this.$reactionAvailable$inlined, r12, strLocaleSafe, this.$isSelected$inlined, this.$addStartMargin$inlined));
        }
        1Rt r16 = 20Y.A02(this.$backgroundDrawable$inlined, 2H1.A0V(2H1.A0U(1Rt.A02, AbstractC1603L6w.A0W(this.$themeUtil$inlined, 69D.A1B)), AbstractC1603L6w.A0W(this.$themeUtil$inlined, 69D.A1C)));
        if (this.$addStartMargin$inlined) {
            r16 = 2H1.A0I(r16, AbstractC1603L6w.A0W(this.$themeUtil$inlined, 69D.A1D));
        }
        2JV r17 = new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, Fv3.A10(C3622Lw3.A05(c2396LbJA04.A02, this.$tab$inlined.A01, this.$isSelected$inlined), Fv3.A0a()), false);
        65P r5 = this.$this_createTabItem$inlined;
        C5087Mgl c5087Mgl = new C5087Mgl(strLocaleSafe, null, this.$tab$inlined.A02);
        C5621Msr c5621MsrA00 = C5621Msr.A00(this.$themeUtil$inlined, this.$this_createTabItem$inlined);
        return AbstractC4864Mcv.A00(null, new C5208Mjk(enumC4092MBmA03), c5087Mgl, c5621MsrA00, new C5022MfV(C5623Mst.A00, 0Rv.A0C), r17, r5, "android.widget.TabWidget", QJa.A00, null, this.$isSelected$inlined);
    }
}
