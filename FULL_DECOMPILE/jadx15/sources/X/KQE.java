package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.publicchats.plugins.threaddetails.fubssubscribesettingsrow.FubsSubscribeSettingsRow;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQE implements DYq {
    public final int $t;
    public final Object A00;
    public final String A01;

    public KQE(String str, Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    public void Ejq() {
        if (this.$t == 0) {
            RZH rzh = (RZH) this.A00;
            String str = this.A01;
            Qum qum = rzh.A00;
            CallerContext callerContext = Qum.A11;
            1TJ r1 = qum.A0A;
            if (r1 == null || !r1.A08) {
                return;
            }
            r1.A0C.remove(str);
        }
    }

    public void FGh() {
        if (this.$t != 0) {
            FubsSubscribeSettingsRow.A00(Gre.A02, (FubsSubscribeSettingsRow) this.A00, this.A01);
            return;
        }
        RZH rzh = (RZH) this.A00;
        String str = this.A01;
        Qum qum = rzh.A00;
        CallerContext callerContext = Qum.A11;
        1TJ r1 = qum.A0A;
        if (r1 == null || !r1.A08) {
            return;
        }
        r1.A0C.add(str);
        1TJ.A04(r1);
    }
}
