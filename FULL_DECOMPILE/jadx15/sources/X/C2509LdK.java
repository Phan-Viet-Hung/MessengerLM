package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2509LdK extends DataClassSuper {
    public final String A00;
    public final List A01;
    public final List A02;
    public final boolean A03;
    public final boolean A04;

    public C2509LdK(String str, List list, List list2, boolean z, boolean z2) {
        this.A03 = z;
        this.A04 = z2;
        this.A00 = str;
        this.A01 = list;
        this.A02 = list2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2509LdK) {
                C2509LdK c2509LdK = (C2509LdK) obj;
                if (this.A03 != c2509LdK.A03 || this.A04 != c2509LdK.A04 || !csz.areEqual(this.A00, c2509LdK.A00) || !csz.areEqual(this.A01, c2509LdK.A01) || !csz.areEqual(this.A02, c2509LdK.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A01, (2n6.A03(this.A04, 4HW.A0A(this.A03)) + 18o.A03(this.A00)) * 31));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2509LdK() {
        QJa qJa = QJa.A00;
        this(null, qJa, qJa, false, false);
    }
}
