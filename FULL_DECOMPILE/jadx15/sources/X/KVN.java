package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fbmessaginginbox.mca.MailboxFBMessagingInboxJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.status.mca.MailboxStatusJNI;
import com.facebook.usersafetysettings.mca.MailboxUserSafetySettingsJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVN implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public KVN(int i, int i2, Object obj, Object obj2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = obj2;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object j8i;
        switch (this.$t) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxFBMessagingInboxJNI.dispatchCqlOIOO(6, this.A00, this.A02, sqliteHolder);
                if (cQLResultSet != null) {
                    j8i = new J6p(cQLResultSet);
                }
                return Fv3.A0l(j8i);
            case TonePalette.NEUTRAL /* 1 */:
                int i = this.A00;
                4VB.A03(i);
                CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOOO(22, this.A02, (Object) null, sqliteHolder), i);
                if (cQLResultSetA0Y != null) {
                    j8i = new J7t(cQLResultSetA0Y);
                }
                return Fv3.A0l(j8i);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int i2 = this.A00;
                4VB.A03(i2);
                CQLResultSet cQLResultSetA0Y2 = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOO(27, this.A02, sqliteHolder), i2);
                if (cQLResultSetA0Y2 != null) {
                    j8i = new J7w(cQLResultSetA0Y2);
                }
                return Fv3.A0l(j8i);
            case 3:
                int i3 = this.A00;
                4VB.A03(i3);
                Object objDispatchDasmOOO = MailboxSearchJNI.dispatchDasmOOO(11, this.A02, sqliteHolder);
                4VB.A02(i3);
                return objDispatchDasmOOO;
            case 4:
                int i4 = this.A00;
                4VB.A03(i4);
                CQLResultSet cQLResultSetA0Y3 = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOZ(15, this.A02, sqliteHolder, false), i4);
                if (cQLResultSetA0Y3 != null) {
                    j8i = new J87(cQLResultSetA0Y3);
                }
                return Fv3.A0l(j8i);
            case 5:
                int i5 = this.A00;
                4VB.A03(i5);
                CQLResultSet cQLResultSetA0Y4 = HqA.A0Y(MailboxSearchJNI.dispatchCqlOOOOZZZ(77, this.A02, (Object) null, sqliteHolder, true, true, true), i5);
                if (cQLResultSetA0Y4 != null) {
                    j8i = new J8I(cQLResultSetA0Y4);
                }
                return Fv3.A0l(j8i);
            case 6:
                return MailboxStatusJNI.dispatchDasmOIOO(5, this.A00, this.A02, sqliteHolder);
            default:
                j8i = MailboxUserSafetySettingsJNI.dispatchCqlOIOO(3, this.A00, this.A02, sqliteHolder);
                return Fv3.A0l(j8i);
        }
        j8i = null;
        return Fv3.A0l(j8i);
    }

    public KVN(HsZ hsZ, Object obj, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = obj;
        this.A01 = hsZ;
    }
}
