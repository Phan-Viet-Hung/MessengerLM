package com.facebook.messaging.threadview.summary.repository;

import X.04M;
import X.18k;
import X.1HI;
import X.5Bx;
import X.AbstractC1601L6u;
import X.C5235MkF;
import X.C6365NCp;
import X.NIK;
import X.Vuz;
import X.fum;
import X.fvE;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryEntrypointClickUtils$mayBeInitiateThreadSummaryRequest$1", f = "MetaAiThreadSummaryEntrypointClickUtils.kt", l = {FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP, 54}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MetaAiThreadSummaryEntrypointClickUtils$mayBeInitiateThreadSummaryRequest$1 extends Vuz implements fum {
    public final /* synthetic */ C5235MkF $metaAiThreadSummaryPerfLogger;
    public final /* synthetic */ MetaAiThreadSummarySingletonRepository $metaAiThreadSummarySingletonRepository;
    public final /* synthetic */ long $startTimestampMs;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ int $unreadMessageCount;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiThreadSummaryEntrypointClickUtils$mayBeInitiateThreadSummaryRequest$1(ThreadKey threadKey, MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository, C5235MkF c5235MkF, 5Bx r5, int i, long j) {
        super(2, r5);
        this.$threadKey = threadKey;
        this.$metaAiThreadSummarySingletonRepository = metaAiThreadSummarySingletonRepository;
        this.$startTimestampMs = j;
        this.$unreadMessageCount = i;
        this.$metaAiThreadSummaryPerfLogger = c5235MkF;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        ThreadKey threadKey = this.$threadKey;
        MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = this.$metaAiThreadSummarySingletonRepository;
        long j = this.$startTimestampMs;
        return new MetaAiThreadSummaryEntrypointClickUtils$mayBeInitiateThreadSummaryRequest$1(threadKey, metaAiThreadSummarySingletonRepository, this.$metaAiThreadSummaryPerfLogger, r10, this.$unreadMessageCount, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        1HI r5 = 1HI.A02;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                04M.A01(obj);
            } else {
                if (i != 2) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        boolean zA1G = this.$threadKey.A1G();
        MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = this.$metaAiThreadSummarySingletonRepository;
        if (zA1G) {
            long j = this.$startTimestampMs;
            int i2 = this.$unreadMessageCount;
            this.label = 1;
            obj = metaAiThreadSummarySingletonRepository.A02(this, i2, j);
            if (obj == r5) {
                return r5;
            }
        } else {
            obj = metaAiThreadSummarySingletonRepository.A03(this.$startTimestampMs);
        }
        fvE fveA0h = AbstractC1601L6u.A0h(new NIK(this.$metaAiThreadSummaryPerfLogger, null, 12), obj);
        C6365NCp c6365NCp = C6365NCp.A00;
        this.L$0 = null;
        this.label = 2;
        if (fveA0h.collect(c6365NCp, this) == r5) {
            return r5;
        }
        return Unit.INSTANCE;
    }
}
