package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LcP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2458LcP extends DataClassSuper {
    public 62i A00 = null;
    public Function0 A01 = null;

    public C2458LcP() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2458LcP) {
                C2458LcP c2458LcP = (C2458LcP) obj;
                if (!csz.areEqual(this.A00, c2458LcP.A00) || !csz.areEqual(this.A01, c2458LcP.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 18l.A04(this.A01);
    }
}
