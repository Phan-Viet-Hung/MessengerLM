package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.copresence.mca.MailboxCopresenceJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVQ implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;

    public KVQ(KUR kur, int i, int i2, int i3, long j) {
        this.$t = i3;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = kur;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i;
        int i2;
        long j;
        int i3;
        Object objDispatchCqlOIJOO;
        switch (this.$t) {
            case 0:
                return MailboxCommunityJNI.dispatchDasmOIIJO(2, this.A01, this.A00, this.A02, sqliteHolder);
            case TonePalette.NEUTRAL /* 1 */:
                return MailboxCopresenceJNI.dispatchDasmOIIJO(0, this.A01, this.A00, this.A02, sqliteHolder);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = this.A01;
                4VB.A03(i);
                objDispatchCqlOIJOO = MailboxSearchJNI.dispatchCqlOIJO(95, this.A00, this.A02, sqliteHolder);
                4VB.A02(i);
                return objDispatchCqlOIJOO;
            case 3:
                i = this.A01;
                4VB.A03(i);
                i2 = this.A00;
                j = this.A02;
                i3 = 0;
                break;
            case 4:
                i = this.A01;
                4VB.A03(i);
                i2 = this.A00;
                j = this.A02;
                i3 = 33;
                break;
            case 5:
                i = this.A01;
                4VB.A03(i);
                objDispatchCqlOIJOO = MailboxTamJNI.dispatchCqlOIJOO(45, this.A00, this.A02, (Object) null, sqliteHolder);
                4VB.A02(i);
                return objDispatchCqlOIJOO;
            case 6:
                i = this.A01;
                4VB.A03(i);
                i2 = this.A00;
                j = this.A02;
                i3 = 4;
                break;
            default:
                i = this.A01;
                4VB.A03(i);
                i2 = this.A00;
                j = this.A02;
                i3 = 97;
                break;
        }
        objDispatchCqlOIJOO = MailboxTamJNI.dispatchCqlOIJO(i3, i2, j, sqliteHolder);
        4VB.A02(i);
        return objDispatchCqlOIJOO;
    }

    public KVQ(Object obj, int i, int i2, int i3, long j) {
        this.$t = i3;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = obj;
    }
}
