package X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6596NNt extends Vuw implements Function1 {
    public final /* synthetic */ boolean $isMuted;
    public final /* synthetic */ boolean $isPileExpanded;
    public final /* synthetic */ C4612MWl $lifeCycleProvider;
    public final /* synthetic */ 1Rt $mediaStyle;
    public final /* synthetic */ Function1 $onStackFlyoutCancel;
    public final /* synthetic */ Function1 $onStackFlyoutComplete;
    public final /* synthetic */ Function1 $onStackFlyoutStart;
    public final /* synthetic */ List $remainingQuicksnaps;
    public final /* synthetic */ fum $requestTapAdvance;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3191Lp5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6596NNt(2Gk r2, 1Rt r3, C3191Lp5 c3191Lp5, C4612MWl c4612MWl, List list, Function1 function1, Function1 function2, Function1 function3, fum fumVar, boolean z, boolean z2) {
        super(1);
        this.$remainingQuicksnaps = list;
        this.this$0 = c3191Lp5;
        this.$isPileExpanded = z;
        this.$mediaStyle = r3;
        this.$lifeCycleProvider = c4612MWl;
        this.$requestTapAdvance = fumVar;
        this.$isMuted = z2;
        this.$this_render = r2;
        this.$onStackFlyoutStart = function1;
        this.$onStackFlyoutComplete = function2;
        this.$onStackFlyoutCancel = function3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA00 = 001.A00(obj);
        List list = this.$remainingQuicksnaps;
        C3191Lp5 c3191Lp5 = this.this$0;
        boolean z = c3191Lp5.A0N;
        boolean z2 = this.$isPileExpanded;
        int i = c3191Lp5.A04;
        1Rt r0 = this.$mediaStyle;
        C4612MWl c4612MWl = this.$lifeCycleProvider;
        C6587NNk c6587NNk = new C6587NNk(1, this.$requestTapAdvance, this.$this_render, c3191Lp5, this.$onStackFlyoutStart, this.$onStackFlyoutComplete, c4612MWl, this.$onStackFlyoutCancel, this.$isMuted);
        csz.A0n(list);
        csz.A0j(r0);
        C3074LnC c3074LnC = new C3074LnC();
        c3074LnC.A03 = list;
        c3074LnC.A00 = iA00;
        c3074LnC.A06 = z;
        c3074LnC.A05 = z2;
        c3074LnC.A07 = z;
        c3074LnC.A01 = i;
        c3074LnC.A02 = r0;
        c3074LnC.A04 = c6587NNk;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3074LnC;
    }
}
