package X;

import android.text.SpannableStringBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NOg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6609NOg extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6609NOg(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public static 1Rt A00(1Rt r1, Object obj, int i) {
        return 20Y.A0T(r1, new C6609NOg(obj, i));
    }

    public static C6609NOg A01(Object obj, int i) {
        return new C6609NOg(obj, i);
    }

    public static void A02(Object obj, C6609NOg c6609NOg) {
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
        csz.A0n(spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) ((02y) c6609NOg.A00).first);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:102:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:252:0x0942  */
    /* JADX WARN: Code duplicated, block: B:5:0x000d A[PHI: r0
      0x000d: PHI (r0v357 kotlin.jvm.functions.Function0) = 
      (r0v63 kotlin.jvm.functions.Function0)
      (r0v152 kotlin.jvm.functions.Function0)
      (r0v155 kotlin.jvm.functions.Function0)
      (r0v158 kotlin.jvm.functions.Function0)
      (r0v161 kotlin.jvm.functions.Function0)
      (r0v269 kotlin.jvm.functions.Function0)
      (r0v324 kotlin.jvm.functions.Function0)
      (r0v340 kotlin.jvm.functions.Function0)
      (r0v352 kotlin.jvm.functions.Function0)
      (r0v359 kotlin.jvm.functions.Function0)
     binds: [B:186:0x073c, B:123:0x04df, B:122:0x04d7, B:121:0x04cf, B:120:0x04c7, B:52:0x025e, B:24:0x00b3, B:13:0x005f, B:189:0x0755, B:4:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x02b2  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v32 java.lang.Object, still in use, count: 2, list:
          (r3v32 java.lang.Object) from 0x02ae: PHI (r3 I:??) = (r3v28 java.lang.Object), (r3v32 java.lang.Object) binds: [B:66:0x0300, B:269:0x02ae] A[DONT_GENERATE, DONT_INLINE]
          (r3v32 java.lang.Object) from 0x02a2: CHECK_CAST (X.MO0) (r3v32 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 2556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C6609NOg.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6609NOg() {
        super(1);
        this.$t = 40;
        this.A00 = null;
    }
}
