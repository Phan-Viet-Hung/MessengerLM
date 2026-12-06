package X;

import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3595Lvc extends 1NX {
    public InterfaceC6707NSb A00;
    public DeterministicThreadAIViewModel A01;
    public String A02;
    public Function0 A03;
    public Function1 A04;
    public fum A05;
    public Fuk A06;
    public boolean A07;
    public static final long A09 = 2J6.A0d(156);
    public static final long A0A = 2J6.A0d(80);
    public static final long A08 = 2J6.A0G();

    public static final 2IP A03(65P r8, long j) {
        return new 2IP(AbstractC5346Mmq.A0H(r8, 2H1.A0I(Fv5.A0U(1Rt.A02, 1), 1S9.A06(j)), MGY.A1N, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }

    public static final 2JV A04() {
        20X r3 = 1Rt.A02;
        long jA0G = 2J6.A0G();
        1Rt r8 = 2H1.A0G(r3, 1S9.A06(jA0G));
        2JS r13 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        1Rt r20 = 2QL.A0Q(Fv4.A0S(r3, 2J6.A0D()), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num = 0Rv.A00;
        long j = AbstractC4598MVx.A01;
        1S9 r26 = 1S9.A06(j);
        Float fValueOf = Float.valueOf(100.0f);
        arrayListA0z2.add(new C3432Lsy(null, r26, null, null, null, fValueOf, fValueOf, num, 0));
        arrayListA0z.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r21 = 2H1.A0Y(2QL.A0Q(2H1.A09(r3, 2J6.A0E()), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1S9.A06(jA0G), Fv5.A0o());
        ArrayList arrayListA0z3 = 001.A0z();
        arrayListA0z3.add(new C3432Lsy(null, 1S9.A06(j), null, null, null, fValueOf, fValueOf, num, 0));
        arrayListA0z.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:21:0x00b9  */
    public 1Jx render(2Gk r32) throws 0S4, 0Up {
        2IP r0;
        C3410Lsc c3410LscA04;
        int i;
        csz.A0q(r32, 0);
        int i2 = 0;
        r32.A09(1391568652, 0);
        try {
            List list = (List) 4a9.A01(r32, this.A06);
            r32.A07();
            r32.A09(1391568653, 0);
            DeterministicThreadAIViewModel deterministicThreadAIViewModel = this.A01;
            Boolean bool = (Boolean) 4a9.A01(r32, deterministicThreadAIViewModel.A0D);
            boolean zBooleanValue = bool.booleanValue();
            r32.A07();
            r32.A09(1391568654, 0);
            boolean z = this.A07;
            List<MJ1> listA15 = Fv6.A15(r32, new C6524NKy(23, list, this, zBooleanValue), new Object[]{list, bool, Boolean.valueOf(z)});
            r32.A09(1391568655, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r32, C6563NMl.A03(r32, 65), new Object[0]);
            20X r10 = 1Rt.A02;
            1Rt r19 = 2H1.A0H(r10, Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            AbstractC1604L6x.A1I(this.A02, arrayListA0z, this.A05);
            if (z) {
                GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                AbstractC5346Mmq.A0O(gradientDrawableA08, r32, MGY.A1C);
                long j = AbstractC4598MVx.A00;
                Fv4.A0w(gradientDrawableA08, r32, j);
                1Rt r21 = 2QL.A0F(20Y.A0d(20Y.A02(gradientDrawableA08, r10), true), 1S9.A06(j), AbstractC5346Mmq.A06(r32, MGY.A1N, null), 2J6.A0d(1));
                ArrayList arrayListA0z2 = 001.A0z();
                boolean z2 = false;
                if (listA15 == null) {
                    z2 = true;
                } else {
                    if ((listA15 instanceof Collection) && listA15.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it = listA15.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if ((it.next() instanceof M73) && (i = i + 1) < 0) {
                                3Bc.A0K();
                                throw 0S4.createAndThrow();
                            }
                        }
                    }
                    if (!zBooleanValue && i < 3) {
                        z2 = true;
                    }
                }
                arrayListA0z2.add(new 2IM(2H1.A02(r10), (2JS) null, (2JR) null, new NOO(listA15, this, 3, z2, zBooleanValue)));
                r0 = new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            } else if (listA15 != null) {
                1Rt r22 = Fv5.A0K(gradientDrawableA09, r10);
                ArrayList arrayListA0z3 = 001.A0z();
                for (MJ1 mj1 : listA15) {
                    int i3 = i2 + 1;
                    if (mj1 instanceof M73) {
                        M7C m7c = ((M73) mj1).A00;
                        Function1 function1 = this.A04;
                        Function0 function0 = i2 == 0 ? this.A03 : null;
                        long j2 = C3410Lsc.A07;
                        csz.A0o(m7c);
                        csz.A0q(function1, 3);
                        c3410LscA04 = new C3410Lsc();
                        c3410LscA04.A01 = deterministicThreadAIViewModel;
                        c3410LscA04.A02 = m7c;
                        c3410LscA04.A06 = zBooleanValue;
                        c3410LscA04.A04 = function1;
                        c3410LscA04.A05 = false;
                        c3410LscA04.A00 = 2;
                        c3410LscA04.A03 = function0;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (mj1 instanceof M74) {
                        c3410LscA04 = A03(r32, A0A);
                    } else {
                        if (!(mj1 instanceof M75)) {
                            throw 18k.A1A();
                        }
                        c3410LscA04 = A04();
                    }
                    arrayListA0z3.add(c3410LscA04);
                    i2 = i3;
                }
                r0 = new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            } else {
                r0 = 8eo.A01(r32, ANS.A0P(2H1.A02(r10), 2J6.A0M()), C6612NOj.A03(this, 42), AbstractC5346Mmq.A06(r32, MGY.A3N, null), AbstractC5346Mmq.A06(r32, MGY.A3K, null), AbstractC4598MVx.A00, 2J6.A0d(2));
            }
            arrayListA0z.add(r0);
            return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
