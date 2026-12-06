package com.meta.metaai.task.topicsubscriptions.service;

import X.001;
import X.002;
import X.04M;
import X.072;
import X.0SF;
import X.0Up;
import X.0sS;
import X.18j;
import X.18k;
import X.18m;
import X.18n;
import X.1HI;
import X.1bk;
import X.1cu;
import X.1dx;
import X.2Cy;
import X.2qk;
import X.39B;
import X.3D3;
import X.4HW;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Br;
import X.7Bs;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.C4821McD;
import X.C4902MdX;
import X.C4903MdY;
import X.C4915Mdk;
import X.C5132MhW;
import X.C5694Mu2;
import X.C5695Mu3;
import X.C5703MuB;
import X.C6435NGd;
import X.C6436NGe;
import X.C6437NGf;
import X.DQp;
import X.Dhg;
import X.Dhq;
import X.EnumC4087MBh;
import X.HqB;
import X.HqD;
import X.InterfaceC6842NXl;
import X.InterfaceC6843NXm;
import X.InterfaceC6844NXn;
import X.InterfaceC6845NXo;
import X.InterfaceC6846NXp;
import X.InterfaceC6847NXq;
import X.InterfaceC6848NXr;
import X.InterfaceC6849NXs;
import X.InterfaceC6850NXt;
import X.InterfaceC6851NXu;
import X.InterfaceC6852NXv;
import X.InterfaceC6940NaV;
import X.InterfaceC6963Nas;
import X.JvY;
import X.JvZ;
import X.Jva;
import X.KGy;
import X.KHq;
import X.KHr;
import X.M4F;
import X.MDQ;
import X.MDR;
import X.MF1;
import X.MPC;
import X.MPD;
import X.MU1;
import X.NGZ;
import X.NZJ;
import X.NZK;
import X.NZL;
import X.NZM;
import X.QJX;
import X.QJZ;
import X.QJa;
import X.afs;
import X.csz;
import X.efD;
import X.iOV;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.task.service.TaskNetworkService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class TopicSubscriptionsNetworkService {
    public final 5tF A00;
    public final TaskNetworkService A01;

    public TopicSubscriptionsNetworkService(5tF r1, TaskNetworkService taskNetworkService) {
        this.A01 = taskNetworkService;
        this.A00 = r1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MDQ A00(MDR mdr) throws 0Up {
        int iOrdinal = mdr.ordinal();
        if (iOrdinal == 0) {
            return MDQ.HOURLY;
        }
        if (iOrdinal == 1) {
            return MDQ.DAILY;
        }
        if (iOrdinal == 2) {
            return MDQ.WEEKLY;
        }
        if (iOrdinal == 3) {
            return MDQ.MONTHLY;
        }
        if (iOrdinal == 4) {
            return MDQ.ONE_TIME;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final Object A01(1bk r7, TopicSubscriptionsNetworkService topicSubscriptionsNetworkService, 5Bx r9) throws Exception {
        boolean z;
        NGZ ngz;
        NZM nzmDdG;
        InterfaceC6849NXs interfaceC6849NXsALM;
        ArrayList arrayListA0z;
        InterfaceC6851NXu interfaceC6851NXuALS;
        ImmutableList immutableListDEQ;
        String strC2M;
        if (r9 instanceof NGZ) {
            z = ((NGZ) r9).$t == 19;
        }
        if (z) {
            ngz = (NGZ) r9;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(topicSubscriptionsNetworkService, r9, 19);
            }
        } else {
            ngz = new NGZ(topicSubscriptionsNetworkService, r9, 19);
        }
        Object objA02 = ngz.A03;
        1HI r6 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            try {
                Object objA0n = 7Bs.A0n("create", C4915Mdk.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.task.topicsubscriptions.graphql.TopicSubscriptionsTaskExecuteMutation.BuilderForParams");
                C5703MuB c5703MuB = (C5703MuB) objA0n;
                csz.A0n(r7);
                c5703MuB.A01.A01(r7, "params");
                1dx r2 = C5703MuB.A00(c5703MuB);
                r2.A06(0L);
                ((3D3) r2).A03 = 0L;
                ((3D3) r2).A07 = 1cu.A03;
                2Cy r0 = MU1.A00(topicSubscriptionsNetworkService.A00, r2);
                ngz.A01 = null;
                ngz.A02 = null;
                ngz.A00 = 1;
                objA02 = 2qk.A02(ngz, r0);
                if (objA02 == r6) {
                    return r6;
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
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (!(afsVar instanceof 8Jm)) {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            Object obj = ((M4F) afsVar).A00;
            0sS.A0E("TopicSubsNetwork", 002.A0N("executeTopicTask ERROR: ", obj));
            throw 18n.A0O(obj, "GraphQL execution failed: ");
        }
        InterfaceC6852NXv interfaceC6852NXv = (InterfaceC6852NXv) HqD.A0n(afsVar);
        String message = null;
        if (interfaceC6852NXv != null && (nzmDdG = interfaceC6852NXv.DdG()) != null) {
            boolean zDBa = nzmDdG.DBa();
            NZL nzlCuD = nzmDdG.CuD();
            if (zDBa) {
                if (nzlCuD == null || (interfaceC6851NXuALS = nzlCuD.ALS()) == null || (immutableListDEQ = interfaceC6851NXuALS.DEQ()) == null) {
                    arrayListA0z = QJa.A00;
                } else {
                    arrayListA0z = 001.A0z();
                    Iterator it = immutableListDEQ.iterator();
                    while (it.hasNext()) {
                        InterfaceC6940NaV interfaceC6940NaVClK = ((InterfaceC6850NXt) it.next()).ClK();
                        if (interfaceC6940NaVClK != null && (strC2M = interfaceC6940NaVClK.C2M()) != null) {
                            String strDB5 = interfaceC6940NaVClK.DB5();
                            String strBaK = interfaceC6940NaVClK.BaK();
                            String strBC9 = interfaceC6940NaVClK.BC9();
                            MPD mpd = new MPD();
                            mpd.A02 = strC2M;
                            mpd.A03 = strDB5;
                            mpd.A01 = strBaK;
                            mpd.A00 = strBC9;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(mpd);
                        }
                    }
                }
                arrayListA0z.size();
                return arrayListA0z;
            }
            if (nzlCuD != null && (interfaceC6849NXsALM = nzlCuD.ALM()) != null) {
                message = interfaceC6849NXsALM.getMessage();
            }
        }
        0sS.A0E("TopicSubsNetwork", 0SF.A0b("executeTopicTask FAILED: ", message));
        throw 18m.A0X("Task execution failed: ", message);
    }

    public static final String A02(MDQ mdq) {
        String str;
        int iOrdinal = mdq.ordinal();
        if (iOrdinal == 0) {
            str = "HOURLY";
        } else if (iOrdinal == 1) {
            str = "DAILY";
        } else if (iOrdinal != 2) {
            str = iOrdinal != 3 ? "ONE_TIME" : "MONTHLY";
        } else {
            str = "WEEKLY";
        }
        return 4HW.A15(str);
    }

    public static final String A03(String str, String str2) {
        return 0SF.A15(str, "_", QJX.A0w(Dhg.A0x("[^a-z0-9]+").A03(4HW.A15(str2), "_"), new char[]{'_'}), "_", efD.A00(str2.hashCode()));
    }

    public static final Date A04() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(11, 1);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        csz.A0a(time);
        return time;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public Object A05(C4821McD c4821McD, C5132MhW c5132MhW, String str, 5Bx r15) throws Exception {
        boolean z;
        C6435NGd c6435NGd;
        NZK nzkDag;
        if (r15 instanceof C6435NGd) {
            z = ((C6435NGd) r15).$t == 4;
        }
        if (z) {
            c6435NGd = (C6435NGd) r15;
            int i = c6435NGd.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6435NGd.A01 = i - Integer.MIN_VALUE;
            } else {
                c6435NGd = new C6435NGd(this, r15, 4);
            }
        } else {
            c6435NGd = new C6435NGd(this, r15, 4);
        }
        Object objA02 = c6435NGd.A07;
        1HI r5 = 1HI.A02;
        int i2 = c6435NGd.A01;
        if (i2 == 0) {
            04M.A01(objA02);
            String strA02 = A02(A00(c5132MhW.A00));
            Long l = c5132MhW.A02;
            int iA0E = (int) 18k.A0E(((l == null && (l = c5132MhW.A01) == null) ? A04() : new Date(l.longValue())).getTime());
            int iA0O = QJX.A0O(str, ':', 0);
            if (iA0O >= 0) {
                str = str.substring(iA0O + 1);
            }
            String strA00 = iOV.A00();
            String str2 = c4821McD.A05;
            try {
                Object objA0n = 7Bs.A0n("create", C4902MdX.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.task.topicsubscriptions.graphql.MAITopicSubscriptionsCreateMutation.BuilderForCadence");
                C5694Mu2 c5694Mu2 = (C5694Mu2) objA0n;
                csz.A0n(strA02);
                GraphQlQueryParamSet graphQlQueryParamSet = c5694Mu2.A01;
                graphQlQueryParamSet.A06("cadence", strA02);
                graphQlQueryParamSet.A06("prompt", str2);
                csz.A0n(str);
                graphQlQueryParamSet.A06("thread_id", str);
                graphQlQueryParamSet.A05("unixtime", Integer.valueOf(iA0E));
                csz.A0n(strA00);
                graphQlQueryParamSet.A06("user_timezone", strA00);
                graphQlQueryParamSet.A06("emoji", c4821McD.A01);
                graphQlQueryParamSet.A06("usecase", "FOLLOW_TOPIC");
                1dx r2 = C5694Mu2.A00(c5694Mu2);
                r2.A06(0L);
                2Cy r0 = MU1.A00(this.A00, r2);
                c6435NGd.A02 = null;
                c6435NGd.A03 = c4821McD;
                C6435NGd.A01(c6435NGd, iA0E);
                objA02 = 2qk.A02(c6435NGd, r0);
                if (objA02 == r5) {
                    return r5;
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
            c4821McD = (C4821McD) c6435NGd.A03;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof M4F) {
            String str3 = c4821McD.A05;
            Object obj = ((M4F) afsVar).A00;
            0sS.A0E("TopicSubsNetwork", 002.A0J(obj, "': ", 001.A0w("subscribeToTopic FAILED for '", str3)));
            throw 001.A0Q(002.A0J(obj, ". Error: ", 001.A0w("Failed to subscribe to topic: ", str3)));
        }
        if (!(afsVar instanceof 8Jm)) {
            throw 18k.A1A();
        }
        InterfaceC6845NXo interfaceC6845NXo = (InterfaceC6845NXo) HqD.A0n(afsVar);
        if (interfaceC6845NXo == null || (nzkDag = interfaceC6845NXo.Dag()) == null) {
            String str4 = c4821McD.A05;
            0sS.A0E("TopicSubsNetwork", 0SF.A0o("subscribeToTopic FAILED for '", str4, "': empty server response"));
            throw 001.A0Q(0SF.A0o("Failed to subscribe to topic '", str4, "': empty server response"));
        }
        InterfaceC6844NXn interfaceC6844NXnDEN = nzkDag.DEN();
        String id = interfaceC6844NXnDEN != null ? interfaceC6844NXnDEN.getId() : null;
        String strBdk = nzkDag.Bdk();
        if (strBdk == null) {
            return Unit.INSTANCE;
        }
        String str5 = c4821McD.A05;
        0sS.A0E("TopicSubsNetwork", 0SF.A1B("subscribeToTopic FAILED for '", str5, "': errorMsg=", strBdk, ", taskId=", id));
        throw 001.A0Q(0SF.A0y("Server error subscribing to topic '", str5, "': ", strBdk));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:51:0x010f  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public Object A06(C5132MhW c5132MhW, String str, String str2, String str3, 5Bx r16) throws Exception {
        boolean z;
        C6435NGd c6435NGd;
        InterfaceC6847NXq interfaceC6847NXqDbB;
        String strBdk;
        if (r16 instanceof C6435NGd) {
            z = ((C6435NGd) r16).$t == 3;
        }
        if (z) {
            c6435NGd = (C6435NGd) r16;
            int i = c6435NGd.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6435NGd.A01 = i - Integer.MIN_VALUE;
            } else {
                c6435NGd = new C6435NGd(this, r16, 3);
            }
        } else {
            c6435NGd = new C6435NGd(this, r16, 3);
        }
        Object objA02 = c6435NGd.A07;
        1HI r3 = 1HI.A02;
        int i2 = c6435NGd.A01;
        if (i2 == 0) {
            04M.A01(objA02);
            String strA02 = A02(A00(c5132MhW.A00));
            Long l = c5132MhW.A02;
            int iA0E = (int) 18k.A0E(((l == null && (l = c5132MhW.A01) == null) ? A04() : new Date(l.longValue())).getTime());
            String strA00 = iOV.A00();
            try {
                Object objA0n = 7Bs.A0n("create", C4903MdY.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.task.topicsubscriptions.graphql.MAITopicSubscriptionsEditMutation.BuilderForCadence");
                C5695Mu3 c5695Mu3 = (C5695Mu3) objA0n;
                csz.A0n(strA02);
                GraphQlQueryParamSet graphQlQueryParamSet = c5695Mu3.A01;
                graphQlQueryParamSet.A06("cadence", strA02);
                csz.A0n(str2);
                graphQlQueryParamSet.A06("prompt", str2);
                csz.A0n(str);
                graphQlQueryParamSet.A06("task_id", str);
                graphQlQueryParamSet.A05("unixtime", Integer.valueOf(iA0E));
                csz.A0n(strA00);
                graphQlQueryParamSet.A06("user_timezone", strA00);
                graphQlQueryParamSet.A06("emoji", str3);
                1dx r5 = C5695Mu3.A00(c5695Mu3);
                r5.A06(0L);
                2Cy r0 = MU1.A00(this.A00, r5);
                c6435NGd.A02 = null;
                c6435NGd.A03 = str2;
                C6435NGd.A01(c6435NGd, iA0E);
                objA02 = 2qk.A02(c6435NGd, r0);
                if (objA02 == r3) {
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
            str2 = (String) c6435NGd.A03;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof M4F) {
            0sS.A0E("TopicSubsNetwork", 002.A0J(((M4F) afsVar).A00, "': ", 001.A0w("editSubscription FAILED for '", str2)));
            throw 18m.A0X("Failed to edit subscription: ", str2);
        }
        if (!(afsVar instanceof 8Jm)) {
            throw 18k.A1A();
        }
        InterfaceC6848NXr interfaceC6848NXr = (InterfaceC6848NXr) HqD.A0n(afsVar);
        if (interfaceC6848NXr == null || (interfaceC6847NXqDbB = interfaceC6848NXr.DbB()) == null || (strBdk = interfaceC6847NXqDbB.Bdk()) == null) {
            return Unit.INSTANCE;
        }
        throw 001.A0Q(0SF.A0y("Server error editing subscription '", str2, "': ", strBdk));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public Object A07(C5132MhW c5132MhW, String str, List list, 5Bx r24) throws Exception {
        boolean z;
        DQp dQp;
        NZJ nzjDah;
        String strSubstring = str;
        if (r24 instanceof DQp) {
            z = ((DQp) r24).$t == 2;
        }
        if (z) {
            dQp = (DQp) r24;
            int i = dQp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                dQp.A00 = i - Integer.MIN_VALUE;
            } else {
                dQp = new DQp(this, r24, 2);
            }
        } else {
            dQp = new DQp(this, r24, 2);
        }
        Object objA02 = dQp.A03;
        1HI r5 = 1HI.A02;
        int i2 = dQp.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            if (!list.isEmpty()) {
                MDQ mdqA00 = A00(c5132MhW.A00);
                Long l = c5132MhW.A02;
                Date dateA04 = (l == null && (l = c5132MhW.A01) == null) ? A04() : new Date(l.longValue());
                int iA0O = QJX.A0O(strSubstring, ':', 0);
                if (iA0O >= 0) {
                    strSubstring = strSubstring.substring(iA0O + 1);
                }
                ArrayList arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(((C4821McD) it.next()).A05);
                }
                ArrayList arrayListA03 = 39B.A02(list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    C4821McD c4821McD = (C4821McD) it2.next();
                    1bk r13 = new 1bk(c4821McD.A05, (String) null, (String) null, (DefaultConstructorMarker) null, 6, 235);
                    String str2 = c4821McD.A01;
                    if (str2 != null) {
                        r13.A0F("emoji", str2);
                    }
                    String str3 = c4821McD.A03;
                    if (str3 != null) {
                        r13.A0F("subtext", str3);
                    }
                    arrayListA03.add(r13);
                }
                1bk r9 = new 1bk(A02(mdqA00), iOV.A00(), arrayListA03, (int) 18k.A0E(dateA04.getTime()));
                r9.A0F("thread_id", strSubstring);
                r9.A0F("usecase", "FOLLOW_TOPIC");
                try {
                    Object objA13 = AbstractC1602L6v.A13(JvZ.class);
                    csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.task.topicsubscriptions.graphql.MAITopicSubscriptionsBatchCreateMutation.BuilderForData");
                    KHq kHq = (KHq) objA13;
                    kHq.A01.A01(r9, "data");
                    1dx r2 = KHq.A00(kHq);
                    r2.A06(0L);
                    2Cy r0 = MU1.A00(this.A00, r2);
                    dQp.A01 = null;
                    dQp.A02 = null;
                    dQp.A00 = 1;
                    objA02 = 2qk.A02(dQp, r0);
                    if (objA02 == r5) {
                        return r5;
                    }
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw 001.A0Y(e);
                    }
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA02);
        afs afsVar = (afs) objA02;
        if (!(afsVar instanceof 8Jm)) {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            Object obj = ((M4F) afsVar).A00;
            0sS.A0E("TopicSubsNetwork", 002.A0N("subscribeToTopics FAILED: ", obj));
            throw 18n.A0O(obj, "Failed to create topic subscriptions: ");
        }
        InterfaceC6843NXm interfaceC6843NXm = (InterfaceC6843NXm) HqD.A0n(afsVar);
        if (interfaceC6843NXm == null || (nzjDah = interfaceC6843NXm.Dah()) == null) {
            0sS.A0E("TopicSubsNetwork", "subscribeToTopics FAILED: server returned empty response");
            throw 001.A0Q("Failed to create topic subscriptions: empty server response");
        }
        String strBdk = nzjDah.Bdk();
        nzjDah.DEV().size();
        if (strBdk != null) {
            throw 18m.A0X("Server error creating topic subscriptions: ", strBdk);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00e9  */
    public Object A08(String str, 5Bx r14) throws Exception {
        C6437NGf c6437NGfA00;
        if (r14 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r14;
            if (c6437NGfA00.$t == 36) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r14, 36);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r14, 36);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r14, 36);
        }
        Object objA01 = c6437NGfA00.A04;
        ArrayList arrayListA0T = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            1bk r4 = AbstractC1600L6t.A0N(238);
            1bk r8 = AbstractC1600L6t.A0N(240);
            String strSubstring = str;
            int iA0O = QJX.A0O(str, ':', 0);
            if (iA0O >= 0) {
                strSubstring = str.substring(iA0O + 1);
            }
            csz.A0q(strSubstring, 0);
            r8.A0F("thread_id", strSubstring);
            r8.A0F("thread_type", str.startsWith("GROUP:") ? "GROUP" : "ONE_TO_ONE");
            r8.A0F("param", "messages");
            072 r1 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "max_messages");
            072.A00(r1, (Object) null, "max_tokens");
            072.A00(r1, 7Br.A0v(10), "max_messages");
            AbstractC1601L6u.A1P(r1, r8, "limit_clause");
            r4.A0H(r8, "messenger_thread");
            1bk r3 = AbstractC1600L6t.A0N(230);
            r3.A0F("surface_type", "MESSENGER");
            r3.A0F("task_name", 18j.A00(1414));
            r3.A0H(r4, "task_context");
            C6437NGf.A02(c6437NGfA00, 1);
            objA01 = A01(r3, this, c6437NGfA00);
            if (objA01 != arrayListA0T) {
            }
            return arrayListA0T;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA01);
        List<MPD> list = (List) objA01;
        arrayListA0T = Dhq.A0T(list);
        for (MPD mpd : list) {
            String str2 = mpd.A02;
            arrayListA0T.add(new C4821McD(EnumC4087MBh.INFERRED, A03("inferred", str2), str2, mpd.A03, mpd.A01, null, false));
        }
        return arrayListA0T;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public Object A09(String str, 5Bx r13) throws Exception {
        boolean z;
        C6437NGf c6437NGfA00;
        ArrayList arrayListA0z;
        ImmutableList<InterfaceC6963Nas> immutableListDdf;
        String strDJW;
        MDR mdr;
        if (r13 instanceof C6437NGf) {
            z = ((C6437NGf) r13).$t == 37;
        }
        if (z) {
            c6437NGfA00 = (C6437NGf) r13;
            int i = c6437NGfA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6437NGfA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r13, 37);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r13, 37);
        }
        Object objA02 = c6437NGfA00.A04;
        1HI r6 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            int iA0O = QJX.A0O(str, ':', 0);
            if (iA0O >= 0) {
                str = str.substring(iA0O + 1);
            }
            try {
                Object objA0n = 7Bs.A0n("create", JvY.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.task.topicsubscriptions.graphql.MAITopicSubscriptionsAllQuery.BuilderForThreadId");
                KGy kGy = (KGy) objA0n;
                csz.A0n(str);
                kGy.A01.A06("thread_id", str);
                5Mf r2 = kGy.ASe();
                r2.setMaxToleratedCacheAgeMs(0L);
                2Cy r0 = MU1.A00(this.A00, r2);
                C6437NGf.A02(c6437NGfA00, 1);
                objA02 = 2qk.A02(c6437NGfA00, r0);
                if (objA02 == r6) {
                    return r6;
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
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof M4F) {
            0sS.A0E("TopicSubsNetwork", 002.A0N("fetchSubscribedTopics FAILED: ", ((M4F) afsVar).A00));
            return QJa.A00;
        }
        if (!(afsVar instanceof 8Jm)) {
            throw 18k.A1A();
        }
        InterfaceC6842NXl interfaceC6842NXl = (InterfaceC6842NXl) HqD.A0n(afsVar);
        if (interfaceC6842NXl == null || (immutableListDdf = interfaceC6842NXl.Ddf()) == null) {
            arrayListA0z = QJa.A00;
        } else {
            arrayListA0z = 001.A0z();
            for (InterfaceC6963Nas interfaceC6963Nas : immutableListDdf) {
                String id = interfaceC6963Nas.getId();
                if (id != null && (strDJW = interfaceC6963Nas.DJW()) != null) {
                    MF1 mf1BVK = interfaceC6963Nas.BVK();
                    if (mf1BVK == null) {
                        mdr = MDR.ONE_TIME;
                    } else {
                        int iOrdinal = mf1BVK.ordinal();
                        if (iOrdinal == 2) {
                            mdr = MDR.HOURLY;
                        } else if (iOrdinal == 1) {
                            mdr = MDR.DAILY;
                        } else if (iOrdinal == 6) {
                            mdr = MDR.WEEKLY;
                        } else if (iOrdinal == 3) {
                            mdr = MDR.MONTHLY;
                        } else {
                            mdr = MDR.ONE_TIME;
                        }
                    }
                    Long lA0w = interfaceC6963Nas.Dp6() ? 7Br.A0w(HqB.A01(interfaceC6963Nas.D05())) : null;
                    Long l = null;
                    if (mdr == MDR.DAILY) {
                        l = lA0w;
                        lA0w = null;
                    }
                    String strBaK = interfaceC6963Nas.BaK();
                    C5132MhW c5132MhW = new C5132MhW(mdr, l, lA0w, QJZ.A00);
                    MPC mpc = new MPC();
                    mpc.A01 = id;
                    mpc.A03 = strDJW;
                    mpc.A02 = strBaK;
                    mpc.A00 = c5132MhW;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(mpc);
                }
            }
        }
        arrayListA0z.size();
        ArrayList arrayListA02 = 39B.A02(arrayListA0z);
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            arrayListA02.add(((MPC) it.next()).A03);
        }
        return arrayListA0z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public Object A0A(List list, 5Bx r11) throws Exception {
        boolean z;
        NGZ ngz;
        if (r11 instanceof NGZ) {
            z = ((NGZ) r11).$t == 20;
        }
        if (z) {
            ngz = (NGZ) r11;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(this, r11, 20);
            }
        } else {
            ngz = new NGZ(this, r11, 20);
        }
        Object objA02 = ngz.A03;
        1HI r8 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            if (!list.isEmpty()) {
                try {
                    Object objA0n = 7Bs.A0n("create", Jva.class);
                    csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.task.topicsubscriptions.graphql.MAITopicSubscriptionsDeleteMutation.BuilderForTaskIds");
                    KHr kHr = (KHr) objA0n;
                    kHr.A01.A07("task_ids", ImmutableList.copyOf(list));
                    1dx r2 = KHr.A00(kHr);
                    r2.A06(0L);
                    2Cy r0 = MU1.A00(this.A00, r2);
                    ngz.A01 = null;
                    ngz.A02 = null;
                    ngz.A00 = 1;
                    objA02 = 2qk.A02(ngz, r0);
                    if (objA02 == r8) {
                        return r8;
                    }
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw 001.A0Y(e);
                    }
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA02);
        afs afsVar = (afs) objA02;
        if (afsVar instanceof M4F) {
            Object obj = ((M4F) afsVar).A00;
            0sS.A0E("TopicSubsNetwork", 002.A0N("unsubscribeFromTopics FAILED: ", obj));
            throw 18n.A0O(obj, "Failed to unsubscribe from topics: ");
        }
        if (!(afsVar instanceof 8Jm)) {
            throw 18k.A1A();
        }
        InterfaceC6846NXp interfaceC6846NXp = (InterfaceC6846NXp) HqD.A0n(afsVar);
        Boolean boolValueOf = interfaceC6846NXp != null ? Boolean.valueOf(interfaceC6846NXp.Dax()) : null;
        if (!18m.A1V(boolValueOf, true)) {
            0sS.A0E("TopicSubsNetwork", 18n.A0U(interfaceC6846NXp, " (response=", 001.A0t(boolValueOf, "unsubscribeFromTopics FAILED: server returned deleted=")));
            throw 18n.A0O(boolValueOf, "Failed to unsubscribe from topics: server returned deleted=");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    public Object A0B(5Bx r13) throws Exception {
        C6436NGe c6436NGeA00;
        if (r13 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r13;
            if (c6436NGeA00.$t == 28) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r13, 28);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r13, 28);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r13, 28);
        }
        Object objA01 = c6436NGeA00.A02;
        ArrayList arrayListA02 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            1bk r3 = AbstractC1600L6t.A0N(230);
            r3.A0F("surface_type", "MESSENGER");
            r3.A0F("task_name", 18j.A00(1416));
            r3.A0H(AbstractC1600L6t.A0N(238), "task_context");
            C6436NGe.A02(c6436NGeA00);
            objA01 = A01(r3, this, c6436NGeA00);
            if (objA01 != arrayListA02) {
            }
            return arrayListA02;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA01);
        List<MPD> list = (List) objA01;
        arrayListA02 = 39B.A02(list);
        for (MPD mpd : list) {
            String str = mpd.A02;
            arrayListA02.add(new C4821McD(EnumC4087MBh.TRENDING, A03("trending", str), str, mpd.A03, mpd.A01, null, false));
        }
        return arrayListA02;
    }
}
