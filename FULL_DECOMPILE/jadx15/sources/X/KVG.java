package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.search.mca.MailboxSearchJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVG implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ KTW A01;
    public final /* synthetic */ Object A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public KVG(KTW ktw, Object obj, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A00 = i;
        this.A03 = str;
        this.A02 = obj;
        this.A06 = z;
        this.A08 = z2;
        this.A05 = z3;
        this.A09 = z4;
        this.A07 = z5;
        this.A04 = z6;
        this.A01 = ktw;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A00;
        4VB.A03(i);
        CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOOZZZZZZZ(41, this.A03, this.A02, sqliteHolder, this.A06, this.A08, this.A05, true, this.A09, this.A07, this.A04), i);
        return Fv3.A0l(cQLResultSetA0Y == null ? null : new J8F(cQLResultSetA0Y));
    }
}
