package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Map, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4737Map {
    public String A00 = null;

    public C4737Map() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4737Map) && csz.areEqual(this.A00, ((C4737Map) obj).A00));
    }

    public int hashCode() {
        return 4HW.A0A(false) + 18o.A03(this.A00);
    }

    public String toString() {
        return 0SF.A1L("UIState(isStoppingGeneration=", ", stopGenerationError=", this.A00, ")", false);
    }
}
