package X;

import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepositoryKt;
import com.facebook.messaging.homebase.repository.nativeimpl.NativeHomebaseSharingService;
import com.facebook.messaging.notify.modularsync.E2eeAppLayerNotificationDispatcher;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeD extends 5zr {
    public final int $t;
    public int A00;
    public long A01;
    public long A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeD(int i, 5Bx r2) {
        super(r2);
        this.$t = i;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((NestedScrollNode) this.A04).EwR(this, 0L, 0L);
            case TonePalette.NEUTRAL /* 1 */:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return MetaAiFolderGraphQLRepositoryKt.A00((FbUserSession) null, this, 0L, 0L);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return MetaAiFolderGraphQLRepositoryKt.A01((FbUserSession) null, this, 0L, 0L);
            case 3:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                Object objEIU = ((NativeHomebaseSharingService) this.A04).EIU(this, 0L, 0L);
                return objEIU == 1HI.A02 ? objEIU : new 04J(objEIU);
            default:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return E2eeAppLayerNotificationDispatcher.A02((E2eeAppLayerNotificationDispatcher) this.A04, this, 0L, 0L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeD(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A04 = obj;
    }
}
