package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5265Mkr {
    public static final Set A00 = 18r.A0O(new MGA[]{MGA.OPEN, MGA.TRADING});

    public static final C4410MOl A00(InterfaceC6971Nb0 interfaceC6971Nb0) {
        NYN nynCUx;
        String id;
        if (!interfaceC6971Nb0.Dnm() || !interfaceC6971Nb0.DnW() || !interfaceC6971Nb0.Dkh() || interfaceC6971Nb0.CI9() < 0 || interfaceC6971Nb0.C9r() < interfaceC6971Nb0.CI9() || interfaceC6971Nb0.BB4() <= 0) {
            return null;
        }
        ImmutableList<InterfaceC6981NbA> immutableListChu = interfaceC6971Nb0.Chu();
        ArrayList arrayListA0z = 001.A0z();
        for (InterfaceC6981NbA interfaceC6981NbA : immutableListChu) {
            String id2 = interfaceC6981NbA.getId();
            if (id2 != null && (nynCUx = interfaceC6981NbA.CUx()) != null && (id = nynCUx.getId()) != null && interfaceC6981NbA.BeS() == EnumC4203MFv.PROBABILITY_CHANGE && interfaceC6981NbA.DlE() && interfaceC6981NbA.Dnv()) {
                Integer num = 0Rv.A01;
                long creationTime = interfaceC6981NbA.getCreationTime();
                int iCgn = interfaceC6981NbA.DoT() ? interfaceC6981NbA.Cgn() : interfaceC6981NbA.CMN();
                int iCMN = interfaceC6981NbA.CMN();
                C4823McF c4823McF = new C4823McF();
                c4823McF.A05 = id2;
                c4823McF.A04 = num;
                c4823McF.A03 = creationTime;
                c4823McF.A01 = iCgn;
                c4823McF.A00 = iCMN;
                c4823McF.A02 = 0;
                c4823McF.A07 = null;
                c4823McF.A06 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                18l.A1P(id, c4823McF, arrayListA0z);
            }
        }
        long jCI9 = interfaceC6971Nb0.CI9();
        long jC9r = interfaceC6971Nb0.C9r();
        long jBB4 = interfaceC6971Nb0.BB4();
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            02y r8 = 18k.A1B(it);
            ((List) 7Bt.A0q(r8.first, linkedHashMapA13)).add(r8.second);
        }
        C4410MOl c4410MOl = new C4410MOl();
        c4410MOl.A02 = jCI9;
        c4410MOl.A01 = jC9r;
        c4410MOl.A00 = jBB4;
        c4410MOl.A03 = linkedHashMapA13;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4410MOl;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A01(MCT mct) throws 0Up {
        int iOrdinal = mct.ordinal();
        if (iOrdinal == 0) {
            return "CERTAIN";
        }
        if (iOrdinal == 1) {
            return "CONFIDENT";
        }
        if (iOrdinal == 2) {
            return "FIFTY_FIFTY";
        }
        if (iOrdinal == 3) {
            return "UNSURE";
        }
        if (iOrdinal == 4) {
            return "GUESSING";
        }
        throw 18k.A1A();
    }

    public static final void A02(FbUserSession fbUserSession, Long l, String str, Function1 function1, fum fumVar) {
        boolean zA1U = 18m.A1U(fbUserSession, str);
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        graphQlQueryParamSetA0Q.A06("market_id", str);
        graphQlQueryParamSetA0Q.A06("thread_key", String.valueOf(18n.A05(l)));
        graphQlQueryParamSetA0Q.A04("has_thread_key", Boolean.valueOf(001.A1T(l)));
        1ck r6 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(C2331LaG.class, "ArenaFoaMarketSheetQuery", (String) null, "fbandroid", NKH.A00, -1639442125, zA1U ? 1 : 0, 2266206079L, 2266206079L, zA1U));
        ((3D3) r6).A01 = 2;
        ((3D3) r6).A03 = 0L;
        r6.A06(0L);
        7Bt.A0W(fbUserSession).Ank(new KGW(str, function1, 5), new C5649MtJ(fumVar, function1, 2), r6, 1Ip.A01);
    }
}
