package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTO implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    public KTO(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i, long j) {
        this.$t = i;
        this.A07 = obj3;
        this.A03 = obj;
        this.A06 = obj5;
        this.A02 = obj4;
        this.A01 = obj6;
        this.A04 = obj2;
        this.A00 = j;
        this.A05 = obj7;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object obj2;
        if (this.$t == 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A04, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "GetThreadWindowMessages", new KV2(this, (Boolean) this.A07, (Number) this.A06, (Number) this.A03, (Number) this.A02, (Number) this.A05, this.A00));
            return;
        }
        if (((990) obj).A00 == 0) {
            ((4kF) 19I.A0F(((K5M) this.A07).A09)).A03("fetch_join_flow_data_with_community_id_succeed");
            4HW.A1R(this.A06);
            return;
        }
        Long l = (Long) this.A02;
        if (l != null && (obj2 = this.A01) != null) {
            30y r9 = (30y) this.A04;
            long j = this.A00;
            r9.A0D(new C0140KSq(0, j, l, this.A03, this.A05, this.A07, obj2), j, 0L);
        } else {
            K5M k5m = (K5M) this.A07;
            ((4kF) 19I.A0F(k5m.A09)).A02(Long.valueOf(this.A00), l, "failed_to_fetch_community_join_info");
            Dhh.A1G(this.A05);
            HqD.A13(k5m.A00, k5m.A0I);
        }
    }
}
