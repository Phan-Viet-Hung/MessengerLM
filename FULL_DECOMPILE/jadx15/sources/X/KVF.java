package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVF implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ KTV A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;

    public KVF(KTV ktv, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, List list, long j) {
        this.A00 = j;
        this.A08 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A09 = list;
        this.A02 = number;
        this.A04 = number2;
        this.A07 = str4;
        this.A03 = number3;
        this.A01 = ktv;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return MailboxCommunityJNI.dispatchDasmOJOOOOOOOOOO(17, this.A00, this.A08, this.A05, this.A06, this.A09, this.A02, this.A04, this.A07, (Object) null, this.A03, sqliteHolder);
    }
}
