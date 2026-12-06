package X;

import com.facebook.grouplinks.mca.MailboxGroupLinksJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: renamed from: X.KUf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0181KUf implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ C0131KSh A00;
    public final /* synthetic */ Boolean A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;

    public C0181KUf(C0131KSh c0131KSh, Boolean bool, Number number, Number number2, String str) {
        this.A04 = str;
        this.A03 = number;
        this.A02 = number2;
        this.A01 = bool;
        this.A00 = c0131KSh;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return MailboxGroupLinksJNI.dispatchDasmOOOOOO(2, this.A04, this.A03, this.A02, this.A01, sqliteHolder);
    }
}
