package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.search.mca.MailboxSearchJNI;

/* JADX INFO: renamed from: X.KUw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0198KUw implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C0198KUw(C0138KSo c0138KSo, Number number, String str, int i, int i2, int i3) {
        this.$t = i3;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = str;
        this.A03 = number;
        this.A02 = c0138KSo;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        OUm j8b;
        int i = this.$t;
        int i2 = this.A00;
        4VB.A03(i2);
        int i3 = this.A01;
        String str = this.A04;
        Object obj = this.A03;
        if (i != 0) {
            CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxSearchJNI.dispatchCqlOIOOO(32, i3, str, obj, sqliteHolder), i2);
            if (cQLResultSetA0Y != null) {
                j8b = new OUm(cQLResultSetA0Y);
            } else {
                j8b = null;
            }
        } else {
            CQLResultSet cQLResultSetA0Y2 = HqA.A0Y(MailboxSearchJNI.dispatchCqlOIOOO(29, i3, str, obj, sqliteHolder), i2);
            if (cQLResultSetA0Y2 != null) {
                j8b = new J8B(cQLResultSetA0Y2);
            } else {
                j8b = null;
            }
        }
        return Fv3.A0l(j8b);
    }
}
