package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUX implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0113KRp A01;
    public final /* synthetic */ boolean A02;

    public KUX(C0113KRp c0113KRp, int i, boolean z) {
        this.A00 = i;
        this.A02 = z;
        this.A01 = c0113KRp;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A00;
        4VB.A03(i);
        Object objDispatchCqlOOZ = MailboxTamJNI.dispatchCqlOOZ(99, sqliteHolder, this.A02);
        4VB.A02(i);
        return objDispatchCqlOOZ;
    }
}
