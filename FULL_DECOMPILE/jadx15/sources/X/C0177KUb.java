package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: renamed from: X.KUb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0177KUb implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C0142KSs A03;
    public final /* synthetic */ Number A04;

    public C0177KUb(C0142KSs c0142KSs, Number number, int i, long j, long j2) {
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A04 = number;
        this.A03 = c0142KSs;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return Fv3.A0l(MailboxCommunityJNI.dispatchDasmOIJJOOO(39, this.A00, this.A01, this.A02, this.A04, (Object) null, sqliteHolder));
    }
}
