package X;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmC extends Vuw implements fum {
    public final /* synthetic */ P6j $args;
    public final /* synthetic */ 5KX $contentViewManager;
    public final /* synthetic */ 8eU $entryPoint;
    public final /* synthetic */ 0YG $fragmentManager;
    public final /* synthetic */ boolean $hadStory;
    public final /* synthetic */ View $keyboardEditor;
    public final /* synthetic */ Function1 $logClick;
    public final /* synthetic */ OoK $params;
    public final /* synthetic */ IqC $statusPog;
    public final /* synthetic */ JUF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmC(View view, 0YG r3, 8eU r4, 5KX r5, IqC iqC, OoK ooK, P6j p6j, JUF juf, Function1 function1, boolean z) {
        super(2);
        this.this$0 = juf;
        this.$params = ooK;
        this.$statusPog = iqC;
        this.$fragmentManager = r3;
        this.$entryPoint = r4;
        this.$hadStory = z;
        this.$args = p6j;
        this.$contentViewManager = r5;
        this.$keyboardEditor = view;
        this.$logClick = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        0OP r2;
        0DO r3;
        csz.A0n(obj);
        JUF juf = this.this$0;
        OoK ooK = this.$params;
        View view = ooK.A01;
        Function0 function0 = ooK.A0F;
        IqC iqC = this.$statusPog;
        0YG r6 = this.$fragmentManager;
        8eU r7 = this.$entryPoint;
        boolean z = this.$hadStory;
        C6543NLr c6543NLr = new C6543NLr(this.$keyboardEditor, r6, r7, this.$contentViewManager, obj2, iqC, this.$args, juf, obj, this.$logClick, 3, z);
        if (view == null || (r2 = 0OO.A00(view)) == null || (r3 = r2.A00.A0E(8)) == null || r3.A00 == 0) {
            c6543NLr.invoke();
        } else {
            1xf r10 = new 1xf();
            1G5 r8 = 7Br.A1D();
            Kl1 kl1 = new Kl1(13, r8, view, c6543NLr, r10);
            r8.element = new HrM(4, view, kl1, juf);
            view.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) r8.element);
            view.postDelayed(new RunnableC0304KZd(kl1), 500L);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
