package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messagelist.mca.MailboxMessageListJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;

/* JADX INFO: renamed from: X.KUk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0186KUk implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C0186KUk(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object j7u;
        switch (this.$t) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxMessageListJNI.dispatchCqlOIOOO(52, this.A00, this.A03, this.A02, sqliteHolder);
                if (cQLResultSet == null) {
                    j7u = null;
                } else {
                    j7u = new J7g(cQLResultSet);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int i = this.A00;
                4VB.A03(i);
                j7u = MailboxOrcaJNI.dispatchCqlOOOOZ(21, this.A03, this.A02, sqliteHolder, true);
                4VB.A02(i);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int i2 = this.A00;
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOOO(23, this.A03, this.A02, sqliteHolder), i2);
                if (cQLResultSetA0Y == null) {
                    j7u = null;
                } else {
                    j7u = new J7u(cQLResultSetA0Y);
                }
                break;
            default:
                int i3 = this.A00;
                4VB.A03(i3);
                CQLResultSet cQLResultSetA0Y2 = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOOO(26, this.A03, this.A02, sqliteHolder), i3);
                if (cQLResultSetA0Y2 == null) {
                    j7u = null;
                } else {
                    j7u = new J7v(cQLResultSetA0Y2);
                }
                break;
        }
        return Fv3.A0l(j7u);
    }
}
