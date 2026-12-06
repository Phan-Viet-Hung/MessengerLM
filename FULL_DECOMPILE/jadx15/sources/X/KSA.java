package X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSA implements MailboxCallback {
    public final /* synthetic */ K5Z A00;
    public final /* synthetic */ JGK A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KSA(K5Z k5z, JGK jgk, Integer num, String str, String str2, String str3) {
        this.A00 = k5z;
        this.A01 = jgk;
        this.A03 = str;
        this.A05 = str2;
        this.A02 = num;
        this.A04 = str3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        csz.A0n(mailboxNullable);
        K5Z k5z = this.A00;
        JGK jgk = this.A01;
        2Or r3 = K5Z.A01(k5z, jgk);
        if (0K2.A00(r3)) {
            String str = this.A03;
            String str2 = this.A05;
            Integer num = this.A02;
            String str3 = this.A04;
            String strA0v = 7Bt.A0v(mailboxNullable.value);
            2Or r1 = K5Z.A00(r3, k5z, jgk, num, str, str2, str3, k5z.A05.A16());
            r1.A0F("thread_id", strA0v);
            r1.EAs();
        }
    }
}
