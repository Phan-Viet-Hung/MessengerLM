package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.mediareceiverfetch.mca.MailboxMediaReceiverFetchJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.ranking.mca.MailboxRankingJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVP implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public KVP(KSL ksl, String str, String str2, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = ksl;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i;
        String str;
        String str2;
        String str3;
        int i2;
        switch (this.$t) {
            case 0:
                i = this.A00;
                str = this.A03;
                str2 = this.A02;
                str3 = "Retry";
                i2 = 3;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = this.A00;
                str = this.A03;
                str2 = this.A02;
                str3 = "Retry";
                i2 = 4;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int i3 = this.A00;
                4VB.A03(i3);
                CQLResultSet cQLResultSetA0Y = HqA.A0Y(MailboxOrcaJNI.dispatchCqlOOOO(18, this.A03, this.A02, sqliteHolder), i3);
                return Fv3.A0l(cQLResultSetA0Y == null ? null : new J7q(cQLResultSetA0Y));
            default:
                return MailboxRankingJNI.dispatchDasmOIOOOOOOOO(0, this.A00, (Object) null, (Object) null, (Object) null, (Object) null, (Object) null, this.A03, this.A02, sqliteHolder);
        }
        return MailboxMediaReceiverFetchJNI.dispatchCqlOIOOOO(i2, i, str, str2, str3, sqliteHolder);
    }

    public KVP(KSD ksd, String str, String str2, int i) {
        this.$t = 2;
        this.A00 = i;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = ksd;
    }
}
