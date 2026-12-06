package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel.PrivacyCheckupSummaryViewModel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdY implements Sen {
    public final int $t;
    public final Object A00;

    public KdY(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    public final Object A00(KmV kmV, 5Bx r11) {
        KeK keK;
        1oH r1;
        I0w i0w;
        if (r11 instanceof KeK) {
            keK = (KeK) r11;
            if (keK.$t == 4) {
                int i = keK.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    keK.A00 = i - Integer.MIN_VALUE;
                } else {
                    keK = new KeK(this, r11, 4);
                }
            } else {
                keK = new KeK(this, r11, 4);
            }
        } else {
            keK = new KeK(this, r11, 4);
        }
        Object objA00 = keK.A04;
        1HI r8 = 1HI.A02;
        int i2 = keK.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            if (kmV instanceof IrV) {
                I0w i0w2 = (I0w) this.A00;
                i0w2.A01 = null;
                i0w2.A1j(((IrV) kmV).A00);
            } else if (kmV instanceof KIk) {
                i0w = (I0w) this.A00;
                Object objA0f = HqA.A0f(i0w.A09.getValue(), 115321);
                3CK r2 = 1EX.A00();
                Hth hth = new Hth(objA0f, (5Bx) null, 48);
                keK.A01 = null;
                keK.A02 = null;
                keK.A03 = i0w;
                keK.A00 = 1;
                objA00 = 1G9.A00(keK, r2, hth);
                if (objA00 == r8) {
                    return r8;
                }
            } else if (csz.areEqual(kmV, KIm.A00)) {
                I0w i0w3 = (I0w) this.A00;
                if (i0w3.getChildFragmentManager().A0a("MetaAiThreadingHistorySearchFragment") == null) {
                    I09 i09 = new I09();
                    Bundle bundleA06 = 001.A06();
                    bundleA06.putBoolean("extra_launched_in_ai_bot_fragment", false);
                    i09.setArguments(bundleA06);
                    08j r3 = HqC.A0E(i0w3);
                    r3.A0R(i09, "MetaAiThreadingHistorySearchFragment", 2131427546);
                    r3.A0X("MetaAiThreadingHistorySearchFragment");
                    r3.A06();
                    if (I0w.A03(i0w3)) {
                        1oH r4 = ((Fragment) i0w3).mParentFragment;
                        if ((r4 instanceof 1oH) && (r1 = r4) != null) {
                            r1.A1p(true);
                        }
                        i0w3.getChildFragmentManager().A1K((0Kj) i0w3.A0A.getValue());
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        i0w = (I0w) keK.A03;
        04M.A01(objA00);
        i0w.A01 = (ThreadKey) objA00;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0165  */
    public final Object A01(IqP iqP, 5Bx r16) {
        KeJ keJ;
        List listA00;
        PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel;
        if (r16 instanceof KeJ) {
            keJ = (KeJ) r16;
            if (keJ.$t == 14) {
                int i = keJ.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    keJ.A00 = i - Integer.MIN_VALUE;
                } else {
                    keJ = new KeJ(this, r16, 14);
                }
            } else {
                keJ = new KeJ(this, r16, 14);
            }
        } else {
            keJ = new KeJ(this, r16, 14);
        }
        Object obj = keJ.A03;
        1HI r4 = 1HI.A02;
        int i2 = keJ.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                listA00 = (List) keJ.A02;
                04M.A01(obj);
            } else if (i2 == 2) {
                listA00 = (List) keJ.A02;
                04M.A01(obj);
                privacyCheckupSummaryViewModel = (PrivacyCheckupSummaryViewModel) this.A00;
                keJ.A01 = null;
                keJ.A02 = null;
                keJ.A00 = 3;
                if (PrivacyCheckupSummaryViewModel.A00(privacyCheckupSummaryViewModel, listA00, keJ) == r4) {
                    return r4;
                }
            } else {
                if (i2 != 3) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel2 = (PrivacyCheckupSummaryViewModel) this.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (iqP != null) {
            FbUserSession fbUserSession = privacyCheckupSummaryViewModel2.A00;
            boolean z = iqP.A04;
            int i3 = iqP.A00;
            int i4 = iqP.A01;
            long j = iqP.A03;
            csz.A0n(fbUserSession);
            KN8 kn8 = new KN8();
            kn8.A03 = fbUserSession;
            kn8.A06 = z;
            kn8.A00 = i3;
            kn8.A01 = i4;
            kn8.A02 = j;
            kn8.A04 = 19h.A00(98944);
            kn8.A05 = 19h.A00(116023);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add(kn8);
            boolean z2 = iqP.A05;
            int i5 = iqP.A02;
            KN7 kn7 = new KN7();
            kn7.A02 = z2;
            kn7.A00 = i5;
            kn7.A01 = 19H.A00(65605);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add(kn7);
            boolean z3 = iqP.A06;
            KN6 kn6 = new KN6();
            kn6.A00 = z3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add(kn6);
        }
        listA00 = 393.A00(builder);
        Yoq yoq = privacyCheckupSummaryViewModel2.A05;
        keJ.A01 = null;
        keJ.A02 = listA00;
        keJ.A00 = 1;
        if (yoq.emit(listA00, keJ) == r4) {
            return r4;
        }
        PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel3 = (PrivacyCheckupSummaryViewModel) this.A00;
        keJ.A01 = null;
        keJ.A02 = listA00;
        keJ.A00 = 2;
        if (!listA00.isEmpty()) {
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj2 : listA00) {
                if (((Hnx) obj2).C0W()) {
                    arrayListA0z.add(obj2);
                }
            }
            ArrayList arrayListA02 = 39B.A02(arrayListA0z);
            Iterator it = arrayListA0z.iterator();
            while (it.hasNext()) {
                arrayListA02.add(((Hnx) it.next()).D0v());
            }
            ArrayList arrayListA0z2 = 001.A0z();
            for (Object obj3 : listA00) {
                if (!((Hnx) obj3).C0W()) {
                    arrayListA0z2.add(obj3);
                }
            }
            ArrayList arrayListA03 = 39B.A02(arrayListA0z2);
            Iterator it2 = arrayListA0z2.iterator();
            while (it2.hasNext()) {
                arrayListA03.add(((Hnx) it2.next()).D0v());
            }
            if (privacyCheckupSummaryViewModel3.A03.emit(02y.A00(arrayListA02, arrayListA03), keJ) == r4) {
                return r4;
            }
        }
        privacyCheckupSummaryViewModel = (PrivacyCheckupSummaryViewModel) this.A00;
        keJ.A01 = null;
        keJ.A02 = null;
        keJ.A00 = 3;
        if (PrivacyCheckupSummaryViewModel.A00(privacyCheckupSummaryViewModel, listA00, keJ) == r4) {
            return r4;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:1119:0x1c3a A[PHI: r6
      0x1c3a: PHI (r6v1 boolean) = (r6v0 boolean), (r6v2 boolean) binds: [B:1131:0x1c74, B:1118:0x1c38] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:1121:0x1c48  */
    /* JADX WARN: Code duplicated, block: B:1123:0x1c52  */
    /* JADX WARN: Code duplicated, block: B:1126:0x1c5b  */
    /* JADX WARN: Code duplicated, block: B:1210:0x0c48 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1212:0x0c35 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x053e  */
    /* JADX WARN: Code duplicated, block: B:191:0x055f  */
    /* JADX WARN: Code duplicated, block: B:210:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:220:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:238:0x062d A[PHI: r2 r3
      0x062d: PHI (r2v158 int) = (r2v143 int), (r2v163 int) binds: [B:233:0x0623, B:166:0x04f3] A[DONT_GENERATE, DONT_INLINE]
      0x062d: PHI (r3v129 androidx.fragment.app.Fragment) = (r3v110 androidx.fragment.app.Fragment), (r3v133 androidx.fragment.app.Fragment) binds: [B:233:0x0623, B:166:0x04f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:239:0x0631 A[PHI: r2 r3
      0x0631: PHI (r2v157 int) = (r2v143 int), (r2v163 int) binds: [B:231:0x0620, B:164:0x04f0] A[DONT_GENERATE, DONT_INLINE]
      0x0631: PHI (r3v128 androidx.fragment.app.Fragment) = (r3v110 androidx.fragment.app.Fragment), (r3v133 androidx.fragment.app.Fragment) binds: [B:231:0x0620, B:164:0x04f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:240:0x0635 A[PHI: r2 r3
      0x0635: PHI (r2v156 int) = (r2v143 int), (r2v163 int) binds: [B:229:0x061d, B:162:0x04ed] A[DONT_GENERATE, DONT_INLINE]
      0x0635: PHI (r3v127 androidx.fragment.app.Fragment) = (r3v110 androidx.fragment.app.Fragment), (r3v133 androidx.fragment.app.Fragment) binds: [B:229:0x061d, B:162:0x04ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:241:0x0639 A[PHI: r2 r3
      0x0639: PHI (r2v155 int) = (r2v143 int), (r2v163 int) binds: [B:227:0x061a, B:160:0x04ea] A[DONT_GENERATE, DONT_INLINE]
      0x0639: PHI (r3v126 androidx.fragment.app.Fragment) = (r3v110 androidx.fragment.app.Fragment), (r3v133 androidx.fragment.app.Fragment) binds: [B:227:0x061a, B:160:0x04ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:272:0x06db  */
    /* JADX WARN: Code duplicated, block: B:282:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:452:0x0c27 A[Catch: all -> 0x1caf, TryCatch #7 {, blocks: (B:445:0x0c03, B:446:0x0c0f, B:448:0x0c16, B:450:0x0c23, B:452:0x0c27, B:453:0x0c35, B:455:0x0c3b, B:457:0x0c48, B:459:0x0c4e), top: B:1182:0x0c03 }] */
    /* JADX WARN: Code duplicated, block: B:455:0x0c3b A[Catch: all -> 0x1caf, TryCatch #7 {, blocks: (B:445:0x0c03, B:446:0x0c0f, B:448:0x0c16, B:450:0x0c23, B:452:0x0c27, B:453:0x0c35, B:455:0x0c3b, B:457:0x0c48, B:459:0x0c4e), top: B:1182:0x0c03 }] */
    /* JADX WARN: Code duplicated, block: B:468:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:722:0x12bb  */
    /* JADX WARN: Code duplicated, block: B:724:0x12c7  */
    /* JADX WARN: Code duplicated, block: B:726:0x12d5  */
    /* JADX WARN: Code duplicated, block: B:733:0x12ef  */
    /* JADX WARN: Code duplicated, block: B:782:0x1427  */
    /* JADX WARN: Code duplicated, block: B:784:0x142b  */
    /* JADX WARN: Code duplicated, block: B:787:0x1443  */
    /* JADX WARN: Code duplicated, block: B:795:0x147a  */
    /* JADX WARN: Code duplicated, block: B:797:0x147e  */
    /* JADX WARN: Code duplicated, block: B:801:0x1486  */
    /* JADX WARN: Code duplicated, block: B:803:0x148e  */
    /* JADX WARN: Code duplicated, block: B:805:0x14ad  */
    /* JADX WARN: Code duplicated, block: B:809:0x14b9  */
    /* JADX WARN: Code duplicated, block: B:893:0x16c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:927:0x1794  */
    /* JADX WARN: Code duplicated, block: B:937:0x17b5  */
    /* JADX WARN: Code duplicated, block: B:972:0x1851 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:992:0x1948  */
    /* JADX WARN: Instruction removed from duplicated block: B:1121:0x1c48, please report this as an issue */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v31 java.lang.Object, still in use, count: 2, list:
          (r8v31 java.lang.Object) from 0x0c23: PHI (r8 I:??) = (r8v28 java.lang.Object), (r8v31 java.lang.Object) binds: [B:458:0x0c4c, B:1206:0x0c23] A[DONT_GENERATE, DONT_INLINE]
          (r8v31 java.lang.Object) from 0x0c1b: CHECK_CAST (X.JMd) (r8v31 java.lang.Object)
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
    public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r30, X.5Bx r31) {
        /*
            Method dump skipped, instruction units count: 7548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.KdY.emit(java.lang.Object, X.5Bx):java.lang.Object");
    }
}
