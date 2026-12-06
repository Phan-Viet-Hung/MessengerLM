package X;

import com.facebook.fbmessagingsharewithyou.mca.MailboxFBMessagingShareWithYouJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: renamed from: X.KUq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0192KUq implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C0130KSg A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C0192KUq(C0130KSg c0130KSg, Number number, int i, long j, boolean z, boolean z2) {
        this.A00 = i;
        this.A01 = j;
        this.A03 = number;
        this.A04 = z;
        this.A05 = z2;
        this.A02 = c0130KSg;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        CQLResultSet cQLResultSet = (CQLResultSet) MailboxFBMessagingShareWithYouJNI.dispatchCqlOIJOOOOZZZ(2, this.A00, this.A01, this.A03, (Object) null, (Object) null, sqliteHolder, this.A04, this.A05, true);
        return Fv3.A0l(cQLResultSet == null ? null : new J6q(cQLResultSet));
    }
}
