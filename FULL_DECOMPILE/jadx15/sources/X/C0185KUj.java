package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: renamed from: X.KUj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0185KUj implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final boolean A03;

    public C0185KUj(Object obj, int i, int i2, long j, boolean z) {
        this.$t = i2;
        this.A00 = i;
        this.A01 = j;
        this.A03 = z;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i;
        long j;
        boolean z;
        int i2;
        Object objDispatchCqlOJOZ;
        switch (this.$t) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOIJOZ(38, this.A00, this.A01, sqliteHolder, this.A03);
                return Fv3.A0l(cQLResultSet == null ? null : new J7L(cQLResultSet));
            case TonePalette.NEUTRAL /* 1 */:
                i = this.A00;
                4VB.A03(i);
                objDispatchCqlOJOZ = MailboxSearchJNI.dispatchCqlOJOZ(68, this.A01, sqliteHolder, this.A03);
                4VB.A02(i);
                return objDispatchCqlOJOZ;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = this.A00;
                4VB.A03(i);
                j = this.A01;
                z = this.A03;
                i2 = 50;
                break;
            default:
                i = this.A00;
                4VB.A03(i);
                j = this.A01;
                z = this.A03;
                i2 = 68;
                break;
        }
        objDispatchCqlOJOZ = MailboxTamJNI.dispatchCqlOJOZ(i2, j, sqliteHolder, z);
        4VB.A02(i);
        return objDispatchCqlOJOZ;
    }
}
