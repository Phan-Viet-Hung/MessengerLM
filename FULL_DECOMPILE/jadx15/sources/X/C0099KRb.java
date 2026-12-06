package X;

import java.util.Set;

/* JADX INFO: renamed from: X.KRb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0099KRb implements 60H {
    public final int $t;
    public final int A00;
    public final Object A01;

    public C0099KRb(Object obj, int i, int i2) {
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    public final void F8S(Set set) {
        int i = this.$t;
        boolean zContains = set.contains("temp_message_attachment_list_attachments_in_range");
        if (i != 0) {
            if (zContains) {
                HtQ.A01((HtQ) this.A01, this.A00, false);
            }
        } else if (zContains) {
            J0p.A03((J0p) this.A01, (Integer) null, Integer.valueOf(this.A00));
        }
    }

    public /* synthetic */ void F8T(Set set, java.util.Map map) {
    }
}
