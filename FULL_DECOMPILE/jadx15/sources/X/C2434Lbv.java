package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lbv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2434Lbv extends DataClassSuper {
    public MDy A00;
    public MEC A01;
    public EnumC4139MDi A02;
    public String A03;
    public Function1 A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2434Lbv) {
                C2434Lbv c2434Lbv = (C2434Lbv) obj;
                if (!csz.areEqual(this.A03, c2434Lbv.A03) || !csz.areEqual(this.A04, c2434Lbv.A04) || this.A01 != c2434Lbv.A01 || this.A05 != c2434Lbv.A05 || this.A00 != c2434Lbv.A00 || this.A02 != c2434Lbv.A02 || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A05, 002.A05(this.A01, (18k.A0A(this.A03) + 002.A04(this.A04)) * 31)) * 31;
        int iA00 = 2n6.A00();
        return (002.A05(this.A02, 002.A05(this.A00, (iA03 + iA00) * 31)) * 31 * 31) + iA00;
    }
}
