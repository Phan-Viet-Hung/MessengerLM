package com.meta.metaai.promptsheet.creation.impl.viewmodel;

import X.04M;
import X.18k;
import X.1HI;
import X.1MK;
import X.1MO;
import X.1yl;
import X.5Bx;
import X.C5142Mhh;
import X.Vuz;
import X.Yoq;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel$startDismissibleTimer$2", f = "DeterministicThreadAIViewModel.kt", l = {222}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class DeterministicThreadAIViewModel$startDismissibleTimer$2 extends Vuz implements fum {
    public final /* synthetic */ double $delaySeconds;
    public int label;
    public final /* synthetic */ DeterministicThreadAIViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeterministicThreadAIViewModel$startDismissibleTimer$2(DeterministicThreadAIViewModel deterministicThreadAIViewModel, 5Bx r3, double d) {
        super(2, r3);
        this.$delaySeconds = d;
        this.this$0 = deterministicThreadAIViewModel;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        return new DeterministicThreadAIViewModel$startDismissibleTimer$2(this.this$0, r6, this.$delaySeconds);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object value;
        C5142Mhh c5142Mhh;
        1HI r3 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            long jA05 = 1MO.A05(1MK.A08, this.$delaySeconds);
            this.label = 1;
            if (1yl.A02(this, jA05) == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        Yoq yoq = this.this$0.A09;
        do {
            value = yoq.getValue();
            c5142Mhh = (C5142Mhh) value;
        } while (!yoq.AYl(value, C5142Mhh.A00(c5142Mhh.A00, c5142Mhh.A01, c5142Mhh.A02, c5142Mhh.A05, true, c5142Mhh.A04)));
        return Unit.INSTANCE;
    }
}
