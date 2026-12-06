package com.facebook.messaging.threadview.summary.repository;

import X.001;
import X.04M;
import X.0MK;
import X.0Rv;
import X.0Up;
import X.0V3;
import X.18k;
import X.1EX;
import X.1Eu;
import X.1F2;
import X.1G5;
import X.1G9;
import X.1HI;
import X.1tR;
import X.1wG;
import X.1wP;
import X.1wR;
import X.1xf;
import X.39e;
import X.4HW;
import X.4SI;
import X.4uo;
import X.5Bx;
import X.5Jf;
import X.5xu;
import X.6Ca;
import X.7Br;
import X.7Bs;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1604L6x;
import X.BFT;
import X.C4016M8n;
import X.C4017M8o;
import X.C5235MkF;
import X.Fuj;
import X.MJA;
import X.MZ5;
import X.NGV;
import X.NHb;
import X.NHg;
import X.NI5;
import X.NI9;
import X.NIB;
import X.NIC;
import X.NII;
import X.NIL;
import X.QJa;
import X.RfU;
import X.Scg;
import X.UKu;
import X.YPH;
import X.YQl;
import X.cA3;
import X.csz;
import X.fvC;
import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiThreadSummarySingletonRepository {
    public static final MZ5 A0J = new MZ5();
    public static volatile MetaAiThreadSummarySingletonRepository A0K;
    public long A00;
    public Application A01;
    public FbUserSession A02;
    public 0MK A03;
    public 0MK A04;
    public 4uo A05;
    public ThreadKey A06;
    public UKu A07;
    public C5235MkF A08;
    public String A09;
    public String A0A;
    public 0V3 A0B;
    public 0V3 A0C;
    public 0V3 A0D;
    public 5Jf A0E;
    public 5Jf A0F;
    public Fuj A0G;
    public Fuj A0H;
    public 5xu A0I;

    /* JADX WARN: Code duplicated, block: B:35:0x0166  */
    public static final Object A00(MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository, 5Bx r18, int i, long j) {
        NGV ngv;
        4SI r14;
        String string;
        Object objBuz;
        6Ca r4;
        long j2 = j;
        if (r18 instanceof NGV) {
            ngv = (NGV) r18;
            if (ngv.$t == 2) {
                int i2 = ngv.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ngv.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    ngv = new NGV(metaAiThreadSummarySingletonRepository, r18, 2);
                }
            } else {
                ngv = new NGV(metaAiThreadSummarySingletonRepository, r18, 2);
            }
        } else {
            ngv = new NGV(metaAiThreadSummarySingletonRepository, r18, 2);
        }
        Object objA03 = ngv.A06;
        1HI r1 = 1HI.A02;
        int i3 = ngv.A01;
        if (i3 == 0) {
            04M.A01(objA03);
            r14 = BFT.A00;
            String str = metaAiThreadSummarySingletonRepository.A02.A02;
            String strA10 = 4HW.A10(metaAiThreadSummarySingletonRepository.A06);
            StringBuilder sbA0u = 001.A0u(str);
            sbA0u.append("-");
            sbA0u.append(strA10);
            sbA0u.append("-");
            sbA0u.append(j2);
            string = sbA0u.toString();
            if (r14 != null && (objBuz = r14.Buz(string)) != null) {
                C5235MkF.A01(metaAiThreadSummarySingletonRepository.A08, "is_cached", "true");
                return new 39e(objBuz);
            }
            if (j > 0) {
                MetaAiThreadSummaryDatabaseHelper metaAiThreadSummaryDatabaseHelper = (MetaAiThreadSummaryDatabaseHelper) metaAiThreadSummarySingletonRepository.A0B.getValue();
                ngv.A03 = r14;
                ngv.A04 = string;
                ngv.A05 = null;
                ngv.A02 = j2;
                ngv.A00 = i;
                ngv.A01 = 1;
                objA03 = metaAiThreadSummaryDatabaseHelper.A03(ngv, i, j2);
                if (objA03 == r1) {
                    return r1;
                }
            } else {
                objA03 = QJa.A00;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            j2 = ngv.A02;
            string = (String) ngv.A04;
            r14 = (4SI) ngv.A03;
            04M.A01(objA03);
        }
        if (18k.A1Y(AbstractC1600L6t.A0U(metaAiThreadSummarySingletonRepository.A04), 72339459859417416L)) {
            1xf r9 = new 1xf();
            r4 = AbstractC1604L6x.A0P(new NII(metaAiThreadSummarySingletonRepository, r9, null, 2), new fvC(AbstractC1601L6u.A0g(NIB.A02(metaAiThreadSummarySingletonRepository, null, 55), AbstractC1604L6x.A0Q(18k.A1Y(AbstractC1600L6t.A0U(metaAiThreadSummarySingletonRepository.A04), 72339459860990292L) ? 1wG.A00(new NI5(metaAiThreadSummarySingletonRepository, objA03, r9, (5Bx) null, 3, j2), new 1wR(new NIC(metaAiThreadSummarySingletonRepository, null, 23)), 1wG.A00) : 1wG.A00(new NI9(r9, objA03, metaAiThreadSummarySingletonRepository, (5Bx) null, 12), new 1wR(new NIC(metaAiThreadSummarySingletonRepository, null, 24)), 1wG.A00), metaAiThreadSummarySingletonRepository, 52)), 74));
        } else {
            FbUserSession fbUserSession = metaAiThreadSummarySingletonRepository.A02;
            ThreadKey threadKey = metaAiThreadSummarySingletonRepository.A06;
            String str2 = metaAiThreadSummarySingletonRepository.A0A;
            String str3 = metaAiThreadSummarySingletonRepository.A09;
            csz.A0n(fbUserSession);
            7Bs.A17(1, threadKey, str2, str3);
            csz.A0a(PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker"));
            metaAiThreadSummarySingletonRepository.A07.A00();
            r4 = new 1wR(new YPH(1, (5Bx) null));
        }
        1G5 r3 = 7Br.A1D();
        return AbstractC1604L6x.A0P(new YQl(r14, string, (5Bx) null, r3, 2), AbstractC1601L6u.A0g(new NIB((5Bx) null, r3, 56), r4));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final Throwable A01(MJA mja) throws 0Up {
        if (mja instanceof C4017M8o) {
            return new Throwable("GraphQL response is invalid");
        }
        if (mja instanceof C4016M8n) {
            Throwable th = ((C4016M8n) mja).A00;
            return th == null ? new Throwable("Unknown GraphQL error") : th;
        }
        if (mja == null) {
            return new Throwable("GraphQL response is null");
        }
        throw 18k.A1A();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    public final Object A02(5Bx r13, int i, long j) {
        cA3 ca3;
        5xu r3;
        1wR r1;
        int i2 = i;
        long j2 = j;
        if (r13 instanceof cA3) {
            ca3 = (cA3) r13;
            if (ca3.$t == 1) {
                int i3 = ca3.A01;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    ca3.A01 = i3 - Integer.MIN_VALUE;
                } else {
                    ca3 = new cA3(this, r13, 1);
                }
            } else {
                ca3 = new cA3(this, r13, 1);
            }
        } else {
            ca3 = new cA3(this, r13, 1);
        }
        Object obj = ca3.A04;
        1HI r2 = 1HI.A02;
        int i4 = ca3.A01;
        if (i4 == 0) {
            04M.A01(obj);
            r3 = this.A0I;
            ca3.A03 = r3;
            ca3.A02 = j;
            ca3.A00 = i;
            ca3.A01 = 1;
            if (r3.EAo(ca3) == r2) {
                return r2;
            }
        } else {
            if (i4 != 1) {
                throw 18k.A0i();
            }
            i2 = ca3.A00;
            j2 = ca3.A02;
            r3 = (5xu) ca3.A03;
            04M.A01(obj);
        }
        try {
            Fuj fuj = this.A0G;
            if (fuj != null) {
                r1 = RfU.A01(new NIL(8, (5Bx) null), fuj);
            } else {
                Integer num = 0Rv.A00;
                1tR r8 = 1wP.A02(num, Integer.MAX_VALUE, 0);
                this.A0G = r8;
                1F2 r4 = 1EX.A08();
                this.A0E = 1G9.A03(num, 1Eu.A00, new NHg(this, (5Bx) null, (Fuj) r8, i2, j2), r4);
                r1 = RfU.A01(new NIL(8, (5Bx) null), r8);
            }
            return r1;
        } finally {
            r3.G1m((Object) null);
        }
    }

    public final synchronized Scg A03(double d) {
        1wR r0;
        Fuj fuj = this.A0H;
        if (fuj == null) {
            Integer num = 0Rv.A00;
            1tR r6 = 1wP.A02(num, Integer.MAX_VALUE, 0);
            this.A0H = r6;
            1F2 r1 = 1EX.A08();
            this.A0F = 1G9.A03(num, 1Eu.A00, new NHb(this, (5Bx) null, (Fuj) r6, d), r1);
            r0 = RfU.A01(new NIL(8, (5Bx) null), r6);
        } else {
            r0 = RfU.A01(new NIL(8, (5Bx) null), fuj);
        }
        return r0;
    }
}
