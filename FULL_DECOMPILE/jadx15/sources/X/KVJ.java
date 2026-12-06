package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVJ implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C0150KTa A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;

    public KVJ(C0150KTa c0150KTa, Number number, Number number2, String str, List list, int i, int i2, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A06 = str;
        this.A07 = list;
        this.A04 = number;
        this.A05 = number2;
        this.A09 = z;
        this.A08 = z2;
        this.A0B = z3;
        this.A0A = z4;
        this.A03 = c0150KTa;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        CQLResultSet cQLResultSet = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOIIJJOOOOOZZZZ(37, this.A01, this.A00, this.A02, 0L, this.A06, this.A07, this.A04, this.A05, sqliteHolder, this.A09, this.A08, this.A0B, this.A0A);
        return Fv3.A0l(cQLResultSet == null ? null : new J7K(cQLResultSet));
    }
}
