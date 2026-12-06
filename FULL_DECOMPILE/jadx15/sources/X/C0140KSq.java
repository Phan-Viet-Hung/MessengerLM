package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* JADX INFO: renamed from: X.KSq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0140KSq implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C0140KSq(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.$t = i;
        this.A05 = obj4;
        this.A04 = obj3;
        this.A01 = obj5;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String strA03;
        String string;
        Object obj2;
        switch (this.$t) {
            case 0:
                int i = ((990) obj).A00;
                K5M k5m = (K5M) this.A05;
                4kF r3 = (4kF) 19I.A0F(k5m.A09);
                if (i == 0) {
                    r3.A03("fetch_join_flow_data_with_community_id_succeed");
                    4HW.A1R(this.A01);
                    return;
                } else {
                    r3.A02(Long.valueOf(this.A00), (Long) this.A02, "failed_to_fetch_community_join_info");
                    Dhh.A1G(this.A04);
                    HqD.A13(k5m.A00, k5m.A0I);
                    return;
                }
            case TonePalette.NEUTRAL /* 1 */:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                csz.A0q(mailboxNullable, 0);
                ThreadKey threadKey = (ThreadKey) this.A04;
                5Hh r4 = (5Hh) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                String strValueOf = String.valueOf(this.A00);
                6BW r0 = (6BW) mailboxNullable.value;
                if (r0 != null) {
                    strA03 = 6BW.A03(r0, 0);
                    if (strA03 == null) {
                        throw 001.A0P();
                    }
                } else {
                    strA03 = null;
                }
                CwG.A00(fbUserSession, threadKey, r4, strValueOf, strA03);
                return;
            default:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                2Or r1 = (2Or) this.A02;
                UAQ uaq = (UAQ) this.A01;
                if (mailboxNullable2 == null || (obj2 = mailboxNullable2.value) == null || (string = obj2.toString()) == null) {
                    string = "-1";
                }
                Uu7.A01(r1, (4So) this.A04, uaq, (U9z) this.A03, string, this.A00);
                return;
        }
    }
}
