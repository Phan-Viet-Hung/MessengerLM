package X;

import com.facebook.attachments.mca.MailboxAttachmentsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KUy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0200KUy implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public C0200KUy(Object obj, String str, String str2, int i, int i2, long j) {
        this.$t = i2;
        this.A00 = i;
        this.A01 = j;
        this.A04 = str;
        this.A03 = str2;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        if (this.$t == 0) {
            return MailboxAttachmentsJNI.dispatchCqlOIJOOO(1, this.A00, this.A01, this.A04, this.A03, sqliteHolder);
        }
        int i = this.A00;
        4VB.A03(i);
        Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOJOOOO(95, this.A01, this.A03, (Object) null, this.A04, sqliteHolder);
        String str = (String) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        4VB.A02(i);
        Jkr jkr = new Jkr();
        jkr.A01 = str;
        jkr.A00 = bool;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jkr;
    }
}
