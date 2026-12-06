package X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ml7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5280Ml7 {
    public static final AtomicLong A04 = new AtomicLong();
    public MYE A00;
    public 5db A01;
    public 9RY A02;
    public fum A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static /* synthetic */ void A00(C5280Ml7 c5280Ml7) throws 0S4 {
        L82 l82A01 = L82.A01(60);
        long jIncrementAndGet = A04.incrementAndGet();
        5Bo r0 = (5Bo) c5280Ml7.A02.A02.get();
        if (r0 == null) {
            r0 = 5Bo.A06;
        }
        5db r1 = c5280Ml7.A01;
        Integer num = 0Rv.A01;
        java.util.Map map = r0.A05;
        java.util.Map map2 = r0.A04;
        r1.A00(5Bo.A00(r0.A01, num, r0.A03, map, map2, jIncrementAndGet));
        NNB nnb = new NNB(1, jIncrementAndGet, l82A01, c5280Ml7);
        MYE mye = c5280Ml7.A00;
        C6615NOm c6615NOmA04 = C6615NOm.A04(new AtomicBoolean(), nnb, 17);
        try {
            C4327MKy c4327MKy = mye.A01;
            C2472Lcg c2472Lcg = new C2472Lcg(0Rv.A0N, 4NS.A0N(), 0);
            try {
                J6E j6e = new J6E((4qS) 4HW.A0u(c4327MKy.A01, 1, 164205));
                long j = c4327MKy.A00;
                5He r2 = ((MailboxFeature) j6e).mMailboxApiHandleMetaProvider.Amp(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r2);
                18m.A15(mailboxFutureImpl, r2, new Hr8(7, j, j6e, mailboxFutureImpl), false);
                ExecutorService executorService = (ExecutorService) c4327MKy.A02.getValue();
                C6615NOm c6615NOmA05 = C6615NOm.A04(c2472Lcg, c6615NOmA04, 16);
                C1664L9f c1664L9fA03 = C1664L9f.A03(c2472Lcg, c6615NOmA04, 92);
                csz.A0o(executorService);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                mailboxFutureImpl.A7Y(new C5799Mvj(c1664L9fA03, atomicBoolean, 1), executorService);
                mailboxFutureImpl.A9h(new C5799Mvj(c6615NOmA05, atomicBoolean, 2), executorService);
            } catch (Exception e) {
                MSY.A00(e);
                c6615NOmA04.invoke(c2472Lcg);
            }
        } catch (Exception e2) {
            MSY.A00(e2);
            c6615NOmA04.invoke(new C2472Lcg(0Rv.A0N, 4NS.A0N(), 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:35:0x010c  */
    /* JADX WARN: Code duplicated, block: B:36:0x010e A[PHI: r8
      0x010e: PHI (r8v3 boolean) = (r8v2 boolean), (r8v13 boolean) binds: [B:19:0x0092, B:21:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0114  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public static final void A01(C5280Ml7 c5280Ml7, LcV lcV, Function1 function1, boolean z) {
        String str;
        boolean z2;
        LinkedHashMap linkedHashMap;
        long jIncrementAndGet;
        boolean z3;
        NN9 nn9;
        boolean z4;
        5Bo r0 = (5Bo) c5280Ml7.A02.A02.get();
        if (r0 == null) {
            r0 = 5Bo.A06;
        }
        String str2 = lcV.A01;
        String str3 = lcV.A00;
        csz.A0q(str3, 1);
        if (str2 != null) {
            str = str2;
            if (str2.length() <= 0) {
                str = str3;
            }
        } else {
            str = str3;
        }
        java.util.Map map = r0.A05;
        69K r12 = (69K) map.get(str);
        if (r12 == null) {
            r12 = new 69K((Integer) null, (Integer) null, (Integer) null, (String) null, 4NS.A0N(), false, false);
        }
        69K r1 = (69K) function1.invoke(r12);
        if (!csz.areEqual(r1, r12)) {
            if (!z) {
                csz.A0q(r1, 0);
                z2 = false;
                if (new 69K(r1.A00, r1.A02, (Integer) null, r1.A03, r1.A04, false, r1.A06).equals(new 69K(r12.A00, r12.A02, (Integer) null, r12.A03, r12.A04, false, r12.A06))) {
                    if (map.isEmpty()) {
                        linkedHashMap = 18k.A13();
                    } else {
                        linkedHashMap = new LinkedHashMap(map);
                    }
                    linkedHashMap.put(str, r1);
                    java.util.Map mapA0I = 4NS.A0I(linkedHashMap);
                    Integer num = r0.A02;
                    long j = r0.A00;
                    r0 = 5Bo.A00(r0.A01, num, r0.A03, mapA0I, r0.A04, j);
                }
            }
            jIncrementAndGet = A04.incrementAndGet();
            if (z2) {
                java.util.Map map2 = r0.A04;
                MC2 mc2 = MC2.SAVING;
                C2392LbF c2392LbF = new C2392LbF();
                c2392LbF.A00 = jIncrementAndGet;
                c2392LbF.A01 = mc2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                java.util.Map mapA0o = Dhh.A0o(str, c2392LbF, map2);
                z3 = true;
                java.util.Map map3 = r0.A05;
                r0 = 5Bo.A00(r0.A01, r0.A02, r0.A03, map3, mapA0o, r0.A00);
            } else {
                z3 = false;
            }
            c5280Ml7.A01.A00(r0);
            if (z3) {
                nn9 = new NN9(c5280Ml7, str, 4, jIncrementAndGet);
                MYE mye = c5280Ml7.A00;
                csz.A0q(r1, 1);
                if (str2 != null || str2.length() == 0) {
                    nn9.invoke(MC2.MISSING_OFFLINE_THREADING_ID);
                }
                JSONObject jSONObjectA1B = 001.A1B();
                Iterator itA17 = 001.A17(r1.A04);
                while (itA17.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA17);
                    jSONObjectA1B.put(String.valueOf(001.A00(entryA1A.getKey())), 001.A00(entryA1A.getValue()));
                }
                JSONObject jSONObjectPut = 001.A1B().put("quiz_selections", jSONObjectA1B).put("quiz_display_index", 4HX.A05(r1.A00));
                Integer num2 = r1.A02;
                JSONObject jSONObjectPut2 = jSONObjectPut.put("quiz_pending_selection", 4HX.A05(num2)).put("quiz_pending_question_index", num2 != null ? AbstractC4500MSb.A00(r1) : -1).put("quiz_is_showing_results", r1.A06);
                Object obj = r1.A03;
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                String strA0w = 18k.A0w(jSONObjectPut2.put("quiz_payload_fingerprint", obj));
                C5020MfT c5020MfT = mye.A02;
                long j2 = mye.A00;
                NND nnd = new NND(strA0w, str2, 4, mye);
                02y r6 = 02y.A00(Long.valueOf(j2), str2);
                java.util.Map map4 = c5020MfT.A00;
                synchronized (map4) {
                    Object myf = map4.get(r6);
                    if (myf == null) {
                        myf = new MYF();
                        map4.put(r6, myf);
                    }
                    MYF myf2 = (MYF) myf;
                    ArrayDeque arrayDeque = myf2.A02;
                    MKM mkm = new MKM();
                    mkm.A01 = nnd;
                    mkm.A00 = nn9;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayDeque.addLast(mkm);
                    if (myf2.A00 || myf2.A01) {
                        z4 = false;
                    } else {
                        z4 = true;
                        myf2.A00 = true;
                    }
                }
                if (z4) {
                    C5020MfT.A00(c5020MfT, r6);
                    return;
                }
                return;
            }
        }
        if (!z) {
            return;
        }
        z2 = true;
        if (r1 != null) {
            if (map.isEmpty()) {
                linkedHashMap = 18k.A13();
            } else {
                linkedHashMap = new LinkedHashMap(map);
            }
            linkedHashMap.put(str, r1);
            java.util.Map mapA0I2 = 4NS.A0I(linkedHashMap);
            Integer num3 = r0.A02;
            long j3 = r0.A00;
            r0 = 5Bo.A00(r0.A01, num3, r0.A03, mapA0I2, r0.A04, j3);
        }
        jIncrementAndGet = A04.incrementAndGet();
        if (z2) {
            java.util.Map map5 = r0.A04;
            MC2 mc3 = MC2.SAVING;
            C2392LbF c2392LbF2 = new C2392LbF();
            c2392LbF2.A00 = jIncrementAndGet;
            c2392LbF2.A01 = mc3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            java.util.Map mapA0o2 = Dhh.A0o(str, c2392LbF2, map5);
            z3 = true;
            java.util.Map map6 = r0.A05;
            r0 = 5Bo.A00(r0.A01, r0.A02, r0.A03, map6, mapA0o2, r0.A00);
        } else {
            z3 = false;
        }
        c5280Ml7.A01.A00(r0);
        if (z3) {
            nn9 = new NN9(c5280Ml7, str, 4, jIncrementAndGet);
            MYE mye2 = c5280Ml7.A00;
            csz.A0q(r1, 1);
            if (str2 != null) {
            }
            nn9.invoke(MC2.MISSING_OFFLINE_THREADING_ID);
        }
    }

    public static final void A02(C5280Ml7 c5280Ml7, 6Bf r5, Function1 function1) {
        A01(c5280Ml7, new LcV(r5.getId(), r5.CSh()), function1, false);
    }
}
