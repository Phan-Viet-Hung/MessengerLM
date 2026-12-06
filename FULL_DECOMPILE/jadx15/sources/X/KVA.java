package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;
import com.facebook.tamreportingshim.mca.MailboxTamReportingShimJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVA implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    public KVA(Object obj, Object obj2, String str, String str2, int i, int i2, long j, long j2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A05 = str;
        this.A04 = obj2;
        this.A06 = str2;
        this.A03 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        if (this.$t != 0) {
            return Fv3.A0l(MailboxTamReportingShimJNI.dispatchCqlOIJJOOOO(1, this.A00, this.A02, this.A01, this.A05, this.A04, this.A06, sqliteHolder));
        }
        int i = this.A00;
        4VB.A03(i);
        Object objDispatchCqlOJJOOOOO = MailboxTamJNI.dispatchCqlOJJOOOOO(13, this.A02, this.A01, this.A05, this.A04, this.A06, (Object) null, sqliteHolder);
        4VB.A02(i);
        return objDispatchCqlOJJOOOOO;
    }
}
