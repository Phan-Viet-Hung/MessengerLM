package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.communitymessaging.invitelink.manager.repo.remote.CommunityJoinRequestRemoteDataSource;
import com.facebook.presence.note.music.lyrics.GraphQLLyricsDataSource;
import com.facebook.xapp.messaging.common.mailbox.threadtheme.fetch.MailboxThreadThemeExtKt;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeI extends 5zr {
    public final int $t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeI(5Bx r2) {
        super(r2);
        this.$t = 4;
    }

    public static Object A00(Object obj, KeI keI) {
        keI.A03 = obj;
        keI.A00 |= Integer.MIN_VALUE;
        return keI.A04;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                return ((MobiClawE2EESemanticSearchBackendImpl) A00(obj, this)).A02(0L, (String) null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return AiBotImmersiveRepository.A00(null, (AiBotImmersiveRepository) A00(obj, this), this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((CommunityJoinRequestRemoteDataSource) A00(obj, this)).A00(this, 0L);
            case 3:
                return ((GraphQLLyricsDataSource) A00(obj, this)).Ap5(this, 0L);
            case 4:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return MailboxThreadThemeExtKt.A00((9Q5) null, this, 0L);
            default:
                return ((MEmuNetworkService) A00(obj, this)).A0C(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeI(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A04 = obj;
    }
}
