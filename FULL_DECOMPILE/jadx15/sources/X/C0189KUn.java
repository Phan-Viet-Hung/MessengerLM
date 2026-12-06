package X;

import com.facebook.businessinbox.mca.MailboxBusinessInboxJNI;
import com.facebook.messengersafebrowsing.mca.MailboxMessengerSafeBrowsingJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KUn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0189KUn implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C0189KUn(Object obj, Object obj2, String str, String str2, int i) {
        this.$t = i;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        if (this.$t == 0) {
            return MailboxBusinessInboxJNI.dispatchDasmOOOOO(0, this.A03, this.A02, this.A01, sqliteHolder);
        }
        Object[] objArr = (Object[]) MailboxMessengerSafeBrowsingJNI.dispatchCqlOOOO(24, this.A01, this.A02, this.A03);
        Boolean bool = (Boolean) objArr[0];
        Object obj = objArr[1];
        Jkn jkn = new Jkn();
        jkn.A00 = bool;
        jkn.A01 = obj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jkn;
    }
}
