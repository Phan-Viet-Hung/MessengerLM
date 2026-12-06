package com.facebook.rp.platform.metaai.rsys.repository;

import X.04M;
import X.18k;
import X.1HI;
import X.1wa;
import X.1ww;
import X.1xe;
import X.39e;
import X.39g;
import X.5Bx;
import X.Dig;
import X.Scg;
import X.Sen;
import X.Vuz;
import X.fvC;
import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.rp.platform.metaai.rsys.repository.BaseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1", f = "BaseMetaAiVoiceSessionStatusRepository.kt", l = {189}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class BaseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1 extends Vuz implements Function3 {
    public final /* synthetic */ 1ww $session$inlined;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public BaseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1(1ww r2, 5Bx r3) {
        super(3, r3);
        this.$session$inlined = r2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        BaseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1 baseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1 = new BaseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1(this.$session$inlined, (5Bx) obj3);
        baseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1.L$0 = obj;
        baseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1.L$1 = obj2;
        return baseMetaAiVoiceSessionStatusRepository$lastResponseId$lambda$0$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        39g r0;
        Sen sen = (Sen) this.L$0;
        Object obj2 = this.L$1;
        1HI r6 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            if (obj2 instanceof 1xe) {
                r0 = new 39g(0, (Object) null, new Dig(10, (5Bx) null), new fvC((Scg) ((MetaAiRsysSdkRealTimeSession) this.$session$inlined).A0S.getValue(), 76));
            } else {
                r0 = new 39e((Object) null);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (1wa.A02(this, r0, sen) == r6) {
                return r6;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }
}
