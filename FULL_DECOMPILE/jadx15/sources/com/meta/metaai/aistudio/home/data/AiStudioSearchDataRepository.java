package com.meta.metaai.aistudio.home.data;

import X.001;
import X.04M;
import X.0V3;
import X.18k;
import X.18m;
import X.1HI;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.AbstractC1602L6v;
import X.C4876Md7;
import X.C4877Md8;
import X.C5245MkV;
import X.C5661MtV;
import X.C5662MtW;
import X.C6436NGe;
import X.Dia;
import X.Enc;
import X.FYX;
import X.Fuk;
import X.HqC;
import X.InterfaceC6707NSb;
import X.MEK;
import X.MZZ;
import X.NGa;
import X.Yoq;
import X.csz;
import X.huj;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.lang.reflect.InvocationTargetException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiStudioSearchDataRepository {
    public 5tF A00;
    public InterfaceC6707NSb A01;
    public Enc A02;
    public 0V3 A03;
    public 0V3 A04;
    public 0V3 A05;
    public 0V3 A06;
    public Yoq A07;
    public Fuk A08;

    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public static final Object A00(AiStudioSearchDataRepository aiStudioSearchDataRepository, String str, 5Bx r17) throws Exception {
        boolean z;
        NGa nGa;
        if (r17 instanceof NGa) {
            z = ((NGa) r17).$t == 3;
        }
        if (z) {
            nGa = (NGa) r17;
            int i = nGa.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                nGa.A00 = i - Integer.MIN_VALUE;
            } else {
                nGa = new NGa(aiStudioSearchDataRepository, r17, 3);
            }
        } else {
            nGa = new NGa(aiStudioSearchDataRepository, r17, 3);
        }
        Object obj = nGa.A05;
        1HI r3 = 1HI.A02;
        int i2 = nGa.A00;
        if (i2 == 0) {
            04M.A01(obj);
            QuickPerformanceLogger quickPerformanceLogger = ((MZZ) aiStudioSearchDataRepository.A03.getValue()).A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(921185940, "fetch_search_characters_start");
            }
            Yoq yoq = aiStudioSearchDataRepository.A07;
            while (!yoq.AYl(yoq.getValue(), new C5245MkV(MEK.Loading, null, str, null, null, huj.A01, false))) {
            }
            try {
                Object objA13 = AbstractC1602L6v.A13(C4877Md8.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioSearchQuery.BuilderForSearchQuery");
                C5662MtW c5662MtW = (C5662MtW) objA13;
                GraphQlQueryParamSet graphQlQueryParamSet = c5662MtW.A01;
                graphQlQueryParamSet.A06("search_query", str);
                graphQlQueryParamSet.A05("search_count", Integer.valueOf(18m.A05(aiStudioSearchDataRepository.A06)));
                5Mf r12 = c5662MtW.ASe();
                r12.setFreshCacheAgeMs(18m.A0A(aiStudioSearchDataRepository.A04));
                r12.setMaxToleratedCacheAgeMs(18m.A0A(aiStudioSearchDataRepository.A05));
                r12.setRequestPurpose(2);
                Enc enc = aiStudioSearchDataRepository.A02;
                enc.A01();
                FYX fyx = new FYX(r12, aiStudioSearchDataRepository, str, (String) null, (5Bx) null, 2);
                NGa.A01(nGa, 1);
                if (enc.A00(r12, nGa, fyx) == r3) {
                    return r3;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public static final Object A01(AiStudioSearchDataRepository aiStudioSearchDataRepository, 5Bx r14) throws Exception {
        boolean z;
        C6436NGe c6436NGeA00;
        if (r14 instanceof C6436NGe) {
            z = ((C6436NGe) r14).$t == 7;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r14;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(aiStudioSearchDataRepository, r14, 7);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(aiStudioSearchDataRepository, r14, 7);
        }
        Object obj = c6436NGeA00.A02;
        1HI r2 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            QuickPerformanceLogger quickPerformanceLogger = ((MZZ) aiStudioSearchDataRepository.A03.getValue()).A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(921185940, "fetch_search_global_null_state_start");
            }
            Yoq yoq = aiStudioSearchDataRepository.A07;
            while (!yoq.AYl(yoq.getValue(), new C5245MkV(MEK.Loading, null, "", null, null, huj.A01, false))) {
            }
            try {
                Object objA13 = AbstractC1602L6v.A13(C4876Md7.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioSearchNullStateQuery.BuilderForFirst");
                C5661MtV c5661MtV = (C5661MtV) objA13;
                HqC.A1H(c5661MtV.A01, 18m.A05(aiStudioSearchDataRepository.A06));
                5Mf r6 = c5661MtV.ASe();
                r6.setFreshCacheAgeMs(18m.A0A(aiStudioSearchDataRepository.A04));
                r6.setMaxToleratedCacheAgeMs(18m.A0A(aiStudioSearchDataRepository.A05));
                r6.setRequestPurpose(2);
                Enc enc = aiStudioSearchDataRepository.A02;
                enc.A01();
                Dia dia = new Dia(r6, aiStudioSearchDataRepository, (5Bx) null, 40);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                if (enc.A00(r6, c6436NGeA00, dia) == r2) {
                    return r2;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    public final void A02() {
        this.A02.A01();
        Yoq yoq = this.A07;
        while (!yoq.AYl(yoq.getValue(), new C5245MkV(MEK.Initial, null, "", null, null, huj.A01, false))) {
        }
    }
}
