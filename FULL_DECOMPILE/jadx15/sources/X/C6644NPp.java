package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.qpl.message_search.events.SearchInConversationQuerySearchEnd;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NPp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6644NPp extends Vuw implements 1X4 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6644NPp(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(5);
        this.$t = i;
        this.A04 = obj4;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj5;
        this.A03 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0165 A[PHI: r0 r1 r3
      0x0165: PHI (r0v43 java.lang.Number) = (r0v2 java.lang.Number), (r0v49 java.lang.Number) binds: [B:41:0x0120, B:6:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0165: PHI (r1v6 X.2Vu) = (r1v1 X.2Vu), (r1v8 X.2Vu) binds: [B:41:0x0120, B:6:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0165: PHI (r3v2 int) = (r3v0 int), (r3v5 int) binds: [B:41:0x0120, B:6:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x016b  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iA00;
        2Vu r1;
        Number number;
        AoM aoM;
        switch (this.$t) {
            case 0:
                boolean zA1V = 001.A1V(obj);
                ((Number) obj3).longValue();
                HqD.A1O(obj4, obj5);
                if (zA1V) {
                    2np r0 = (2np) this.A02;
                    csz.A0n(r0);
                    if (!Fv7.A1a(r0) && !((hVW) this.A01).A0I) {
                        62i r2 = (62i) this.A00;
                        2np r3 = (2np) this.A03;
                        csz.A0n(r3);
                        int iA0C = AbstractC1602L6v.A0C(r3);
                        2np r4 = (2np) this.A04;
                        csz.A0n(r4);
                        r2.A02(iA0C, AbstractC1602L6v.A0C(r4));
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                boolean zA1V2 = 001.A1V(obj);
                ((Number) obj3).longValue();
                int iA01 = 001.A00(obj4);
                int iA02 = 001.A00(obj5);
                int i = ((AtomicInteger) this.A04).get();
                if (zA1V2 && i > 0) {
                    1KK.A00((FbUserSession) this.A00).FOQ(new SearchInConversationQuerySearchEnd(0Rv.A00, i));
                }
                if (!((AtomicBoolean) this.A01).get()) {
                    int i2 = ((AtomicInteger) this.A02).get();
                    if (i2 >= 0) {
                        iA02 = i2;
                    }
                    Q76 q76 = (Q76) this.A03;
                    if (q76 != null) {
                        q76.FGt(iA01, iA02);
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                HqD.A1O(obj, obj2);
                Dhg.A1I(obj3);
                iA00 = 001.A00(obj4);
                Dhg.A1I(obj5);
                r1 = (2Vu) this.A01;
                number = (Number) r1.getValue();
                if (iA00 >= 0) {
                    if (number == null) {
                        Number number2 = (Number) Fv3.A0w(this.A02);
                        if (number2 == null || iA00 != number2.intValue()) {
                            Integer num = C3446LtC.A0A;
                            aoM = new AoM();
                            Integer num2 = 0Rv.A00;
                            aoM.A02 = num2;
                            aoM.A00 = 0Rv.A15;
                            aoM.A01 = num;
                            aoM.A03 = num2;
                            AbstractC4953MeN.A01(aoM, "place_card");
                            C4843Mca c4843Mca = (C4843Mca) QJb.A13((List) this.A00, iA00);
                            AbstractC4953MeN.A00(aoM, c4843Mca != null ? c4843Mca.A00 : 0);
                            AbstractC5256Mki.A02(aoM, this.A03);
                            aoM.A03();
                        }
                    } else if (iA00 == number.intValue()) {
                        r1.A02((Object) null);
                    }
                    Fv3.A1R((2Vu) this.A02, iA00);
                }
                break;
            default:
                HqD.A1O(obj, obj2);
                Dhg.A1I(obj3);
                iA00 = 001.A00(obj4);
                Dhg.A1I(obj5);
                r1 = (2Vu) this.A01;
                number = (Number) r1.getValue();
                if (iA00 >= 0) {
                    if (number == null) {
                        Number number3 = (Number) Fv3.A0w(this.A02);
                        if (number3 == null || iA00 != number3.intValue()) {
                            Integer num3 = C3606Lvn.A0M;
                            aoM = new AoM();
                            Integer num4 = 0Rv.A00;
                            aoM.A02 = num4;
                            aoM.A00 = 0Rv.A15;
                            aoM.A01 = num3;
                            aoM.A03 = num4;
                            AbstractC4953MeN.A01(aoM, "place_card");
                            C4843Mca c4843Mca2 = (C4843Mca) QJb.A13((List) this.A00, iA00);
                            AbstractC4953MeN.A00(aoM, c4843Mca2 != null ? c4843Mca2.A00 : 0);
                            AbstractC5256Mki.A02(aoM, this.A03);
                            aoM.A05(((C3606Lvn) this.A04).A00);
                            aoM.A03();
                        }
                    } else if (iA00 == number.intValue()) {
                        r1.A02((Object) null);
                    }
                    Fv3.A1R((2Vu) this.A02, iA00);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
