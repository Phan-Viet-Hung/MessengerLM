package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.invitelink.manager.repo.local.CommunityJoinRequestLocalDataSource;
import com.facebook.messaging.homebase.repository.nativeimpl.NativeHomebaseSharingService;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryDatabaseHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeC extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public long A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeC(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A04 = obj;
    }

    public static Object A00(Object obj, KeC keC) {
        keC.A03 = obj;
        keC.A01 |= Integer.MIN_VALUE;
        return keC.A04;
    }

    public final Object invokeSuspend(Object obj) {
        Object objFQT;
        int i = this.$t;
        Object objA00 = A00(obj, this);
        switch (i) {
            case 0:
                return CommunityJoinRequestLocalDataSource.A00((CommunityJoinRequestLocalDataSource) objA00, this, 0, 0L);
            case TonePalette.NEUTRAL /* 1 */:
                return CommunityJoinRequestLocalDataSource.A01((CommunityJoinRequestLocalDataSource) objA00, this, 0, 0L);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                objFQT = ((NativeHomebaseSharingService) objA00).AQd(this, 0, 0L);
                break;
            case 3:
                objFQT = ((NativeHomebaseSharingService) objA00).FQT(this, 0, 0L);
                break;
            default:
                return MetaAiThreadSummaryDatabaseHelper.A01((MetaAiThreadSummaryDatabaseHelper) objA00, this, 0, 0L);
        }
        return objFQT == 1HI.A02 ? objFQT : new 04J(objFQT);
    }
}
