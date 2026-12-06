package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMW extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMW(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.A04 = obj5;
        this.A03 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A05 = obj4;
        this.A01 = obj6;
        this.A06 = str;
        this.A07 = str2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d6  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v3 java.lang.Object, still in use, count: 2, list:
          (r6v3 java.lang.Object) from 0x00ce: PHI (r6 I:??) = (r6v1 java.lang.Object), (r6v3 java.lang.Object) binds: [B:29:0x00f9, B:44:0x00ce] A[DONT_GENERATE, DONT_INLINE]
          (r6v3 java.lang.Object) from 0x00c6: CHECK_CAST (X.XLy) (r6v3 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NMW.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMW(C5168Mi7 c5168Mi7, C6209N6n c6209N6n, String str, String str2, Function0 function0, Function1 function1, Function1 function2) {
        super(0);
        this.$t = 2;
        this.A01 = c5168Mi7;
        this.A04 = null;
        this.A05 = c6209N6n;
        this.A07 = str;
        this.A00 = function0;
        this.A02 = function1;
        this.A03 = function2;
        this.A06 = str2;
    }
}
