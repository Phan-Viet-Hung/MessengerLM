package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.search.mca.MailboxSearchJNI;

/* JADX INFO: renamed from: X.KUa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0176KUa implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ KS2 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public C0176KUa(KS2 ks2, String str, int i, boolean z) {
        this.A00 = i;
        this.A02 = str;
        this.A03 = z;
        this.A01 = ks2;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A00;
        4VB.A03(i);
        CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOZ(7, this.A02, sqliteHolder, this.A03), i);
        return Fv3.A0l(cQLResultSetA0Y == null ? null : new J83(cQLResultSetA0Y));
    }
}
