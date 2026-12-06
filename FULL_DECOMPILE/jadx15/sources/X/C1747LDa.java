package X;

import androidx.lifecycle.ViewModel;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1747LDa extends ViewModel {
    public FbUserSession A00;
    public 0MK A01;
    public C5080Mgd A02;
    public C5080Mgd A03;
    public MsgrArenaLoggingContext A04;
    public MZt A05;
    public MZt A06;
    public MKR A07;
    public C5333Mmd A08;
    public InterfaceC6676NQw A09;
    public Object A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public Set A0F;
    public AtomicInteger A0G;
    public AtomicInteger A0H;
    public AtomicReference A0I;
    public AtomicReference A0J;
    public AtomicReference A0K;
    public 5Jf A0L;
    public 4PK A0M;
    public Scg A0N;
    public Yoq A0O;
    public Fuk A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public 5CQ A0U;
    public volatile MDP A0V;
    public volatile boolean A0W;
    public volatile boolean A0X;

    private final int A00() {
        Object value;
        C5333Mmd c5333MmdA01;
        String str;
        fum fumVarA01;
        MZt mZt;
        fum fumVar;
        int iIncrementAndGet = this.A0G.incrementAndGet();
        A01();
        Yoq yoq = this.A0O;
        do {
            value = yoq.getValue();
            c5333MmdA01 = (C5333Mmd) value;
            C4845Mcc c4845MccA07 = c5333MmdA01.A07();
            if (c4845MccA07 != null) {
                C4845Mcc c4845MccA00 = C4845Mcc.A00(null, c4845MccA07, null, null, 2097151, false);
                C6006MzG c6006MzG = new C6006MzG();
                c6006MzG.A00 = c4845MccA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5333MmdA01 = C5333Mmd.A01(c5333MmdA01, c6006MzG, null, null, null, null, null, null, null, null, null, 0, 0, 8190);
            }
        } while (!yoq.AYl(value, c5333MmdA01));
        AtomicReference atomicReference = this.A0J;
        MKQ mkq = (MKQ) atomicReference.getAndSet(null);
        if (mkq != null && (fumVar = mkq.A01) != null) {
            fumVar.invoke(yoq.getValue(), new CancellationException());
        }
        C5333Mmd c5333MmdA0b = AbstractC1600L6t.A0b(yoq);
        MHW mhwA02 = A02(c5333MmdA0b);
        if (mhwA02 != MHW.ARENA_MARKET_DETAIL) {
            str = this.A0D;
            if (str == null) {
                fumVarA01 = NPT.A01(24);
            }
            MKQ mkq2 = new MKQ();
            mkq2.A00 = iIncrementAndGet;
            mkq2.A01 = fumVarA01;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            atomicReference.set(mkq2);
            return iIncrementAndGet;
        }
        str = this.A0C;
        this.A0X = false;
        if (this.A0R) {
            this.A0R = false;
            mZt = this.A05;
            if (mZt == null) {
                throw 001.A0P();
            }
        } else {
            MZt mZt2 = this.A05;
            if (mZt2 != null) {
                mZt2.A00(c5333MmdA0b, new CancellationException());
            }
            mZt = new MZt(mhwA02, this, str);
            this.A05 = mZt;
        }
        fumVarA01 = L81.A0K(mZt, this, 42);
        MKQ mkq3 = new MKQ();
        mkq3.A00 = iIncrementAndGet;
        mkq3.A01 = fumVarA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        atomicReference.set(mkq3);
        return iIncrementAndGet;
    }

    private final int A01() {
        int iIncrementAndGet;
        5CQ r1;
        synchronized (this.A0A) {
            iIncrementAndGet = this.A0H.incrementAndGet();
            r1 = this.A0U;
            this.A0U = null;
        }
        if (r1 != null) {
            r1.cancel();
        }
        return iIncrementAndGet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if ((r2.A03 instanceof X.C6012MzM) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.MHW A02(X.C5333Mmd r2) {
        /*
            java.lang.Integer r0 = r2.A07
            int r1 = r0.intValue()
            r0 = 0
            if (r1 == r0) goto L26
            r0 = 4
            if (r1 == r0) goto L1a
            r0 = 1
            if (r1 == r0) goto L23
            r0 = 2
            if (r1 == r0) goto L23
            r0 = 3
            if (r1 == r0) goto L20
            X.0Up r0 = X.18k.A1A()
            throw r0
        L1a:
            X.NQy r0 = r2.A03
            boolean r0 = r0 instanceof X.C6012MzM
            if (r0 == 0) goto L23
        L20:
            X.MHW r0 = X.MHW.ARENA_RECEIPT
            return r0
        L23:
            X.MHW r0 = X.MHW.ARENA_BUY
            return r0
        L26:
            X.MHW r0 = X.MHW.ARENA_MARKET_DETAIL
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1747LDa.A02(X.Mmd):X.MHW");
    }

    public static C5333Mmd A03(C1747LDa c1747LDa) {
        return (C5333Mmd) c1747LDa.A0O.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final Integer A04(Throwable th) throws 0Up {
        for (Throwable th2 : 1qe.A0K(1ft.A02(th, L82.A01(69)), 8)) {
            if (th2 instanceof MI7) {
                int iOrdinal = ((MI7) th2).reason.ordinal();
                if (iOrdinal == 0) {
                    return 0Rv.A06;
                }
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        return 0Rv.A02;
                    }
                    throw 18k.A1A();
                }
            } else {
                if ((th2 instanceof SocketTimeoutException) || (th2 instanceof TimeoutException)) {
                    return 0Rv.A04;
                }
                if (!(th2 instanceof 1Uk)) {
                    if (th2 instanceof IOException) {
                        return 0Rv.A0N;
                    }
                }
            }
            return 0Rv.A03;
        }
        return 0Rv.A05;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    public static final void A05(EnumC4226MHb enumC4226MHb, EnumC4239MHo enumC4239MHo, MHW mhw, C1747LDa c1747LDa, C5333Mmd c5333Mmd, Integer num, String str, String str2) {
        MHF mhf;
        MCH mch;
        if (c1747LDa.A09 instanceof C6004MzE) {
            MMS mms = (MMS) c1747LDa.A01.DRE();
            csz.A0a(mms);
            MsgrArenaLoggingContext msgrArenaLoggingContext = c1747LDa.A04;
            C4845Mcc c4845MccA07 = c5333Mmd.A07();
            EnumC4227MHc enumC4227MHc = null;
            if (c4845MccA07 != null && (mch = c4845MccA07.A02) != null) {
                switch (mch.ordinal()) {
                    case -1:
                        break;
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                        enumC4227MHc = EnumC4227MHc.OPEN;
                        if (!c4845MccA07.A0K || c5333Mmd.A08 == null) {
                            enumC4227MHc = EIq.A02;
                        } else {
                            List list = c4845MccA07.A0I;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((MQ7) it.next()).A0A) {
                                        }
                                    } else if (c5333Mmd.A03 instanceof C6012MzM) {
                                        enumC4227MHc = EIq.A01;
                                    }
                                    enumC4227MHc = EIq.A02;
                                }
                            } else if (c5333Mmd.A03 instanceof C6012MzM) {
                                enumC4227MHc = EIq.A02;
                            } else {
                                enumC4227MHc = EIq.A01;
                            }
                        }
                        String str3 = c5333Mmd.A0B;
                        String str4 = c5333Mmd.A09;
                        Integer numValueOf = Integer.valueOf(c5333Mmd.A01);
                        if ((mhw == MHW.ARENA_BUY || !c5333Mmd.A08()) && (mhw != MHW.ARENA_RECEIPT || str4 == null || str4.length() == 0)) {
                        }
                        if (!(c5333Mmd.A02 instanceof C6006MzG)) {
                            mhf = null;
                        } else if (c5333Mmd.A08 == null) {
                            mhf = MHF.ABSENT;
                        } else {
                            mhf = MHF.PRESENT;
                        }
                        mms.A00(mhf, enumC4226MHb, enumC4239MHo, enumC4227MHc, mhw, enumC4227MHc, msgrArenaLoggingContext, num, numValueOf, str2, str3, str4, str);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                        enumC4227MHc = EnumC4227MHc.CLOSED;
                        if (c4845MccA07.A0K) {
                            enumC4227MHc = EIq.A02;
                        } else {
                            enumC4227MHc = EIq.A02;
                        }
                        String str5 = c5333Mmd.A0B;
                        String str6 = c5333Mmd.A09;
                        Integer numValueOf2 = Integer.valueOf(c5333Mmd.A01);
                        numValueOf2 = mhw == MHW.ARENA_BUY ? null : null;
                        if (!(c5333Mmd.A02 instanceof C6006MzG)) {
                            mhf = null;
                        } else if (c5333Mmd.A08 == null) {
                            mhf = MHF.ABSENT;
                        } else {
                            mhf = MHF.PRESENT;
                        }
                        mms.A00(mhf, enumC4226MHb, enumC4239MHo, enumC4227MHc, mhw, enumC4227MHc, msgrArenaLoggingContext, num, numValueOf2, str2, str5, str6, str);
                    case 4:
                    case 5:
                        enumC4227MHc = EnumC4227MHc.RESOLVED;
                        if (c4845MccA07.A0K) {
                            enumC4227MHc = EIq.A02;
                        } else {
                            enumC4227MHc = EIq.A02;
                        }
                        String str7 = c5333Mmd.A0B;
                        String str8 = c5333Mmd.A09;
                        Integer numValueOf3 = Integer.valueOf(c5333Mmd.A01);
                        if (mhw == MHW.ARENA_BUY) {
                        }
                        if (!(c5333Mmd.A02 instanceof C6006MzG)) {
                            mhf = null;
                        } else if (c5333Mmd.A08 == null) {
                            mhf = MHF.ABSENT;
                        } else {
                            mhf = MHF.PRESENT;
                        }
                        mms.A00(mhf, enumC4226MHb, enumC4239MHo, enumC4227MHc, mhw, enumC4227MHc, msgrArenaLoggingContext, num, numValueOf3, str2, str7, str8, str);
                    case 6:
                        enumC4227MHc = EnumC4227MHc.VOIDED;
                        if (c4845MccA07.A0K) {
                            enumC4227MHc = EIq.A02;
                        } else {
                            enumC4227MHc = EIq.A02;
                        }
                        String str9 = c5333Mmd.A0B;
                        String str10 = c5333Mmd.A09;
                        Integer numValueOf4 = Integer.valueOf(c5333Mmd.A01);
                        if (mhw == MHW.ARENA_BUY) {
                        }
                        if (!(c5333Mmd.A02 instanceof C6006MzG)) {
                            mhf = null;
                        } else if (c5333Mmd.A08 == null) {
                            mhf = MHF.ABSENT;
                        } else {
                            mhf = MHF.PRESENT;
                        }
                        mms.A00(mhf, enumC4226MHb, enumC4239MHo, enumC4227MHc, mhw, enumC4227MHc, msgrArenaLoggingContext, num, numValueOf4, str2, str9, str10, str);
                    case 7:
                        enumC4227MHc = EnumC4227MHc.UNKNOWN;
                        if (c4845MccA07.A0K) {
                            enumC4227MHc = EIq.A02;
                        } else {
                            enumC4227MHc = EIq.A02;
                        }
                        String str11 = c5333Mmd.A0B;
                        String str12 = c5333Mmd.A09;
                        Integer numValueOf5 = Integer.valueOf(c5333Mmd.A01);
                        if (mhw == MHW.ARENA_BUY) {
                        }
                        if (!(c5333Mmd.A02 instanceof C6006MzG)) {
                            mhf = null;
                        } else if (c5333Mmd.A08 == null) {
                            mhf = MHF.ABSENT;
                        } else {
                            mhf = MHF.PRESENT;
                        }
                        mms.A00(mhf, enumC4226MHb, enumC4239MHo, enumC4227MHc, mhw, enumC4227MHc, msgrArenaLoggingContext, num, numValueOf5, str2, str11, str12, str);
                    default:
                        throw 18k.A1A();
                }
            }
            if (c4845MccA07 != null) {
                if (c4845MccA07.A0K) {
                    enumC4227MHc = EIq.A02;
                } else {
                    enumC4227MHc = EIq.A02;
                }
            }
            String str13 = c5333Mmd.A0B;
            String str14 = c5333Mmd.A09;
            Integer numValueOf6 = Integer.valueOf(c5333Mmd.A01);
            if (mhw == MHW.ARENA_BUY) {
            }
            if (!(c5333Mmd.A02 instanceof C6006MzG)) {
                mhf = null;
            } else if (c5333Mmd.A08 == null) {
                mhf = MHF.ABSENT;
            } else {
                mhf = MHF.PRESENT;
            }
            mms.A00(mhf, enumC4226MHb, enumC4239MHo, enumC4227MHc, mhw, enumC4227MHc, msgrArenaLoggingContext, num, numValueOf6, str2, str13, str14, str);
        }
    }

    public static final void A06(EnumC4239MHo enumC4239MHo, MHW mhw, C1747LDa c1747LDa, C5333Mmd c5333Mmd, String str) {
        A05(null, enumC4239MHo, mhw, c1747LDa, c5333Mmd, null, str, null);
    }

    public static final void A07(MHW mhw, EnumC4211MGe enumC4211MGe, C1747LDa c1747LDa, C5333Mmd c5333Mmd, Integer num, String str, String str2, java.util.Map map) {
        MHF mhf;
        if (c1747LDa.A09 instanceof C6004MzE) {
            MMS mms = (MMS) c1747LDa.A01.DRE();
            MsgrArenaLoggingContext msgrArenaLoggingContext = c1747LDa.A04;
            String str3 = c5333Mmd.A09;
            Integer numValueOf = Integer.valueOf(c5333Mmd.A01);
            if ((mhw != MHW.ARENA_BUY || !c5333Mmd.A08()) && (mhw != MHW.ARENA_RECEIPT || str3 == null || str3.length() == 0)) {
                numValueOf = null;
            }
            if (c5333Mmd.A02 instanceof C6006MzG) {
                mhf = c5333Mmd.A08 == null ? MHF.ABSENT : MHF.PRESENT;
            } else {
                mhf = null;
            }
            mms.A01(mhf, mhw, msgrArenaLoggingContext, enumC4211MGe, num, numValueOf, str2, str3, str, map);
        }
    }

    public static final void A08(EnumC4211MGe enumC4211MGe, C1747LDa c1747LDa, C5333Mmd c5333Mmd, Integer num, java.util.Map map) {
        if (c5333Mmd.A07 != 0Rv.A00) {
            MHW mhwA02 = A02(c5333Mmd);
            String str = c1747LDa.A0D;
            if (str != null) {
                A07(mhwA02, enumC4211MGe, c1747LDa, c5333Mmd, num, str, c5333Mmd.A0B, map);
            }
        }
    }

    public static final void A09(EnumC4211MGe enumC4211MGe, C1747LDa c1747LDa, String str, java.util.Map map) {
        Integer num = 0Rv.A00;
        C5333Mmd c5333MmdA03 = A03(c1747LDa);
        A07(A02(c5333MmdA03), enumC4211MGe, c1747LDa, c5333MmdA03, num, c1747LDa.A0C, str, map);
    }

    public static void A0A(EnumC4211MGe enumC4211MGe, C1747LDa c1747LDa, java.util.Map map, Yoq yoq) {
        A08(enumC4211MGe, c1747LDa, (C5333Mmd) yoq.getValue(), 0Rv.A00, map);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    public static final void A0B(C1747LDa c1747LDa) throws 0S4 {
        Object value;
        C5333Mmd c5333MmdA01;
        Long lValueOf;
        boolean z;
        Yoq yoq = c1747LDa.A0O;
        if (AbstractC1600L6t.A0b(yoq).A07() != null) {
            int iA01 = c1747LDa.A01();
            MDP mdp = c1747LDa.A0V;
            do {
                value = yoq.getValue();
                c5333MmdA01 = (C5333Mmd) value;
                C4845Mcc c4845MccA07 = c5333MmdA01.A07();
                if (c4845MccA07 != null && iA01 == c1747LDa.A0H.get()) {
                    C4845Mcc c4845MccA00 = C4845Mcc.A00(null, c4845MccA07, mdp, null, 1310719, true);
                    C6006MzG c6006MzG = new C6006MzG();
                    c6006MzG.A00 = c4845MccA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5333MmdA01 = C5333Mmd.A01(c5333MmdA01, c6006MzG, null, null, null, null, null, null, null, null, null, 0, 0, 8190);
                }
            } while (!yoq.AYl(value, c5333MmdA01));
            if (mdp == MDP.ALL) {
                lValueOf = null;
            } else {
                long jA08 = 002.A08() - mdp.seconds;
                if (jA08 < 0) {
                    jA08 = 0;
                }
                lValueOf = Long.valueOf(jA08);
            }
            FbUserSession fbUserSession = c1747LDa.A00;
            String str = c1747LDa.A0B;
            NNC nnc = new NNC(iA01, 5, mdp, c1747LDa);
            NOK nok = new NOK(c1747LDa, iA01, 8);
            boolean zA1U = 18m.A1U(fbUserSession, str);
            5CQ r3 = null;
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                if (0 > jLongValue || jLongValue >= 2147483648L) {
                    nok.invoke(001.A0O("Price history minimum timestamp is outside GraphQL Int range"));
                } else {
                    GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                    graphQlQueryParamSetA0Q.A06("market_id", str);
                    graphQlQueryParamSetA0Q.A05("min_timestamp", lValueOf != null ? Integer.valueOf((int) lValueOf.longValue()) : null);
                    1ck r5 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(C2337LaM.class, "ArenaFoaPriceHistoryQuery", (String) null, "fbandroid", NKJ.A00, 1297038269, zA1U ? 1 : 0, 1534787786L, 1534787786L, zA1U));
                    ((3D3) r5).A01 = 2;
                    r5.A0H(zA1U);
                    ((3D3) r5).A03 = 0L;
                    r5.A06(0L);
                    r3 = 7Bt.A0W(fbUserSession).Ank(new KGf(nok, 15), new C5649MtJ(nnc, nok, 3), r5, 1Ip.A01);
                }
            } else {
                GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
                graphQlQueryParamSetA0Q2.A06("market_id", str);
                graphQlQueryParamSetA0Q2.A05("min_timestamp", lValueOf != null ? Integer.valueOf((int) lValueOf.longValue()) : null);
                1ck r6 = 7Br.A0O(graphQlQueryParamSetA0Q2, new 1cj(C2337LaM.class, "ArenaFoaPriceHistoryQuery", (String) null, "fbandroid", NKJ.A00, 1297038269, zA1U ? 1 : 0, 1534787786L, 1534787786L, zA1U));
                ((3D3) r6).A01 = 2;
                r6.A0H(zA1U);
                ((3D3) r6).A03 = 0L;
                r6.A06(0L);
                r3 = 7Bt.A0W(fbUserSession).Ank(new KGf(nok, 15), new C5649MtJ(nnc, nok, 3), r6, 1Ip.A01);
            }
            synchronized (c1747LDa.A0A) {
                if (iA01 == c1747LDa.A0H.get()) {
                    c1747LDa.A0U = r3;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || r3 == null) {
                return;
            }
            r3.cancel();
        }
    }

    public static final void A0C(C1747LDa c1747LDa) {
        Object value;
        C6008MzI c6008MzI;
        C6010MzK c6010MzK;
        C6004MzE c6004MzE;
        Yoq yoq = c1747LDa.A0O;
        if ((AbstractC1600L6t.A0b(yoq).A03 instanceof C6011MzL) || (AbstractC1600L6t.A0b(yoq).A04 instanceof C6011MzL)) {
            return;
        }
        c1747LDa.A0N(MCI.ELIGIBILITY_CHANGED);
        Long l = null;
        c1747LDa.A07 = null;
        int iA00 = c1747LDa.A00();
        do {
            value = yoq.getValue();
            c6008MzI = C6008MzI.A00;
            c6010MzK = C6010MzK.A00;
        } while (!yoq.AYl(value, C5333Mmd.A01((C5333Mmd) value, c6008MzI, c6010MzK, c6010MzK, null, null, null, null, "", null, null, 0, 0, 7230)));
        FbUserSession fbUserSession = c1747LDa.A00;
        String str = c1747LDa.A0B;
        InterfaceC6676NQw interfaceC6676NQw = c1747LDa.A09;
        if ((interfaceC6676NQw instanceof C6004MzE) && (c6004MzE = (C6004MzE) interfaceC6676NQw) != null) {
            l = c6004MzE.A00;
        }
        AbstractC5265Mkr.A02(fbUserSession, l, str, new NOK(c1747LDa, iA00, 9), new C6620NOr(c1747LDa, iA00, 1));
    }

    public static final void A0D(C1747LDa c1747LDa) {
        String str = c1747LDa.A0D;
        if (str != null) {
            C5080Mgd c5080Mgd = c1747LDa.A03;
            if (c5080Mgd != null) {
                c5080Mgd.A01(false);
            }
            c1747LDa.A03 = null;
            MZt mZt = c1747LDa.A06;
            if (mZt != null) {
                mZt.A00(c1747LDa.A08, new CancellationException());
            }
            c1747LDa.A06 = null;
            MZt mZt2 = c1747LDa.A05;
            if (str.equals(mZt2 != null ? mZt2.A01 : null) && mZt2 != null) {
                mZt2.A00(c1747LDa.A08, new CancellationException());
            }
            c1747LDa.A0D = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public static final void A0E(C1747LDa c1747LDa) {
        boolean z;
        C5080Mgd c5080Mgd = c1747LDa.A02;
        if (c1747LDa.A0S) {
            z = A03(c1747LDa).A07 == 0Rv.A00;
        }
        c5080Mgd.A01(z);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x0029 A[PHI: r3
      0x0029: PHI (r3v3 boolean) = (r3v1 boolean), (r3v4 boolean) binds: [B:18:0x0027, B:16:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void A0F(C1747LDa c1747LDa, C5333Mmd c5333Mmd) {
        MZt mZt;
        C4845Mcc c4845MccA07;
        List list;
        String str;
        boolean z;
        if (c1747LDa.A0T) {
            return;
        }
        MHW mhwA02 = A02(c5333Mmd);
        if (mhwA02 == MHW.ARENA_MARKET_DETAIL) {
            A0D(c1747LDa);
        } else {
            MZt mZt2 = c1747LDa.A06;
            IllegalStateException illegalStateException = null;
            if ((mZt2 != null ? mZt2.A00 : null) != mhwA02) {
                C5080Mgd c5080Mgd = c1747LDa.A03;
                if (c5080Mgd != null) {
                    z = true;
                    if (c5080Mgd.A00 == null) {
                        z = false;
                        if (c5080Mgd != null) {
                            c5080Mgd.A01(false);
                        }
                    } else {
                        c5080Mgd.A01(false);
                    }
                } else {
                    z = false;
                    if (c5080Mgd != null) {
                        c5080Mgd.A01(false);
                    }
                }
                MZt mZt3 = c1747LDa.A06;
                if (mZt3 != null) {
                    mZt3.A00(c1747LDa.A08, new CancellationException());
                }
                c1747LDa.A08 = c5333Mmd;
                String strA0f = 18l.A0f();
                c1747LDa.A0D = strA0f;
                if (mhwA02 == MHW.ARENA_RECEIPT) {
                    c1747LDa.A0E = strA0f;
                }
                c1747LDa.A06 = new MZt(mhwA02, c1747LDa, strA0f);
                C5080Mgd c5080Mgd2 = new C5080Mgd(new C6553NMb(mhwA02, c1747LDa, strA0f, 12));
                c5080Mgd2.A01(z);
                c1747LDa.A03 = c5080Mgd2;
            }
            c1747LDa.A08 = c5333Mmd;
            InterfaceC6677NQx interfaceC6677NQx = c5333Mmd.A02;
            if (!(interfaceC6677NQx instanceof C6008MzI) && (mZt = c1747LDa.A06) != null) {
                if (!(interfaceC6677NQx instanceof C6007MzH) && ((mhwA02 != MHW.ARENA_RECEIPT || ((str = c5333Mmd.A09) != null && str.length() != 0)) && (c4845MccA07 = c5333Mmd.A07()) != null && (list = c4845MccA07.A0I) != null && (!(list instanceof Collection) || !list.isEmpty()))) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            illegalStateException = new IllegalStateException();
                            break;
                        }
                    } while (!csz.areEqual(((MQ7) it.next()).A06, c5333Mmd.A0B));
                } else {
                    illegalStateException = new IllegalStateException();
                    break;
                }
                mZt.A00(c5333Mmd, illegalStateException);
            }
        }
        A0E(c1747LDa);
    }

    public static final void A0G(C1747LDa c1747LDa, C5333Mmd c5333Mmd, Integer num) {
        boolean zAdd;
        Integer num2;
        String str = c5333Mmd.A09;
        if (str != null) {
            Set set = c1747LDa.A0F;
            synchronized (set) {
                zAdd = set.add(str);
            }
            if (zAdd) {
                EnumC4239MHo enumC4239MHo = EnumC4239MHo.TAKE_SKIPPED;
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    num2 = 0Rv.A1P;
                } else if (iIntValue != 1) {
                    num2 = iIntValue != 2 ? 0Rv.A00 : 0Rv.A0u;
                } else {
                    num2 = 0Rv.A0j;
                }
                MHW mhwA02 = A02(c5333Mmd);
                String str2 = c1747LDa.A0E;
                if (str2 != null) {
                    A05(null, enumC4239MHo, mhwA02, c1747LDa, c5333Mmd, num2, str2, null);
                }
            }
        }
    }

    public static final void A0H(C1747LDa c1747LDa, Integer num) {
        Object value;
        c1747LDa.A0N(MCI.DISMISSED);
        c1747LDa.A0J(num);
        Yoq yoq = c1747LDa.A0O;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5333Mmd.A01((C5333Mmd) value, null, null, null, null, 0Rv.A00, null, null, "", null, null, 0, 0, 6901)));
    }

    public static final void A0I(C1747LDa c1747LDa, Throwable th, int i) {
        AtomicReference atomicReference = c1747LDa.A0J;
        MKQ mkq = (MKQ) atomicReference.get();
        if (mkq != null && mkq.A00 == i && 1HD.A00(atomicReference, mkq, (Object) null)) {
            mkq.A01.invoke(c1747LDa.A0O.getValue(), th);
        }
    }

    private final void A0J(Integer num) {
        Yoq yoq = this.A0O;
        C5333Mmd c5333MmdA0b = AbstractC1600L6t.A0b(yoq);
        if (c5333MmdA0b.A07 == 0Rv.A00 || !(c5333MmdA0b.A03 instanceof C6012MzM)) {
            return;
        }
        InterfaceC6678NQy interfaceC6678NQy = c5333MmdA0b.A04;
        if (!(interfaceC6678NQy instanceof C6011MzL)) {
            if (interfaceC6678NQy instanceof C6012MzM) {
                return;
            }
            if (interfaceC6678NQy instanceof C6009MzJ) {
            }
            A0G(this, c5333MmdA0b, num);
        }
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.A0K.get();
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        if (!(AbstractC1600L6t.A0b(yoq).A04 instanceof C6009MzJ)) {
            return;
        }
        num = 0Rv.A0N;
        A0G(this, c5333MmdA0b, num);
    }

    public final void A0K() {
        Object value;
        C5333Mmd c5333Mmd;
        Yoq yoq = this.A0O;
        do {
            value = yoq.getValue();
            c5333Mmd = (C5333Mmd) value;
        } while (!yoq.AYl(value, C5333Mmd.A01(c5333Mmd, null, null, null, null, c5333Mmd.A03 instanceof C6012MzM ? 0Rv.A0N : 0Rv.A01, null, null, null, null, null, 0, 0, 8189)));
    }

    public final void A0L() {
        C6004MzE c6004MzE;
        int iA00 = A00();
        FbUserSession fbUserSession = this.A00;
        String str = this.A0B;
        InterfaceC6676NQw interfaceC6676NQw = this.A09;
        Long l = null;
        if ((interfaceC6676NQw instanceof C6004MzE) && (c6004MzE = (C6004MzE) interfaceC6676NQw) != null) {
            l = c6004MzE.A00;
        }
        AbstractC5265Mkr.A02(fbUserSession, l, str, new NOK(this, iA00, 10), new C6620NOr(this, iA00, 2));
    }

    public final void A0M(int i) {
        Object value;
        C5333Mmd c5333MmdA01;
        Yoq yoq = this.A0O;
        C5333Mmd c5333MmdA0b = AbstractC1600L6t.A0b(yoq);
        if (c5333MmdA0b.A07 != 0Rv.A01 || (c5333MmdA0b.A03 instanceof C6011MzL) || c5333MmdA0b.A06() < c5333MmdA0b.A06.A00) {
            return;
        }
        this.A07 = null;
        do {
            value = yoq.getValue();
            c5333MmdA01 = (C5333Mmd) value;
            int iA06 = c5333MmdA01.A06();
            C4770MbN c4770MbN = c5333MmdA01.A06;
            int i2 = c4770MbN.A00;
            if (iA06 >= i2) {
                int iA04 = 1Zw.A04(i, i2, c5333MmdA01.A06());
                if (iA04 < 0) {
                    iA04 = 0;
                }
                int i3 = c4770MbN.A00;
                int i4 = (iA04 / i3) * i3;
                c5333MmdA01 = C5333Mmd.A01(c5333MmdA01, null, null, null, null, null, null, null, null, null, c5333MmdA01.A0A != null ? String.valueOf(i4) : null, i4, 0, 6127);
            }
        } while (!yoq.AYl(value, c5333MmdA01));
    }

    public final void A0N(MCI mci) {
        Object value;
        C5333Mmd c5333MmdA01;
        Yoq yoq = this.A0O;
        if (AbstractC1600L6t.A0b(yoq).A03 instanceof C6011MzL) {
            return;
        }
        Function1 function1 = (Function1) this.A0I.getAndSet(null);
        if (function1 != null) {
            function1.invoke(mci);
        }
        5Jf r0 = this.A0L;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0L = null;
        do {
            value = yoq.getValue();
            c5333MmdA01 = (C5333Mmd) value;
            if (c5333MmdA01.A07 == 0Rv.A0C) {
                c5333MmdA01 = C5333Mmd.A01(c5333MmdA01, null, null, null, null, 0Rv.A01, null, null, null, null, null, 0, 0, 7165);
            }
        } while (!yoq.AYl(value, c5333MmdA01));
    }

    public final void A0O(Integer num) {
        Yoq yoq = this.A0O;
        if (AbstractC1600L6t.A0b(yoq).A04 instanceof C6011MzL) {
            return;
        }
        InterfaceC6678NQy interfaceC6678NQy = AbstractC1600L6t.A0b(yoq).A03;
        if (interfaceC6678NQy.equals(C6012MzM.A00)) {
            this.A0M.G1D(C5094Mgu.A00);
        } else if (interfaceC6678NQy.equals(C6011MzL.A00)) {
            this.A0W = true;
        }
        A0H(this, num);
    }

    public void onCleared() {
        fum fumVar;
        A0N(MCI.DISMISSED);
        A0J(0Rv.A0C);
        this.A0G.incrementAndGet();
        A01();
        MKQ mkq = (MKQ) this.A0J.getAndSet(null);
        if (mkq == null || (fumVar = mkq.A01) == null) {
            return;
        }
        fumVar.invoke(this.A0O.getValue(), new CancellationException());
    }
}
