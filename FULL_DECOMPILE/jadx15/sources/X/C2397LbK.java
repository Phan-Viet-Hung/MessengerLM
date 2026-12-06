package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LbK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2397LbK extends DataClassSuper {
    public String A00;
    public String A01;
    public Function1 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2397LbK) {
                C2397LbK c2397LbK = (C2397LbK) obj;
                if (!csz.A11() || !csz.areEqual(this.A01, c2397LbK.A01) || !csz.areEqual(this.A02, c2397LbK.A02) || !csz.areEqual(this.A00, c2397LbK.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = 002.A05(this.A02, 18k.A0A(this.A01));
        int iA00 = 2n6.A00();
        return (AbstractC1600L6t.A06(AbstractC1604L6x.A03(iA05, iA00), 18o.A03(this.A00)) + iA00) * 31;
    }
}
