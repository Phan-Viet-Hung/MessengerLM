package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;
import com.facebook.search.mca.MailboxSearchJNI;

/* JADX INFO: renamed from: X.KUz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0201KUz implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public C0201KUz(Object obj, Object obj2, String str, String str2, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = str;
        this.A02 = obj2;
        this.A04 = str2;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        if (this.$t == 0) {
            return MailboxPublicChatsJNI.dispatchDasmOIOOOO(13, this.A00, this.A02, this.A04, this.A03, sqliteHolder);
        }
        int i = this.A00;
        4VB.A03(i);
        CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOOO(21, this.A03, this.A02, this.A04, sqliteHolder), i);
        return Fv3.A0l(cQLResultSetA0Y == null ? null : new J89(cQLResultSetA0Y));
    }
}
