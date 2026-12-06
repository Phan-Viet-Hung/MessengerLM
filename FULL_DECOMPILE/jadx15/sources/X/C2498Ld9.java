package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ld9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2498Ld9 extends DataClassSuper {
    public static final C2498Ld9 A02;
    public int A00;
    public MBI A01;

    static {
        MBI mbi = MBI.DEFAULT;
        C2498Ld9 c2498Ld9 = new C2498Ld9();
        c2498Ld9.A00 = 0;
        c2498Ld9.A01 = mbi;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c2498Ld9;
    }

    public C2498Ld9() {
        MBI mbi = MBI.DEFAULT;
        this.A00 = 0;
        this.A01 = mbi;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2498Ld9) {
                C2498Ld9 c2498Ld9 = (C2498Ld9) obj;
                if (this.A00 != c2498Ld9.A00 || this.A01 != c2498Ld9.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }
}
