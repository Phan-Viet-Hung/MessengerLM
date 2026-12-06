package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LcM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2455LcM extends DataClassSuper {
    public 5Tr A00 = null;

    public C2455LcM() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2455LcM) && csz.areEqual(this.A00, ((C2455LcM) obj).A00) && csz.A11());
    }

    public int hashCode() {
        return 002.A04(this.A00) * 31;
    }
}
