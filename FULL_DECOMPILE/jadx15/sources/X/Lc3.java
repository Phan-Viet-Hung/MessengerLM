package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Lc3 extends DataClassSuper {
    public long A00;
    public MsgrQuicksnapMedia A01;
    public EnumC4067MAm A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Lc3) {
                Lc3 lc3 = (Lc3) obj;
                if (!csz.areEqual(this.A04, lc3.A04) || this.A00 != lc3.A00 || !csz.areEqual(this.A05, lc3.A05) || !csz.areEqual(this.A01, lc3.A01) || this.A02 != lc3.A02 || this.A06 != lc3.A06 || this.A08 != lc3.A08 || this.A07 != lc3.A07 || !csz.areEqual(this.A03, lc3.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A07, 2n6.A03(this.A08, 2n6.A03(this.A06, 002.A05(this.A02, 002.A05(this.A01, 002.A06(this.A05, Dhl.A03(this.A00, 18k.A0A(this.A04)))))))) + 18o.A03(this.A03);
    }
}
