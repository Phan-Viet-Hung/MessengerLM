package X;

import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHZ extends Vuz implements fum {
    public final int $t = 1;
    public double A00;
    public int A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHZ(LDP ldp, 5Bx r3, double d) {
        super(2, r3);
        this.A03 = ldp;
        this.A00 = d;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        if (this.$t != 0) {
            NHZ nhz = new NHZ((LDP) this.A03, r6, this.A00);
            nhz.A02 = obj;
            return nhz;
        }
        NHZ nhz2 = new NHZ((TaH) this.A02, (0V3) this.A03, r6);
        nhz2.A00 = ((Number) obj).doubleValue();
        return nhz2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        5Bx r1;
        if (this.$t != 0) {
            r1 = 18k.A1C(obj2, obj, this);
        } else {
            r1 = create(Double.valueOf(((Number) obj).doubleValue()), (5Bx) obj2);
        }
        return ((NHZ) r1).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object value;
        C2512LdN c2512LdN;
        Object value2;
        C2359Lai c2359Lai;
        if (this.$t == 0) {
            double d = this.A00;
            1HI r5 = 1HI.A02;
            if (this.A01 != 0) {
                04M.A01(obj);
                return obj;
            }
            04M.A01(obj);
            MobiClawE2EESemanticSearchBackendImpl mobiClawE2EESemanticSearchBackendImpl = (MobiClawE2EESemanticSearchBackendImpl) ((0V3) this.A03).getValue();
            if (mobiClawE2EESemanticSearchBackendImpl == null) {
                throw 001.A0P();
            }
            TaH taH = (TaH) this.A02;
            this.A00 = d;
            this.A01 = 1;
            Object objA03 = mobiClawE2EESemanticSearchBackendImpl.A03(taH, this, d);
            return objA03 == r5 ? r5 : objA03;
        }
        1xS r1 = (1xS) this.A02;
        if (this.A01 != 0) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        int i = r1.A00;
        C2467Lcb c2467Lcb = (C2467Lcb) r1.A01;
        LDP ldp = (LDP) this.A03;
        Yoq yoq = ldp.A0K;
        do {
            value = yoq.getValue();
            c2512LdN = (C2512LdN) value;
        } while (!yoq.AYl(value, new C2512LdN(null, c2467Lcb.A02, c2512LdN.A01, c2512LdN.A04, i + 1, c2512LdN.A05, c2512LdN.A06)));
        Long l = c2467Lcb.A00;
        if (l != null) {
            double d2 = this.A00;
            long jLongValue = l.longValue();
            LDP.A0S.put(Double.valueOf(d2), l);
            Yoq yoq2 = ldp.A0J;
            do {
                value2 = yoq2.getValue();
                c2359Lai = new C2359Lai();
                c2359Lai.A00 = jLongValue;
            } while (!AbstractC1600L6t.A1a(value2, c2359Lai, yoq2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHZ(TaH taH, 0V3 r3, 5Bx r4) {
        super(2, r4);
        this.A02 = taH;
        this.A03 = r3;
    }
}
