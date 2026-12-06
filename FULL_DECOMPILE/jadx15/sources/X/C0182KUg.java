package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;

/* JADX INFO: renamed from: X.KUg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0182KUg implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ KSE A03;
    public final /* synthetic */ boolean A04;

    public C0182KUg(KSE kse, int i, long j, long j2, boolean z) {
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = z;
        this.A03 = kse;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A00;
        4VB.A03(i);
        CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOJJOZ(4, this.A02, this.A01, sqliteHolder, this.A04), i);
        return Fv3.A0l(cQLResultSetA0Y == null ? null : new J7m(cQLResultSetA0Y));
    }
}
