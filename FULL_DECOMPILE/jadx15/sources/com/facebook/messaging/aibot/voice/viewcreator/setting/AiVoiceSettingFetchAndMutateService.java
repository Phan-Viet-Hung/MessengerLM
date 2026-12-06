package com.facebook.messaging.aibot.voice.viewcreator.setting;

import X.04J;
import X.04K;
import X.04M;
import X.18k;
import X.1HI;
import X.1cj;
import X.1cl;
import X.39B;
import X.4HW;
import X.4li;
import X.5Bx;
import X.63B;
import X.7Br;
import X.C2160LUb;
import X.C2356Laf;
import X.C2357Lag;
import X.C2400LbN;
import X.C2438Lbz;
import X.C2534LeI;
import X.C2535LeJ;
import X.HqD;
import X.InterfaceC6919NaA;
import X.InterfaceC6973Nb2;
import X.LUZ;
import X.MEY;
import X.MEZ;
import X.NGF;
import X.NGa;
import X.NJT;
import X.NJU;
import X.NUX;
import X.NUY;
import X.NYT;
import X.NZW;
import X.csz;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiVoiceSettingFetchAndMutateService {
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public static final Object A00(FbUserSession fbUserSession, C2438Lbz c2438Lbz, AiVoiceSettingFetchAndMutateService aiVoiceSettingFetchAndMutateService, 5Bx r26) {
        NGF ngf;
        63B r5;
        String str;
        Object obj;
        NUY nuy;
        NZW nzwDfS;
        C2438Lbz c2438Lbz2 = c2438Lbz;
        Object obj2 = null;
        if (r26 instanceof NGF) {
            ngf = (NGF) r26;
            if (ngf.$t == 0) {
                int i = ngf.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngf.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngf = new NGF(aiVoiceSettingFetchAndMutateService, r26, 0);
                }
            } else {
                ngf = new NGF(aiVoiceSettingFetchAndMutateService, r26, 0);
            }
        } else {
            ngf = new NGF(aiVoiceSettingFetchAndMutateService, r26, 0);
        }
        Object objA00 = ngf.A03;
        1HI r3 = 1HI.A02;
        int i2 = ngf.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A06("ai_voice_selection", c2438Lbz != null ? c2438Lbz2.A02 : null);
                SettableFuture settableFutureA0l = HqD.A0l(1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2160LUb.class, "UpdateOrCreateVoiceSettingMutation", (String) null, (String) null, "fbandroid", NJU.A00, 431216772, 0, 728828471L, 728828471L, false)), fbUserSession);
                ngf.A01 = c2438Lbz2;
                ngf.A02 = null;
                ngf.A00 = 1;
                objA00 = 4li.A00(settableFutureA0l, ngf);
                if (objA00 == r3) {
                    return r3;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                obj2 = ngf.A02;
                c2438Lbz2 = (C2438Lbz) ngf.A01;
                04M.A01(objA00);
            }
            r5 = (63B) objA00;
        } catch (Throwable th) {
            r5 = 4HW.A1C(th);
        }
        63B r8 = r5 instanceof 04K ? null : r5;
        if (r8 != null && (nuy = (NUY) r8.Cue()) != null && (nzwDfS = nuy.DfS()) != null) {
            boolean z = nzwDfS.Dmf() && nzwDfS.E0Q();
            str = "Inconsistent value after mutation";
            if ((obj2 == null || obj2.equals(Boolean.valueOf(z))) && (c2438Lbz2 == null || csz.areEqual(c2438Lbz2.A02, nzwDfS.AyM()))) {
                C2357Lag c2357Lag = new C2357Lag();
                c2357Lag.A00 = "transcription or voice setting successfully changed";
                obj = c2357Lag;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return obj;
        }
        str = "GraphQL response is null";
        C2356Laf c2356Laf = new C2356Laf();
        c2356Laf.A00 = str;
        obj = c2356Laf;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    public final Object A01(FbUserSession fbUserSession, 5Bx r20) {
        NGa nGa;
        63B r5;
        String message;
        NUX nux;
        NYT nytDfR;
        Object next;
        String str;
        InterfaceC6919NaA interfaceC6919NaAD1O;
        Object obj;
        if (r20 instanceof NGa) {
            nGa = (NGa) r20;
            if (nGa.$t == 0) {
                int i = nGa.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGa.A00 = i - Integer.MIN_VALUE;
                } else {
                    nGa = new NGa(this, r20, 0);
                }
            } else {
                nGa = new NGa(this, r20, 0);
            }
        } else {
            nGa = new NGa(this, r20, 0);
        }
        Object objA00 = nGa.A05;
        1HI r1 = 1HI.A02;
        int i2 = nGa.A00;
        boolean z = true;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                SettableFuture settableFutureA0l = HqD.A0l(7Br.A0O(7Br.A0Q(), new 1cj(LUZ.class, "MetaAIVoiceFBUserSettingFetchQuery", (String) null, "fbandroid", NJT.A00, -1195773752, 0, 3270208628L, 3270208628L, false)), fbUserSession);
                NGa.A01(nGa, 1);
                objA00 = 4li.A00(settableFutureA0l, nGa);
                if (objA00 == r1) {
                    return r1;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            r5 = (63B) objA00;
        } catch (Throwable th) {
            r5 = 4HW.A1C(th);
        }
        Throwable thA00 = 04J.A00(r5);
        if (thA00 == null) {
            if (r5 instanceof 04K) {
                r5 = null;
            }
            63B r6 = r5;
            if (r6 == null || (nux = (NUX) r6.Cue()) == null || (nytDfR = nux.DfR()) == null) {
                message = "GraphQL response is null";
            } else {
                ImmutableList<InterfaceC6973Nb2> immutableListDXf = nytDfR.DXf();
                ArrayList arrayListA02 = 39B.A02(immutableListDXf);
                for (InterfaceC6973Nb2 interfaceC6973Nb2 : immutableListDXf) {
                    MEZ mezBFH = interfaceC6973Nb2.BFH();
                    String identifier = interfaceC6973Nb2.getIdentifier();
                    String name = interfaceC6973Nb2.getName();
                    String strCwf = interfaceC6973Nb2.Cwf();
                    String strDBP = interfaceC6973Nb2.DBP();
                    String strDIF = interfaceC6973Nb2.DIF();
                    String strBXS = interfaceC6973Nb2.BXS();
                    String strCvZ = interfaceC6973Nb2.CvZ();
                    C2438Lbz c2438Lbz = new C2438Lbz();
                    c2438Lbz.A00 = mezBFH;
                    c2438Lbz.A02 = identifier;
                    c2438Lbz.A03 = name;
                    c2438Lbz.A05 = strCwf;
                    c2438Lbz.A06 = strDBP;
                    c2438Lbz.A07 = strDIF;
                    c2438Lbz.A01 = strBXS;
                    c2438Lbz.A04 = strCvZ;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(c2438Lbz);
                }
                Iterator it = arrayListA02.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    str = ((C2438Lbz) next).A02;
                    interfaceC6919NaAD1O = nytDfR.D1O();
                } while (!csz.areEqual(str, interfaceC6919NaAD1O != null ? interfaceC6919NaAD1O.AyM() : null));
                C2438Lbz c2438Lbz2 = (C2438Lbz) next;
                InterfaceC6919NaA interfaceC6919NaAD1O2 = nytDfR.D1O();
                if (interfaceC6919NaAD1O2 != null && (!interfaceC6919NaAD1O2.Dmf() || !interfaceC6919NaAD1O2.E0Q())) {
                    z = false;
                }
                InterfaceC6919NaA interfaceC6919NaAD1O3 = nytDfR.D1O();
                MEY meyD5q = interfaceC6919NaAD1O3 != null ? interfaceC6919NaAD1O3.D5q() : null;
                C2400LbN c2400LbN = new C2400LbN();
                c2400LbN.A02 = z;
                c2400LbN.A01 = c2438Lbz2;
                c2400LbN.A00 = meyD5q;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C2535LeJ c2535LeJ = new C2535LeJ();
                c2535LeJ.A00 = c2400LbN;
                c2535LeJ.A01 = arrayListA02;
                obj = c2535LeJ;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return obj;
        }
        message = thA00.getMessage();
        if (message == null) {
            message = thA00.toString();
        }
        csz.A0n(message);
        C2534LeI c2534LeI = new C2534LeI();
        c2534LeI.A00 = message;
        obj = c2534LeI;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj;
    }
}
