package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmB extends Vuw implements fum {
    public final /* synthetic */ AtomicBoolean $activeCollection;
    public final /* synthetic */ 62i $controller;
    public final /* synthetic */ int $currentIndex;
    public final /* synthetic */ HwK $impressions;
    public final /* synthetic */ Function0 $isLifecycleActive;
    public final /* synthetic */ JkV $restoredPosition;
    public final /* synthetic */ 2Vu $selectedIndex;
    public final /* synthetic */ Ixk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmB(2Vu r2, 62i r3, JkV jkV, HwK hwK, Ixk ixk, AtomicBoolean atomicBoolean, Function0 function0, int i) {
        super(2);
        this.$impressions = hwK;
        this.$controller = r3;
        this.$activeCollection = atomicBoolean;
        this.$restoredPosition = jkV;
        this.$isLifecycleActive = function0;
        this.$currentIndex = i;
        this.this$0 = ixk;
        this.$selectedIndex = r2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        2Gk r7 = (2Gk) obj;
        long j = ((2Zc) obj2).A00;
        csz.A0q(r7, 0);
        int iA01 = 2Zc.A07(j) ? 2Zc.A01(j) : Fv5.A0A(r7.A0D).widthPixels;
        long jA05 = Fv6.A05(2QH.A03);
        long jA06 = Fv6.A05(2QH.A05);
        int iA02 = 20T.A01(iA01 * 0.12f);
        1PS r8 = r7.A0D;
        1PW r3 = r8.A0E;
        int iA03 = ((iA01 - 1S9.A01(r3, jA05)) - 1S9.A01(r3, jA06)) - iA02;
        if (iA03 < 1) {
            iA03 = 1;
        }
        2As r53 = 2As.A02;
        8ej r17 = 8ei.A00(r7, (1S9) null, 1S9.A06(jA06), (1S9) null, (1S9) null);
        1Rt r21 = Fv5.A0V(2H1.A0E(1Rt.A02, ((long) iA01) | 9221401712017801216L), 84);
        AtomicBoolean atomicBoolean = this.$activeCollection;
        JkV jkV = this.$restoredPosition;
        Function0 function0 = this.$isLifecycleActive;
        62i r1 = this.$controller;
        int i = this.$currentIndex;
        KIR kir = new KIR(r1, jkV, atomicBoolean, function0, i);
        1S9 r28 = 1S9.A06(jA05);
        1S9 r29 = 1S9.A06(jA05);
        Ixk ixk = this.this$0;
        2Vu r4 = this.$selectedIndex;
        HwK hwK = this.$impressions;
        KmL kmL = new KmL(r4, r1, jkV, hwK, ixk, atomicBoolean, function0, i);
        Kl5 kl5 = new Kl5(i, 0, r1, jkV, atomicBoolean, function0);
        long jA07 = ANS.A07();
        6C6 r16 = 8et.A0U;
        04s r5 = r8.A03.A01;
        XTE xte = r5.A06;
        boolean z = r5.A0O;
        boolean z2 = r5.A0g;
        Integer num = 0Rv.A00;
        8ek r6 = Fv3.A0b(r8);
        CallerContext callerContext = Ixk.A01;
        8ek.A05(r6, ixk.A00.A04, HqP.A01(141), new C6626NOx(iA03, 1, hwK, ixk));
        return new 8er(r16, r17, (5yA) null, hwK, (2Cj) null, r21, kir, (5pK) null, 9Pv.A04((Vxs) null, r8, xte, r53, -1, 1S9.A01(r3, jA07), z, z2), r6.A01, r1, (9Ua) null, r28, r29, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, kl5, kmL, (1X4) null, true, true, true, true, false);
    }
}
