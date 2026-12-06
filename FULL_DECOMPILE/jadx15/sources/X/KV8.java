package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KV8 implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ KTS A00;
    public final /* synthetic */ Boolean A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public KV8(KTS kts, Boolean bool, Number number, Number number2, Number number3, String str, String str2, String str3) {
        this.A02 = number;
        this.A04 = number2;
        this.A03 = number3;
        this.A05 = str;
        this.A01 = bool;
        this.A07 = str2;
        this.A06 = str3;
        this.A00 = kts;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return MailboxCommunityJNI.dispatchDasmOOOOOOOOO(64, this.A02, this.A04, this.A03, this.A05, this.A01, this.A07, this.A06, sqliteHolder);
    }
}
