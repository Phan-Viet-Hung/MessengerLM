package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMT extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMT(2Vu r2, 2Vu r3, 2Vu r4, C3391LsJ c3391LsJ, boolean z) {
        super(0);
        this.$t = 11;
        this.A02 = r2;
        this.A05 = z;
        this.A04 = c3391LsJ;
        this.A03 = null;
        this.A01 = r3;
        this.A00 = r4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x032b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0331  */
    /* JADX WARN: Code duplicated, block: B:105:0x038d  */
    /* JADX WARN: Code duplicated, block: B:107:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:110:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:112:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:118:0x0405  */
    /* JADX WARN: Code duplicated, block: B:195:0x0623  */
    /* JADX WARN: Code duplicated, block: B:91:0x0318  */
    /* JADX WARN: Code duplicated, block: B:94:0x0320  */
    /* JADX WARN: Code duplicated, block: B:95:0x0322  */
    /* JADX WARN: Code duplicated, block: B:97:0x0325  */
    /* JADX WARN: Code duplicated, block: B:99:0x0329 A[DONT_INVERT] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v46 java.lang.Object, still in use, count: 2, list:
          (r2v46 java.lang.Object) from 0x0314: PHI (r2 I:??) = (r2v30 java.lang.Object), (r2v46 java.lang.Object) binds: [B:117:0x0402, B:210:0x0314] A[DONT_GENERATE, DONT_INLINE]
          (r2v46 java.lang.Object) from 0x030e: CHECK_CAST (X.MCn) (r2v46 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object invoke() {
        /*
            Method dump skipped, instruction units count: 1652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NMT.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMT(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        super(0);
        this.$t = i;
        this.A04 = obj4;
        this.A00 = obj;
        this.A01 = obj5;
        this.A02 = obj2;
        this.A05 = z;
        this.A03 = obj3;
    }
}
