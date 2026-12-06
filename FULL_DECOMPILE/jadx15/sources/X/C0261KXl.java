package X;

import android.content.Context;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KXl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0261KXl implements Function {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C0261KXl(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    public static void A00(Ipa ipa, Integer num, AbstractCollection abstractCollection) {
        J2Y j2y = new J2Y();
        j2y.A01 = num;
        j2y.A00 = ipa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(j2y);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Object objCue;
        ImmutableList immutableListCFq;
        L6D l6d;
        String strDFP;
        String strDFP2;
        String id;
        int iA00;
        String strDFP3;
        String str;
        String strDFP4;
        String strA0k;
        String strDFP5;
        L6O l6o;
        String strDFP6;
        String strCD7;
        Ipj ipj;
        L6Q l6qDPl;
        boolean z;
        String strDBP;
        String strDBP2;
        1BH r2;
        InterfaceC1565L5g interfaceC1565L5gAPk;
        InterfaceC1562L5d interfaceC1562L5dBxI;
        L3G l3gBIo;
        String strDBP3;
        InterfaceC1562L5d interfaceC1562L5dBxI2;
        L3G l3gBIo2;
        InterfaceC1562L5d interfaceC1562L5dBxI3;
        L3H l3hCLQ;
        InterfaceC1562L5d interfaceC1562L5dBxI4;
        L3H l3hCLQ2;
        InterfaceC1562L5d interfaceC1562L5dBxI5;
        L3F l3fBIi;
        InterfaceC1562L5d interfaceC1562L5dBxI6;
        L3F l3fBIi2;
        InterfaceC1562L5d interfaceC1562L5dBxI7;
        L3E l3eBIg;
        InterfaceC1562L5d interfaceC1562L5dBxI8;
        L3E l3eBIg2;
        GraphQLResult graphQLResult = (63B) obj;
        if (this.$t == 0) {
            if (graphQLResult != null) {
                graphQLResult.Bmb();
            }
            B6a b6a = (B6a) this.A00;
            B9X b9x = (B9X) this.A01;
            synchronized (b6a) {
                B9U b9u = b6a.A00;
                if (b9u != null && (graphQLResult instanceof GraphQLResult)) {
                    AOv aOv = b9x.A02;
                    try {
                        if (aOv == AOv.A0H) {
                            GraphQLResult graphQLResult2 = graphQLResult;
                            csz.A0n(graphQLResult2);
                            synchronized (b9u) {
                                if (B9U.A00(b9u) && !b9u.A00) {
                                    b9u.A00 = true;
                                    b9u.A06.A00(graphQLResult2, B9V.A02);
                                }
                            }
                        } else if (aOv == AOv.A0I) {
                            GraphQLResult graphQLResult3 = graphQLResult;
                            csz.A0n(graphQLResult3);
                            synchronized (b9u) {
                                if (B9U.A00(b9u) && !b9u.A01) {
                                    b9u.A01 = true;
                                    b9u.A06.A00(graphQLResult3, B9V.A03);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (graphQLResult != null && (objCue = graphQLResult.Cue()) != null) {
                19I.A0H(((Jmh) this.A02).A03);
                if (objCue instanceof InterfaceC1115Kuw) {
                    ImmutableList immutableListCGb = ((InterfaceC1115Kuw) objCue).CGb();
                    if (immutableListCGb != null && (l6o = (L6O) QJb.A0y(immutableListCGb)) != null && l6o.BFF() != null && l6o.DBB() != null && l6o.DJE() != null && l6o.DY5() != null && l6o.CoA() != null) {
                        strDFP = null;
                        strDFP2 = null;
                        String strDY5 = l6o.DY5();
                        if (strDY5 == null) {
                            throw 001.A0P();
                        }
                        iA00 = Cve.A00(strDY5);
                        InterfaceC1114Kuv interfaceC1114KuvDJE = l6o.DJE();
                        strDFP3 = interfaceC1114KuvDJE != null ? interfaceC1114KuvDJE.DFP() : null;
                        if (strDFP3 == null) {
                            strDFP3 = "";
                        }
                        InterfaceC1113Kuu interfaceC1113KuuDBB = l6o.DBB();
                        if (interfaceC1113KuuDBB == null || (strDFP4 = interfaceC1113KuuDBB.DFP()) == null) {
                            strDFP4 = "";
                        }
                        strA0k = 4HX.A0k(String.valueOf(l6o.BFF()));
                        InterfaceC1112Kut interfaceC1112KutCoA = l6o.CoA();
                        if (interfaceC1112KutCoA == null || (id = interfaceC1112KutCoA.getId()) == null) {
                            id = "";
                        }
                        String strDS5 = l6o.DS5();
                        str = strDS5 != null ? strDS5 : "";
                        ImmutableList immutableListBBe = l6o.BBe();
                        ArrayList<InterfaceC1502L2v> arrayListA0z = 001.A0z();
                        for (Object obj2 : immutableListBBe) {
                            InterfaceC1111Kus interfaceC1111KusC2L = ((InterfaceC1502L2v) obj2).C2L();
                            if (interfaceC1111KusC2L != null && (strDFP6 = interfaceC1111KusC2L.DFP()) != null && strDFP6.length() != 0) {
                                arrayListA0z.add(obj2);
                            }
                        }
                        for (InterfaceC1502L2v interfaceC1502L2v : arrayListA0z) {
                            String strBBd = interfaceC1502L2v.BBd();
                            if ("PRIMARY".equals(strBBd)) {
                                InterfaceC1111Kus interfaceC1111KusC2L2 = interfaceC1502L2v.C2L();
                                if (interfaceC1111KusC2L2 == null) {
                                    throw 001.A0Q("Required value was null.");
                                }
                                strDFP = interfaceC1111KusC2L2.DFP();
                            } else if ("SECONDARY".equals(strBBd)) {
                                InterfaceC1111Kus interfaceC1111KusC2L3 = interfaceC1502L2v.C2L();
                                if (interfaceC1111KusC2L3 == null) {
                                    throw 001.A0Q("Required value was null.");
                                }
                                strDFP2 = interfaceC1111KusC2L3.DFP();
                            } else {
                                continue;
                            }
                        }
                        return new ProactiveWarningInfo(strA0k, str, strDFP, id, strDFP2, strDFP4, strDFP3, iA00);
                    }
                } else if ((objCue instanceof InterfaceC1110Kur) && (immutableListCFq = ((InterfaceC1110Kur) objCue).CFq()) != null && (l6d = (L6D) QJb.A0y(immutableListCFq)) != null && l6d.BFF() != null && l6d.DBA() != null && l6d.DJD() != null && l6d.DY5() != null) {
                    strDFP = null;
                    strDFP2 = null;
                    id = "";
                    String strDY6 = l6d.DY5();
                    if (strDY6 == null) {
                        throw 001.A0P();
                    }
                    iA00 = Cve.A00(strDY6);
                    InterfaceC1109Kuq interfaceC1109KuqDJD = l6d.DJD();
                    strDFP3 = interfaceC1109KuqDJD != null ? interfaceC1109KuqDJD.DFP() : null;
                    str = "";
                    if (strDFP3 == null) {
                        strDFP3 = str;
                    }
                    InterfaceC1108Kup interfaceC1108KupDBA = l6d.DBA();
                    if (interfaceC1108KupDBA == null || (strDFP4 = interfaceC1108KupDBA.DFP()) == null) {
                        strDFP4 = str;
                    }
                    strA0k = 4HX.A0k(String.valueOf(l6d.BFF()));
                    String strDS6 = l6d.DS5();
                    str = strDS6 != null ? strDS6 : "";
                    ImmutableList immutableListBBe2 = l6d.BBe();
                    ArrayList<InterfaceC1501L2u> arrayListA0z2 = 001.A0z();
                    for (Object obj3 : immutableListBBe2) {
                        InterfaceC1107Kuo interfaceC1107KuoC2K = ((InterfaceC1501L2u) obj3).C2K();
                        if (interfaceC1107KuoC2K != null && (strDFP5 = interfaceC1107KuoC2K.DFP()) != null && strDFP5.length() != 0) {
                            arrayListA0z2.add(obj3);
                        }
                    }
                    for (InterfaceC1501L2u interfaceC1501L2u : arrayListA0z2) {
                        String strBBd2 = interfaceC1501L2u.BBd();
                        if ("PRIMARY".equals(strBBd2)) {
                            InterfaceC1107Kuo interfaceC1107KuoC2K2 = interfaceC1501L2u.C2K();
                            if (interfaceC1107KuoC2K2 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            strDFP = interfaceC1107KuoC2K2.DFP();
                        } else if ("SECONDARY".equals(strBBd2)) {
                            InterfaceC1107Kuo interfaceC1107KuoC2K3 = interfaceC1501L2u.C2K();
                            if (interfaceC1107KuoC2K3 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            strDFP2 = interfaceC1107KuoC2K3.DFP();
                        } else {
                            continue;
                        }
                    }
                    return new ProactiveWarningInfo(strA0k, str, strDFP, id, strDFP2, strDFP4, strDFP3, iA00);
                }
            }
            return null;
        }
        JrI jrI = (JrI) this.A01;
        9B9 r1 = jrI.A00;
        if (r1 != null) {
            r1.markerPoint("graphql_request_end");
        } else {
            0sS.A0F("ImmersiveProfileTTRCLogger", "Cannot mark graphql_request_end: No active trace");
        }
        9B9 r3 = jrI.A00;
        if (r3 != null) {
            r3.markerPoint("graphql_processing_start");
        } else {
            0sS.A0F("ImmersiveProfileTTRCLogger", "Cannot mark graphql_processing_start: No active trace");
        }
        InterfaceC1563L5e interfaceC1563L5e = (InterfaceC1563L5e) graphQLResult.Cue();
        Context context = (Context) this.A00;
        if (interfaceC1563L5e == null || (l6qDPl = interfaceC1563L5e.DPl()) == null) {
            strCD7 = null;
            ipj = new Ipj();
            ipj.A08 = null;
            ipj.A05 = null;
            ipj.A03 = null;
            ipj.A07 = null;
            ipj.A0B = null;
            ipj.A04 = null;
            ipj.A02 = null;
            ipj.A00 = null;
            ipj.A01 = null;
            ipj.A0A = null;
            ipj.A09 = null;
        } else {
            InterfaceC1258KxF interfaceC1258KxFCAG = interfaceC1563L5e.CAG();
            String id2 = l6qDPl.getId();
            String name = l6qDPl.getName();
            8ck r13 = l6qDPl.Bml();
            if (r13 == null) {
                r13 = 8ck.A07;
            }
            InterfaceC1259KxG interfaceC1259KxGCkc = l6qDPl.Ckc();
            HashMap mapA01 = null;
            String uri = interfaceC1259KxGCkc != null ? interfaceC1259KxGCkc.getUri() : null;
            InterfaceC1260KxH interfaceC1260KxHDYU = interfaceC1563L5e.DYU();
            int count = 0;
            if ((interfaceC1260KxHDYU != null && interfaceC1260KxHDYU.Cht()) || l6qDPl.E7j()) {
                z = r13 != 8ck.A02;
            }
            InterfaceC1261KxI interfaceC1261KxIDe5 = interfaceC1563L5e.De5();
            int count2 = (interfaceC1261KxIDe5 == null || (interfaceC1562L5dBxI8 = interfaceC1261KxIDe5.BxI()) == null || (l3eBIg2 = interfaceC1562L5dBxI8.BIg()) == null) ? 0 : l3eBIg2.getCount();
            InterfaceC1261KxI interfaceC1261KxIDe6 = interfaceC1563L5e.De5();
            String strDBP4 = (interfaceC1261KxIDe6 == null || (interfaceC1562L5dBxI7 = interfaceC1261KxIDe6.BxI()) == null || (l3eBIg = interfaceC1562L5dBxI7.BIg()) == null) ? null : l3eBIg.DBP();
            String str2 = "";
            if (strDBP4 == null) {
                strDBP4 = "";
            }
            Ipa ipa = new Ipa();
            ipa.A00 = count2;
            ipa.A01 = strDBP4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC1261KxI interfaceC1261KxIDe7 = interfaceC1563L5e.De5();
            int count3 = (interfaceC1261KxIDe7 == null || (interfaceC1562L5dBxI6 = interfaceC1261KxIDe7.BxI()) == null || (l3fBIi2 = interfaceC1562L5dBxI6.BIi()) == null) ? 0 : l3fBIi2.getCount();
            InterfaceC1261KxI interfaceC1261KxIDe8 = interfaceC1563L5e.De5();
            if (interfaceC1261KxIDe8 == null || (interfaceC1562L5dBxI5 = interfaceC1261KxIDe8.BxI()) == null || (l3fBIi = interfaceC1562L5dBxI5.BIi()) == null || (strDBP = l3fBIi.DBP()) == null) {
                strDBP = "";
            }
            Ipa ipa2 = new Ipa();
            ipa2.A00 = count3;
            ipa2.A01 = strDBP;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC1261KxI interfaceC1261KxIDe9 = interfaceC1563L5e.De5();
            int count4 = (interfaceC1261KxIDe9 == null || (interfaceC1562L5dBxI4 = interfaceC1261KxIDe9.BxI()) == null || (l3hCLQ2 = interfaceC1562L5dBxI4.CLQ()) == null) ? 0 : l3hCLQ2.getCount();
            InterfaceC1261KxI interfaceC1261KxIDe10 = interfaceC1563L5e.De5();
            if (interfaceC1261KxIDe10 == null || (interfaceC1562L5dBxI3 = interfaceC1261KxIDe10.BxI()) == null || (l3hCLQ = interfaceC1562L5dBxI3.CLQ()) == null || (strDBP2 = l3hCLQ.DBP()) == null) {
                strDBP2 = "";
            }
            Ipa ipa3 = new Ipa();
            ipa3.A00 = count4;
            ipa3.A01 = strDBP2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC1261KxI interfaceC1261KxIDe11 = interfaceC1563L5e.De5();
            if (interfaceC1261KxIDe11 != null && (interfaceC1562L5dBxI2 = interfaceC1261KxIDe11.BxI()) != null && (l3gBIo2 = interfaceC1562L5dBxI2.BIo()) != null) {
                count = l3gBIo2.getCount();
            }
            InterfaceC1261KxI interfaceC1261KxIDe12 = interfaceC1563L5e.De5();
            if (interfaceC1261KxIDe12 != null && (interfaceC1562L5dBxI = interfaceC1261KxIDe12.BxI()) != null && (l3gBIo = interfaceC1562L5dBxI.BIo()) != null && (strDBP3 = l3gBIo.DBP()) != null) {
                str2 = strDBP3;
            }
            Ipa ipa4 = new Ipa();
            ipa4.A00 = count;
            ipa4.A01 = str2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            HashMap mapA02 = K4m.A01(context, l6qDPl.APk());
            if (interfaceC1258KxFCAG != null && (interfaceC1565L5gAPk = interfaceC1258KxFCAG.APk()) != null) {
                mapA01 = K4m.A01(context, interfaceC1565L5gAPk);
            }
            ArrayList arrayListA0z3 = 001.A0z();
            ArrayList arrayListA0z4 = 001.A0z();
            if (ipa.A00 > 0) {
                A00(ipa, 0Rv.A01, arrayListA0z3);
            }
            if (ipa3.A00 > 0) {
                A00(ipa3, 0Rv.A00, arrayListA0z3);
            }
            if (ipa2.A00 > 0) {
                A00(ipa2, 0Rv.A0C, arrayListA0z3);
            }
            if (ipa4.A00 > 0) {
                A00(ipa4, 0Rv.A0N, arrayListA0z3);
            }
            Iterator it = K4m.A02.iterator();
            while (it.hasNext()) {
                String strA0n = 001.A0n(it);
                String str3 = (String) mapA02.get(strA0n);
                if (str3 != null) {
                    if (arrayListA0z3.size() < 5) {
                        if (str3.equals(mapA01 != null ? mapA01.get(strA0n) : null)) {
                            csz.A0n(strA0n);
                            J2Z j2z = new J2Z();
                            j2z.A01 = strA0n;
                            j2z.A00 = str3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z3.add(j2z);
                        }
                    }
                    csz.A0n(strA0n);
                    J2Z j2z2 = new J2Z();
                    j2z2.A01 = strA0n;
                    j2z2.A00 = str3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z4.add(j2z2);
                }
            }
            int iOrdinal = r13.ordinal();
            if (iOrdinal == 1) {
                r2 = 1BH.A01;
            } else if (iOrdinal == 3) {
                r2 = 1BH.A03;
            } else if (iOrdinal == 4) {
                r2 = 1BH.A04;
            } else if (iOrdinal != 5) {
                r2 = iOrdinal != 2 ? 1BH.A06 : 1BH.A02;
            } else {
                r2 = 1BH.A05;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            strCD7 = l6qDPl.CD7();
            ipj = new Ipj();
            ipj.A08 = id2;
            ipj.A05 = name;
            ipj.A03 = r2;
            ipj.A07 = uri;
            ipj.A0B = mapA02;
            ipj.A04 = boolValueOf;
            ipj.A02 = ipa3;
            ipj.A00 = ipa;
            ipj.A01 = ipa2;
            ipj.A0A = arrayListA0z3;
            ipj.A09 = arrayListA0z4;
        }
        ipj.A06 = strCD7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        9B9 r4 = jrI.A00;
        if (r4 != null) {
            r4.markerPoint("graphql_processing_end");
            return ipj;
        }
        0sS.A0F("ImmersiveProfileTTRCLogger", "Cannot mark graphql_processing_end: No active trace");
        return ipj;
    }
}
