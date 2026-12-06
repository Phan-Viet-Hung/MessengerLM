package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: X.L7d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1610L7d extends AbstractC4857Mco {
    public static AbstractC1610L7d A04(L78 l78, long j, long j2) {
        return A07(L78.A01(l78, new 1S9(j)), new 1S9(j2));
    }

    public static final AbstractC1610L7d A05(AbstractC1610L7d abstractC1610L7d, 1S9 r9) {
        return A0E(abstractC1610L7d, null, r9, null, null, null, null, null, null, null);
    }

    public static final AbstractC1610L7d A06(AbstractC1610L7d abstractC1610L7d, 1S9 r9) {
        return A0E(abstractC1610L7d, null, null, r9, null, null, null, null, null, null);
    }

    public static final AbstractC1610L7d A07(AbstractC1610L7d abstractC1610L7d, 1S9 r9) {
        return A0E(abstractC1610L7d, null, null, null, null, r9, null, null, null, null);
    }

    public static final AbstractC1610L7d A08(AbstractC1610L7d abstractC1610L7d, 1S9 r9) {
        return A0E(abstractC1610L7d, null, null, null, null, null, null, r9, null, null);
    }

    public static final AbstractC1610L7d A09(AbstractC1610L7d abstractC1610L7d, 1S9 r9) {
        return A0E(abstractC1610L7d, null, null, null, null, null, r9, null, null, null);
    }

    public static final AbstractC1610L7d A0A(AbstractC1610L7d abstractC1610L7d, 1S9 r9) {
        return A0E(abstractC1610L7d, null, null, null, r9, null, null, null, null, null);
    }

    public static final AbstractC1610L7d A0B(AbstractC1610L7d abstractC1610L7d, 1S9 r7, 1S9 r8, 1S9 r9) {
        return A0E(abstractC1610L7d, null, r7, null, null, r8, null, r9, null, null);
    }

    public static final AbstractC1610L7d A0C(AbstractC1610L7d abstractC1610L7d, 1S9 r6, 1S9 r7, 1S9 r8, 1S9 r9) {
        return A0E(abstractC1610L7d, null, null, null, r6, r7, r8, r9, null, null);
    }

    public static final AbstractC1610L7d A0D(AbstractC1610L7d abstractC1610L7d, 1S9 r10, 1S9 r11, 1S9 r12, 1S9 r13, 1S9 r14) {
        return (AbstractC1610L7d) abstractC1610L7d.A0F(null, 2QL.A0P(1Rt.A02, r10, (1S9) null, r11, r12, r13, r14, (1S9) null, (1S9) null));
    }

    public static final AbstractC1610L7d A0E(AbstractC1610L7d abstractC1610L7d, 1S9 r24, 1S9 r25, 1S9 r26, 1S9 r27, 1S9 r28, 1S9 r29, 1S9 r30, 1S9 r31, 1S9 r32) {
        java.util.Map mapA0M = 4NS.A0M(new 02y[]{02y.A00(2J8.A02, r24), 02y.A00(2J8.A05, r25), 02y.A00(2J8.A0A, r26), 02y.A00(2J8.A08, r27), 02y.A00(2J8.A09, r28), 02y.A00(2J8.A04, r29), 02y.A00(2J8.A03, r30), 02y.A00(2J8.A06, r31), 02y.A00(2J8.A07, r32)});
        ArrayList arrayListA0z = 001.A0z();
        Iterator itA17 = 001.A17(mapA0M);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            Object key = entryA1A.getKey();
            1S9 r0 = (1S9) entryA1A.getValue();
            if (r0 != null) {
                18l.A1P(key, 1S9.A06(r0.A00), arrayListA0z);
            }
        }
        java.util.Map mapA0E = 4NS.A0E(arrayListA0z);
        1Rt r2 = 2H1.A0y(1Rt.A02, r24, r25, r26, r27, r28, r29, r30, r31, r32);
        L7A l7a = abstractC1610L7d.A00;
        java.util.Map mapA12 = l7a.A06;
        if (mapA12 == null) {
            mapA12 = 001.A12();
        }
        LinkedHashMap linkedHashMapA0B = 4NS.A0B(mapA12, mapA0E);
        return (AbstractC1610L7d) abstractC1610L7d.A0F(new L7A(l7a.A00, l7a.A01, l7a.A02, l7a.A04, l7a.A03, l7a.A05, linkedHashMapA0B), r2);
    }

    public final AbstractC1610L7d A0K() {
        return (AbstractC1610L7d) A0F(null, 2Jv.A0A(1Rt.A02, true));
    }

    public final AbstractC1610L7d A0L(2JS r3) {
        csz.A0n(r3);
        return (AbstractC1610L7d) A0F(null, 2QL.A0R(1Rt.A02, r3));
    }

    public final AbstractC1610L7d A0M(2ZX r3) {
        return (AbstractC1610L7d) A0F(null, 2QL.A0U(1Rt.A02, r3));
    }

    public final AbstractC1610L7d A0N(String str) {
        1Rt r1 = 2Jv.A09(1Rt.A02, str);
        L7A l7a = this.A00;
        java.util.Map map = l7a.A06;
        return (AbstractC1610L7d) A0F(new L7A(l7a.A00, l7a.A01, l7a.A02, l7a.A04, l7a.A03, str, map), r1);
    }
}
