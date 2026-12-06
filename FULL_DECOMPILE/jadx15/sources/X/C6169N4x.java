package X;

import dalvik.annotation.optimization.NeverInline;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N4x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6169N4x implements InterfaceC6684NRe {
    public int A00 = 2132029748;

    @NeverInline
    public C6169N4x() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6169N4x) && this.A00 == ((C6169N4x) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return 0SF.A0j("ShowError(messageResId=", ")", this.A00);
    }
}
