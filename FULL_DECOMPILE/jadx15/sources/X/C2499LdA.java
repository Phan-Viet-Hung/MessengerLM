package X;

import android.content.Context;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2499LdA extends DataClassSuper {
    public final float A00;
    public final Object A01;
    public final Object A02;

    public C2499LdA(Object obj, Object obj2, float f) {
        this.A00 = f;
        this.A01 = obj;
        this.A02 = obj2;
    }

    public static float A00(Context context, 5eT r3, 1PS r4) {
        csz.A0o(r3);
        return 0AL.A00(context, 4MF.A01(r4).A0B(r3).A00 / 2.0f);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2499LdA) {
                C2499LdA c2499LdA = (C2499LdA) obj;
                if (Float.compare(this.A00, c2499LdA.A00) != 0 || !csz.areEqual(this.A01, c2499LdA.A01) || !csz.areEqual(this.A02, c2499LdA.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((Dhg.A01(this.A00) + 002.A04(this.A01)) * 31) + 18l.A04(this.A02);
    }
}
