package X;

import com.facebook.inbox.mca.MailboxInboxJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KV2 implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ KTO A01;
    public final /* synthetic */ Boolean A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;

    public KV2(KTO kto, Boolean bool, Number number, Number number2, Number number3, Number number4, long j) {
        this.A00 = j;
        this.A06 = number;
        this.A04 = number2;
        this.A03 = number3;
        this.A05 = number4;
        this.A02 = bool;
        this.A01 = kto;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return Fv3.A0l(MailboxInboxJNI.dispatchCqlOJOOOOOO(4, this.A00, this.A06, this.A04, this.A03, this.A05, this.A02, sqliteHolder));
    }
}
