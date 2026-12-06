package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.voice.viewcreator.setting.AiVoiceSettingFetchAndMutateService;
import com.facebook.messaging.msys.thread.aibot.prefetcher.AiBotConversationHistoryPrefetcher;
import com.facebook.presence.status.data.common.datasource.StatusDeleteGraphQLDataSourceImpl;
import com.meta.metaai.shared.socialentity.data.SocialEntityProfileRemoteDataSource;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGF extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGF(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A04 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A03 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return AiVoiceSettingFetchAndMutateService.A00(null, null, (AiVoiceSettingFetchAndMutateService) this.A04, this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((AiBotConversationHistoryPrefetcher) this.A04).A00(null, null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((StatusDeleteGraphQLDataSourceImpl) this.A04).A00(null, null, null, null, this);
            default:
                return ((SocialEntityProfileRemoteDataSource) this.A04).A01(null, null, this);
        }
    }
}
