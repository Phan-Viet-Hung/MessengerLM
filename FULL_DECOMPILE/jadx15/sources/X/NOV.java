package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOV extends Vuw implements Function1 {
    public final int $t;
    public final float A00;
    public final float A01;
    public final int A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOV(2Qp r2, ON5 on5, OGt oGt, float f, int i) {
        super(1);
        this.$t = 0;
        this.A04 = oGt;
        this.A03 = r2;
        this.A01 = 157.0f;
        this.A00 = f;
        this.A05 = on5;
        this.A02 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        int i;
        fd5 fdc;
        switch (this.$t) {
            case 0:
                2J3 r0 = (2J3) obj;
                csz.A0q(r0, 0);
                8f2 r2 = 8f0.A05(r0.A00);
                OGt oGt = (OGt) this.A04;
                r2.A27(8f3.A03(09E.A04(oGt.A02), (java.util.Map) null));
                r2.A26((2Qp) this.A03);
                r2.A28(ON5.A04);
                float f = this.A01;
                r2.A0f(f);
                float f2 = this.A00;
                r2.A0S(f2);
                r2.A0B();
                8f0 r1 = r2.A00;
                csz.A0a(r1);
                List list = r0.A01;
                Fv4.A1E(r1, r0, (String) null, list);
                if (oGt.A03) {
                    2JS r16 = 2JS.A04;
                    2JR r17 = 2JR.A03;
                    1Rt r12 = Fv6.A0J(Fv5.A0P(1Rt.A02, f), f2);
                    ON5 on5 = (ON5) this.A05;
                    ArrayList arrayListA0z = 001.A0z();
                    arrayListA0z.add(Fv6.A0k(1i4.A5O, 1zw.A07, (1Rt) null, 2HT.A04, on5.A02));
                    Fv4.A1E(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z, false), r0, (String) null, list);
                }
                UserKey userKey = oGt.A00;
                if (userKey != null) {
                    ON5 on6 = (ON5) this.A05;
                    int i2 = this.A02;
                    2JS r37 = 2JS.A07;
                    2JR r38 = 2JR.A05;
                    20X r5 = 1Rt.A02;
                    1Rt r33 = 2H1.A0W(Fv6.A0J(Fv5.A0P(r5, f), f2), Fv5.A0l());
                    ArrayList arrayListA0z2 = 001.A0z();
                    MigColorScheme migColorScheme = on6.A02;
                    FbUserSession fbUserSession = on6.A00;
                    2sW r18 = 2sV.A04;
                    1Rt r14 = 20Y.A0S(r5, 0SF.A0V("ip_v2_shared_media_avatar_", i2));
                    2qm r19 = 2qm.A09;
                    arrayListA0z2.add(new 3HB(fbUserSession, (5nA) null, r14, (5bq) null, r18, (2sZ) null, r19, r19, 2sY.A05, migColorScheme, userKey, (PicSquare) null, (5WY) null, (Long) null, (String) null, "ImmersiveProfileV2SharedMediaSection", (int[]) null, 0, false, false, false));
                    Fv4.A1E(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r37, r38, (5tT) null, (String) null, arrayListA0z2, false), r0, (String) null, list);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                float fFloatValue = (((Number) obj).floatValue() - this.A00) - this.A01;
                2Vu r3 = (2Vu) this.A03;
                2Vu r4 = (2Vu) this.A04;
                csz.A0n(r4);
                Float fValueOf = Float.valueOf(fFloatValue + 001.A00(r4.getValue()));
                csz.A0n(r3);
                r3.A04(new C6612NOj(fValueOf, 15));
                csz.A0n(r3);
                ((C3476Ltg) this.A05).A08.invoke(Float.valueOf(1Zw.A02(((Number) r3.getValue()).floatValue() / this.A02)));
                break;
            default:
                eif eifVar = (eif) obj;
                csz.A0q(eifVar, 0);
                long jA03 = ((eif) this.A03).A03();
                long j = ecp.A01;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jA03 >> 32));
                float fA00 = ecp.A00(jA03);
                eif.A01(eifVar, new dMc(AbstractC5346Mmq.A06((65P) this.A04, MGY.A1g, null)), new dMh(jA03, Float.intBitsToFloat((int) (eifVar.A00.A00 >> 32)) / 2.0f), 3);
                int iIntValue = ((C3525LuU) this.A05).A03.intValue();
                if (iIntValue == 0 || iIntValue == 1 || iIntValue == 2) {
                    float f3 = this.A00;
                    i = this.A02;
                    float f4 = 0.866f * f3;
                    float f5 = 0.1f * f3;
                    float f6 = f4 / 2.0f;
                    float f7 = f3 / 2.0f;
                    float fSqrt = (float) Math.sqrt((f4 * f4) + (f7 * f7));
                    fdc = new fdC((fIntBitsToFloat - f6) + f5, fA00 - f7, f3 * 0.15f, f4 / fSqrt, f7 / fSqrt, fIntBitsToFloat + f6 + f5, fA00, fA00 + f7);
                } else {
                    if (iIntValue != 3) {
                        throw 18k.A1A();
                    }
                    float f8 = this.A00;
                    float f9 = this.A01;
                    i = this.A02;
                    float f10 = f8 * 0.35f;
                    eif.A00(eifVar, new dMc(i), eAj.A00(f10, -45.0f, 225.0f, jA03), f9, 1);
                    float f11 = f10 * 0.707f;
                    float f12 = fIntBitsToFloat + f11;
                    float f13 = fA00 - f11;
                    float f14 = 0.25f * f8;
                    float f15 = 0.5f * f14;
                    fdc = new fd5(f12, f14 * 0.42f, f13, f12 - f15, f13 - f15, 1);
                }
                eif.A01(eifVar, new dMc(i), eAh.A00(fdc), 3);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOV(Object obj, Object obj2, Object obj3, float f, float f2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A03 = obj2;
        this.A04 = obj;
        this.A05 = obj3;
        this.A00 = f;
        this.A02 = i;
        this.A01 = f2;
    }
}
