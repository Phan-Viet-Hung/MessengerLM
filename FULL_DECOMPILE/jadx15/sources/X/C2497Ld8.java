package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ld8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2497Ld8 extends DataClassSuper {
    public C4691MZy A00;

    public C2497Ld8(C4691MZy c4691MZy) {
        this.A00 = c4691MZy;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C2497Ld8 A00(Integer num, String str, Function1 function1, boolean z, boolean z2) {
        return new C2497Ld8(new C4691MZy(num, str, function1, z, z2));
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2497Ld8) && csz.areEqual(this.A00, ((C2497Ld8) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
