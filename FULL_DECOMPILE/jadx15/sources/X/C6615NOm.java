package X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NOm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6615NOm extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6615NOm(2Gk r2) {
        super(1);
        this.$t = 166;
        this.A00 = null;
        this.A01 = r2;
    }

    public static 1Rt A00(1Rt r1, Object obj, Object obj2, int i) {
        return 2QR.A04(r1, new C6615NOm(obj, obj2, i));
    }

    public static 1Rt A01(1Rt r1, Object obj, Object obj2, int i) {
        return 20Y.A0T(r1, new C6615NOm(obj, obj2, i));
    }

    public static C3637LwJ A02(AoM aoM, String str, C6615NOm c6615NOm) {
        AbstractC4953MeN.A01(aoM, str);
        AbstractC5256Mki.A01((65P) c6615NOm.A00, aoM);
        C3637LwJ c3637LwJ = (C3637LwJ) c6615NOm.A01;
        aoM.A05(c3637LwJ.A00);
        aoM.A03();
        return c3637LwJ;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000f A[RETURN] */
    public static final Integer A03(Object obj) {
        Integer numA1Q;
        if (!(obj instanceof Integer)) {
            if (obj instanceof Long) {
                long jA04 = 001.A04(obj);
                if (0 > jA04 || jA04 >= 2147483648L) {
                    obj = null;
                }
                Number number = (Number) obj;
                if (number != null) {
                    numA1Q = Integer.valueOf((int) number.longValue());
                    if (numA1Q.intValue() >= 0) {
                        return numA1Q;
                    }
                }
            } else if (obj instanceof String) {
                numA1Q = Skh.A1Q((String) obj);
            }
            return null;
        }
        numA1Q = (Integer) obj;
        if (numA1Q != null) {
            if (numA1Q.intValue() >= 0) {
                return numA1Q;
            }
        }
        return null;
    }

    public static C6615NOm A04(Object obj, Object obj2, int i) {
        return new C6615NOm(obj, obj2, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:138:0x0422  */
    /* JADX WARN: Code duplicated, block: B:239:0x079d  */
    /* JADX WARN: Code duplicated, block: B:241:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:353:0x0c7c  */
    /* JADX WARN: Code duplicated, block: B:356:0x0c81  */
    /* JADX WARN: Code duplicated, block: B:371:0x0d21  */
    /* JADX WARN: Code duplicated, block: B:374:0x0d41  */
    /* JADX WARN: Code duplicated, block: B:379:0x0d71 A[PHI: r1 r2 r12
      0x0d71: PHI (r1v266 java.lang.String) = (r1v215 java.lang.String), (r1v269 java.lang.String) binds: [B:378:0x0d6f, B:333:0x0b7a] A[DONT_GENERATE, DONT_INLINE]
      0x0d71: PHI (r2v112 X.Nbt) = (r2v92 X.Nbt), (r2v116 X.Nbt) binds: [B:378:0x0d6f, B:333:0x0b7a] A[DONT_GENERATE, DONT_INLINE]
      0x0d71: PHI (r12v32 X.Mhw) = (r12v28 X.Mhw), (r12v35 X.Mhw) binds: [B:378:0x0d6f, B:333:0x0b7a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:382:0x0d7e A[PHI: r2 r12
      0x0d7e: PHI (r2v114 X.Nbt) = (r2v92 X.Nbt), (r2v112 X.Nbt), (r2v116 X.Nbt) binds: [B:378:0x0d6f, B:380:0x0d75, B:333:0x0b7a] A[DONT_GENERATE, DONT_INLINE]
      0x0d7e: PHI (r12v34 X.Mhw) = (r12v28 X.Mhw), (r12v32 X.Mhw), (r12v35 X.Mhw) binds: [B:378:0x0d6f, B:380:0x0d75, B:333:0x0b7a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0153 A[PHI: r4 r5 r6
      0x0153: PHI (r4v99 X.0dC) = (r4v98 X.0dC), (r4v102 X.0dC) binds: [B:37:0x0151, B:34:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0153: PHI (r5v43 java.lang.String) = (r5v42 java.lang.String), (r5v46 java.lang.String) binds: [B:37:0x0151, B:34:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0153: PHI (r6v26 X.0K2) = (r6v25 X.0K2), (r6v29 X.0K2) binds: [B:37:0x0151, B:34:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0161 A[PHI: r4 r5 r6
      0x0161: PHI (r4v101 X.0dC) = (r4v98 X.0dC), (r4v102 X.0dC) binds: [B:37:0x0151, B:34:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r5v45 java.lang.String) = (r5v42 java.lang.String), (r5v46 java.lang.String) binds: [B:37:0x0151, B:34:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r6v28 X.0K2) = (r6v25 X.0K2), (r6v29 X.0K2) binds: [B:37:0x0151, B:34:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:415:0x0ef2  */
    /* JADX WARN: Code duplicated, block: B:445:0x1019  */
    /* JADX WARN: Code duplicated, block: B:465:0x10b1  */
    /* JADX WARN: Code duplicated, block: B:469:0x10da A[LOOP:13: B:467:0x10d4->B:469:0x10da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:474:0x1100  */
    /* JADX WARN: Code duplicated, block: B:480:0x1125 A[LOOP:15: B:478:0x111f->B:480:0x1125, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:483:0x113b  */
    /* JADX WARN: Code duplicated, block: B:486:0x114c  */
    /* JADX WARN: Code duplicated, block: B:490:0x115c  */
    /* JADX WARN: Code duplicated, block: B:495:0x1173  */
    /* JADX WARN: Code duplicated, block: B:608:0x15c7 A[PHI: r0 r12
      0x15c7: PHI (r0v47 kotlin.jvm.functions.Function1) = (r0v44 kotlin.jvm.functions.Function1), (r0v46 kotlin.jvm.functions.Function1), (r0v52 kotlin.jvm.functions.Function1) binds: [B:607:0x15c5, B:604:0x15aa, B:601:0x158f] A[DONT_GENERATE, DONT_INLINE]
      0x15c7: PHI (r12v9 X.1R2) = (r12v7 X.1R2), (r12v8 X.1R2), (r12v10 X.1R2) binds: [B:607:0x15c5, B:604:0x15aa, B:601:0x158f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:611:0x15db  */
    /* JADX WARN: Code duplicated, block: B:723:0x1113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:0x10fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x02d8 A[Catch: Exception -> 0x02db, TRY_LEAVE, TryCatch #1 {Exception -> 0x02db, blocks: (B:49:0x01b7, B:51:0x01bd, B:53:0x01cc, B:55:0x01d4, B:58:0x01de, B:59:0x01e3, B:61:0x01f0, B:62:0x01f7, B:64:0x01fd, B:66:0x020a, B:68:0x0210, B:70:0x021a, B:71:0x021e, B:73:0x0243, B:75:0x0247, B:78:0x024e, B:80:0x0275, B:82:0x027b, B:85:0x0281, B:86:0x029f, B:89:0x02a7, B:91:0x02ad, B:90:0x02ab, B:93:0x02b6, B:94:0x02ba, B:92:0x02b1, B:96:0x02bd, B:97:0x02cc, B:98:0x02d8), top: B:669:0x01b7 }] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v43 java.lang.Object, still in use, count: 2, list:
          (r3v43 java.lang.Object) from 0x10ad: PHI (r3 I:??) = (r3v38 java.lang.Object), (r3v43 java.lang.Object) binds: [B:470:0x10ea, B:719:0x10ad] A[DONT_GENERATE, DONT_INLINE]
          (r3v43 java.lang.Object) from 0x10a3: CHECK_CAST (X.McD) (r3v43 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r42) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 6494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C6615NOm.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6615NOm(2Gk r2, C3555Luy c3555Luy, int i) {
        super(1);
        this.$t = i;
        if (125 - i != 0) {
            this.A00 = r2;
            this.A01 = c3555Luy;
        } else {
            this.A01 = c3555Luy;
            this.A00 = r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6615NOm(LCn lCn, Function1 function1, int i) {
        super(1);
        this.$t = i;
        if (88 - i != 0) {
            this.A00 = function1;
            this.A01 = lCn;
        } else {
            this.A01 = lCn;
            this.A00 = function1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C6615NOm(Object obj, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
