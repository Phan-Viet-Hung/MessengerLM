package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;

/* JADX INFO: renamed from: X.KUh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0183KUh implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Pi1 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C0183KUh(Pi1 pi1, String str, String str2, long j, long j2) {
        this.A00 = j;
        this.A01 = j2;
        this.A04 = str;
        this.A03 = str2;
        this.A02 = pi1;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return MailboxPublicChatsJNI.dispatchDasmOJJOOO(10, this.A00, this.A01, this.A04, this.A03, sqliteHolder);
    }
}
