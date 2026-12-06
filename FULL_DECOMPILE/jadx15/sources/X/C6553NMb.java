package X;

import java.util.AbstractCollection;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NMb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6553NMb extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6553NMb(C6209N6n c6209N6n, String str) {
        super(0);
        this.$t = 27;
        this.A01 = c6209N6n;
        this.A02 = str;
        this.A00 = null;
    }

    public static void A00(AbstractCollection abstractCollection, int i, long j) {
        abstractCollection.add(new C4743Mav(j, 1Zw.A02(i / 10000.0f)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:211:0x065a  */
    /* JADX WARN: Code duplicated, block: B:215:0x0669  */
    /* JADX WARN: Code duplicated, block: B:228:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:231:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:235:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:240:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:243:0x0708  */
    /* JADX WARN: Code duplicated, block: B:250:0x073b  */
    /* JADX WARN: Code duplicated, block: B:254:0x075b  */
    /* JADX WARN: Code duplicated, block: B:259:0x0770  */
    /* JADX WARN: Code duplicated, block: B:262:0x0786  */
    /* JADX WARN: Code duplicated, block: B:377:0x06da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x06d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x057b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x0675 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x0663 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v21 java.lang.Object, still in use, count: 2, list:
          (r3v21 java.lang.Object) from 0x0656: PHI (r3 I:??) = (r3v15 java.lang.Object), (r3v21 java.lang.Object) binds: [B:232:0x06c1, B:392:0x0656] A[DONT_GENERATE, DONT_INLINE]
          (r3v21 java.lang.Object) from 0x064e: CHECK_CAST (X.McF) (r3v21 java.lang.Object)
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
            Method dump skipped, instruction units count: 2698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C6553NMb.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6553NMb(Object obj, Object obj2, String str, int i) {
        super(0);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }
}
