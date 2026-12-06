package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mc6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4814Mc6 {
    public String A05 = null;
    public MGY A01 = null;
    public MGY A02 = null;
    public MGV A03 = null;
    public Float A04 = null;
    public 1Rt A00 = null;

    public C4814Mc6() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4814Mc6) {
                C4814Mc6 c4814Mc6 = (C4814Mc6) obj;
                if (!csz.areEqual(this.A05, c4814Mc6.A05) || this.A01 != c4814Mc6.A01 || this.A02 != c4814Mc6.A02 || this.A03 != c4814Mc6.A03 || !csz.areEqual(this.A04, c4814Mc6.A04) || !csz.areEqual(this.A00, c4814Mc6.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((18o.A03(this.A05) * 31 * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A04)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A05;
        MGY mgy = this.A01;
        MGY mgy2 = this.A02;
        MGV mgv = this.A03;
        Float f = this.A04;
        1Rt r2 = this.A00;
        StringBuilder sbA0w = 001.A0w("MetaAISourceUIConfig(customText=", str);
        sbA0w.append(18j.A00(1127));
        sbA0w.append((Object) null);
        AbstractC1604L6x.A1L(sbA0w, mgy);
        AbstractC1604L6x.A10(mgy2, mgv, ", textColor=", sbA0w);
        sbA0w.append(", iconSize=");
        sbA0w.append(f);
        return 18n.A0U(r2, ", style=", sbA0w);
    }
}
