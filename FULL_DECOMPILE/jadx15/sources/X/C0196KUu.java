package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.search.mca.MailboxSearchJNI;

/* JADX INFO: renamed from: X.KUu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0196KUu implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final Object A04;

    public C0196KUu(C0141KSr c0141KSr, int i, int i2, int i3, long j, long j2) {
        this.$t = i3;
        this.A01 = i;
        this.A00 = i2;
        if (i3 != 0) {
            this.A03 = j;
            this.A02 = j2;
        } else {
            this.A02 = j;
            this.A03 = j2;
        }
        this.A04 = c0141KSr;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.$t;
        int i2 = this.A01;
        if (i == 0) {
            return MailboxCommunityJNI.dispatchDasmOIIJJO(82, i2, this.A00, this.A02, this.A03, sqliteHolder);
        }
        4VB.A03(i2);
        Object objDispatchCqlOIJJO = MailboxSearchJNI.dispatchCqlOIJJO(67, this.A00, this.A03, this.A02, sqliteHolder);
        4VB.A02(i2);
        return objDispatchCqlOIJJO;
    }
}
