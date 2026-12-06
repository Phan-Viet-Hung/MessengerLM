package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.msys.repo.local.CommunityNotificationSettingLocalDataSource;
import com.facebook.messaging.montage.viewer.unreadmidcard.UnreadThreadsLoader;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryDatabaseHelper;

/* JADX INFO: renamed from: X.Kdy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0418Kdy extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0418Kdy(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A05 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A04 = obj;
        this.A01 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((CommunityNotificationSettingLocalDataSource) this.A05).A00(this, 0, 0L, 0L);
            case TonePalette.NEUTRAL /* 1 */:
                return ((UnreadThreadsLoader) this.A05).A03(this, 0, 0L, 0L);
            default:
                return MetaAiThreadSummaryDatabaseHelper.A00((MetaAiThreadSummaryDatabaseHelper) this.A05, this);
        }
    }
}
