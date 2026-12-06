package X;

import com.facebook.communitymessagingtrending.mca.MailboxCommunityMessagingTrendingJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: renamed from: X.KUd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0179KUd implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ KS8 A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C0179KUd(KS8 ks8, int i, int i2, boolean z, boolean z2) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = z;
        this.A04 = z2;
        this.A02 = ks8;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        CQLResultSet cQLResultSet = (CQLResultSet) MailboxCommunityMessagingTrendingJNI.dispatchCqlOIIIOZZ(1, this.A01, 0, this.A00, sqliteHolder, this.A03, this.A04);
        return Fv3.A0l(cQLResultSet == null ? null : new J7U(cQLResultSet));
    }
}
