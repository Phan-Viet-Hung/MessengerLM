package X;

import com.facebook.fts.mca.MailboxFTSJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVD implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ KTT A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public KVD(KTT ktt, Number number, Number number2, String str, int i, int i2, long j, boolean z, boolean z2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A06 = str;
        this.A04 = number;
        this.A05 = number2;
        this.A07 = z;
        this.A08 = z2;
        this.A03 = ktt;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        CQLResultSet cQLResultSet = (CQLResultSet) MailboxFTSJNI.dispatchCqlOIIJOOOOOOZZZ(2, this.A01, this.A00, this.A02, "AdvancedCrypto", this.A06, this.A04, this.A05, (Object) null, sqliteHolder, true, this.A07, this.A08);
        return Fv3.A0l(cQLResultSet == null ? null : new J7b(cQLResultSet));
    }
}
