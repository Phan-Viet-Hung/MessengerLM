package X;

import androidx.fragment.app.Fragment;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.L7l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1618L7l extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1618L7l(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public static CanvasCameraRollParams A00(C1618L7l c1618L7l) {
        return (CanvasCameraRollParams) C3966M6k.A01((Fragment) c1618L7l.A00).A01.getValue();
    }

    public static Object A01(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C1618L7l(obj, i), objArr);
    }

    public static 0V3 A02(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new C1618L7l(obj, i));
    }

    public static 0V3 A03(Object obj, int i) {
        return MU0.A00(new C1618L7l(obj, i));
    }

    public static C1618L7l A04(Object obj, int i) {
        return new C1618L7l(obj, i);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:449:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:452:0x0d50 A[RETURN] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v14 java.lang.Object, still in use, count: 2, list:
          (r2v14 java.lang.Object) from 0x0d47: PHI (r2 I:??) = (r2v11 java.lang.Object), (r2v14 java.lang.Object) binds: [B:451:0x0d4e, B:523:0x0d47] A[DONT_GENERATE, DONT_INLINE]
          (r2v14 java.lang.Object) from 0x0d3f: CHECK_CAST (X.MPK) (r2v14 java.lang.Object)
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
            Method dump skipped, instruction units count: 4178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1618L7l.invoke():java.lang.Object");
    }
}
