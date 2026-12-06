package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUZ implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final String A02;

    public KUZ(Object obj, String str, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = str;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        J8Q j7x;
        int i = this.$t;
        int i2 = this.A00;
        switch (i) {
            case 0:
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOO(15, this.A02, sqliteHolder), i2);
                if (cQLResultSetA0Y == null) {
                    j7x = null;
                } else {
                    j7x = new J7o(cQLResultSetA0Y);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y2 = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOO(28, this.A02, sqliteHolder), i2);
                if (cQLResultSetA0Y2 == null) {
                    j7x = null;
                } else {
                    j7x = new J7x(cQLResultSetA0Y2);
                }
                break;
            default:
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y3 = HqA.A0Y(MailboxTamJNI.dispatchCqlOOOO(115, this.A02, (Object) null, sqliteHolder), i2);
                if (cQLResultSetA0Y3 == null) {
                    j7x = null;
                } else {
                    j7x = new J8Q(cQLResultSetA0Y3);
                }
                break;
        }
        return Fv3.A0l(j7x);
    }
}
