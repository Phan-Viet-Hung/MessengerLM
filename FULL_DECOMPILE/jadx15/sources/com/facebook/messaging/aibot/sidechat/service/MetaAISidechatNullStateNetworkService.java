package com.facebook.messaging.aibot.sidechat.service;

import X.001;
import X.04M;
import X.072;
import X.0Up;
import X.18k;
import X.1HI;
import X.1cj;
import X.1cl;
import X.1dx;
import X.4HV;
import X.5Bx;
import X.5tF;
import X.7Br;
import X.8Fl;
import X.8Jm;
import X.C2446LcD;
import X.C2482Lcq;
import X.C3827LzP;
import X.C3828LzQ;
import X.HqB;
import X.HqD;
import X.InterfaceC6957Nam;
import X.LUV;
import X.M4F;
import X.NJS;
import X.NUV;
import X.NUW;
import X.NZV;
import X.QJa;
import X.VYM;
import X.afs;
import X.csz;
import X.iCO;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAISidechatNullStateNetworkService {
    public 5tF A00 = null;

    public MetaAISidechatNullStateNetworkService() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final 1dx A00(String str, String str2, String str3, String str4, boolean z) {
        csz.A0q(str, 0);
        String str5 = z ? "group_chat_thread_header" : "group_chat_right_swipe";
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, str, "group_thread_id");
        072.A00(r2, str2, 4HV.A00(1568));
        072.A00(r2, str3, "prompt_session_id");
        072.A00(r2, str4, "thread_session_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r2, str5, "entrypoint");
        GraphQlQueryParamSet.A00(r2, graphQlQueryParamSetA0A, "data");
        return 1cj.A00(graphQlQueryParamSetA0A, new 1cl(LUV.class, "MetaAISideChatNullStateMutation", (String) null, (String) null, "fbandroid", NJS.A00, -602522964, 0, 3237350484L, 3237350484L, false));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    public final Object A01(String str, String str2, String str3, String str4, 5Bx r18, boolean z) throws 0Up {
        VYM vym;
        NZV nzvDfP;
        C3828LzQ c3828LzQ;
        C2446LcD c2446LcD;
        NUV nuvBdH;
        String strClb;
        String strDFn;
        Exception excA0Y;
        if (r18 instanceof VYM) {
            vym = (VYM) r18;
            if (vym.$t == 2) {
                int i = vym.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    vym.A00 = i - Integer.MIN_VALUE;
                } else {
                    vym = new VYM(this, r18, 2);
                }
            } else {
                vym = new VYM(this, r18, 2);
            }
        } else {
            vym = new VYM(this, r18, 2);
        }
        Object objA01 = vym.A06;
        1HI r2 = 1HI.A02;
        int i2 = vym.A00;
        Integer numA0v = null;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r1 = this.A00;
            if (r1 == null) {
                IllegalStateException illegalStateExceptionA0Q = 001.A0Q("No GraphQL executor");
                C3827LzP c3827LzP = new C3827LzP();
                c3827LzP.A00 = illegalStateExceptionA0Q;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                iCO ico = new iCO();
                ico.A01 = c3827LzP;
                ico.A00 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ico;
            }
            1dx r0 = A00(str, str2, str3, str4, z);
            vym.A01 = null;
            vym.A02 = null;
            vym.A03 = null;
            vym.A04 = null;
            vym.A05 = null;
            vym.A07 = z;
            vym.A00 = 1;
            objA01 = 8Fl.A01(r1, r0, vym);
            if (objA01 == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof M4F) {
            Object obj = ((M4F) afsVar).A00;
            if (!(obj instanceof Exception) || (excA0Y = (Exception) obj) == null) {
                excA0Y = 001.A0Y((Throwable) obj);
            }
            C3827LzP c3827LzP2 = new C3827LzP();
            c3827LzP2.A00 = excA0Y;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            iCO ico2 = new iCO();
            ico2.A01 = c3827LzP2;
            ico2.A00 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ico2;
        }
        if (!(afsVar instanceof 8Jm)) {
            throw 18k.A1A();
        }
        NUW nuw = (NUW) HqD.A0n(afsVar);
        if (nuw != null) {
            nzvDfP = nuw.DfP();
            if (nzvDfP != null && nzvDfP.DBa()) {
                ImmutableList<InterfaceC6957Nam> immutableListDBn = nzvDfP.DBn();
                ArrayList arrayListA0z = 001.A0z();
                for (InterfaceC6957Nam interfaceC6957Nam : immutableListDBn) {
                    String id = interfaceC6957Nam.getId();
                    if (id != null && (strClb = interfaceC6957Nam.Clb()) != null && (strDFn = interfaceC6957Nam.DFn()) != null) {
                        arrayListA0z.add(new C2482Lcq(interfaceC6957Nam.ClM(), id, interfaceC6957Nam.BaK(), strClb, interfaceC6957Nam.getPromptText(), strDFn));
                    }
                }
                c3828LzQ = C3828LzQ.A00;
                c2446LcD = new C2446LcD();
                c2446LcD.A01 = arrayListA0z;
            }
            c2446LcD.A00 = numA0v;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            iCO ico3 = new iCO();
            ico3.A01 = c3828LzQ;
            ico3.A00 = c2446LcD;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ico3;
        }
        nzvDfP = null;
        c3828LzQ = C3828LzQ.A00;
        QJa qJa = QJa.A00;
        if (nzvDfP != null && (nuvBdH = nzvDfP.BdH()) != null) {
            numA0v = 7Br.A0v(nuvBdH.BHd());
        }
        c2446LcD = new C2446LcD();
        c2446LcD.A01 = qJa;
        c2446LcD.A00 = numA0v;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        iCO ico4 = new iCO();
        ico4.A01 = c3828LzQ;
        ico4.A00 = c2446LcD;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ico4;
    }
}
