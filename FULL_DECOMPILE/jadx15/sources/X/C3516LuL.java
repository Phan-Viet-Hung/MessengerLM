package X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3516LuL extends 1NX {
    public InterfaceC6707NSb A00;
    public DeterministicThreadAIViewModel A01;
    public Function1 A02;
    public fum A03;
    public static final long A05 = 2J6.A0d(120);
    public static final long A04 = 2J6.A0K();

    public static final 1Rt A03(M7D m7d, int i) {
        int iIntValue;
        long jA0d = i == 1 ? 2J6.A0d(320) : A05;
        Integer num = m7d.A01;
        Integer num2 = m7d.A00;
        return (num == null || num2 == null || (iIntValue = num2.intValue()) <= 0) ? Fv5.A0W(1Rt.A02, jA0d) : 2QL.A07(2H1.A09(1Rt.A02, jA0d), num.intValue() / iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    public 1Jx render(2Gk r63) {
        boolean z;
        8er r12;
        csz.A0q(r63, 0);
        r63.A09(685770922, 0);
        try {
            DeterministicThreadAIViewModel deterministicThreadAIViewModel = this.A01;
            List list = (List) 4a9.A01(r63, deterministicThreadAIViewModel.A0C);
            r63.A07();
            r63.A09(685770923, 0);
            Boolean bool = (Boolean) 4a9.A01(r63, deterministicThreadAIViewModel.A0D);
            boolean zBooleanValue = bool.booleanValue();
            r63.A07();
            r63.A09(685770924, 0);
            2Vu r21 = C6564NMm.A01(r63, 85);
            r63.A09(685770925, 0);
            2np r16 = C6564NMm.A00(r63, 86);
            r63.A09(685770926, 0);
            2Vw.A00(r63, new C1643L8k(16, r21, this, r16, zBooleanValue), new Object[]{r21.getValue(), bool});
            r63.A07();
            if (list != null) {
                z = list.isEmpty();
            }
            boolean z2 = !z;
            r63.A09(685770927, 0);
            C6565NMn.A01(r63, this, new Object[]{Boolean.valueOf(z2)}, 41, z2);
            r63.A07();
            r63.A09(685770928, 0);
            Function1 function1A02 = C6612NOj.A02(r63, this, 39);
            r63.A09(685770929, 0);
            Function1 function1A03 = C6612NOj.A02(r63, this, 41);
            r63.A09(685770930, 0);
            Function1 function1A04 = C6612NOj.A02(r63, this, 40);
            int size = list != null ? list.size() : 0;
            r63.A09(685770931, 0);
            2Gp.A00(r63, new L7X(r63, size, 41), new Object[]{Integer.valueOf(size)});
            20X r6 = Fv3.A0R(r63);
            1Rt r52 = 2H1.A0H(r6, Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            AbstractC1604L6x.A1I(MobileConfigUnsafeContext.A02(AbstractC1603L6w.A0T(this.A00), 2ZT.A0I(r63, 2132029225), 1225825353231434042L), arrayListA0z, this.A03);
            if (list == null || list.isEmpty()) {
                20X r8 = 1Rt.A02;
                ArrayList arrayListA0z2 = 001.A0z();
                1LE r7 = new 1LE(0, 1, 1);
                while (r7.hasNext()) {
                    int iA00 = r7.A00();
                    long j = iA00 == 0 ? AbstractC4598MVx.A00 : AbstractC4598MVx.A01;
                    long jA07 = iA00 == 0 ? ANS.A07() : 2J6.A09();
                    Integer num = 0Rv.A00;
                    long j2 = AbstractC4598MVx.A01;
                    C4796Mbn c4796Mbn = new C4796Mbn();
                    c4796Mbn.A02 = j;
                    c4796Mbn.A03 = j2;
                    c4796Mbn.A00 = j;
                    c4796Mbn.A01 = j2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    long j3 = A05;
                    arrayListA0z2.add(new C3432Lsy(AbstractC5321MmQ.A06(null, null, null, 1S9.A06(jA07), null, null, null), null, 1S9.A06(j3), 1S9.A06(j3), c4796Mbn, null, null, num, 0));
                }
                r12 = 7Bs.A0L(r8, arrayListA0z2, false);
            } else {
                long jA0d = list.size() == 1 ? 2J6.A0d(320) : A05;
                long j4 = A04;
                1Rt r18 = Fv6.A0O(2H1.A09(Fv6.A0L(r6, 1S9.A04(j4, -1)), jA0d), j4);
                8ej r14 = 8ei.A00(r63, (1S9) null, Fv5.A0t(), (1S9) null, (1S9) null);
                2As r42 = 2As.A03;
                Integer numA0v = AbstractC1600L6t.A0v();
                Float fValueOf = Float.valueOf(4.0f);
                long jA08 = ANS.A07();
                1PS r2 = r63.A0D;
                04s r0 = r2.A03.A01;
                XTE xte = r0.A06;
                boolean z3 = r0.A0O;
                boolean z4 = r0.A0g;
                Integer num2 = 0Rv.A00;
                8ek r1 = Fv3.A0b(r2);
                8ek.A05(r1, QJb.A1a(list), C6607NOe.A02(18), new NP9(5, r21, function1A04, list, function1A02, this, function1A03));
                r12 = new 8er((6C6) null, r14, (5yA) null, (9S6) null, (2Cj) null, r18, (2rI) null, (5pK) null, 9Pv.A03((Vxs) null, r2, xte, (5AT) null, r42, fValueOf, 0, Integer.MIN_VALUE, AbstractC1601L6u.A03(r2, 1, jA08), false, z3, false, false, z4), r1.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, numA0v, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
            }
            arrayListA0z.add(r12);
            return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
