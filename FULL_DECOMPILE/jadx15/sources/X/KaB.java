package X;

import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaB implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$retrieveCommunityMembersFromDatabase$1$1";
    public final /* synthetic */ K1C A00;
    public final /* synthetic */ MailboxNullable A01;

    public KaB(K1C k1c, MailboxNullable mailboxNullable) {
        this.A00 = k1c;
        this.A01 = mailboxNullable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1C k1c = this.A00;
        MailboxNullable mailboxNullable = this.A01;
        csz.A0p(mailboxNullable);
        19I.A06(k1c.A02).A01();
        J7K j7k = (J7K) mailboxNullable.value;
        if (j7k != null) {
            19I.A0G(k1c.A04).execute(new KaA(k1c, j7k));
            return;
        }
        ImmutableList immutableListOf = ImmutableList.of();
        SettableFuture settableFuture = k1c.A08;
        if (settableFuture != null) {
            settableFuture.set(immutableListOf);
        }
        2Cp.A01(k1c.A06, k1c.A07);
        k1c.A0C = false;
        k1c.A0A = null;
        k1c.A08 = null;
        K1C.A00(k1c);
    }
}
