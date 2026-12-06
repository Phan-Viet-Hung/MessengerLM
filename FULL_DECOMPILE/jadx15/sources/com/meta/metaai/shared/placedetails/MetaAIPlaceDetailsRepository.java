package com.meta.metaai.shared.placedetails;

import X.04M;
import X.0Rv;
import X.0SF;
import X.0Uz;
import X.0V3;
import X.0sS;
import X.18k;
import X.1G9;
import X.1HI;
import X.1HN;
import X.3GG;
import X.5Bx;
import X.5Jf;
import X.5Oq;
import X.5tF;
import X.5z9;
import X.7Br;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.C1655L8w;
import X.C4396MNx;
import X.C4399MOa;
import X.C4849Mcg;
import X.FZY;
import X.InterfaceC6707NSb;
import X.afs;
import X.cAa;
import X.csz;
import X.fum;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIPlaceDetailsRepository {
    public static final MetaAIPlaceDetailsRepository A00 = new MetaAIPlaceDetailsRepository();
    public static final 3GG A02 = new 3GG(31);
    public static final ConcurrentHashMap A03 = 7Br.A1A();
    public static final 0V3 A01 = 0Uz.A00(0Rv.A00, C1655L8w.A01(43));

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df A[Catch: Exception -> 0x0110, all -> 0x0127, TryCatch #1 {Exception -> 0x0110, blocks: (B:43:0x00d9, B:45:0x00df, B:48:0x00e9, B:49:0x00eb, B:56:0x0103, B:54:0x0101, B:55:0x0102, B:57:0x0104), top: B:74:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9 A[Catch: Exception -> 0x0110, all -> 0x0127, TryCatch #1 {Exception -> 0x0110, blocks: (B:43:0x00d9, B:45:0x00df, B:48:0x00e9, B:49:0x00eb, B:56:0x0103, B:54:0x0101, B:55:0x0102, B:57:0x0104), top: B:74:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x012a: INVOKE (r0v5 ?? I:java.util.AbstractMap), (r6 I:java.lang.Object) VIRTUAL call: java.util.AbstractMap.remove(java.lang.Object):java.lang.Object A[MD:(java.lang.Object):V (c)], block:B:67:0x0128 */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.MOa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final Object A00(MetaAIPlaceDetailsNetworkService metaAIPlaceDetailsNetworkService, MetaAIPlaceDetailsRepository metaAIPlaceDetailsRepository, String str, String str2, String str3, String str4, 5Bx r22) {
        boolean z;
        cAa caa;
        Object objRemove;
        Object c4399MOa;
        C4396MNx c4396MNx;
        5z9 r9;
        8Jm r1;
        C4849Mcg c4849Mcg;
        3GG r4;
        String str5 = str2;
        if (r22 instanceof cAa) {
            z = ((cAa) r22).$t == 11;
        }
        if (z) {
            caa = (cAa) r22;
            int i = caa.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                caa.A00 = i - Integer.MIN_VALUE;
            } else {
                caa = new cAa(metaAIPlaceDetailsRepository, r22, 11);
            }
        } else {
            caa = new cAa(metaAIPlaceDetailsRepository, r22, 11);
        }
        Object objA01 = caa.A09;
        1HI r5 = 1HI.A02;
        int i2 = caa.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA01);
                csz.A0n(str);
                csz.A0q(str5, 1);
                c4399MOa = new C4399MOa();
                c4399MOa.A02 = str;
                c4399MOa.A01 = str5;
                c4399MOa.A00 = str3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                3GG r2 = A02;
                synchronized (r2) {
                    c4396MNx = (C4396MNx) r2.get(c4399MOa);
                }
                if (c4396MNx != null) {
                    if (System.currentTimeMillis() - c4396MNx.A00 >= 900000) {
                        c4396MNx = null;
                    }
                    if (c4396MNx != null) {
                        return c4396MNx.A01;
                    }
                }
                r9 = new 1HN((5Jf) null);
                5Oq r0 = (5Oq) A03.putIfAbsent(c4399MOa, r9);
                if (r0 != null) {
                    caa.A01 = null;
                    caa.A02 = null;
                    caa.A03 = null;
                    caa.A04 = null;
                    caa.A05 = null;
                    caa.A06 = null;
                    caa.A07 = null;
                    caa.A08 = null;
                    caa.A00 = 1;
                    Object objAQi = r0.AQi(caa);
                    return objAQi == r5 ? r5 : objAQi;
                }
                try {
                    caa.A01 = null;
                    caa.A02 = null;
                    caa.A03 = str5;
                    caa.A04 = null;
                    caa.A05 = null;
                    caa.A06 = c4399MOa;
                    caa.A07 = r9;
                    caa.A08 = null;
                    caa.A00 = 2;
                    objA01 = metaAIPlaceDetailsNetworkService.A01(str5, str3, str4, caa);
                    c4399MOa = c4399MOa;
                    if (objA01 == r5) {
                        return r5;
                    }
                    r1 = (afs) objA01;
                    if (r1 instanceof 8Jm) {
                        c4849Mcg = (C4849Mcg) r1.A00;
                    } else {
                        c4849Mcg = null;
                    }
                    if (c4849Mcg != null) {
                        r4 = A02;
                        synchronized (r4) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C4396MNx c4396MNx2 = new C4396MNx();
                            c4396MNx2.A01 = c4849Mcg;
                            c4396MNx2.A00 = jCurrentTimeMillis;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r4.put(c4399MOa, c4396MNx2);
                        }
                    }
                    ((1HN) r9).A0P(c4849Mcg);
                    A03.remove(c4399MOa);
                    return c4849Mcg;
                } catch (Exception e) {
                    e = e;
                }
            } else {
                if (i2 == 1) {
                    04M.A01(objA01);
                    return objA01;
                }
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                r9 = (5z9) caa.A07;
                c4399MOa = caa.A06;
                str5 = (String) caa.A03;
                try {
                    04M.A01(objA01);
                    c4399MOa = c4399MOa;
                    try {
                        r1 = (afs) objA01;
                        if (r1 instanceof 8Jm) {
                            c4849Mcg = (C4849Mcg) r1.A00;
                        } else {
                            c4849Mcg = null;
                        }
                        if (c4849Mcg != null) {
                            r4 = A02;
                            synchronized (r4) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                C4396MNx c4396MNx3 = new C4396MNx();
                                c4396MNx3.A01 = c4849Mcg;
                                c4396MNx3.A00 = jCurrentTimeMillis2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                r4.put(c4399MOa, c4396MNx3);
                            }
                        }
                        ((1HN) r9).A0P(c4849Mcg);
                        A03.remove(c4399MOa);
                        return c4849Mcg;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            0sS.A0I("MetaAIPlaceDetailsRepository", 0SF.A0b("fetchInternal exception placeId=", str5), e);
            ((1HN) r9).A0P((Object) null);
            A03.remove(c4399MOa);
            return null;
        } catch (Throwable th) {
            A03.remove(objRemove);
            throw th;
        }
    }

    public static final void A01(InterfaceC6707NSb interfaceC6707NSb, String str, List list, fum fumVar) {
        csz.A0n(interfaceC6707NSb);
        String strDQF = interfaceC6707NSb.DQF();
        0sS.A0F("MetaAIPlaceDetailsRepository", 0SF.A0G(list.size(), "prefetchRichPlaceDetails userId=", strDQF, " placeIds="));
        5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        MetaAIPlaceDetailsNetworkService metaAIPlaceDetailsNetworkService = new MetaAIPlaceDetailsNetworkService();
        metaAIPlaceDetailsNetworkService.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            1G9.A07(new FZY(fumVar, metaAIPlaceDetailsNetworkService, strDQF, str2, str, (5Bx) null, 6), AbstractC1600L6t.A16(A01));
        }
    }
}
