package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mmf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5335Mmf {
    public InterfaceC6707NSb A00;
    public C5117MhH A01;
    public Yoq A02;
    public Yoq A03;
    public Yoq A04;
    public Fuk A05;

    public static final Object A00(C5335Mmf c5335Mmf, EnumC4098MBs enumC4098MBs, MBW mbw, Integer num, String str, 5Bx r23, int i, boolean z, boolean z2) {
        Object value;
        MEK mek;
        Yog yog;
        C5138Mhd c5138Mhd;
        String str2;
        String str3;
        if (mbw != MBW.AI_HOME_IGOR) {
            Fuk fuk = c5335Mmf.A05;
            if (((C5241MkN) fuk.getValue()).A02.size() <= 1) {
                ((C5241MkN) fuk.getValue()).A02.size();
            }
        }
        Yoq yoq = c5335Mmf.A04;
        do {
            value = yoq.getValue();
            C5241MkN c5241MkN = (C5241MkN) value;
            mek = z ? MEK.RefreshLoading : MEK.Loading;
            yog = c5241MkN.A02;
            c5138Mhd = c5241MkN.A01;
            csz.A0o(yog);
        } while (!yoq.AYl(value, new C5241MkN(mek, c5138Mhd, yog)));
        C5117MhH c5117MhH = c5335Mmf.A01;
        19H.A02(98868);
        csz.A0q(85X.A00(), 0);
        boolean zA1X = 18k.A1Y(1B2.A06(), 72339696080064172L) ? HqD.A1X(1B2.A06(), 72339696091139809L) : false;
        boolean zA00 = AbstractC4945MeF.A00();
        boolean zA01 = AbstractC4945MeF.A01();
        csz.A0q(mbw, 0);
        csz.A0q(enumC4098MBs, 1);
        int i2 = 1;
        if (!z2) {
            i2 = 2;
            if (z) {
                i2 = 3;
            }
        }
        QuickPerformanceLogger quickPerformanceLogger = ((MZZ) c5117MhH.A02.getValue()).A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(921179746, "fetch_characters_home_start");
        }
        MZZ mzz = (MZZ) c5117MhH.A02.getValue();
        String strA00 = 18j.A00(451);
        String strValueOf = String.valueOf(i2);
        QuickPerformanceLogger quickPerformanceLogger2 = mzz.A00;
        if (quickPerformanceLogger2 != null) {
            quickPerformanceLogger2.markerAnnotate(921179746, strA00, strValueOf);
        }
        try {
            Object objA13 = AbstractC1602L6v.A13(C4878Md9.class);
            csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioUGCHomeQuery.BuilderForFirstPageSize");
            C5663MtX c5663MtX = (C5663MtX) objA13;
            GraphQlQueryParamSet graphQlQueryParamSet = c5663MtX.A01;
            graphQlQueryParamSet.A05(Yor.A00(55), 20);
            graphQlQueryParamSet.A05("first_per_section", 6);
            int iOrdinal = mbw.ordinal();
            if (iOrdinal == 0) {
                str2 = "AI_HOME_MSGR";
            } else if (iOrdinal == 4) {
                str2 = "AI_HOME_FB";
            } else if (iOrdinal == 1) {
                str2 = "AI_HOME_IG";
            } else if (iOrdinal == 2) {
                str2 = "AI_HOME_IGOR";
            } else {
                if (iOrdinal != 3) {
                    throw 18k.A1A();
                }
                str2 = "AI_HOME_WA";
            }
            graphQlQueryParamSet.A06("product", str2);
            int iOrdinal2 = enumC4098MBs.ordinal();
            if (iOrdinal2 == 1) {
                str3 = "GRIDVIEW";
            } else {
                if (iOrdinal2 != 0 && iOrdinal2 != 2 && iOrdinal2 != 3) {
                    throw 18k.A1A();
                }
                str3 = "DEFAULT";
            }
            graphQlQueryParamSet.A06(ANQ.A00(38), str3);
            graphQlQueryParamSet.A03(Yor.A00(412));
            graphQlQueryParamSet.A04(Yor.A00(411), Boolean.valueOf(zA1X));
            graphQlQueryParamSet.A04(Yor.A00(413), false);
            graphQlQueryParamSet.A04("fetch_welcome_message_video_intro_uri", Boolean.valueOf(zA00));
            graphQlQueryParamSet.A04("fetch_animated_profile_image_url", Boolean.valueOf(zA01));
            Object objCollect = new c7q(A07(c5663MtX.ASe(), c5117MhH, str, i2), c5117MhH, 2).collect(new AiStudioHomeDataRepository$fetchHomeData$3(c5335Mmf, enumC4098MBs, mbw, num, str, i, z, z2), r23);
            return objCollect == 1HI.A02 ? objCollect : Unit.INSTANCE;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }

    public static final Object A01(C5335Mmf c5335Mmf, MBW mbw, String str, String str2, 5Bx r11, boolean z) throws Exception {
        2Cy r2;
        int i;
        Object value;
        C5289Mld c5289Mld;
        if (str2 != null && str2.length() != 0) {
            Yoq yoq = c5335Mmf.A03;
            do {
                value = yoq.getValue();
                c5289Mld = (C5289Mld) value;
            } while (!yoq.AYl(value, c5289Mld != null ? C5289Mld.A01(c5289Mld) : new C5289Mld(MEK.NextPageLoading, "RECENTS_SECTION_ID")));
        }
        MBW mbw2 = MBW.AI_HOME_IGOR;
        C5117MhH c5117MhH = c5335Mmf.A01;
        if (mbw == mbw2) {
            int i2 = z ? 3 : 2;
            try {
                Object objA0p = 7Bt.A0p(C4875Md6.class);
                csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioRecentChatsQuery.BuilderForFirst");
                C5660MtU c5660MtU = (C5660MtU) objA0p;
                GraphQlQueryParamSet graphQlQueryParamSet = c5660MtU.A01;
                HqC.A1H(graphQlQueryParamSet, 6);
                graphQlQueryParamSet.A06("after", str2);
                graphQlQueryParamSet.A04("include_guided_conversations_recents", false);
                r2 = A07(c5660MtU.ASe(), c5117MhH, str, i2);
                i = 4;
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            int i3 = z ? 3 : 2;
            try {
                Object objA0p2 = 7Bt.A0p(C4872Md3.class);
                csz.A0t(objA0p2, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioContinueChattingQuery.BuilderForFirst");
                C5657MtR c5657MtR = (C5657MtR) objA0p2;
                GraphQlQueryParamSet graphQlQueryParamSet2 = c5657MtR.A01;
                HqC.A1H(graphQlQueryParamSet2, 6);
                graphQlQueryParamSet2.A06("after", str2);
                r2 = A07(c5657MtR.ASe(), c5117MhH, str, i3);
                i = 2;
            } catch (Exception e2) {
                if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e2);
                }
                throw e2;
            }
        }
        Object objCollect = new c7s(c5117MhH, str2, r2, i).collect(new C6366NCq(c5335Mmf, str2, 0), r11);
        return objCollect != 1HI.A02 ? Unit.INSTANCE : objCollect;
    }

    public static final Object A02(C5335Mmf c5335Mmf, Integer num, String str, String str2, String str3, 5Bx r11, boolean z, boolean z2, boolean z3, boolean z4) throws Exception {
        Object objCollect;
        int i;
        if (!"RECENTS_SECTION_ID".equals(str) && !"featured_characters".equals(str)) {
            if ("YOUR_AIS".equals(str)) {
                if (str3 != null && str3.length() != 0) {
                    A08(c5335Mmf, "YOUR_AIS", L82.A01(89));
                }
                C5117MhH c5117MhH = c5335Mmf.A01;
                if (z2) {
                    i = 1;
                } else {
                    i = 2;
                    if (z) {
                        i = 3;
                    }
                }
                try {
                    Object objA0p = 7Bt.A0p(C4879MdA.class);
                    csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioYourAisQuery.BuilderForFirst");
                    C5664MtY c5664MtY = (C5664MtY) objA0p;
                    int iIntValue = num != null ? num.intValue() : 20;
                    GraphQlQueryParamSet graphQlQueryParamSet = c5664MtY.A01;
                    HqC.A1H(graphQlQueryParamSet, iIntValue);
                    graphQlQueryParamSet.A06("after", str3);
                    objCollect = new c7s(c5117MhH, str3, A07(c5664MtY.ASe(), c5117MhH, str2, i), 6).collect(C6367NCr.A00(c5335Mmf, 53), r11);
                    if (objCollect != 1HI.A02) {
                        objCollect = Unit.INSTANCE;
                    }
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw 001.A0Y(e);
                    }
                    throw e;
                }
            } else {
                if (str3 != null && str3.length() != 0) {
                    A08(c5335Mmf, str, L82.A01(84));
                }
                C5117MhH c5117MhH2 = c5335Mmf.A01;
                csz.A0n(str);
                int i2 = 1;
                if (!z2) {
                    i2 = 2;
                    if (z) {
                        i2 = 3;
                    }
                }
                try {
                    Object objA0p2 = 7Bt.A0p(C4873Md4.class);
                    csz.A0t(objA0p2, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioFetchAisBySectionQuery.BuilderForSectionId");
                    C5658MtS c5658MtS = (C5658MtS) objA0p2;
                    GraphQlQueryParamSet graphQlQueryParamSet2 = c5658MtS.A01;
                    graphQlQueryParamSet2.A06("section_id", str);
                    HqC.A1H(graphQlQueryParamSet2, num != null ? num.intValue() : 20);
                    graphQlQueryParamSet2.A06("after", str3);
                    graphQlQueryParamSet2.A04("fetch_welcome_message_video_intro_uri", Boolean.valueOf(z3));
                    graphQlQueryParamSet2.A04("fetch_animated_profile_image_url", Boolean.valueOf(z4));
                    objCollect = new C6355NCe(c5117MhH2, str3, str, A07(c5658MtS.ASe(), c5117MhH2, str2, i2)).collect(new C6360NCj(str, str3, 1, c5335Mmf), r11);
                } catch (Exception e2) {
                    if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                        throw 001.A0Y(e2);
                    }
                    throw e2;
                }
            }
            if (objCollect == 1HI.A02) {
                return objCollect;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object A03(C5335Mmf c5335Mmf, Integer num, String str, String str2, 5Bx r9, boolean z) throws Exception {
        C5117MhH c5117MhH = c5335Mmf.A01;
        csz.A0n(str);
        int i = z ? 1 : 2;
        try {
            Object objA0p = 7Bt.A0p(Jum.class);
            csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioFetchSceneBySectionQuery.BuilderForSectionId");
            KGm kGm = (KGm) objA0p;
            GraphQlQueryParamSet graphQlQueryParamSet = kGm.A01;
            graphQlQueryParamSet.A06("section_id", str);
            HqC.A1H(graphQlQueryParamSet, num != null ? num.intValue() : 20);
            Object objCollect = new c7s(c5117MhH, str, A07(kGm.ASe(), c5117MhH, str2, i), 5).collect(new C6366NCq(c5335Mmf, str, 1), r9);
            return objCollect != 1HI.A02 ? Unit.INSTANCE : objCollect;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }

    public static final Object A04(C5335Mmf c5335Mmf, Integer num, String str, String str2, 5Bx r10, boolean z) throws Exception {
        C5117MhH c5117MhH = c5335Mmf.A01;
        csz.A0n(str);
        int i = z ? 1 : 2;
        try {
            Object objA0p = 7Bt.A0p(C4874Md5.class);
            csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioFetchYourSceneBySectionQuery.BuilderForFirstPageSize");
            C5659MtT c5659MtT = (C5659MtT) objA0p;
            int iIntValue = num != null ? num.intValue() : 20;
            GraphQlQueryParamSet graphQlQueryParamSet = c5659MtT.A01;
            graphQlQueryParamSet.A05(Yor.A00(55), Integer.valueOf(iIntValue));
            graphQlQueryParamSet.A05("first_per_section", Integer.valueOf(num != null ? num.intValue() : 20));
            graphQlQueryParamSet.A07("section_id_filters", Collections.singletonList(str));
            Object objCollect = new c7s(c5117MhH, str, A07(c5659MtT.ASe(), c5117MhH, str2, i), 7).collect(new C6366NCq(c5335Mmf, str, 2), r10);
            return objCollect != 1HI.A02 ? Unit.INSTANCE : objCollect;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }

    public static final Object A05(C5335Mmf c5335Mmf, String str, String str2, 5Bx r9, int i, boolean z, boolean z2) throws Exception {
        int i2;
        Object value;
        C5289Mld c5289Mld;
        if (str2 != null && str2.length() != 0) {
            Yoq yoq = c5335Mmf.A02;
            do {
                value = yoq.getValue();
                c5289Mld = (C5289Mld) value;
            } while (!yoq.AYl(value, c5289Mld != null ? C5289Mld.A01(c5289Mld) : new C5289Mld(MEK.NextPageLoading, "featured_characters")));
        }
        C5117MhH c5117MhH = c5335Mmf.A01;
        Integer numA0v = 7Br.A0v(i);
        if (z2) {
            i2 = 1;
        } else {
            i2 = 2;
            if (z) {
                i2 = 3;
            }
        }
        try {
            Object objA0p = 7Bt.A0p(C4869Md0.class);
            csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiFeaturedCharactersQuery.BuilderForFirst");
            C5656MtQ c5656MtQ = (C5656MtQ) objA0p;
            GraphQlQueryParamSet graphQlQueryParamSet = c5656MtQ.A01;
            graphQlQueryParamSet.A05("first", numA0v);
            graphQlQueryParamSet.A05("last", numA0v);
            graphQlQueryParamSet.A06("after", str2);
            graphQlQueryParamSet.A03("fetch_immersive_thread_theme");
            Object objCollect = new c7s(c5117MhH, str2, A07(c5656MtQ.ASe(), c5117MhH, str, i2), 3).collect(C6367NCr.A00(c5335Mmf, 52), r9);
            return objCollect != 1HI.A02 ? Unit.INSTANCE : objCollect;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }

    public static final i9f A06(Function1 function1, Yod yod, Yod yod2) {
        int iA0Q = Ske.A0Q(Dhq.A0N(yod));
        if (iA0Q < 16) {
            iA0Q = 16;
        }
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(iA0Q);
        for (Object obj : yod) {
            linkedHashMapA0m.put(function1.invoke(obj), obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashMapA0m);
        int iA0Q2 = Ske.A0Q(Dhq.A0N(yod2));
        if (iA0Q2 < 16) {
            iA0Q2 = 16;
        }
        LinkedHashMap linkedHashMapA0m2 = Dhg.A0m(iA0Q2);
        for (Object obj2 : yod2) {
            linkedHashMapA0m2.put(function1.invoke(obj2), obj2);
        }
        linkedHashMap.putAll(linkedHashMapA0m2);
        ArrayList arrayListA02 = 39B.A02(yod);
        Iterator it = yod.iterator();
        while (it.hasNext()) {
            arrayListA02.add(function1.invoke(it.next()));
        }
        Set setA1Z = QJb.A1Z(arrayListA02);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = yod.iterator();
        while (it2.hasNext()) {
            Object obj3 = linkedHashMap.get(function1.invoke(it2.next()));
            if (obj3 != null) {
                arrayListA0z.add(obj3);
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj4 : yod2) {
            if (!setA1Z.contains(function1.invoke(obj4))) {
                arrayListA0z2.add(obj4);
            }
        }
        return EyS.A05(QJb.A1D(arrayListA0z2, arrayListA0z));
    }

    public static 2Cy A07(5Mf r1, C5117MhH c5117MhH, String str, int i) {
        C5117MhH.A01(r1, c5117MhH, str, i);
        return MU1.A00(c5117MhH.A00, r1);
    }

    public static final void A08(C5335Mmf c5335Mmf, String str, Function1 function1) {
        Object value;
        C5241MkN c5241MkN;
        Yoq yoq = c5335Mmf.A04;
        do {
            value = yoq.getValue();
            c5241MkN = (C5241MkN) value;
            LinkedHashMap linkedHashMapA0A = 4NS.A0A(c5241MkN.A02);
            Object obj = linkedHashMapA0A.get(str);
            if (obj != null) {
                linkedHashMapA0A.put(str, function1.invoke(obj));
                ANM anmA07 = EyS.A07(linkedHashMapA0A);
                MEK mek = c5241MkN.A00;
                C5138Mhd c5138Mhd = c5241MkN.A01;
                csz.A0o(anmA07);
                c5241MkN = new C5241MkN(mek, c5138Mhd, (Yog) anmA07);
            }
        } while (!yoq.AYl(value, c5241MkN));
    }

    public final MQG A09(String str) {
        Object next;
        Collection collectionValues = ((C5241MkN) this.A05.getValue()).A02.values();
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            QJc.A1p(((C5289Mld) it.next()).A06, arrayListA0z);
        }
        Iterator it2 = arrayListA0z.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (str.equals(((MQG) next).A07)) {
                return (MQG) next;
            }
        }
        next = null;
        return (MQG) next;
    }
}
