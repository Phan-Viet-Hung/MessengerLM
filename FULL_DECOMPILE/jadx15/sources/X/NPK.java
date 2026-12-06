package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPK extends Vuw implements fum {
    public final /* synthetic */ InterfaceC6705NRz $componentFactory;
    public final /* synthetic */ HlN $config;
    public final /* synthetic */ int $containerResolverKey = 0;
    public final /* synthetic */ NS1 $dspThemeConfig = null;
    public final /* synthetic */ C4855Mcm $model;
    public final /* synthetic */ Function1 $onClick;
    public final /* synthetic */ NTK $resolver;
    public final /* synthetic */ InterfaceC6707NSb $session;
    public final /* synthetic */ boolean $showDateInContainerIfExists;
    public final /* synthetic */ 1Pz $textHandle;
    public final /* synthetic */ 4z0 $textHandleTreeProp;
    public final /* synthetic */ C5309Mm7 $unifiedResponseActionHandlers;
    public final /* synthetic */ MPH $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPK(1Pz r3, 4z0 r4, InterfaceC6707NSb interfaceC6707NSb, Function1 function1, C4855Mcm c4855Mcm, HlN hlN, InterfaceC6705NRz interfaceC6705NRz, C5309Mm7 c5309Mm7, NTK ntk, MPH mph, boolean z) {
        super(2);
        this.$viewModel = mph;
        this.$textHandleTreeProp = r4;
        this.$unifiedResponseActionHandlers = c5309Mm7;
        this.$resolver = ntk;
        this.$config = hlN;
        this.$session = interfaceC6707NSb;
        this.$showDateInContainerIfExists = z;
        this.$model = c4855Mcm;
        this.$componentFactory = interfaceC6705NRz;
        this.$textHandle = r3;
        this.$onClick = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x017e  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4 {
        boolean z;
        Object objPrevious;
        boolean z2;
        2IP r7;
        int iFvB;
        List list;
        2Gk r10 = (2Gk) obj;
        csz.A0q(r10, 0);
        MPH mph = this.$viewModel;
        boolean zA1T = 001.A1T(mph);
        4z0 r2 = this.$textHandleTreeProp;
        Function1 function1A04 = r2 != null ? C6615NOm.A04(this.$textHandle, r2, 165) : C6607NOe.A02(69);
        if (zA1T) {
            List list2 = mph.A02;
            C5309Mm7 c5309Mm7 = this.$unifiedResponseActionHandlers;
            NTK ntk = this.$resolver;
            r7 = AbstractC5261Mkn.A02(this.$dspThemeConfig, r10, this.$session, list2, function1A04, this.$config, c5309Mm7, ntk, this.$containerResolverKey, this.$showDateInContainerIfExists);
        } else {
            List list3 = this.$model.A06;
            C5309Mm7 c5309Mm8 = this.$unifiedResponseActionHandlers;
            NTK ntk2 = this.$resolver;
            HlN hlN = this.$config;
            InterfaceC6707NSb interfaceC6707NSb = this.$session;
            boolean z3 = this.$showDateInContainerIfExists;
            int i = this.$containerResolverKey;
            NS1 ns1 = this.$dspThemeConfig;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (C5307Mm5.A00(it).DzX()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            ListIterator listIteratorA0x = 18l.A0x(list3);
            do {
                if (!listIteratorA0x.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIteratorA0x.previous();
            } while (((C5307Mm5) objPrevious).A00.Duv());
            C5307Mm5 c5307Mm5 = (C5307Mm5) objPrevious;
            if (c5307Mm5 != null) {
                z2 = c5307Mm5.A00.DzX();
            }
            20X r4 = 1Rt.A02;
            1Rt r1 = r4.A00(AbstractC5261Mkn.A01(ns1, r10, hlN, i, z, z2));
            Float fValueOf = Float.valueOf(0.0f);
            1Rt r3 = 2QL.A0Q(r1, (1S9) null, (Float) null, fValueOf, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            Iterator it2 = list3.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (C5307Mm5.A00(it2).E65()) {
                    break;
                }
                i2++;
            }
            float f = ((C6403NEb) hlN).A00;
            float fA00 = AbstractC5261Mkn.A00(ns1, r10, hlN, i, z);
            boolean z4 = false;
            int i3 = 0;
            for (Object obj3 : list3) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C5307Mm5 c5307Mm6 = (C5307Mm5) obj3;
                2JV r0 = AbstractC5261Mkn.A03(ns1, r10, interfaceC6707NSb, i);
                if (r0 != null) {
                    arrayListA0z.add(r0);
                }
                Context context = r10.A0D.A0B;
                InterfaceC6732NTa interfaceC6732NTa = c5307Mm6.A00;
                1Jx r14 = ntk2.Fzc(context, null, interfaceC6732NTa, c5309Mm8, i3, 0, 0, 002.A0q(i3, 18k.A0C(list3)), 002.A0q(i3, i2), z3, false, false);
                float f2 = (!z4 || (interfaceC6732NTa.E4f() && i3 == 18k.A0C(list3))) ? 0.0f : f;
                float f3 = fA00;
                if (interfaceC6732NTa.DzX()) {
                    f3 = 0.0f;
                }
                if (r14 != null) {
                    Object objInvoke = function1A04.invoke(r14);
                    1Rt r15 = (i3 <= 0 || f2 <= 0.0f) ? 2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null) : 2QL.A0Q(2H1.A0N(r4, Fv7.A0w(f2)), (1S9) null, (Float) null, fValueOf, (Float) null);
                    if (f3 > 0.0f) {
                        r15 = 2H1.A0U(r15, Fv7.A0w(f3));
                    }
                    arrayListA0z.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, ANS.A0v(objInvoke), false));
                    z4 = true;
                }
                i3 = i4;
            }
            r7 = Fv5.A0d(r3, arrayListA0z, false);
        }
        C6403NEb c6403NEb = (C6403NEb) this.$config;
        if (c6403NEb.A0m) {
            int i5 = this.$containerResolverKey;
            Context context2 = r10.A0D.A0B;
            String str = c6403NEb.A0S;
            NS1 ns2 = this.$dspThemeConfig;
            if (i5 != 0) {
                throw 18n.A0J(i5);
            }
            csz.A0n(context2);
            iFvB = (int) (AbstractC4543MTu.A00(ns2, str).FvB(MGX.A1r) * 18m.A00(context2));
        } else {
            iFvB = 0;
        }
        int i6 = this.$containerResolverKey;
        Context context3 = r10.A0D.A0B;
        String str2 = ((C6403NEb) this.$config).A0S;
        NS1 ns3 = this.$dspThemeConfig;
        if (i6 != 0) {
            throw 18n.A0J(i6);
        }
        csz.A0n(context3);
        AbstractC4543MTu.A00(ns3, str2).FvB(MGX.A0z);
        int i7 = this.$containerResolverKey;
        String str3 = ((C6403NEb) this.$config).A0S;
        NS1 ns4 = this.$dspThemeConfig;
        if (i7 != 0) {
            throw 18n.A0J(i7);
        }
        AbstractC4543MTu.A00(ns4, str3).FvB(MGX.A0y);
        C4855Mcm c4855Mcm = this.$model;
        NTK ntk3 = this.$resolver;
        List list4 = c4855Mcm.A06;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            list = c4855Mcm.A05;
            if (list != null) {
                ntk3.D6M();
            } else {
                ntk3.D6M();
            }
        } else {
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                if (C5307Mm5.A00(it3).E4f()) {
                }
            }
            list = c4855Mcm.A05;
            if (list != null || ((list instanceof Collection) && list.isEmpty())) {
                ntk3.D6M();
            } else {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    if (C5307Mm5.A00(it4).E4f()) {
                    }
                }
                ntk3.D6M();
            }
        }
        20X r6 = 1Rt.A02;
        Float fValueOf2 = Float.valueOf(0.0f);
        1Rt r8 = 2QL.A0Q(r6, (1S9) null, (Float) null, fValueOf2, (Float) null);
        Function1 function1 = this.$onClick;
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new 2IP(20Y.A0T(2QL.A0Q(2H1.A0S(r6, ANT.A0U(iFvB)), (1S9) null, (Float) null, fValueOf2, (Float) null), function1), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r7), false));
        return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }
}
