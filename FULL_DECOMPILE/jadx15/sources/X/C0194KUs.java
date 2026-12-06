package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;

/* JADX INFO: renamed from: X.KUs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0194KUs implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C0133KSj A04;
    public final /* synthetic */ boolean A05;

    public C0194KUs(C0133KSj c0133KSj, int i, int i2, long j, long j2, boolean z) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = j;
        this.A02 = j2;
        this.A05 = z;
        this.A04 = c0133KSj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A00;
        4VB.A03(i);
        CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOIIIJJOZ(3, 0, this.A01, 21, this.A03, this.A02, sqliteHolder, this.A05), i);
        return Fv3.A0l(cQLResultSetA0Y == null ? null : new 9hd(cQLResultSetA0Y));
    }
}
