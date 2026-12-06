package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0600Klr extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0600Klr(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.$t = i;
        this.A02 = obj4;
        this.A00 = obj3;
        this.A03 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x041d A[PHI: r1 r2 r3
      0x041d: PHI (r1v46 com.facebook.messaging.integrity.frx.model.FeedbackTag) = 
      (r1v45 com.facebook.messaging.integrity.frx.model.FeedbackTag)
      (r1v48 com.facebook.messaging.integrity.frx.model.FeedbackTag)
     binds: [B:158:0x041b, B:155:0x0406] A[DONT_GENERATE, DONT_INLINE]
      0x041d: PHI (r2v23 X.K5J) = (r2v22 X.K5J), (r2v25 X.K5J) binds: [B:158:0x041b, B:155:0x0406] A[DONT_GENERATE, DONT_INLINE]
      0x041d: PHI (r3v28 com.facebook.messaging.integrity.frx.model.FeedbackPage) = 
      (r3v27 com.facebook.messaging.integrity.frx.model.FeedbackPage)
      (r3v30 com.facebook.messaging.integrity.frx.model.FeedbackPage)
     binds: [B:158:0x041b, B:155:0x0406] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:191:0x055c A[PHI: r0
      0x055c: PHI (r0v70 kotlin.jvm.functions.Function0) = (r0v67 kotlin.jvm.functions.Function0), (r0v71 kotlin.jvm.functions.Function0) binds: [B:95:0x021b, B:190:0x055a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.facebook.messaging.threadview.params.ThreadViewParams] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v64 java.lang.Object, still in use, count: 2, list:
          (r2v64 java.lang.Object) from 0x007f: PHI (r2 I:??) = (r2v61 java.lang.Object), (r2v64 java.lang.Object) binds: [B:27:0x008f, B:225:0x007f] A[DONT_GENERATE, DONT_INLINE]
          (r2v64 java.lang.Object) from 0x0073: CHECK_CAST (com.facebook.messaging.photobucket.data.SavedMoment) (r2v64 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 1952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0600Klr.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0600Klr(Jsq jsq, Long l, Long l2) {
        super(1);
        this.$t = 14;
        this.A03 = jsq;
        this.A00 = l;
        this.A02 = l2;
        this.A01 = null;
    }
}
