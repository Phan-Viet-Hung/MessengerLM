package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MPa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4425MPa {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public Function0 A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4425MPa) {
                C4425MPa c4425MPa = (C4425MPa) obj;
                if (!csz.areEqual(this.A03, c4425MPa.A03) || !csz.areEqual(this.A02, c4425MPa.A02) || this.A05 != c4425MPa.A05 || this.A01 != c4425MPa.A01 || this.A00 != c4425MPa.A00 || !csz.areEqual(this.A04, c4425MPa.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A04, (((2n6.A03(this.A05, 002.A06(this.A02, 18k.A0A(this.A03))) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A02;
        boolean z = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        Function0 function0 = this.A04;
        StringBuilder sbA0w = 001.A0w("ArenaFoaPickSelectionProps(label=", str);
        sbA0w.append(", emoji=");
        sbA0w.append(str2);
        sbA0w.append(", selected=");
        sbA0w.append(z);
        sbA0w.append(", position=");
        sbA0w.append(i);
        sbA0w.append(", count=");
        sbA0w.append(i2);
        return 18n.A0U(function0, ", onClick=", sbA0w);
    }
}
