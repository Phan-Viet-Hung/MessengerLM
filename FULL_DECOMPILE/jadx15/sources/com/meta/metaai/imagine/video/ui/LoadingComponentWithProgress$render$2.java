package com.meta.metaai.imagine.video.ui;

import X.04M;
import X.18k;
import X.18n;
import X.1HI;
import X.1Zw;
import X.1yl;
import X.2Vu;
import X.5Bx;
import X.AbstractC1602L6v;
import X.C2889LkD;
import X.C6612NOj;
import X.Vuz;
import X.csz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.video.ui.LoadingComponentWithProgress$render$2", f = "LoadingComponentWithProgress.kt", l = {90}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class LoadingComponentWithProgress$render$2 extends Vuz implements fum {
    public final /* synthetic */ 2Vu $maxEstimatedCompletionTimeMillis$delegate;
    public final /* synthetic */ 2Vu $progress$delegate;
    public final /* synthetic */ 2Vu $progressSubtitle$delegate;
    public float F$0;
    public long J$0;
    public long J$1;
    public long J$2;
    public long J$3;
    public int label;
    public final /* synthetic */ C2889LkD this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingComponentWithProgress$render$2(2Vu r2, 2Vu r3, 2Vu r4, C2889LkD c2889LkD, 5Bx r6) {
        super(2, r6);
        this.this$0 = c2889LkD;
        this.$maxEstimatedCompletionTimeMillis$delegate = r2;
        this.$progress$delegate = r3;
        this.$progressSubtitle$delegate = r4;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        return new LoadingComponentWithProgress$render$2(this.$maxEstimatedCompletionTimeMillis$delegate, this.$progress$delegate, this.$progressSubtitle$delegate, this.this$0, r8);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        long jA05;
        long jLongValue;
        1HI r9 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            jA05 = 18n.A05(this.this$0.A02);
            jLongValue = AbstractC1602L6v.A0z(this.$maxEstimatedCompletionTimeMillis$delegate).longValue() - jA05;
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            jLongValue = this.J$1;
            jA05 = this.J$0;
            04M.A01(obj);
        }
        while (AbstractC1602L6v.A0z(this.$maxEstimatedCompletionTimeMillis$delegate).longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - jA05;
            float fA03 = 1Zw.A03(j / jLongValue, 0.0f, 0.99f);
            2Vu r12 = this.$progress$delegate;
            Float fValueOf = Float.valueOf(fA03);
            csz.A0n(r12);
            C6612NOj.A05(r12, fValueOf, 15);
            2Vu r13 = this.$progressSubtitle$delegate;
            Function1 function1 = this.this$0.A03;
            Object objInvoke = function1 != null ? function1.invoke(new Float(fA03)) : null;
            csz.A0n(r13);
            C6612NOj.A05(r13, objInvoke, 15);
            this.J$0 = jA05;
            this.J$1 = jLongValue;
            this.J$2 = jCurrentTimeMillis;
            this.J$3 = j;
            this.F$0 = fA03;
            this.label = 1;
            if (1yl.A01(this, 100L) == r9) {
                return r9;
            }
        }
        return Unit.INSTANCE;
    }
}
