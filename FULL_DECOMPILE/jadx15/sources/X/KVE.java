package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVE implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ KTU A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;

    public KVE(KTU ktu, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, List list, long j) {
        this.A00 = j;
        this.A06 = str;
        this.A03 = number;
        this.A04 = number2;
        this.A07 = str2;
        this.A09 = list;
        this.A05 = number3;
        this.A08 = str3;
        this.A02 = number4;
        this.A01 = ktu;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return Fv3.A0l(MailboxCommunityJNI.dispatchDasmOJOOOOOOOOOOOOOOZ(16, this.A00, this.A06, "", this.A03, this.A04, this.A07, this.A09, (Object) null, this.A05, this.A08, this.A02, (Object) null, (Object) null, (Object) null, sqliteHolder, false));
    }
}
