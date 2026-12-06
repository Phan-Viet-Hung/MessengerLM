package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZ2 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:101:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0195  */
    /* JADX WARN: Code duplicated, block: B:83:0x021f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0225  */
    /* JADX WARN: Code duplicated, block: B:88:0x023e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0246 A[LOOP:2: B:86:0x0238->B:90:0x0246, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x026e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0273  */
    /* JADX WARN: Code duplicated, block: B:98:0x0278  */
    public final 2CY A00(2Ae r16, @Prop FbUserSession fbUserSession, @Prop QN9 qn9, @Prop Integer num, int i, int i2) throws 0S4 {
        InterfaceC6972Nb1 interfaceC6972Nb1AEW;
        String id;
        String strValueOf;
        List listA1L;
        iN0 in0;
        InterfaceC6972Nb1 interfaceC6972Nb1AEW2;
        Object objOrNull;
        3mi r6;
        Object objOrNull2;
        3mi r5;
        Object objOrNull3;
        ArrayList arrayListA1D;
        2CY r7;
        List list;
        Context context;
        String str;
        QJa qJa;
        int i3;
        int i4;
        NUA nuaDRa;
        ImmutableList immutableListCQb;
        NUA nuaDRa2;
        ImmutableList immutableListCQb2;
        InterfaceC6955Nak interfaceC6955Nak;
        NUC nuc;
        NUB nubBkE;
        ImmutableList<NU5> immutableListCI7;
        String strB0V;
        String strA00;
        int i5;
        NUC nuc2;
        NUB nubBkE2;
        18n.A1B(r16, fbUserSession, qn9, num);
        String strValueOf2 = null;
        GraphQLResult graphQLResult = qn9.A02;
        String strBzO = null;
        if (graphQLResult == null || (nuc2 = (NUC) ((5BA) graphQLResult).A03) == null || (nubBkE2 = nuc2.BkE()) == null) {
            interfaceC6972Nb1AEW = null;
            id = null;
        } else {
            interfaceC6972Nb1AEW = nubBkE2.AEW();
            id = interfaceC6972Nb1AEW.getId();
        }
        String strValueOf3 = String.valueOf(id);
        String strValueOf4 = String.valueOf(interfaceC6972Nb1AEW != null ? interfaceC6972Nb1AEW.getName() : null);
        String strValueOf5 = String.valueOf(interfaceC6972Nb1AEW != null ? interfaceC6972Nb1AEW.getTag() : null);
        if (interfaceC6972Nb1AEW != null) {
            strValueOf = String.valueOf(interfaceC6972Nb1AEW.BfD());
            strBzO = interfaceC6972Nb1AEW.BzO();
            ImmutableList immutableListAwi = interfaceC6972Nb1AEW.Awi();
            if (immutableListAwi != null) {
                listA1L = QJb.A1L(immutableListAwi);
            }
            immutableListCI7 = interfaceC6972Nb1AEW.CI7();
            if (immutableListCI7 != null) {
                for (NU5 nu5 : immutableListCI7) {
                    strB0V = nu5.AEU().B0V();
                    switch (num.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            strA00 = 000.A00(57);
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i5 = 105;
                            strA00 = css.A00(i5);
                            break;
                        case 3:
                            strA00 = "1490255209233105";
                            break;
                        default:
                            i5 = 15;
                            strA00 = css.A00(i5);
                            break;
                    }
                    if (strA00.equals(strB0V)) {
                        strValueOf2 = String.valueOf(nu5.AEU().CHy());
                    }
                }
            }
            in0 = new iN0();
            in0.A06 = listA1L;
            in0.A00 = strValueOf;
            in0.A01 = strBzO;
            in0.A02 = strValueOf2;
            in0.A03 = strValueOf4;
            in0.A04 = strValueOf3;
            in0.A05 = strValueOf5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC6972Nb1AEW2 = null;
            if (graphQLResult != null && (nuc = (NUC) ((5BA) graphQLResult).A03) != null && (nubBkE = nuc.BkE()) != null) {
                interfaceC6972Nb1AEW2 = nubBkE.AEW();
            }
            objOrNull = 19H.A01(583).orNull();
            if (objOrNull != null) {
                throw 001.A0Q("Required value was null.");
            }
            r6 = (3mi) objOrNull;
            objOrNull2 = 19H.A01(584).orNull();
            if (objOrNull2 != null) {
                throw 001.A0Q("Required value was null.");
            }
            r5 = (3mi) objOrNull2;
            objOrNull3 = 19H.A01(585).orNull();
            if (objOrNull3 != null) {
                throw 001.A0Q("Required value was null.");
            }
            List list2 = r6.A03;
            csz.A0Z(list2);
            List list3 = r5.A03;
            csz.A0Z(list3);
            ArrayList arrayListA1D2 = QJb.A1D(list3, list2);
            List list4 = ((3mi) objOrNull3).A03;
            csz.A0Z(list4);
            arrayListA1D = QJb.A1D(list4, arrayListA1D2);
            r7 = new 2CY();
            2kX r2 = new 2kX();
            C2614Lfl c2614Lfl = new C2614Lfl();
            c2614Lfl.A00 = in0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r2.A00 = c2614Lfl.makeShallowCopy();
            list = r7.A00;
            list.add(r2);
            2kX r3 = new 2kX();
            context = ((1PS) r16).A0B;
            csz.A0f(context);
            C2918Lkg c2918Lkg = new C2918Lkg();
            c2918Lkg.A01 = fbUserSession;
            c2918Lkg.A02 = in0;
            c2918Lkg.A00 = context;
            c2918Lkg.A04 = num;
            c2918Lkg.A03 = 1EB.A00(context, 131365);
            AbstractC1604L6x.A0t(c2918Lkg, r3, list);
            str = in0.A01;
            if (str != null && str.length() > 0) {
                2kX r1 = new 2kX();
                C2662LgY c2662LgY = new C2662LgY();
                c2662LgY.A00 = fbUserSession;
                c2662LgY.A01 = str;
                AbstractC1604L6x.A0t(c2662LgY, r1, list);
            }
            2kX r4 = new 2kX();
            MWG mwg = new MWG(r16);
            C2749Lhx c2749Lhx = new C2749Lhx();
            c2749Lhx.A02 = interfaceC6972Nb1AEW2;
            c2749Lhx.A00 = i;
            c2749Lhx.A01 = mwg;
            AbstractC1604L6x.A0t(c2749Lhx, r4, list);
            qJa = in0.A06;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            if (interfaceC6972Nb1AEW2 != null && (nuaDRa2 = interfaceC6972Nb1AEW2.DRa()) != null && (immutableListCQb2 = nuaDRa2.CQb()) != null && (interfaceC6955Nak = (InterfaceC6955Nak) QJb.A13(immutableListCQb2, i)) != null) {
                2kX r8 = new 2kX();
                C6557NMf c6557NMfA02 = C6557NMf.A02(r16, 61);
                C3038Lmc c3038Lmc = new C3038Lmc();
                c3038Lmc.A01 = fbUserSession;
                c3038Lmc.A02 = interfaceC6955Nak;
                c3038Lmc.A05 = arrayListA1D;
                c3038Lmc.A00 = context;
                c3038Lmc.A04 = qJa;
                c3038Lmc.A06 = c6557NMfA02;
                c3038Lmc.A03 = 19h.A00(165364);
                AbstractC1604L6x.A0t(c3038Lmc, r8, list);
            }
            i3 = 0;
            if (interfaceC6972Nb1AEW2 != null || (nuaDRa = interfaceC6972Nb1AEW2.DRa()) == null || (immutableListCQb = nuaDRa.CQb()) == null) {
                if (!qJa.isEmpty()) {
                    2kX r9 = new 2kX();
                    C2612Lfj c2612Lfj = new C2612Lfj();
                    c2612Lfj.A00 = qJa;
                    AbstractC1604L6x.A0t(c2612Lfj, r9, list);
                    for (Object obj : qJa) {
                        i4 = i3 + 1;
                        if (i3 >= 0) {
                            String str2 = (String) obj;
                            2kX r10 = new 2kX();
                            ((3DI) r10).A07 = 0SF.A0V("ad_injection_", i3);
                            csz.A0p(str2);
                            C2613Lfk c2613Lfk = new C2613Lfk();
                            c2613Lfk.A00 = str2;
                            AbstractC1604L6x.A0t(c2613Lfk, r10, list);
                            i3 = i4;
                        }
                    }
                }
                return r7;
            }
            int i6 = 0;
            for (Object obj2 : immutableListCQb) {
                int i7 = i6 + 1;
                if (i6 >= 0) {
                    C3814LzB c3814LzB = new C3814LzB();
                    ((3DI) c3814LzB).A07 = 0SF.A0A(i6, i2, "variant_", "_");
                    c3814LzB.A02 = fbUserSession;
                    c3814LzB.A03 = (InterfaceC6955Nak) obj2;
                    c3814LzB.A00 = i6;
                    c3814LzB.A01 = i;
                    c3814LzB.A04 = arrayListA1D;
                    list.add(c3814LzB.A0c());
                    i6 = i7;
                }
            }
            if (!qJa.isEmpty()) {
                2kX r11 = new 2kX();
                C2612Lfj c2612Lfj2 = new C2612Lfj();
                c2612Lfj2.A00 = qJa;
                AbstractC1604L6x.A0t(c2612Lfj2, r11, list);
                while (r4.hasNext()) {
                    i4 = i3 + 1;
                    if (i3 >= 0) {
                        String str3 = (String) obj;
                        2kX r12 = new 2kX();
                        ((3DI) r12).A07 = 0SF.A0V("ad_injection_", i3);
                        csz.A0p(str3);
                        C2613Lfk c2613Lfk2 = new C2613Lfk();
                        c2613Lfk2.A00 = str3;
                        AbstractC1604L6x.A0t(c2613Lfk2, r12, list);
                        i3 = i4;
                    }
                }
            }
            return r7;
            3Bc.A0L();
            throw 0S4.createAndThrow();
        }
        strValueOf = null;
        listA1L = QJa.A00;
        if (interfaceC6972Nb1AEW != null) {
            immutableListCI7 = interfaceC6972Nb1AEW.CI7();
            if (immutableListCI7 != null) {
                while (r14.hasNext()) {
                    strB0V = nu5.AEU().B0V();
                    switch (num.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            strA00 = 000.A00(57);
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i5 = 105;
                            strA00 = css.A00(i5);
                            break;
                        case 3:
                            strA00 = "1490255209233105";
                            break;
                        default:
                            i5 = 15;
                            strA00 = css.A00(i5);
                            break;
                    }
                    if (strA00.equals(strB0V)) {
                        strValueOf2 = String.valueOf(nu5.AEU().CHy());
                    }
                }
            }
        }
        in0 = new iN0();
        in0.A06 = listA1L;
        in0.A00 = strValueOf;
        in0.A01 = strBzO;
        in0.A02 = strValueOf2;
        in0.A03 = strValueOf4;
        in0.A04 = strValueOf3;
        in0.A05 = strValueOf5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC6972Nb1AEW2 = null;
        if (graphQLResult != null) {
            interfaceC6972Nb1AEW2 = nubBkE.AEW();
        }
        objOrNull = 19H.A01(583).orNull();
        if (objOrNull != null) {
            throw 001.A0Q("Required value was null.");
        }
        r6 = (3mi) objOrNull;
        objOrNull2 = 19H.A01(584).orNull();
        if (objOrNull2 != null) {
            throw 001.A0Q("Required value was null.");
        }
        r5 = (3mi) objOrNull2;
        objOrNull3 = 19H.A01(585).orNull();
        if (objOrNull3 != null) {
            throw 001.A0Q("Required value was null.");
        }
        List list5 = r6.A03;
        csz.A0Z(list5);
        List list6 = r5.A03;
        csz.A0Z(list6);
        ArrayList arrayListA1D3 = QJb.A1D(list6, list5);
        List list7 = ((3mi) objOrNull3).A03;
        csz.A0Z(list7);
        arrayListA1D = QJb.A1D(list7, arrayListA1D3);
        r7 = new 2CY();
        2kX r13 = new 2kX();
        C2614Lfl c2614Lfl2 = new C2614Lfl();
        c2614Lfl2.A00 = in0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r13.A00 = c2614Lfl2.makeShallowCopy();
        list = r7.A00;
        list.add(r13);
        2kX r14 = new 2kX();
        context = ((1PS) r16).A0B;
        csz.A0f(context);
        C2918Lkg c2918Lkg2 = new C2918Lkg();
        c2918Lkg2.A01 = fbUserSession;
        c2918Lkg2.A02 = in0;
        c2918Lkg2.A00 = context;
        c2918Lkg2.A04 = num;
        c2918Lkg2.A03 = 1EB.A00(context, 131365);
        AbstractC1604L6x.A0t(c2918Lkg2, r14, list);
        str = in0.A01;
        if (str != null) {
            2kX r15 = new 2kX();
            C2662LgY c2662LgY2 = new C2662LgY();
            c2662LgY2.A00 = fbUserSession;
            c2662LgY2.A01 = str;
            AbstractC1604L6x.A0t(c2662LgY2, r15, list);
        }
        2kX r17 = new 2kX();
        MWG mwg2 = new MWG(r16);
        C2749Lhx c2749Lhx2 = new C2749Lhx();
        c2749Lhx2.A02 = interfaceC6972Nb1AEW2;
        c2749Lhx2.A00 = i;
        c2749Lhx2.A01 = mwg2;
        AbstractC1604L6x.A0t(c2749Lhx2, r17, list);
        qJa = in0.A06;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        if (interfaceC6972Nb1AEW2 != null) {
            2kX r18 = new 2kX();
            C6557NMf c6557NMfA03 = C6557NMf.A02(r16, 61);
            C3038Lmc c3038Lmc2 = new C3038Lmc();
            c3038Lmc2.A01 = fbUserSession;
            c3038Lmc2.A02 = interfaceC6955Nak;
            c3038Lmc2.A05 = arrayListA1D;
            c3038Lmc2.A00 = context;
            c3038Lmc2.A04 = qJa;
            c3038Lmc2.A06 = c6557NMfA03;
            c3038Lmc2.A03 = 19h.A00(165364);
            AbstractC1604L6x.A0t(c3038Lmc2, r18, list);
        }
        i3 = 0;
        if (interfaceC6972Nb1AEW2 != null) {
            if (!qJa.isEmpty()) {
                2kX r19 = new 2kX();
                C2612Lfj c2612Lfj3 = new C2612Lfj();
                c2612Lfj3.A00 = qJa;
                AbstractC1604L6x.A0t(c2612Lfj3, r19, list);
                while (r4.hasNext()) {
                    i4 = i3 + 1;
                    if (i3 >= 0) {
                        String str4 = (String) obj;
                        2kX r110 = new 2kX();
                        ((3DI) r110).A07 = 0SF.A0V("ad_injection_", i3);
                        csz.A0p(str4);
                        C2613Lfk c2613Lfk3 = new C2613Lfk();
                        c2613Lfk3.A00 = str4;
                        AbstractC1604L6x.A0t(c2613Lfk3, r110, list);
                        i3 = i4;
                    }
                }
            }
            return r7;
        }
        if (!qJa.isEmpty()) {
            2kX r111 = new 2kX();
            C2612Lfj c2612Lfj4 = new C2612Lfj();
            c2612Lfj4.A00 = qJa;
            AbstractC1604L6x.A0t(c2612Lfj4, r111, list);
            while (r4.hasNext()) {
                i4 = i3 + 1;
                if (i3 >= 0) {
                    String str5 = (String) obj;
                    2kX r112 = new 2kX();
                    ((3DI) r112).A07 = 0SF.A0V("ad_injection_", i3);
                    csz.A0p(str5);
                    C2613Lfk c2613Lfk4 = new C2613Lfk();
                    c2613Lfk4.A00 = str5;
                    AbstractC1604L6x.A0t(c2613Lfk4, r112, list);
                    i3 = i4;
                }
            }
        }
        return r7;
        3Bc.A0L();
        throw 0S4.createAndThrow();
    }
}
