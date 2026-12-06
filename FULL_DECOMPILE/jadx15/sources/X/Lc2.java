package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Lc2 extends DataClassSuper {
    public long A00;
    public ThreadKey A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Lc2) {
                Lc2 lc2 = (Lc2) obj;
                if (!csz.areEqual(this.A04, lc2.A04) || !csz.areEqual(this.A08, lc2.A08) || !csz.areEqual(this.A06, lc2.A06) || !csz.areEqual(this.A05, lc2.A05) || this.A00 != lc2.A00 || !csz.areEqual(this.A07, lc2.A07) || !csz.areEqual(this.A01, lc2.A01) || !csz.areEqual(this.A03, lc2.A03) || !csz.areEqual(this.A02, lc2.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A01, 002.A06(this.A07, Dhl.A03(this.A00, 002.A06(this.A05, 002.A06(this.A06, 002.A06(this.A08, 18k.A0A(this.A04))))))) + 002.A04(this.A03)) * 31) + 18l.A04(this.A02);
    }
}
