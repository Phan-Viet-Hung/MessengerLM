package X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MuZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5727MuZ implements 65P {
    public final 1PS A00;
    public final 8el A01;

    public C5727MuZ(1PS r2) {
        csz.A0n(r2);
        this.A00 = r2;
        this.A01 = new 8el();
    }

    public static final void A00(1Jx r4, C5727MuZ c5727MuZ, Object obj, boolean z, boolean z2) {
        8el.A01(r4, c5727MuZ.A01, (9Ua) null, (Integer) null, obj, -1.0f, -1.0f, z, z2);
    }

    public static final void A01(C5727MuZ c5727MuZ, NSF nsf, C4998Mf7 c4998Mf7, Iterable iterable, Function1 function1, fum fumVar) {
        csz.A0n(iterable);
        8em r3 = new 8em(c5727MuZ.A00);
        for (Object obj : iterable) {
            8el.A01((1Jx) fumVar.invoke(r3, obj), c5727MuZ.A01, (9Ua) null, c4998Mf7 != null ? 1 : null, function1.invoke(obj), -1.0f, -1.0f, false, nsf != null ? nsf.test(obj) : false);
        }
    }

    public static final void A02(C5727MuZ c5727MuZ, Iterable iterable, Function1 function1, fum fumVar) {
        A01(c5727MuZ, null, null, iterable, function1, fumVar);
    }

    public static final void A03(C5727MuZ c5727MuZ, Object obj, Function1 function1, Object[] objArr, boolean z) {
        8el.A04(c5727MuZ.A01, obj, new G08(function1, c5727MuZ, 5), objArr, -1.0f, z);
    }

    public static final void A04(C5727MuZ c5727MuZ, List list, Function1 function1, Function1 function2, fum fumVar) {
        csz.A0n(list);
        8em r3 = new 8em(c5727MuZ.A00);
        for (Object obj : list) {
            8el.A04(c5727MuZ.A01, function1.invoke(obj), new Fvu(3, r3, obj, fumVar), (Object[]) function2.invoke(obj), -1.0f, false);
        }
    }

    public 1PS BMg() {
        return this.A00;
    }

    public /* bridge */ 1PW Ctt() {
        return this.A00.A0E;
    }

    public /* bridge */ int Fzs(long j) {
        return Fv3.A02(this.A00, j);
    }
}
