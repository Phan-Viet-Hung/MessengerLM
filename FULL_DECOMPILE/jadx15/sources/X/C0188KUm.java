package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.cuckoo.mca.MailboxCuckooJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.search.mca.MailboxSearchJNI;

/* JADX INFO: renamed from: X.KUm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0188KUm implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C0188KUm(Object obj, Object obj2, String str, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = obj2;
        this.A03 = str;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        J8C j8a;
        int i = this.$t;
        int i2 = this.A00;
        switch (i) {
            case 0:
                return MailboxCuckooJNI.dispatchDasmOIOOO(5, i2, this.A03, this.A02, sqliteHolder);
            case TonePalette.NEUTRAL /* 1 */:
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOOO(17, this.A02, this.A03, sqliteHolder), i2);
                if (cQLResultSetA0Y != null) {
                    j8a = new J7p(cQLResultSetA0Y);
                }
                return Fv3.A0l(j8a);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y2 = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOO(16, this.A03, this.A02, sqliteHolder), i2);
                if (cQLResultSetA0Y2 != null) {
                    j8a = new J88(cQLResultSetA0Y2);
                }
                return Fv3.A0l(j8a);
            case 3:
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y3 = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOO(22, this.A03, this.A02, sqliteHolder), i2);
                if (cQLResultSetA0Y3 != null) {
                    j8a = new J8A(cQLResultSetA0Y3);
                }
                return Fv3.A0l(j8a);
            default:
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y4 = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOO(33, this.A03, this.A02, sqliteHolder), i2);
                if (cQLResultSetA0Y4 != null) {
                    j8a = new J8C(cQLResultSetA0Y4);
                }
                return Fv3.A0l(j8a);
        }
        j8a = null;
        return Fv3.A0l(j8a);
    }
}
