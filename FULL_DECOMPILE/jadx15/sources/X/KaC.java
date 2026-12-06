package X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaC implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$retrieveCommunityMembersRangeFromDatabase$1$1";
    public final /* synthetic */ K1C A00;
    public final /* synthetic */ MailboxNullable A01;

    public KaC(K1C k1c, MailboxNullable mailboxNullable) {
        this.A00 = k1c;
        this.A01 = mailboxNullable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1C k1c = this.A00;
        MailboxNullable mailboxNullable = this.A01;
        csz.A0p(mailboxNullable);
        19I.A06(k1c.A02).A01();
        6BW r4 = (6BW) mailboxNullable.value;
        if (r4 != null) {
            if (18k.A04(r4) > 0) {
                boolean z = r4.resultSet.getBoolean(0, 0);
                boolean z2 = r4.resultSet.getBoolean(0, 0);
                if (z || z2) {
                    return;
                }
            }
            19I.A06(k1c.A02).A01();
            if (k1c.A0D) {
                return;
            }
            k1c.A0D = true;
            30y r3 = k1c.A01;
            String str = k1c.A09;
            if (str == null) {
                throw 001.A0P();
            }
            long j = Long.parseLong(str);
            int i = K1C.A0G.value;
            QJa qJa = QJa.A00;
            Hqd hqdA00 = Hqd.A00(k1c, 15);
            5He r0 = 18k.A0a(r3, 0);
            MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r0, hqdA00);
            if (r0.Faj(new C0150KTa(r3, mailboxFutureImplA05, null, null, null, qJa, i, 0, j, true, false, false, false))) {
                return;
            }
            mailboxFutureImplA05.cancel(false);
        }
    }
}
