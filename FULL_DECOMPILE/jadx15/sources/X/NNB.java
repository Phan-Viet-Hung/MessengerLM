package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewOutlineProvider;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNB extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNB(int i, long j, Object obj, Object obj2) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        boolean z;
        switch (this.$t) {
            case 0:
                String str = (String) obj;
                csz.A0q(str, 0);
                Context context = (Context) this.A01;
                C5982Myj c5982Myj = (C5982Myj) this.A02;
                FragmentActivity fragmentActivityRequireActivity = c5982Myj.A01.requireActivity();
                FbUserSession fbUserSession = c5982Myj.A00;
                String strValueOf = String.valueOf(this.A00);
                ThreadKey threadKey = c5982Myj.A02;
                boolean zA1I = threadKey.A1I();
                MUO.A00(context, fragmentActivityRequireActivity, new N51(3), new M9G(fbUserSession, null, new C5175MiF(4Sn.A00(threadKey), MCN.ADMIN_TEXT_CTA, new C5164Mi3(0.0f, 1983, true, false), strValueOf, null, null, str, null, 514683, false, false, zA1I)));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                C2472Lcg c2472Lcg = (C2472Lcg) obj;
                csz.A0n(c2472Lcg);
                C5280Ml7 c5280Ml7 = (C5280Ml7) this.A02;
                AtomicLong atomicLong = C5280Ml7.A04;
                5Bo r5 = (5Bo) c5280Ml7.A02.A02.get();
                if (r5 == null) {
                    r5 = 5Bo.A06;
                }
                long j = r5.A00;
                if (j == this.A00) {
                    5db r4 = c5280Ml7.A01;
                    LinkedHashMap linkedHashMapA0B = 4NS.A0B(c2472Lcg.A01, r5.A05);
                    r4.A00(5Bo.A00(r5.A01, c2472Lcg.A00, r5.A03, linkedHashMapA0B, r5.A04, j));
                }
                ANR.A1M(this.A01, c2472Lcg);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(obj, 0);
                2Gk r6 = (2Gk) this.A01;
                long j2 = this.A00;
                C3157LoX c3157LoX = (C3157LoX) this.A02;
                20X r3 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                Drawable drawableA0F = 2ZT.A0F(r6, 2132542425);
                long jA0I = 2J6.A0I();
                Fv4.A0v(drawableA0F, 2H1.A0Z(Fv5.A0U(2H1.A0E(r3, jA0I), 7), 1S9.A06(j2), 1S9.A06(1S9.A04(2J6.A0d(1), -1))), arrayListA0z);
                String str2 = c3157LoX.A03;
                MGV mgv = MGV.A03;
                arrayListA0z.add(new C3489Ltt(null, null, 20Y.A05(AbstractC1602L6v.A0w(r6, 2J6.A0G()), 20Y.A0d(AbstractC5346Mmq.A0H(r6, 2H1.A0m(r3, 1S9.A06(jA0I), Fv5.A0l()), MGY.A3u, null), true)), 1QN.A01, null, 1RT.A03, MGY.A2e, mgv, GqK.A00, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 3:
                65P r0 = (65P) obj;
                2JS r10 = Fv3.A0r(r0, 0);
                2JR r9 = 2JR.A03;
                C3319Lr9 c3319Lr9 = (C3319Lr9) this.A02;
                long j3 = this.A00;
                Object obj2 = this.A01;
                20X r7 = 1Rt.A02;
                ArrayList arrayListA0z2 = 001.A0z();
                for (AbstractC4666MYo abstractC4666MYo : c3319Lr9.A00) {
                    arrayListA0z2.add(C3319Lr9.A03(r0, abstractC4666MYo, c3319Lr9, C6570NMs.A00(abstractC4666MYo, obj2, 37), j3));
                }
                return Fv5.A0e(r7, r10, r9, arrayListA0z2);
            case 4:
                65P r1 = (65P) obj;
                20X r8 = Fv3.A0S(r1, 0);
                1Rt r45 = 2H1.A0R(r8, 1S9.A06(this.A00));
                List list = (List) this.A01;
                C3550Lut c3550Lut = (C3550Lut) this.A02;
                ArrayList arrayListA0z3 = 001.A0z();
                int i = 0;
                for (Object obj3 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4395MNw c4395MNw = (C4395MNw) obj3;
                    ViewOutlineProvider viewOutlineProvider = C3550Lut.A08;
                    String strA0I = 2ZT.A0I(r1, MUB.A00(c4395MNw.A00));
                    1Rt r34 = 2Jv.A0A(2H1.A0s(r8, AbstractC5346Mmq.A0K(r1, MGX.A1p), AbstractC5346Mmq.A0K(r1, i == 0 ? MGX.A1m : MGX.A1o), AbstractC5346Mmq.A0K(r1, MGX.A1n)), true);
                    ArrayList arrayListA0z4 = 001.A0z();
                    arrayListA0z4.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A0g, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    arrayListA0z3.add(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    for (1xS r2 : c4395MNw.A01) {
                        arrayListA0z3.add(C3550Lut.A03(r1, c3550Lut, (C4825McH) r2.A01, r2.A00));
                    }
                    i = i2;
                }
                return new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            default:
                1Rt r11 = 2H1.A0j(Fv3.A0S(obj, 0), 1S9.A06(C3261LqD.A02), 1S9.A06(this.A00));
                C4763MbF c4763MbF = (C4763MbF) this.A01;
                Object obj4 = this.A02;
                ArrayList arrayListA0z5 = 001.A0z();
                for (C4815Mc7 c4815Mc7 : c4763MbF.A01) {
                    long j4 = c4815Mc7.A00;
                    Long l = c4763MbF.A00;
                    if (l != null) {
                        z = true;
                        if (j4 != l.longValue()) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    C6568NMq c6568NMqA01 = C6568NMq.A01(c4815Mc7, obj4, 56);
                    C2822Lj8 c2822Lj8 = new C2822Lj8();
                    c2822Lj8.A00 = c4815Mc7;
                    c2822Lj8.A02 = z;
                    c2822Lj8.A01 = c6568NMqA01;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z5.add(c2822Lj8);
                }
                return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
        }
    }
}
