package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KV9 implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ KTL A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public KV9(KTL ktl, Boolean bool, Number number, String str, List list, int i, long j, long j2) {
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A05 = number;
        this.A04 = bool;
        this.A06 = str;
        this.A07 = list;
        this.A03 = ktl;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return MailboxCommunityJNI.dispatchDasmOIJJOOOOO(76, this.A00, this.A01, this.A02, this.A05, this.A04, this.A06, this.A07, sqliteHolder);
    }
}
