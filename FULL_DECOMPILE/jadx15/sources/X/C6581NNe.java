package X;

import android.graphics.drawable.ShapeDrawable;
import com.facebook.xapp.messaging.composer.search.event.ActivateSearchEvent;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6581NNe extends Vuw implements Function1 {
    public final /* synthetic */ int $activeTabBackgroundColor;
    public final /* synthetic */ boolean $enableTapTargetTouchExpansion;
    public final /* synthetic */ long $floatingTabHeight;
    public final /* synthetic */ int $footerBottomPaddingPx;
    public final /* synthetic */ ShapeDrawable $footerFadeDrawable;
    public final /* synthetic */ int $footerHeightPx;
    public final /* synthetic */ int $footerTopPaddingPx;
    public final /* synthetic */ C3398LsQ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6581NNe(ShapeDrawable shapeDrawable, C3398LsQ c3398LsQ, int i, int i2, int i3, int i4, long j, boolean z) {
        super(1);
        this.$footerHeightPx = i;
        this.$footerFadeDrawable = shapeDrawable;
        this.$footerTopPaddingPx = i2;
        this.$footerBottomPaddingPx = i3;
        this.this$0 = c3398LsQ;
        this.$activeTabBackgroundColor = i4;
        this.$enableTapTargetTouchExpansion = z;
        this.$floatingTabHeight = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        2J3 r10 = (2J3) obj;
        20X r4 = Fv3.A0S(r10, 0);
        2JV r12 = new 2JV(20Y.A02(this.$footerFadeDrawable, 2H1.A09(2H1.A02(r4), ((long) this.$footerHeightPx) | 9221401712017801216L)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        List list = r10.A01;
        Fv4.A1E(r12, r10, (String) null, list);
        1Rt r5 = 20Y.A0c(Fv4.A0R(2H1.A02(r4), this.$footerHeightPx), false);
        Integer num = 0Rv.A00;
        1Rt r23 = Fv6.A0h(r5, 4HX.A0R(16.0d), Fv4.A0d(this.$footerTopPaddingPx), ((long) this.$footerBottomPaddingPx) | 9221401712017801216L);
        C3398LsQ c3398LsQ = this.this$0;
        int i = this.$activeTabBackgroundColor;
        boolean z = this.$enableTapTargetTouchExpansion;
        long j = this.$floatingTabHeight;
        ArrayList arrayListA0z = 001.A0z();
        int i2 = c3398LsQ.A01;
        ImmutableList immutableList = c3398LsQ.A06;
        int i3 = c3398LsQ.A00;
        int iFZA = c3398LsQ.A03.FZA(0Rv.A0M);
        int i4 = c3398LsQ.A01;
        int iFZA2 = c3398LsQ.A03.FZA(0Rv.A0R);
        5Hh r13 = c3398LsQ.A04;
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36320322221260568L);
        fu1 fu1Var = C3491Ltv.A0N;
        long jA0D = 2J6.A0D();
        long jA0E = 2J6.A0E();
        long jA0d = 2J6.A0d(53);
        ActivateSearchEvent activateSearchEvent = new ActivateSearchEvent(num);
        csz.A0m(immutableList);
        csz.A0q(r13, 16);
        C3491Ltv c3491Ltv = new C3491Ltv();
        c3491Ltv.A02 = i3;
        c3491Ltv.A01 = iFZA;
        c3491Ltv.A03 = i;
        c3491Ltv.A09 = jA0D;
        c3491Ltv.A04 = i2;
        c3491Ltv.A0H = zA1Y;
        c3491Ltv.A0I = z;
        c3491Ltv.A05 = iFZA2;
        c3491Ltv.A06 = i4;
        c3491Ltv.A0G = immutableList;
        c3491Ltv.A07 = 0;
        c3491Ltv.A0A = jA0E;
        c3491Ltv.A08 = 0;
        c3491Ltv.A0B = jA0E;
        c3491Ltv.A0C = jA0d;
        c3491Ltv.A0D = j;
        c3491Ltv.A0E = r13;
        c3491Ltv.A0F = activateSearchEvent;
        c3491Ltv.A0J = false;
        c3491Ltv.A0K = false;
        c3491Ltv.A00 = 63.3f;
        c3491Ltv.A0L = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3491Ltv);
        Fv4.A1E(new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r10, (String) null, list);
        return Unit.INSTANCE;
    }
}
