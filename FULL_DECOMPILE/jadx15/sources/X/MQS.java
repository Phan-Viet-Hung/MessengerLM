package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MQS {
    public CallerContext A00;
    public NTM A01;
    public C5172MiB A02;
    public MK0 A03;
    public C4280MJd A04;
    public AtomicReference A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public final synchronized C5172MiB A05() {
        return this.A02;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public String A06(Context context) throws 0S4, 0Up {
        int i;
        LHp lHp = (LHp) this;
        csz.A0q(context, 0);
        if (lHp.A08 != 0Rv.A01 || lHp.A07 == 0Rv.A0C) {
            int iIntValue = lHp.A07.intValue();
            if (iIntValue == 0 || iIntValue == 1) {
                i = 2132021011;
            } else {
                if (iIntValue != 2) {
                    throw 18k.A1A();
                }
                i = 2132021010;
            }
        } else {
            int iA00 = lHp.A05().A00();
            if (iA00 != 0) {
                String strA0i = 4HX.A0i(context.getResources(), iA00, 2131886152);
                csz.A0p(strA0i);
                return strA0i;
            }
            i = 2132021013;
        }
        return context.getString(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public String A07(Context context, int i) throws 0Up {
        int i2;
        LHp lHp = (LHp) this;
        csz.A0q(context, 0);
        if (lHp.A08 != 0Rv.A01) {
            int iIntValue = lHp.A07.intValue();
            if (iIntValue == 0 || iIntValue == 1) {
                return lHp.A06(context);
            }
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            i2 = 2132021011;
        } else {
            if (i != 0) {
                String strA0i = 4HX.A0i(context.getResources(), i, 2131886152);
                csz.A0p(strA0i);
                return strA0i;
            }
            i2 = 2132021013;
        }
        return context.getString(i2);
    }

    public void A08() {
        C4280MJd c4280MJd = this.A04;
        if (c4280MJd != null) {
            c4280MJd.A00.A0B(C3763LyM.class, "FDSMultiSelectPatternRootComponent", 302713929).A00(new iNc());
        }
    }

    public void A09() {
        this.A05.set(null);
        this.A04 = null;
        C5016MfP c5016MfP = ((LHp) this).A06;
        if (c5016MfP != null) {
            LHp lHp = c5016MfP.A00;
            if (lHp.A0L) {
                return;
            }
            FbUserSession fbUserSession = lHp.A05;
            if (fbUserSession == null) {
                18k.A1I();
            } else {
                EnumC4218MGt enumC4218MGt = EnumC4218MGt.CFL_EDIT;
                String str = lHp.A0C;
                if (str != null) {
                    8kF.A00(2Or.A02(1Nf.A00(fbUserSession)), new NON(enumC4218MGt, lHp.A03, str, 3));
                    return;
                }
                csz.A0x("sessionId");
            }
            throw 0S4.createAndThrow();
        }
    }

    public synchronized void A0A() {
        1Ip r8;
        SettableFuture settableFutureA01;
        SCW scw;
        NTM ntm = this.A01;
        if (ntm == null) {
            A09();
        } else {
            A0B(false);
            if (this.A02.A03() || this.A06) {
                Context contextAaF = ntm.AaF();
                C5172MiB c5172MiB = this.A02;
                MXW mxw = new MXW(ntm, this);
                LHp lHp = (LHp) this;
                csz.A0q(c5172MiB, 1);
                FbUserSession fbUserSession = lHp.A05;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    EnumC4218MGt enumC4218MGt = EnumC4218MGt.CFL_EDIT;
                    3X9 r10 = lHp.A03;
                    String str = lHp.A0C;
                    if (str == null) {
                        csz.A0x("sessionId");
                    } else {
                        8kF.A00(2Or.A02(1Nf.A00(fbUserSession)), new NNZ(enumC4218MGt, r10, lHp.A04, Integer.valueOf(c5172MiB.A00()), Integer.valueOf(c5172MiB.A00()), str, 0));
                        String str2 = lHp.A0A;
                        ArrayList arrayListA02 = c5172MiB.A02();
                        if (str2 == null) {
                            ArrayList arrayListA0z = 001.A0z();
                            Iterator it = arrayListA02.iterator();
                            while (it.hasNext()) {
                                C4716MaT.A00(arrayListA0z, it);
                            }
                            QZ5 qz5 = new QZ5(78);
                            qz5.A0F("audience_type", "CLOSE_FRIENDS");
                            qz5.A0J("", QJC.A00(67));
                            qz5.A0J("", QJC.A00(66));
                            qz5.A0G("members", arrayListA0z);
                            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                            graphQlQueryParamSetA0Q.A01(qz5, "data");
                            1dx r7 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(gBh.class, "CloseFriendsCreateAudience", (String) null, "data", "fbandroid", NJP.A00, -1714201678, 32, 2710035071L, 2710035071L, false));
                            FbUserSession fbUserSession2 = lHp.A05;
                            if (fbUserSession2 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                String strA0A = ((2HS) 1DJ.A06(fbUserSession2, 65621)).A0A();
                                if (strA0A != null && strA0A.length() != 0) {
                                    r7.A09(18j.A00(629), strA0A);
                                }
                                FbUserSession fbUserSession3 = lHp.A05;
                                if (fbUserSession3 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    5tF r3 = (5tF) 1DJ.A06(fbUserSession3, 65620);
                                    r8 = 1Ip.A01;
                                    settableFutureA01 = 34p.A01(r3, r7, r8);
                                    scw = new SCW(0, new huc(58), mxw, contextAaF, lHp, true);
                                    1JE.A0G(scw, settableFutureA01, r8);
                                }
                            }
                        } else {
                            ArrayList arrayListA0z2 = 001.A0z();
                            Iterator it2 = arrayListA02.iterator();
                            while (it2.hasNext()) {
                                C4716MaT.A00(arrayListA0z2, it2);
                            }
                            Set setA1Z = QJb.A1Z(arrayListA0z2);
                            Set set = lHp.A0D;
                            Set setA02 = 1F8.A02(setA1Z, set);
                            Set setA03 = 1F8.A02(set, setA1Z);
                            if (setA02.isEmpty() && setA03.isEmpty()) {
                                lHp.A0L = true;
                                if (lHp.A08 == 0Rv.A01) {
                                    AbstractC1838LHq.A04(mxw, lHp);
                                } else {
                                    mxw.A01.A09();
                                    mxw.A00.AqW();
                                }
                            } else {
                                QZ5 qz6 = new QZ5(80);
                                qz6.A0J(str2, "audience_id");
                                List listA1O = QJb.A1O(setA02);
                                String strA00 = QJC.A00(195);
                                csz.A0n(listA1O);
                                qz6.A0G(strA00, listA1O);
                                List listA1O2 = QJb.A1O(setA03);
                                String strA01 = QJC.A00(139);
                                csz.A0n(listA1O2);
                                qz6.A0G(strA01, listA1O2);
                                String str3 = lHp.A09;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                qz6.A0J(str3, QJC.A00(66));
                                String str4 = lHp.A0B;
                                qz6.A0J(str4 != null ? str4 : "", QJC.A00(67));
                                FbUserSession fbUserSession4 = lHp.A05;
                                if (fbUserSession4 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    5tF r4 = (5tF) 1DJ.A06(fbUserSession4, 65620);
                                    GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
                                    graphQlQueryParamSetA0Q2.A01(qz6, "data");
                                    1dx r5 = 1cj.A00(graphQlQueryParamSetA0Q2, new 1cl(Qeu.class, QJC.A00(247), (String) null, "data", "fbandroid", SVO.A00, -477475391, 32, 2822318726L, 2822318726L, false));
                                    r8 = 1Ip.A01;
                                    settableFutureA01 = 34p.A01(r4, r5, r8);
                                    scw = new SCW(0, new QJQ(5), mxw, contextAaF, lHp, false);
                                    1JE.A0G(scw, settableFutureA01, r8);
                                }
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            }
            A09();
            ntm.finish();
        }
    }

    public final void A0B(boolean z) {
        this.A07 = z;
        C4280MJd c4280MJd = this.A04;
        if (c4280MJd != null) {
            1PS r3 = c4280MJd.A00;
            if (r3.A01 != null) {
                r3.A0R(new 2of(ANR.A1b(z), 5), C3763LyM.class, "updateState:FDSMultiSelectPatternRootComponent.onImplementationStateUpdate");
            }
        }
    }

    public abstract C1811LGd A0C(1PS r1);

    public synchronized void A0D(C5172MiB c5172MiB) {
        this.A02 = c5172MiB;
    }
}
