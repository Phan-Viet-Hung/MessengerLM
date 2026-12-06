package X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NOl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6614NOl extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6614NOl(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public static 1Rt A00(1Rt r1, Object obj, int i) {
        return 20Y.A0T(r1, new C6614NOl(obj, i));
    }

    public static Boolean A01(Object obj, C6614NOl c6614NOl) {
        1PO r0 = (1PO) obj;
        csz.A0n(r0);
        return Boolean.valueOf(((C5306Mm3) c6614NOl.A00).A04(r0.A00()));
    }

    public static Function1 A02(2Gk r1, Object obj, int i) {
        Function1 function1A01 = 2Vi.A01(r1, new C6614NOl(obj, i));
        r1.A07();
        return function1A01;
    }

    public static C6614NOl A03(Object obj, int i) {
        return new C6614NOl(obj, i);
    }

    public static void A04(2Vu r1, Object obj, int i) {
        r1.A04(new C6614NOl(obj, i));
    }

    public static void A05(Object obj, C6614NOl c6614NOl) {
        MontageBucketPreview montageBucketPreview = (MontageBucketPreview) obj;
        csz.A0n(montageBucketPreview);
        2lT r4 = (2lT) c6614NOl.A00;
        PJs pJsA02 = ((4oR) r4.A0F.A00.get()).A02(r4.A00, r4.A03, AyN.A05);
        pJsA02.A04(montageBucketPreview);
        pJsA02.A03(r4.A01);
    }

    public static void A06(Object obj, C6614NOl c6614NOl) {
        1PN r1 = (1PN) obj;
        csz.A0q(r1, 0);
        if (AbstractC5193MjV.A01(r1.A00)) {
            ((2Vu) c6614NOl.A00).A01();
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0995  */
    /* JADX WARN: Code duplicated, block: B:168:0x09c9 A[PHI: r0
      0x09c9: PHI (r0v208 com.facebook.messaging.montage.model.MontageBucketPreview) = 
      (r0v204 com.facebook.messaging.montage.model.MontageBucketPreview)
      (r0v211 com.facebook.messaging.montage.model.MontageBucketPreview)
     binds: [B:165:0x09b5, B:160:0x09ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:260:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:296:0x0ccc A[PHI: r2
      0x0ccc: PHI (r2v21 X.Uqe) = (r2v18 X.Uqe), (r2v19 X.Uqe), (r2v22 X.Uqe) binds: [B:292:0x0cc0, B:285:0x0c8e, B:280:0x0c50] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0141  */
    /* JADX WARN: Code duplicated, block: B:50:0x017f  */
    /* JADX WARN: Code duplicated, block: B:5:0x000d A[PHI: r0
      0x000d: PHI (r0v537 kotlin.jvm.functions.Function0) = 
      (r0v124 kotlin.jvm.functions.Function0)
      (r0v127 kotlin.jvm.functions.Function0)
      (r0v129 kotlin.jvm.functions.Function0)
      (r0v132 kotlin.jvm.functions.Function0)
      (r0v184 kotlin.jvm.functions.Function0)
      (r0v229 kotlin.jvm.functions.Function0)
      (r0v233 kotlin.jvm.functions.Function0)
      (r0v247 kotlin.jvm.functions.Function0)
      (r0v268 kotlin.jvm.functions.Function0)
      (r0v273 kotlin.jvm.functions.Function0)
      (r0v279 kotlin.jvm.functions.Function0)
      (r0v282 kotlin.jvm.functions.Function0)
      (r0v295 kotlin.jvm.functions.Function0)
      (r0v297 kotlin.jvm.functions.Function0)
      (r0v299 kotlin.jvm.functions.Function0)
      (r0v301 kotlin.jvm.functions.Function0)
      (r0v392 kotlin.jvm.functions.Function0)
      (r0v394 kotlin.jvm.functions.Function0)
      (r0v396 kotlin.jvm.functions.Function0)
      (r0v398 kotlin.jvm.functions.Function0)
      (r0v427 kotlin.jvm.functions.Function0)
      (r0v430 kotlin.jvm.functions.Function0)
      (r0v433 kotlin.jvm.functions.Function0)
      (r0v440 kotlin.jvm.functions.Function0)
      (r0v447 kotlin.jvm.functions.Function0)
      (r0v473 kotlin.jvm.functions.Function0)
      (r0v476 kotlin.jvm.functions.Function0)
      (r0v479 kotlin.jvm.functions.Function0)
      (r0v481 kotlin.jvm.functions.Function0)
      (r0v495 kotlin.jvm.functions.Function0)
      (r0v511 kotlin.jvm.functions.Function0)
      (r0v514 kotlin.jvm.functions.Function0)
      (r0v517 kotlin.jvm.functions.Function0)
      (r0v520 kotlin.jvm.functions.Function0)
      (r0v523 kotlin.jvm.functions.Function0)
      (r0v530 kotlin.jvm.functions.Function0)
      (r0v539 kotlin.jvm.functions.Function0)
     binds: [B:249:0x0bc4, B:248:0x0bbc, B:247:0x0bac, B:246:0x0ba4, B:191:0x0a41, B:144:0x0942, B:142:0x08f6, B:121:0x07e9, B:110:0x0757, B:106:0x0720, B:104:0x0708, B:103:0x0700, B:95:0x0694, B:91:0x067b, B:90:0x0671, B:89:0x0667, B:75:0x02c1, B:74:0x02b7, B:73:0x02ad, B:72:0x02a3, B:61:0x01e2, B:60:0x01da, B:59:0x01d2, B:226:0x0b48, B:51:0x0185, B:36:0x00fb, B:35:0x00f3, B:34:0x00eb, B:33:0x00e1, B:29:0x00b6, B:17:0x0060, B:16:0x0059, B:15:0x0052, B:14:0x004b, B:13:0x0044, B:11:0x0028, B:4:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v45 java.lang.Object, still in use, count: 2, list:
          (r1v45 java.lang.Object) from 0x0c2f: PHI (r1 I:??) = (r1v42 java.lang.Object), (r1v45 java.lang.Object) binds: [B:274:0x0c34, B:403:0x0c2f] A[DONT_GENERATE, DONT_INLINE]
          (r1v45 java.lang.Object) from 0x0c27: CHECK_CAST (X.Ulg) (r1v45 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r74) {
        /*
            Method dump skipped, instruction units count: 4136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C6614NOl.invoke(java.lang.Object):java.lang.Object");
    }
}
