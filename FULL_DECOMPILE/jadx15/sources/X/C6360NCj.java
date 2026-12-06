package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.api.gen.SummarizeUnreadToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.UnreadMessage;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6360NCj implements Sen {
    public final int $t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public C6360NCj(String str, String str2, int i, Object obj) {
        this.$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x01cb A[LOOP:4: B:99:0x01c5->B:101:0x01cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01eb A[PHI: r7 r8 r17
      0x01eb: PHI (r7v4 X.i9f) = (r7v3 X.i9f), (r7v6 X.i9f), (r7v6 X.i9f) binds: [B:65:0x012d, B:67:0x0133, B:69:0x0139] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r8v7 X.NYk) = (r8v6 X.NYk), (r8v9 X.NYk), (r8v9 X.NYk) binds: [B:65:0x012d, B:67:0x0133, B:69:0x0139] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r17v2 boolean) = (r17v1 boolean), (r17v4 boolean), (r17v4 boolean) binds: [B:65:0x012d, B:67:0x0133, B:69:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:109:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:119:0x021d  */
    /* JADX WARN: Code duplicated, block: B:183:0x03d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:58:0x0112 A[PHI: r7 r8
      0x0112: PHI (r7v7 X.i9f) = (r7v2 X.i9f), (r7v8 X.i9f) binds: [B:54:0x0109, B:57:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r8v10 X.NYk) = (r8v5 X.NYk), (r8v11 X.NYk) binds: [B:54:0x0109, B:57:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x012b A[PHI: r7 r8
      0x012b: PHI (r7v3 X.i9f) = (r7v2 X.i9f), (r7v7 X.i9f), (r7v7 X.i9f), (r7v7 X.i9f) binds: [B:54:0x0109, B:59:0x0116, B:61:0x011c, B:63:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r8v6 X.NYk) = (r8v5 X.NYk), (r8v10 X.NYk), (r8v10 X.NYk), (r8v10 X.NYk) binds: [B:54:0x0109, B:59:0x0116, B:61:0x011c, B:63:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x012f A[PHI: r7 r8 r17
      0x012f: PHI (r7v6 X.i9f) = (r7v3 X.i9f), (r7v7 X.i9f) binds: [B:65:0x012d, B:63:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r8v9 X.NYk) = (r8v6 X.NYk), (r8v10 X.NYk) binds: [B:65:0x012d, B:63:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r17v4 boolean) = (r17v1 boolean), (r17v5 boolean) binds: [B:65:0x012d, B:63:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153  */
    /* JADX WARN: Code duplicated, block: B:76:0x0157  */
    /* JADX WARN: Code duplicated, block: B:78:0x015b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    /* JADX WARN: Code duplicated, block: B:93:0x0195  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5 A[LOOP:3: B:95:0x019f->B:97:0x01a5, LOOP_END] */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r21) throws 0Up {
        boolean z;
        NGb nGb;
        Object obj2;
        1HI r7;
        Object obj3;
        Object objA00;
        63B r0;
        NWD nwd;
        InterfaceC6877NYu interfaceC6877NYuDch;
        ArrayList arrayListA0z;
        Integer num;
        ImmutableList immutableListBZF;
        InterfaceC6867NYk interfaceC6867NYkDe2;
        i9f i9fVarA05;
        boolean z2;
        String strBbf;
        Yoq yoq;
        String str;
        String str2;
        Object value;
        MEK mek;
        int iA0Q;
        LinkedHashMap linkedHashMapA0m;
        LinkedHashMap linkedHashMapA0m2;
        i9f i9fVarA06;
        Integer num2;
        EnumC4180MEy enumC4180MEyCmv;
        InterfaceC6866NYj interfaceC6866NYjCyC;
        InterfaceC6793NVo interfaceC6793NVoCXx;
        InterfaceC6866NYj interfaceC6866NYjCyC2;
        InterfaceC6793NVo interfaceC6793NVoCXx2;
        8Jm r5;
        63B r1;
        InterfaceC6794NVp interfaceC6794NVp;
        InterfaceC6866NYj interfaceC6866NYjCyC3;
        ImmutableList immutableListBZF2;
        boolean z3;
        FY3 fy3;
        switch (this.$t) {
            case 0:
                List<Lc2> list = (List) obj;
                ArrayList arrayListA02 = 39B.A02(list);
                for (Lc2 lc2 : list) {
                    arrayListA02.add(new UnreadMessage(lc2.A08, lc2.A06, lc2.A07, lc2.A00));
                }
                ArrayList arrayListA0z2 = 001.A0z();
                QJb.A1d(arrayListA02, arrayListA0z2);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) ((1ww) this.A00);
                NIA.A02(new SummarizeUnreadToolData(this.A02, this.A01, arrayListA0z2), metaAiRsysSdkRealTimeSession, metaAiRsysSdkRealTimeSession.A0b, 6);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                C5335Mmf c5335Mmf = (C5335Mmf) this.A00;
                C5335Mmf.A08(c5335Mmf, this.A02, new NON(c5335Mmf, obj, this.A01, 11));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                8Jm r6 = (afs) obj;
                boolean z4 = r6 instanceof M4F;
                AiStudioSearchDataRepository aiStudioSearchDataRepository = (AiStudioSearchDataRepository) this.A00;
                MZZ mzz = (MZZ) aiStudioSearchDataRepository.A03.getValue();
                String str3 = z4 ? "fetch_search_characters_failed" : "fetch_search_characters_success";
                QuickPerformanceLogger quickPerformanceLogger = mzz.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerPoint(921185940, str3);
                }
                if ((r6 instanceof 8Jm) && (r5 = r6) != null && (r1 = (63B) r5.A00) != null && (interfaceC6794NVp = (InterfaceC6794NVp) r1.Cue()) != null) {
                    interfaceC6867NYkDe2 = interfaceC6794NVp.De2();
                    if (interfaceC6867NYkDe2 != null && (interfaceC6866NYjCyC3 = interfaceC6867NYkDe2.CyC()) != null && (immutableListBZF2 = interfaceC6866NYjCyC3.BZF()) != null) {
                        ArrayList arrayListA0z3 = 001.A0z();
                        Iterator it = immutableListBZF2.iterator();
                        while (it.hasNext()) {
                            InterfaceC6791NVm interfaceC6791NVmCQ9 = ((InterfaceC6792NVn) it.next()).CQ9();
                            if (interfaceC6791NVmCQ9 != null) {
                                arrayListA0z3.add(interfaceC6791NVmCQ9.ACz());
                            }
                        }
                        i9fVarA05 = EyS.A05(arrayListA0z3);
                        if (i9fVarA05 != null) {
                            interfaceC6866NYjCyC2 = interfaceC6867NYkDe2.CyC();
                            if (interfaceC6866NYjCyC2 == null && (interfaceC6793NVoCXx2 = interfaceC6866NYjCyC2.CXx()) != null) {
                                z2 = true;
                                if (!interfaceC6793NVoCXx2.ACy().Bqg()) {
                                }
                                yoq = aiStudioSearchDataRepository.A07;
                                str = this.A01;
                                str2 = this.A02;
                                do {
                                    value = yoq.getValue();
                                    if (i9fVarA05.isEmpty()) {
                                        mek = MEK.Failed;
                                    } else {
                                        mek = MEK.Success;
                                    }
                                    if (strBbf == null) {
                                        i9fVarA06 = i9fVarA05;
                                    } else {
                                        Yod yod = ((C5245MkV) yoq.getValue()).A05;
                                        iA0Q = Ske.A0Q(Dhq.A0N(yod));
                                        if (iA0Q < 16) {
                                            iA0Q = 16;
                                        }
                                        linkedHashMapA0m = Dhg.A0m(iA0Q);
                                        for (Object obj4 : yod) {
                                            linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashMapA0m);
                                        linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                                        for (Object obj5 : i9fVarA05) {
                                            linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                                        }
                                        linkedHashMap.putAll(linkedHashMapA0m2);
                                        i9fVarA06 = EyS.A05(linkedHashMap.values());
                                    }
                                    if (interfaceC6867NYkDe2 != null || (enumC4180MEyCmv = interfaceC6867NYkDe2.Cmv()) == null) {
                                        num2 = null;
                                    } else {
                                        int iOrdinal = enumC4180MEyCmv.ordinal();
                                        num2 = iOrdinal != 1 ? iOrdinal != 2 ? null : 0Rv.A0N : 0Rv.A0C;
                                    }
                                } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                                return Unit.INSTANCE;
                            }
                            strBbf = null;
                            yoq = aiStudioSearchDataRepository.A07;
                            str = this.A01;
                            str2 = this.A02;
                            do {
                                value = yoq.getValue();
                                if (i9fVarA05.isEmpty()) {
                                    mek = MEK.Failed;
                                } else {
                                    mek = MEK.Success;
                                }
                                if (strBbf == null) {
                                    i9fVarA06 = i9fVarA05;
                                } else {
                                    Yod yod2 = ((C5245MkV) yoq.getValue()).A05;
                                    iA0Q = Ske.A0Q(Dhq.A0N(yod2));
                                    if (iA0Q < 16) {
                                        iA0Q = 16;
                                    }
                                    linkedHashMapA0m = Dhg.A0m(iA0Q);
                                    while (r2.hasNext()) {
                                        linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                                    }
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMapA0m);
                                    linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                                    while (r2.hasNext()) {
                                        linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                                    }
                                    linkedHashMap2.putAll(linkedHashMapA0m2);
                                    i9fVarA06 = EyS.A05(linkedHashMap2.values());
                                }
                                if (interfaceC6867NYkDe2 != null) {
                                    num2 = null;
                                } else {
                                    num2 = null;
                                }
                            } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                            return Unit.INSTANCE;
                        }
                        interfaceC6866NYjCyC = interfaceC6867NYkDe2.CyC();
                        if (interfaceC6866NYjCyC != null || (interfaceC6793NVoCXx = interfaceC6866NYjCyC.CXx()) == null) {
                            strBbf = null;
                        } else {
                            strBbf = interfaceC6793NVoCXx.ACy().Bbf();
                        }
                        yoq = aiStudioSearchDataRepository.A07;
                        str = this.A01;
                        str2 = this.A02;
                        do {
                            value = yoq.getValue();
                            if (i9fVarA05.isEmpty()) {
                                mek = MEK.Failed;
                            } else {
                                mek = MEK.Success;
                            }
                            if (strBbf == null) {
                                i9fVarA06 = i9fVarA05;
                            } else {
                                Yod yod3 = ((C5245MkV) yoq.getValue()).A05;
                                iA0Q = Ske.A0Q(Dhq.A0N(yod3));
                                if (iA0Q < 16) {
                                    iA0Q = 16;
                                }
                                linkedHashMapA0m = Dhg.A0m(iA0Q);
                                while (r2.hasNext()) {
                                    linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                                }
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMapA0m);
                                linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                                while (r2.hasNext()) {
                                    linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                                }
                                linkedHashMap3.putAll(linkedHashMapA0m2);
                                i9fVarA06 = EyS.A05(linkedHashMap3.values());
                            }
                            if (interfaceC6867NYkDe2 != null) {
                                num2 = null;
                            } else {
                                num2 = null;
                            }
                        } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                        return Unit.INSTANCE;
                    }
                    z2 = false;
                    if (interfaceC6867NYkDe2 != null) {
                        interfaceC6866NYjCyC = interfaceC6867NYkDe2.CyC();
                        if (interfaceC6866NYjCyC != null) {
                            strBbf = null;
                        } else {
                            strBbf = null;
                        }
                    } else {
                        strBbf = null;
                    }
                    yoq = aiStudioSearchDataRepository.A07;
                    str = this.A01;
                    str2 = this.A02;
                    do {
                        value = yoq.getValue();
                        if (i9fVarA05.isEmpty()) {
                            mek = MEK.Failed;
                        } else {
                            mek = MEK.Success;
                        }
                        if (strBbf == null) {
                            i9fVarA06 = i9fVarA05;
                        } else {
                            Yod yod4 = ((C5245MkV) yoq.getValue()).A05;
                            iA0Q = Ske.A0Q(Dhq.A0N(yod4));
                            if (iA0Q < 16) {
                                iA0Q = 16;
                            }
                            linkedHashMapA0m = Dhg.A0m(iA0Q);
                            while (r2.hasNext()) {
                                linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                            }
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(linkedHashMapA0m);
                            linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                            while (r2.hasNext()) {
                                linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                            }
                            linkedHashMap4.putAll(linkedHashMapA0m2);
                            i9fVarA06 = EyS.A05(linkedHashMap4.values());
                        }
                        if (interfaceC6867NYkDe2 != null) {
                            num2 = null;
                        } else {
                            num2 = null;
                        }
                    } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                    return Unit.INSTANCE;
                }
                interfaceC6867NYkDe2 = null;
                i9fVarA05 = huj.A01;
                if (interfaceC6867NYkDe2 == null) {
                    z2 = false;
                    if (interfaceC6867NYkDe2 != null) {
                        interfaceC6866NYjCyC = interfaceC6867NYkDe2.CyC();
                        if (interfaceC6866NYjCyC != null) {
                        }
                    }
                    yoq = aiStudioSearchDataRepository.A07;
                    str = this.A01;
                    str2 = this.A02;
                    do {
                        value = yoq.getValue();
                        if (i9fVarA05.isEmpty()) {
                            mek = MEK.Failed;
                        } else {
                            mek = MEK.Success;
                        }
                        if (strBbf == null) {
                            i9fVarA06 = i9fVarA05;
                        } else {
                            Yod yod5 = ((C5245MkV) yoq.getValue()).A05;
                            iA0Q = Ske.A0Q(Dhq.A0N(yod5));
                            if (iA0Q < 16) {
                                iA0Q = 16;
                            }
                            linkedHashMapA0m = Dhg.A0m(iA0Q);
                            while (r2.hasNext()) {
                                linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                            }
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap(linkedHashMapA0m);
                            linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                            while (r2.hasNext()) {
                                linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                            }
                            linkedHashMap5.putAll(linkedHashMapA0m2);
                            i9fVarA06 = EyS.A05(linkedHashMap5.values());
                        }
                        if (interfaceC6867NYkDe2 != null) {
                            num2 = null;
                        } else {
                            num2 = null;
                        }
                    } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                    return Unit.INSTANCE;
                }
                interfaceC6866NYjCyC2 = interfaceC6867NYkDe2.CyC();
                if (interfaceC6866NYjCyC2 == null) {
                    z2 = false;
                    if (interfaceC6867NYkDe2 != null) {
                        interfaceC6866NYjCyC = interfaceC6867NYkDe2.CyC();
                        if (interfaceC6866NYjCyC != null) {
                        }
                    }
                    yoq = aiStudioSearchDataRepository.A07;
                    str = this.A01;
                    str2 = this.A02;
                    do {
                        value = yoq.getValue();
                        if (i9fVarA05.isEmpty()) {
                            mek = MEK.Failed;
                        } else {
                            mek = MEK.Success;
                        }
                        if (strBbf == null) {
                            i9fVarA06 = i9fVarA05;
                        } else {
                            Yod yod6 = ((C5245MkV) yoq.getValue()).A05;
                            iA0Q = Ske.A0Q(Dhq.A0N(yod6));
                            if (iA0Q < 16) {
                                iA0Q = 16;
                            }
                            linkedHashMapA0m = Dhg.A0m(iA0Q);
                            while (r2.hasNext()) {
                                linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                            }
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap(linkedHashMapA0m);
                            linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                            while (r2.hasNext()) {
                                linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                            }
                            linkedHashMap6.putAll(linkedHashMapA0m2);
                            i9fVarA06 = EyS.A05(linkedHashMap6.values());
                        }
                        if (interfaceC6867NYkDe2 != null) {
                            num2 = null;
                        } else {
                            num2 = null;
                        }
                    } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                    return Unit.INSTANCE;
                }
                z2 = false;
                if (interfaceC6867NYkDe2 != null) {
                    interfaceC6866NYjCyC = interfaceC6867NYkDe2.CyC();
                    if (interfaceC6866NYjCyC != null) {
                    }
                }
                yoq = aiStudioSearchDataRepository.A07;
                str = this.A01;
                str2 = this.A02;
                do {
                    value = yoq.getValue();
                    if (i9fVarA05.isEmpty()) {
                        mek = MEK.Failed;
                    } else {
                        mek = MEK.Success;
                    }
                    if (strBbf == null) {
                        i9fVarA06 = i9fVarA05;
                    } else {
                        Yod yod7 = ((C5245MkV) yoq.getValue()).A05;
                        iA0Q = Ske.A0Q(Dhq.A0N(yod7));
                        if (iA0Q < 16) {
                            iA0Q = 16;
                        }
                        linkedHashMapA0m = Dhg.A0m(iA0Q);
                        while (r2.hasNext()) {
                            linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                        }
                        LinkedHashMap linkedHashMap7 = new LinkedHashMap(linkedHashMapA0m);
                        linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                        while (r2.hasNext()) {
                            linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                        }
                        linkedHashMap7.putAll(linkedHashMapA0m2);
                        i9fVarA06 = EyS.A05(linkedHashMap7.values());
                    }
                    if (interfaceC6867NYkDe2 != null) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                return Unit.INSTANCE;
                strBbf = null;
                yoq = aiStudioSearchDataRepository.A07;
                str = this.A01;
                str2 = this.A02;
                do {
                    value = yoq.getValue();
                    if (i9fVarA05.isEmpty()) {
                        mek = MEK.Failed;
                    } else {
                        mek = MEK.Success;
                    }
                    if (strBbf == null) {
                        i9fVarA06 = i9fVarA05;
                    } else {
                        Yod yod8 = ((C5245MkV) yoq.getValue()).A05;
                        iA0Q = Ske.A0Q(Dhq.A0N(yod8));
                        if (iA0Q < 16) {
                            iA0Q = 16;
                        }
                        linkedHashMapA0m = Dhg.A0m(iA0Q);
                        while (r2.hasNext()) {
                            linkedHashMapA0m.put(((InterfaceC6983NbC) obj4).getId(), obj4);
                        }
                        LinkedHashMap linkedHashMap8 = new LinkedHashMap(linkedHashMapA0m);
                        linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(i9fVarA05));
                        while (r2.hasNext()) {
                            linkedHashMapA0m2.put(((InterfaceC6983NbC) obj5).getId(), obj5);
                        }
                        linkedHashMap8.putAll(linkedHashMapA0m2);
                        i9fVarA06 = EyS.A05(linkedHashMap8.values());
                    }
                    if (interfaceC6867NYkDe2 != null) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                } while (!yoq.AYl(value, new C5245MkV(mek, num2, str, str2, strBbf, i9fVarA06, z2)));
                return Unit.INSTANCE;
            case 3:
                if (r21 instanceof NGb) {
                    z = ((NGb) r21).$t == 15;
                }
                if (z) {
                    nGb = (NGb) r21;
                    int i = nGb.A01;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        nGb.A01 = i - Integer.MIN_VALUE;
                    } else {
                        nGb = new NGb(this, r21, 15);
                    }
                } else {
                    nGb = new NGb(this, r21, 15);
                }
                obj2 = nGb.A05;
                r7 = 1HI.A02;
                int i2 = nGb.A01;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                Sen sen = (Sen) this.A00;
                8Jm r8 = (afs) obj;
                if (r8 instanceof 8Jm) {
                    8Jm r9 = r8;
                    if (r9 != null && (r0 = (63B) r9.A00) != null && (nwd = (NWD) r0.Cue()) != null && (interfaceC6877NYuDch = nwd.Dch()) != null) {
                        ImmutableList immutableListDC9 = interfaceC6877NYuDch.DC9();
                        ArrayList arrayListA0z4 = 001.A0z();
                        Iterator it2 = immutableListDC9.iterator();
                        while (it2.hasNext()) {
                            InterfaceC6959Nao interfaceC6959NaoAFw = ((NWC) it2.next()).AFw();
                            NWG nwgClc = interfaceC6959NaoAFw.Clc();
                            if (nwgClc == null || (immutableListBZF = nwgClc.BZF()) == null) {
                                arrayListA0z = QJa.A00;
                            } else {
                                arrayListA0z = 001.A0z();
                                Iterator it3 = immutableListBZF.iterator();
                                while (it3.hasNext()) {
                                    NWE nweCQD = ((NWF) it3.next()).CQD();
                                    if (nweCQD != null) {
                                        InterfaceC6979Nb8 interfaceC6979Nb8AFv = nweCQD.AFv();
                                        String strClU = interfaceC6979Nb8AFv.ClU();
                                        String strCla = interfaceC6979Nb8AFv.Cla();
                                        String strD1y = interfaceC6979Nb8AFv.D1y();
                                        if (strD1y == null) {
                                            strD1y = "";
                                        }
                                        String strClL = interfaceC6979Nb8AFv.ClL();
                                        if (strClL == null) {
                                            strClL = "";
                                        }
                                        String strClO = interfaceC6979Nb8AFv.ClO();
                                        String strBwv = interfaceC6979Nb8AFv.Bwv();
                                        String strValueOf = String.valueOf(interfaceC6979Nb8AFv.CBl());
                                        String strValueOf2 = String.valueOf(interfaceC6979Nb8AFv.BzY());
                                        String strA0v = 7Bt.A0v(interfaceC6979Nb8AFv.BZk());
                                        MQ2 mq2 = new MQ2();
                                        mq2.A07 = strClU;
                                        mq2.A08 = strCla;
                                        mq2.A00 = strD1y;
                                        mq2.A05 = strClL;
                                        mq2.A06 = strClO;
                                        mq2.A02 = strBwv;
                                        mq2.A04 = strValueOf;
                                        mq2.A03 = strValueOf2;
                                        mq2.A01 = strA0v;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(mq2);
                                    }
                                }
                            }
                            EnumC4208MGa enumC4208MGaA00 = EnumC4208MGa.A00(interfaceC6959NaoAFw.getId());
                            String name = interfaceC6959NaoAFw.getName();
                            if (name == null) {
                                name = "";
                            }
                            int iC9i = interfaceC6959NaoAFw.C9i();
                            String strValueOf3 = String.valueOf(interfaceC6959NaoAFw.C3K());
                            try {
                                String strA0i = Dhg.A0i(strValueOf3);
                                if (strA0i.equals("TEXT_WITH_SUPERSCRIPT")) {
                                    num = 0Rv.A00;
                                } else {
                                    if (!strA0i.equals("IMAGE_WITH_TEXT")) {
                                        throw 001.A0O(strA0i);
                                    }
                                    num = 0Rv.A01;
                                }
                            } catch (IllegalArgumentException e) {
                                0sS.A0N("ImagineEditCanvasResponse", e, 0SF.A0b("Invalid layout type: ", strValueOf3));
                                num = null;
                            }
                            String strValueOf4 = String.valueOf(interfaceC6959NaoAFw.getId());
                            C4429MPe c4429MPe = new C4429MPe();
                            c4429MPe.A01 = enumC4208MGaA00;
                            c4429MPe.A04 = name;
                            c4429MPe.A00 = iC9i;
                            c4429MPe.A02 = num;
                            c4429MPe.A05 = arrayListA0z;
                            c4429MPe.A03 = strValueOf4;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z4.add(c4429MPe);
                        }
                        String strCqc = interfaceC6877NYuDch.Cqc();
                        if (!arrayListA0z4.isEmpty()) {
                            N4P n4p = new N4P();
                            n4p.A01 = arrayListA0z4;
                            n4p.A00 = strCqc;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj3 = n4p;
                        }
                    }
                    objA00 = NGb.A00(obj3, nGb, sen);
                    if (objA00 == r7) {
                        return r7;
                    }
                    return Unit.INSTANCE;
                }
                if (!(r8 instanceof M4F)) {
                    throw 18k.A1A();
                }
                String str4 = this.A01;
                String str5 = this.A02;
                Object obj6 = ((M4F) r8).A00;
                StringBuilder sbA0w = 001.A0w("fetchEditCanvasLanding failed: imageId=", str4);
                sbA0w.append(", contextType=");
                sbA0w.append(str5);
                0sS.A0E("ImagineEditCanvas", 002.A0J(obj6, ", error=", sbA0w));
                obj3 = N4Q.A00;
                objA00 = NGb.A00(obj3, nGb, sen);
                if (objA00 == r7) {
                    return r7;
                }
                return Unit.INSTANCE;
            default:
                if (r21 instanceof FY3) {
                    z3 = ((FY3) r21).$t == 5;
                }
                if (z3) {
                    fy3 = (FY3) r21;
                    int i3 = fy3.A01;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        fy3.A01 = i3 - Integer.MIN_VALUE;
                    } else {
                        fy3 = new FY3(this, r21, 5);
                    }
                } else {
                    fy3 = new FY3(this, r21, 5);
                }
                obj2 = fy3.A06;
                r7 = 1HI.A02;
                int i4 = fy3.A01;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                } else {
                    04M.A01(obj2);
                    Sen sen2 = (Sen) this.A00;
                    02y r2 = (02y) obj;
                    String str6 = (String) r2.first;
                    String str7 = (String) r2.second;
                    if (str7.length() > 0 && str6.length() > 0 && str6.equals(this.A01) && !str7.equals(this.A02)) {
                        fy3.A02 = null;
                        fy3.A03 = null;
                        fy3.A04 = null;
                        fy3.A05 = null;
                        fy3.A01 = 1;
                        objA00 = sen2.emit(obj, fy3);
                        if (objA00 == r7) {
                            return r7;
                        }
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
