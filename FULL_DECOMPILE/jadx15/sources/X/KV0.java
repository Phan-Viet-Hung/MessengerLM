package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KV0 implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ KT2 A05;

    public KV0(KT2 kt2, int i, int i2, long j, long j2, long j3) {
        this.A01 = i;
        this.A00 = i2;
        this.A04 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A05 = kt2;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A01;
        4VB.A03(i);
        Object objDispatchCqlOIJJJO = MailboxTamJNI.dispatchCqlOIJJJO(107, this.A00, this.A04, this.A03, this.A02, sqliteHolder);
        4VB.A02(i);
        return Fv3.A0l(objDispatchCqlOIJJJO);
    }
}
