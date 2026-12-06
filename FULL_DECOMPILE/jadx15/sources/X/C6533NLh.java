package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewOutlineProvider;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.callstab.components.NewCallBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6533NLh extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6533NLh(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, boolean z) {
        super(0);
        this.$t = i;
        this.A03 = obj3;
        this.A04 = obj6;
        this.A05 = obj7;
        this.A07 = z;
        this.A06 = obj5;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj4;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        C3550Lut jv6;
        Integer num;
        switch (this.$t) {
            case 0:
                19I r2 = (19I) this.A02;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                ((PGU) 19I.A0F(r2)).A01((Context) this.A00, (0YG) this.A01, (FbUserSession) this.A03, (ThreadKey) this.A04, new C5969MyW(), PLq.A01(NewCallBottomSheetFragment.A03((NewCallBottomSheetFragment) this.A06)), (List) this.A05, this.A07);
                return new P3I(true, (String) null);
            case TonePalette.NEUTRAL /* 1 */:
                2np r3 = (2np) this.A04;
                boolean zA1a = Fv7.A1a(r3);
                ((2np) this.A03).A02();
                r3.A02();
                C3191Lp5 c3191Lp5 = (C3191Lp5) this.A06;
                if (c3191Lp5.A0A == null && ((!c3191Lp5.A0L || zA1a) && c3191Lp5.A0N && 18m.A1b(c3191Lp5.A0E) && ((Set) this.A00).isEmpty() && ((Set) this.A01).isEmpty() && !this.A07 && !((List) this.A05).isEmpty())) {
                    c3191Lp5.A0F.invoke();
                    C6608NOf.A02((2Vu) this.A02, 64);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                jv6 = null;
                if (!AbstractC1602L6v.A1Z(this.A01)) {
                    dOq doq = (dOq) this.A06;
                    1Gc r4 = 1G9.A05(new Q0R(this.A05, this.A04, doq, this.A02, this.A00, (5Bx) null, 4, this.A07), Fv5.A17(doq.A00));
                    2np r1 = (2np) this.A03;
                    r1.A03(r4);
                    return C6569NMr.A00(r4, r1, 150);
                }
                return jv6;
            case 3:
                if (!this.A07) {
                    ((ecQ) this.A05).A02(dQ6.A00);
                }
                dwd dwdVar = (dwd) this.A00;
                if (dwdVar != null) {
                    try {
                        ((ehE) this.A04).A03(((dOq) this.A06).A02, dwdVar);
                        break;
                    } catch (Exception unused) {
                    }
                }
                2np r5 = (2np) this.A01;
                2Vu r6 = (2Vu) this.A02;
                Boolean boolA0L = 001.A0L();
                r5.A03(boolA0L);
                r6.A02(boolA0L);
                return Unit.INSTANCE;
            case 4:
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                926 r7 = (926) this.A02;
                Bmw bmw = (Bmw) this.A01;
                APE ape = (APE) this.A05;
                Byy byy = (Byy) this.A03;
                boolean z = this.A07;
                Hmn hmn = (Hmn) this.A04;
                Hmn hmn2 = (Hmn) this.A06;
                18m.A1A(fbUserSession, r7, bmw);
                jv6 = new JV6();
                ((JV6) jv6).A00 = fbUserSession;
                ((JV6) jv6).A01 = r7;
                ((JV6) jv6).A02 = bmw;
                ((JV6) jv6).A05 = ape;
                ((JV6) jv6).A06 = byy;
                ((JV6) jv6).A08 = z;
                ((JV6) jv6).A03 = hmn;
                ((JV6) jv6).A04 = hmn2;
                ArrayList arrayListA10 = 001.A10(9);
                int i = 0;
                do {
                    arrayListA10.add(new C0029KOi(jv6, i));
                    i++;
                } while (i < 9);
                ((JV6) jv6).A07 = arrayListA10;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jv6;
            case 5:
                if (((C2899LkN) this.A06).A01 == EnumC4101MBv.IN_PROGRESS) {
                    2np r8 = (2np) this.A05;
                    if (!Fv7.A1a(r8) && this.A07) {
                        2np r9 = (2np) this.A03;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
                        Object obj = this.A04;
                        valueAnimatorOfFloat.setDuration(2000L);
                        valueAnimatorOfFloat.setRepeatCount(-1);
                        AbstractC1601L6u.A1C(valueAnimatorOfFloat);
                        L7F.A01(valueAnimatorOfFloat, obj, 48);
                        r9.A03(valueAnimatorOfFloat);
                        r8.A01();
                        Animator animatorA07 = AbstractC1601L6u.A07(r9);
                        if (animatorA07 != null) {
                            0Hq.A00(animatorA07);
                        }
                    }
                }
                2np r10 = (2np) this.A02;
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                Object obj2 = this.A00;
                Object obj3 = this.A01;
                valueAnimatorOfFloat2.setDuration(350L);
                AbstractC1601L6u.A1C(valueAnimatorOfFloat2);
                valueAnimatorOfFloat2.addUpdateListener(new C5352Mmw(obj3, obj2, 7));
                r10.A03(valueAnimatorOfFloat2);
                Animator animatorA08 = AbstractC1601L6u.A07(r10);
                if (animatorA08 != null) {
                    0Hq.A00(animatorA08);
                }
                return Fv3.A0K(new C6571NMt((2np) this.A03, r10, (2np) this.A05, 148));
            default:
                boolean z2 = this.A07;
                List list = (List) this.A06;
                if (!z2) {
                    Function1 function1 = (Function1) this.A04;
                    return new C3613Lvu(1Rt.A02, (C4713MaP) this.A02, (Hq8) this.A01, (C5167Mi6) this.A03, list, (java.util.Map) this.A00, function1, (fum) this.A05);
                }
                Function1 function2 = (Function1) this.A04;
                C4713MaP c4713MaP = (C4713MaP) this.A02;
                Hq8 hq8 = (Hq8) this.A01;
                java.util.Map map = (java.util.Map) this.A00;
                fum fumVar = (fum) this.A05;
                ViewOutlineProvider viewOutlineProvider = C3550Lut.A08;
                if (c4713MaP == null || (num = c4713MaP.A00) == null) {
                    num = 0Rv.A07;
                }
                20X r0 = 1Rt.A02;
                4HX.A1Q(list, function2, map);
                jv6 = new C3550Lut();
                jv6.A04 = list;
                jv6.A06 = function2;
                jv6.A01 = c4713MaP;
                jv6.A02 = hq8;
                jv6.A03 = num;
                jv6.A05 = map;
                jv6.A07 = fumVar;
                jv6.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jv6;
        }
    }
}
