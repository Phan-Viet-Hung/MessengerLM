package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2510LdL extends DataClassSuper {
    public final String A00;
    public final List A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public C2510LdL(String str, List list, boolean z, boolean z2, boolean z3) {
        this.A02 = z;
        this.A03 = z2;
        this.A04 = z3;
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2510LdL) {
                C2510LdL c2510LdL = (C2510LdL) obj;
                if (this.A02 != c2510LdL.A02 || this.A03 != c2510LdL.A03 || this.A04 != c2510LdL.A04 || !csz.areEqual(this.A00, c2510LdL.A00) || !csz.areEqual(this.A01, c2510LdL.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, (2n6.A03(this.A04, 2n6.A03(this.A03, 4HW.A0A(this.A02))) + 18o.A03(this.A00)) * 31);
    }

    public C2510LdL() {
        this(null, QJa.A00, false, false, false);
    }
}
