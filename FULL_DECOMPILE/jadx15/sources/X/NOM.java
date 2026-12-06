package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.text.SpannableString;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.NoteTypeEnum;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOM extends Vuw implements Function1 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOM(2IP r2, NoteTypeEnum noteTypeEnum) {
        super(1);
        this.$t = 3;
        this.A00 = 76.0f;
        this.A02 = noteTypeEnum;
        this.A01 = r2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0100  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Number number;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimatorOfFloat;
        boolean z;
        switch (this.$t) {
            case 0:
                1PM r1 = (1PM) obj;
                csz.A0n(r1);
                float f = r1.A00;
                float f2 = this.A00;
                if (f >= f2) {
                    z = r1.A01 >= f2;
                }
                AbstractC1601L6u.A1Q((2np) this.A02, z);
                2Vu r2 = (2Vu) this.A01;
                if (z != 4HX.A1X(r2)) {
                    NOI.A00(r2, 4, z);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                2np r7 = (2np) this.A01;
                1PX r3 = (1PX) this.A02;
                Dhj.A14(r7);
                r7.A00();
                Fv4.A1G(r3, 0.0f);
                float f3 = this.A00;
                C4611MWk c4611MWk = new C4611MWk(r3);
                WCR wcr = Rrm.A01;
                if (ValueAnimator.areAnimatorsEnabled()) {
                    YA5 ya5 = new YA5();
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    Fv7.A15(valueAnimatorOfFloat, 800L);
                    valueAnimatorOfFloat.setRepeatCount(-1);
                    valueAnimatorOfFloat.setRepeatMode(2);
                    valueAnimatorOfFloat.addUpdateListener(new RsX(c4611MWk, ya5, f3, 2));
                    0Hq.A00(valueAnimatorOfFloat);
                } else {
                    valueAnimatorOfFloat = null;
                }
                r7.A03(valueAnimatorOfFloat);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                float fA02 = 18k.A02(obj);
                View view = (View) this.A01;
                if (view != null) {
                    Animator animator = ((Rrt) this.A02).A01;
                    Object animatedValue = null;
                    if ((animator instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) animator) != null) {
                        animatedValue = valueAnimator.getAnimatedValue();
                    }
                    view.setTranslationY(((!(animatedValue instanceof Float) || (number = (Number) animatedValue) == null) ? 0.0f : number.floatValue()) + (((fA02 - 1.0f) / 0.15999997f) * this.A00));
                }
                break;
            case 3:
                1Rz r4 = (1Rz) obj;
                20X r8 = Fv3.A0S(r4, 0);
                1Rt r24 = 2H1.A0d(20Y.A0c(2H1.A0A(r8, Fv3.A03(this.A00)), true), 1S9.A06(2J6.A0F()), Fv5.A0u());
                NoteTypeEnum noteTypeEnum = (NoteTypeEnum) this.A02;
                1Jx r6 = (1Jx) this.A01;
                ArrayList arrayListA0z = 001.A0z();
                if (NoteTypeEnum.A01(noteTypeEnum)) {
                    arrayListA0z.add(new 1Ro(r6, r8, (9B0) null, (XLx) null, (Integer) null, (fum) null, (Function3) null, 1, 2J6.A0E(), 9221401712017801216L, false, false, true, false, true, true));
                } else if (r6 != null) {
                    arrayListA0z.add(r6);
                }
                r4.A00(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                break;
            case 4:
                FtW ftW = (FtW) obj;
                csz.A0n(ftW);
                XXj xXj = XXj.A02;
                ftW.Fdw(XEU.A0T, new XXj(new FL4(0.0f, 1.0f), this.A00));
                XgV.A0A(ftW, C6615NOm.A04(this.A01, this.A02, 32));
                break;
            case 5:
                eif eifVar = (eif) obj;
                csz.A0n(eifVar);
                eif.A02(eifVar, eEC.A00, new FeQ(this.A01, eifVar, this.A02, this.A00, 1));
                break;
            default:
                2J3 r5 = (2J3) obj;
                2JS r36 = Fv3.A0r(r5, 0);
                20X r9 = 1Rt.A02;
                1Rt r32 = 20Y.A0B(2Jv.A01(2H1.A0m(2H1.A0C(r9, AbstractC5346Mmq.A08(r5, MGW.A1Z)), AbstractC5346Mmq.A0K(r5, MGX.A1c), AbstractC5346Mmq.A0K(r5, MGX.A1Y))));
                C2819Lj5 c2819Lj5 = (C2819Lj5) this.A02;
                SpannableString spannableString = (SpannableString) this.A01;
                ArrayList arrayListA0z2 = 001.A0z();
                MGV mgv = MGV.A1G;
                MGY mgy = MGY.A2d;
                String str = c2819Lj5.A02;
                1QN r13 = 1QN.A01;
                1RT r15 = 1RT.A03;
                GqK gqK = GqK.A00;
                arrayListA0z2.add(new C3489Ltt(null, null, null, r13, null, r15, mgy, mgv, gqK, spannableString, null, null, null, null, str, 0, 0, 0, false, false, false, false));
                arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0N(r9, AbstractC5346Mmq.A0K(r5, MGX.A1X)), 1QN.A07, null, r15, MGY.A2p, MGV.A13, gqK, 2ZT.A0I(r5, 2132038750), null, null, null, null, c2819Lj5.A02, 0, 0, 0, false, false, false, false));
                r5.A00(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, r36, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), (String) null, 1);
                float f4 = this.A00;
                if (f4 > 0.0f) {
                    r5.A00(new 2IP(2Jv.A03(AbstractC5346Mmq.A0H(r5, Fv8.A0V(2H1.A03(2H1.A08(r9, f4 * 100.0f), 100.0f), ANS.A07()), MGY.A1w, c2819Lj5.A02)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), (String) null, 0);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOM(Object obj, Object obj2, float f, int i) {
        super(1);
        this.$t = i;
        this.A00 = f;
        this.A02 = obj2;
        this.A01 = obj;
    }
}
