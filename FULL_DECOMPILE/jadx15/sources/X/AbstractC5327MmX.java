package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.MmX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5327MmX {
    public static final 1Ro A00(65P r4, 1Rt r5, XLx xLx, Integer num, Function1 function1, fum fumVar, fum fumVar2, Function3 function3, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        csz.A0q(r5, 15);
        return new 1Ro((1Jx) function1.invoke(r4), r5, fumVar != null ? new NCY(fumVar) : null, xLx, num, fumVar2, function3, i, j2, j, z, z4, z3, z5, z2, z6);
    }

    public static final 1Ro A01(65P r14, 1Rt r15, Function1 function1, long j, long j2) {
        return A00(r14, r15, null, null, function1, null, null, null, 1, j, j2, false, true, false, false, true, true);
    }

    public static final 1Ro A02(65P r14, 1Rt r15, Function1 function1, long j, long j2) {
        return A00(r14, r15, null, null, function1, null, null, null, 1, j, j2, false, true, false, false, false, false);
    }

    public static final 1Ro A03(65P r14, 1Rt r15, Function1 function1, long j, long j2) {
        return A00(r14, r15, null, null, function1, null, null, null, 1, j, j2, false, true, false, false, false, true);
    }

    public static final 1Ro A04(65P r14, 1Rt r15, Function1 function1, long j, long j2) {
        return A00(r14, r15, null, null, function1, null, null, null, 1, j, j2, false, true, false, true, false, true);
    }

    public static final 1Ro A05(65P r14, 1Rt r15, Function1 function1, long j, long j2) {
        return A00(r14, r15, null, null, function1, null, null, null, 1, j, j2, false, true, false, true, true, true);
    }

    public static final 1Ro A06(65P r14, 1Rt r15, Function1 function1, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        return A00(r14, r15, null, null, function1, null, null, null, 1, j, j2, false, true, z, z2, z3, z4);
    }

    public static final 1Ro A07(65P r18, 1Rt r19, Function1 function1, fum fumVar, Function3 function3, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        return A00(r18, r19, null, null, function1, null, fumVar, function3, 1, j, j2, z, true, z2, z3, false, z4);
    }
}
