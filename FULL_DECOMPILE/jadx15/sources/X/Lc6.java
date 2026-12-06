package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Lc6 extends DataClassSuper {
    public 1PX A00;
    public 1PX A01;
    public 1PX A02;
    public 1PX A03;
    public 1PX A04;
    public 2np A05;
    public List A06;
    public List A07;
    public List A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Lc6) {
                Lc6 lc6 = (Lc6) obj;
                if (!csz.areEqual(this.A01, lc6.A01) || !csz.areEqual(this.A00, lc6.A00) || !csz.areEqual(this.A04, lc6.A04) || !csz.areEqual(this.A03, lc6.A03) || !csz.areEqual(this.A02, lc6.A02) || !csz.areEqual(this.A06, lc6.A06) || !csz.areEqual(this.A08, lc6.A08) || this.A09 != lc6.A09 || !csz.areEqual(this.A07, lc6.A07) || !csz.areEqual(this.A05, lc6.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A05, 002.A05(this.A07, 2n6.A03(this.A09, (002.A05(this.A06, 002.A05(this.A02, 002.A05(this.A03, 002.A05(this.A04, 002.A05(this.A00, 18k.A07(this.A01)))))) + 002.A04(this.A08)) * 31)));
    }
}
