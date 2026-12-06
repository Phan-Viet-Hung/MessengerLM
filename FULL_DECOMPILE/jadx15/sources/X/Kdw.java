package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.invitelink.manager.repo.local.CommunityJoinRequestLocalDataSource;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.communitymessaging.invitelink.manager.repo.local.CommunityJoinRequestLocalDataSource", f = "CommunityJoinRequestLocalDataSource.kt", l = {40, 41}, m = "updateJoinRequestState", v = TonePalette.NEUTRAL_VARIANT)
public final class Kdw extends 5zr {
    public int I$0;
    public int I$1;
    public long J$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CommunityJoinRequestLocalDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kdw(CommunityJoinRequestLocalDataSource communityJoinRequestLocalDataSource, 5Bx r2) {
        super(r2);
        this.this$0 = communityJoinRequestLocalDataSource;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A02(this, 0, 0, 0L);
    }
}
