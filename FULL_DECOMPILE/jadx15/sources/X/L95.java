package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L95 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L95(FbUserSession fbUserSession, C3468LtY c3468LtY, 2D0 r4, int i) {
        super(2);
        this.$t = i;
        this.A01 = r4;
        if (3 - i != 0) {
            this.A02 = c3468LtY;
            this.A00 = fbUserSession;
        } else {
            this.A00 = fbUserSession;
            this.A02 = c3468LtY;
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:179:0x0824  */
    /* JADX WARN: Code duplicated, block: B:181:0x0839  */
    /* JADX WARN: Code duplicated, block: B:190:0x0877  */
    /* JADX WARN: Code duplicated, block: B:252:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:255:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:258:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:273:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:275:0x0a59 A[LOOP:8: B:271:0x0a43->B:275:0x0a59, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:299:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:350:0x0d47  */
    /* JADX WARN: Code duplicated, block: B:356:0x0d54  */
    /* JADX WARN: Code duplicated, block: B:361:0x0d62  */
    /* JADX WARN: Code duplicated, block: B:366:0x0d78  */
    /* JADX WARN: Code duplicated, block: B:465:0x0a5f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:92:0x0419  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [X.M1e, X.NR3, android.view.View, android.view.ViewGroup, java.lang.Object] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v33 java.lang.Object, still in use, count: 2, list:
          (r5v33 java.lang.Object) from 0x0822: PHI (r5 I:??) = (r5v31 java.lang.Object), (r5v33 java.lang.Object) binds: [B:182:0x083e, B:458:0x0822] A[DONT_GENERATE, DONT_INLINE]
          (r5v33 java.lang.Object) from 0x0816: CHECK_CAST (X.LcI) (r5v33 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r55, java.lang.Object r56) {
        /*
            Method dump skipped, instruction units count: 4186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.L95.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L95(int i, Object obj, Object obj2, Object obj3) {
        super(2);
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L95(AbstractC4252MIb abstractC4252MIb, NR0 nr0, int i) {
        super(2);
        this.$t = i;
        this.A02 = nr0;
        this.A01 = abstractC4252MIb;
        this.A00 = null;
    }
}
