package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.quicksnap.creation.engine.MsgrQuicksnapEngineWorkerRuns;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import com.meta.metaai.voicecard.bizagent.service.MetaAiBizAgentNetworkService;
import com.meta.metaai.voicecard.conversationstarters.service.MetaAiConversationStartersNetworkService;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGV extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public long A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGV(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A07 = obj;
    }

    public static Object A00(Object obj, NGV ngv) {
        ngv.A06 = obj;
        ngv.A01 |= Integer.MIN_VALUE;
        return ngv.A07;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                return ((MsgrQuicksnapEngineWorkerRuns) A00(obj, this)).A03(this, 0L);
            case TonePalette.NEUTRAL /* 1 */:
                return ((MetaAiThreadSummaryRepository) A00(obj, this)).A01(this, 0, 0L);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MetaAiThreadSummarySingletonRepository.A00((MetaAiThreadSummarySingletonRepository) A00(obj, this), this, 0, 0L);
            case 3:
                return ((MetaAiBizAgentNetworkService) A00(obj, this)).A00((String) null, (List) null, this, 0);
            default:
                return ((MetaAiConversationStartersNetworkService) A00(obj, this)).A00(null, null, this, 0);
        }
    }
}
