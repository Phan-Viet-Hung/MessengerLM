package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: renamed from: X.KUp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0191KUp implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C0126KSc A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C0191KUp(C0126KSc c0126KSc, String str, int i, long j, boolean z) {
        this.A00 = i;
        this.A01 = j;
        this.A03 = str;
        this.A04 = z;
        this.A02 = c0126KSc;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i = this.A00;
        4VB.A03(i);
        Object objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOOZ(51, this.A01, this.A03, sqliteHolder, this.A04);
        4VB.A02(i);
        return objDispatchCqlOJOOZ;
    }
}
