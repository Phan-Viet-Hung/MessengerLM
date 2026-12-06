package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KV5 implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public KV5(Object obj, Object obj2, Object obj3, String str, int i, int i2, long j) {
        this.$t = i2;
        this.A00 = i;
        this.A01 = j;
        this.A03 = obj3;
        this.A04 = obj2;
        this.A05 = str;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        if (this.$t == 0) {
            return MailboxCommunityJNI.dispatchDasmOIJOOOO(97, this.A00, this.A01, this.A03, this.A04, this.A05, sqliteHolder);
        }
        int i = this.A00;
        4VB.A03(i);
        Object objDispatchCqlOIJOOOOOOOO = MailboxTamJNI.dispatchCqlOIJOOOOOOOO(38, 0, this.A01, this.A05, (Object) null, (Object) null, this.A04, this.A03, (Object) null, (Object) null, sqliteHolder);
        4VB.A02(i);
        return objDispatchCqlOIJOOOOOOOO;
    }
}
