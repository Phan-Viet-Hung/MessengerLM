package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2505LdG extends DataClassSuper {
    public boolean A00;
    public boolean A01;
    public final List A02;
    public final List A03;

    public C2505LdG(List list, List list2, boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
        this.A03 = list;
        this.A02 = list2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2505LdG) {
                C2505LdG c2505LdG = (C2505LdG) obj;
                if (this.A00 != c2505LdG.A00 || this.A01 != c2505LdG.A01 || !csz.areEqual(this.A03, c2505LdG.A03) || !csz.areEqual(this.A02, c2505LdG.A02) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 002.A05(this.A03, 2n6.A03(this.A01, 4HW.A0A(this.A00))));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2505LdG() {
        QJa qJa = QJa.A00;
        this(qJa, qJa, false, false);
    }
}
