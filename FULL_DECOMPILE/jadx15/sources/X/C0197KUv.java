package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.qp.mca.MailboxQPJNI;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: renamed from: X.KUv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0197KUv implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final Object A04;

    public C0197KUv(Object obj, int i, int i2, int i3, int i4, long j) {
        this.$t = i4;
        this.A01 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A03 = j;
        this.A04 = obj;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        if (this.$t == 0) {
            return MailboxQPJNI.dispatchDasmOIIIJO(0, this.A01, this.A02, this.A00, this.A03, sqliteHolder);
        }
        int i = this.A02;
        4VB.A03(i);
        Object objDispatchCqlOIIJO = MailboxTamJNI.dispatchCqlOIIJO(42, this.A00, this.A01, this.A03, sqliteHolder);
        4VB.A02(i);
        return Fv3.A0l(objDispatchCqlOIIJO);
    }
}
