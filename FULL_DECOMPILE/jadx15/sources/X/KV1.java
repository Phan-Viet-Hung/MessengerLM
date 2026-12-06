package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KV1 implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ KT3 A04;
    public final /* synthetic */ Number A05;

    public KV1(KT3 kt3, Number number, int i, long j, long j2, long j3) {
        this.A00 = i;
        this.A03 = j;
        this.A02 = j2;
        this.A01 = j3;
        this.A05 = number;
        this.A04 = kt3;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A00;
        4VB.A03(i);
        Object objDispatchCqlOJJJOOO = MailboxTamJNI.dispatchCqlOJJJOOO(30, this.A03, this.A02, this.A01, this.A05, "USD", sqliteHolder);
        4VB.A02(i);
        return Fv3.A0l(objDispatchCqlOJJJOOO);
    }
}
