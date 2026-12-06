package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: renamed from: X.KUo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0190KUo implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C0124KSa A03;
    public final /* synthetic */ String A04;

    public C0190KUo(C0124KSa c0124KSa, String str, int i, int i2, long j) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A04 = str;
        this.A03 = c0124KSa;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A01;
        4VB.A03(i);
        Object objDispatchCqlOIIJOO = MailboxTamJNI.dispatchCqlOIIJOO(98, this.A00, 0, this.A02, this.A04, sqliteHolder);
        4VB.A02(i);
        return objDispatchCqlOIIJOO;
    }
}
