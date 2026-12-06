package com.facebook.messaging.threadview.summary.repository;

import X.001;
import X.04M;
import X.0MK;
import X.0Up;
import X.0V3;
import X.18k;
import X.1G5;
import X.1HI;
import X.1wG;
import X.1wR;
import X.1xf;
import X.39e;
import X.4HW;
import X.4SI;
import X.4uo;
import X.5Bx;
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
import X.MJA;
import X.NGV;
import X.NI5;
import X.NI9;
import X.NIB;
import X.NIC;
import X.NII;
import X.QJa;
import X.UKu;
import X.YPH;
import X.YQl;
import X.csz;
import X.fvC;
import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiThreadSummaryRepository {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final Throwable A00(MJA mja) throws 0Up {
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

    /* JADX WARN: Code duplicated, block: B:35:0x0163  */
    public final Object A01(5Bx r22, int i, long j) {
        NGV ngv;
        4SI r13;
        String string;
        Object objBuz;
        6Ca r4;
        long j2 = j;
        if (r22 instanceof NGV) {
            ngv = (NGV) r22;
            if (ngv.$t == 1) {
                int i2 = ngv.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ngv.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    ngv = new NGV(this, r22, 1);
                }
            } else {
                ngv = new NGV(this, r22, 1);
            }
        } else {
            ngv = new NGV(this, r22, 1);
        }
        Object objA03 = ngv.A06;
        1HI r1 = 1HI.A02;
        int i3 = ngv.A01;
        if (i3 == 0) {
            04M.A01(objA03);
            r13 = BFT.A00;
            String str = this.A02.A02;
            String strA10 = 4HW.A10(this.A06);
            StringBuilder sbA0u = 001.A0u(str);
            sbA0u.append("-");
            sbA0u.append(strA10);
            sbA0u.append("-");
            sbA0u.append(j2);
            string = sbA0u.toString();
            if (r13 != null && (objBuz = r13.Buz(string)) != null) {
                C5235MkF.A01(this.A08, "is_cached", "true");
                return new 39e(objBuz);
            }
            if (j > 0) {
                MetaAiThreadSummaryDatabaseHelper metaAiThreadSummaryDatabaseHelper = (MetaAiThreadSummaryDatabaseHelper) this.A0B.getValue();
                ngv.A03 = r13;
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
            r13 = (4SI) ngv.A03;
            04M.A01(objA03);
        }
        if (18k.A1Y(AbstractC1600L6t.A0U(this.A04), 72339459859417416L)) {
            1xf r8 = new 1xf();
            r4 = AbstractC1604L6x.A0P(new NII(this, r8, null, 1), new fvC(AbstractC1601L6u.A0g(NIB.A02(this, null, 51), AbstractC1604L6x.A0Q(18k.A1Y(AbstractC1600L6t.A0U(this.A04), 72339459860990292L) ? 1wG.A00(new NI5(this, objA03, r8, (5Bx) null, 2, j2), new 1wR(new NIC(this, null, 21)), 1wG.A00) : 1wG.A00(new NI9(r8, objA03, this, (5Bx) null, 11), new 1wR(new NIC(this, null, 22)), 1wG.A00), this, 49)), 72));
        } else {
            FbUserSession fbUserSession = this.A02;
            ThreadKey threadKey = this.A06;
            String str2 = this.A0A;
            String str3 = this.A09;
            csz.A0n(fbUserSession);
            7Bs.A17(1, threadKey, str2, str3);
            csz.A0a(PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker"));
            this.A07.A00();
            r4 = new 1wR(new YPH(0, (5Bx) null));
        }
        1G5 r3 = 7Br.A1D();
        return AbstractC1604L6x.A0P(new YQl(r13, string, (5Bx) null, r3, 1), AbstractC1601L6u.A0g(new NIB((5Bx) null, r3, 52), r4));
    }
}
