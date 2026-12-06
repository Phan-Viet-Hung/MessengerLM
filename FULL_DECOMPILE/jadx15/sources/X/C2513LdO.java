package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LdO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2513LdO extends DataClassSuper {
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;
    public final Function0 A03;
    public final boolean A04;
    public final 4vS A05;
    public final List A06;

    public C2513LdO(4vS r1, Integer num, Integer num2, Integer num3, List list, Function0 function0, boolean z) {
        this.A02 = num;
        this.A01 = num2;
        this.A05 = r1;
        this.A00 = num3;
        this.A04 = z;
        this.A06 = list;
        this.A03 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2513LdO) {
                C2513LdO c2513LdO = (C2513LdO) obj;
                if (!csz.areEqual(this.A02, c2513LdO.A02) || !csz.A11() || !csz.areEqual(this.A01, c2513LdO.A01) || this.A05 != c2513LdO.A05 || !csz.areEqual(this.A00, c2513LdO.A00) || this.A04 != c2513LdO.A04 || !csz.areEqual(this.A06, c2513LdO.A06) || !csz.areEqual(this.A03, c2513LdO.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A05(this.A06, 2n6.A03(this.A04, ((((((002.A04(this.A02) * 31 * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A05)) * 31) + 18l.A04(this.A00)) * 31)));
    }

    public C2513LdO() {
        this(null, null, null, null, QJa.A00, L7B.A06(162), false);
    }
}
