package X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVI implements MailboxFeature.DbConnectionResolutionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ KTZ A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;
    public final /* synthetic */ List A0A;
    public final /* synthetic */ boolean A0B;

    public KVI(KTZ ktz, Boolean bool, Number number, Number number2, String str, String str2, String str3, List list, List list2, int i, long j, boolean z) {
        this.A00 = i;
        this.A01 = j;
        this.A09 = list;
        this.A03 = bool;
        this.A07 = str;
        this.A06 = str2;
        this.A05 = number;
        this.A08 = str3;
        this.A0A = list2;
        this.A04 = number2;
        this.A0B = z;
        this.A02 = ktz;
    }

    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        return MailboxCommunityJNI.dispatchDasmOIJJOOOOOOOOOOZ(47, this.A00, this.A01, 0L, this.A09, this.A03, this.A07, this.A06, this.A05, this.A08, this.A0A, this.A04, (Object) null, sqliteHolder, this.A0B);
    }
}
