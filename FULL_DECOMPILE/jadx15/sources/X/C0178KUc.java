package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: renamed from: X.KUc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0178KUc implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ KS6 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C0178KUc(KS6 ks6, String str, String str2, String str3, String str4) {
        this.A02 = str;
        this.A04 = str2;
        this.A01 = str3;
        this.A03 = str4;
        this.A00 = ks6;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return Fv3.A0l(MailboxCommunityJNI.dispatchDasmOOOOOO(78, this.A02, this.A04, this.A01, this.A03, sqliteHolder));
    }
}
