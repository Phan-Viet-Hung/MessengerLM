package com.meta.metaai.shared.quota.impl;

import X.001;
import X.04M;
import X.072;
import X.18j;
import X.18k;
import X.18n;
import X.1G9;
import X.1Gc;
import X.1HI;
import X.3CN;
import X.5Bx;
import X.5Jf;
import X.5Mf;
import X.5tF;
import X.5zU;
import X.7Br;
import X.AbstractC1602L6v;
import X.AbstractC4296MJt;
import X.AbstractC4297MJu;
import X.C4401MOc;
import X.C4880MdB;
import X.C5340Mmk;
import X.C5665MtZ;
import X.C6436NGe;
import X.Fuk;
import X.N71;
import X.N73;
import X.NHo;
import X.Yoq;
import X.csz;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class BenefitQuotaFetcher {
    public long A00;
    public 5tF A01;
    public AbstractC4296MJt A02;
    public AbstractC4297MJu A03;
    public AtomicBoolean A04;
    public Function0 A05;
    public Yoq A06;
    public Fuk A07;
    public volatile long A08;
    public volatile long A09;
    public volatile C4401MOc A0A;
    public volatile 5zU A0B;
    public volatile 5Jf A0C;

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    public final Object A00(5Bx r6) {
        C6436NGe c6436NGeA00;
        if (r6 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r6;
            if (c6436NGeA00.$t == 25) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r6, 25);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r6, 25);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r6, 25);
        }
        Object obj = c6436NGeA00.A02;
        1HI r2 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            5Jf r0 = A01();
            C6436NGe.A02(c6436NGeA00);
            if (r0.E80(c6436NGeA00) == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return this.A06.getValue();
    }

    public final 5Jf A01() throws Exception {
        AbstractC4297MJu abstractC4297MJu = this.A03;
        if (C5340Mmk.A0A(abstractC4297MJu)) {
            5Jf r1 = this.A0C;
            if (r1 != null && r1.Dta()) {
                return r1;
            }
            Function0 function0 = this.A05;
            long jA06 = 18n.A06(function0);
            if (this.A09 < 0 || jA06 - this.A09 >= 1000) {
                String str = abstractC4297MJu.A00;
                String str2 = this.A02.A00;
                csz.A0n(str);
                csz.A0f(str2);
                072 r3 = 7Br.A0K(GraphQlCallInput.A02, str, 18j.A00(309));
                072.A00(r3, "TOAST", "comms_type");
                072.A00(r3, str2, "surface");
                try {
                    Object objA13 = AbstractC1602L6v.A13(C4880MdB.class);
                    csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.shared.quota.graphql.BenefitQuotaCommsQuery.BuilderForInput");
                    C5665MtZ c5665MtZ = (C5665MtZ) objA13;
                    GraphQlQueryParamSet.A00(r3, c5665MtZ.A01, "input");
                    5Mf r4 = c5665MtZ.ASe();
                    r4.setFreshCacheAgeMs(0L);
                    r4.setMaxToleratedCacheAgeMs(0L);
                    1Gc r2 = 1G9.A05(new NHo(r4, this, null, 23), this.A0B);
                    this.A0C = r2;
                    this.A09 = 18n.A06(function0);
                    return r2;
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw 001.A0Y(e);
                    }
                    throw e;
                }
            }
        } else {
            this.A06.Fpa(N73.A00);
        }
        3CN r5 = new 3CN((5Jf) null);
        r5.A0P(Unit.INSTANCE);
        return r5;
    }

    public void A02() {
        Yoq yoq = this.A06;
        if (!(yoq.getValue() instanceof N71)) {
            C4401MOc c4401MOc = this.A0A;
            N71 n71 = new N71();
            n71.A00 = c4401MOc;
            AbstractC1602L6v.A1P(yoq, n71);
        }
        A01();
    }
}
