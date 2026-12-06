package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0606Klx extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0606Klx(Object obj, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static 1Rt A00(1Rt r1, Object obj, Object obj2, int i) {
        return 20Y.A0T(r1, new C0606Klx(obj, obj2, i));
    }

    public static C0606Klx A01(Object obj, Object obj2, int i) {
        return new C0606Klx(obj, obj2, i);
    }

    public static void A02(4eJ r3, Object obj, Object obj2, int i) {
        r3.A29(new 2LP((1PS) null, (Function0) null, new C0606Klx(obj, obj2, i)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:380:0x0ccc  */
    /* JADX WARN: Code duplicated, block: B:384:0x0cd5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:385:0x0cd7  */
    /* JADX WARN: Code duplicated, block: B:391:0x0ce5  */
    /* JADX WARN: Code duplicated, block: B:394:0x0cf5  */
    /* JADX WARN: Code duplicated, block: B:396:0x0d5d  */
    /* JADX WARN: Code duplicated, block: B:492:0x113e  */
    /* JADX WARN: Code duplicated, block: B:570:0x14ee A[PHI: r0
      0x14ee: PHI (r0v717 kotlin.jvm.functions.Function0) = (r0v379 kotlin.jvm.functions.Function0), (r0v720 kotlin.jvm.functions.Function0) binds: [B:569:0x14ec, B:71:0x02fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:702:0x16dd  */
    /* JADX WARN: Code duplicated, block: B:773:0x1aa6  */
    /* JADX WARN: Code duplicated, block: B:809:0x1bad  */
    /* JADX WARN: Code duplicated, block: B:811:0x1bb2  */
    /* JADX WARN: Code duplicated, block: B:814:0x1bba  */
    /* JADX WARN: Code duplicated, block: B:816:0x1bbe  */
    /* JADX WARN: Code duplicated, block: B:819:0x1bc6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:820:0x1bc8  */
    /* JADX WARN: Code duplicated, block: B:822:0x1bd1  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v12 java.lang.Object, still in use, count: 2, list:
          (r7v12 java.lang.Object) from 0x1aa2: PHI (r7 I:??) = (r7v8 java.lang.Object), (r7v12 java.lang.Object) binds: [B:775:0x1ae2, B:971:0x1aa2] A[DONT_GENERATE, DONT_INLINE]
          (r7v12 java.lang.Object) from 0x1a94: CHECK_CAST (com.facebook.messaging.photobucket.data.SavedMoment) (r7v12 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r59) {
        /*
            Method dump skipped, instruction units count: 8024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0606Klx.invoke(java.lang.Object):java.lang.Object");
    }
}
