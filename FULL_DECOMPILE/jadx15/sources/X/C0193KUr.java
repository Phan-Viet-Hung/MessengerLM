package X;

import com.facebook.grouplinks.mca.MailboxGroupLinksJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: renamed from: X.KUr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0193KUr implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ KT5 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C0193KUr(KT5 kt5, String str, String str2, String str3, String str4, int i) {
        this.A00 = i;
        this.A04 = str;
        this.A02 = str2;
        this.A05 = str3;
        this.A03 = str4;
        this.A01 = kt5;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return MailboxGroupLinksJNI.dispatchDasmOIJOOOOOOZ(3, this.A00, 0L, this.A04, this.A02, (Object) null, this.A05, this.A03, sqliteHolder, false);
    }
}
