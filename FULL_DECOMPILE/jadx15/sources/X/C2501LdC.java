package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2501LdC extends DataClassSuper {
    public boolean A00;
    public boolean A01;
    public final List A02;

    public C2501LdC(List list, boolean z, boolean z2) {
        this.A02 = list;
        this.A01 = z;
        this.A00 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2501LdC) {
                C2501LdC c2501LdC = (C2501LdC) obj;
                if (!csz.areEqual(this.A02, c2501LdC.A02) || this.A01 != c2501LdC.A01 || this.A00 != c2501LdC.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A00, 2n6.A03(this.A01, 18k.A07(this.A02)));
    }

    public C2501LdC() {
        this(QJa.A00, false, false);
    }
}
