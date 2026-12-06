package X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMH extends Vuw implements Function0 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMH(TimeInterpolator timeInterpolator, 2Vu r4) {
        super(0);
        this.$t = 9;
        this.A00 = 100L;
        this.A02 = timeInterpolator;
        this.A01 = r4;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0211  */
    public /* bridge */ /* synthetic */ Object invoke() {
        long jA06;
        int i;
        int iMakeMeasureSpec;
        Vvu vvu;
        Integer num;
        try {
            switch (this.$t) {
                case 0:
                case TonePalette.NEUTRAL /* 1 */:
                    ((fum) this.A01).invoke(Long.valueOf(this.A00), this.A02);
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    ((NTN) this.A01).EtW((UserKey) this.A02, this.A00);
                    return 001.A0M();
                case 3:
                    Fqo fqo = ((C3345LrZ) this.A02).A00;
                    return new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqo, null, (1Rt) this.A01, fqo != null ? C6206N6k.A00 : C6205N6j.A00, null, null, null, null, null, null, null, null, 150, this.A00, true, false, false);
                case 4:
                    3ba r13 = (3ba) this.A02;
                    long j = this.A00;
                    Object obj = this.A01;
                    synchronized (r13) {
                        java.util.Map map = r13.A03;
                        Long lValueOf = Long.valueOf(j);
                        Set set = (Set) map.get(lValueOf);
                        if (set != null) {
                            set.remove(obj);
                        }
                        Set set2 = (Set) map.get(lValueOf);
                        if (set2 != null && set2.isEmpty()) {
                            map.remove(lValueOf);
                        }
                    }
                    return Unit.INSTANCE;
                case 5:
                    DefaultPresenceManager.A0M((FbUserSession) this.A01, (DefaultPresenceManager) this.A02, this.A00, false);
                    return Unit.INSTANCE;
                case 6:
                    C3263LqF c3263LqF = (C3263LqF) this.A02;
                    5lx r0 = C3263LqF.A02;
                    c3263LqF.A00.postDelayed(new RunnableC6272N8z((2Vu) this.A01), this.A00);
                    return Fv3.A0K(L7G.A03(c3263LqF, 7));
                case 7:
                case 8:
                default:
                    2Gk r8 = (2Gk) this.A01;
                    long j2 = this.A00;
                    1Rt r1 = C3507LuB.A03;
                    GradientDrawable gradientDrawableA09 = Fv3.A09();
                    gradientDrawableA09.setShape(0);
                    gradientDrawableA09.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                    MGY mgy = MGY.A0Q;
                    gradientDrawableA09.setColors(new int[]{AbstractC5346Mmq.A06(r8, mgy, null), AbstractC5346Mmq.A06(r8, mgy, null), AbstractC5346Mmq.A06(r8, MGY.A0P, null), AbstractC5346Mmq.A06(r8, MGY.A0O, null)});
                    float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    AbstractC1603L6w.A1X(fArr, r8.Fzs(j2), r8.Fzs(j2), r8.Fzs(j2), r8.Fzs(j2));
                    gradientDrawableA09.setCornerRadii(fArr);
                    return gradientDrawableA09;
                case 9:
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f);
                    long j3 = this.A00;
                    TimeInterpolator timeInterpolator = (TimeInterpolator) this.A02;
                    Object obj2 = this.A01;
                    valueAnimatorOfFloat.setDuration(j3);
                    valueAnimatorOfFloat.setInterpolator(timeInterpolator);
                    valueAnimatorOfFloat.addUpdateListener(new DiJ(obj2, 6));
                    return valueAnimatorOfFloat;
                case 10:
                    return Integer.valueOf(((C3476Ltg) this.A02).A0B.size() * ((2Gk) this.A01).Fzs(this.A00));
                case 11:
                    2Gk r11 = (2Gk) this.A01;
                    1PS r10 = r11.A0D;
                    C3471Ltb c3471Ltb = (C3471Ltb) this.A02;
                    long j4 = C3471Ltb.A0D;
                    C4406MOh c4406MOh = c3471Ltb.A03;
                    float fA01 = 2Zc.A01(this.A00);
                    InterfaceC6702NRw interfaceC6702NRw = c3471Ltb.A02;
                    String str = c3471Ltb.A04;
                    boolean z = c3471Ltb.A09;
                    InterfaceC6707NSb interfaceC6707NSb = c3471Ltb.A00;
                    long j5 = C3458LtO.A0B;
                    csz.A0q(c4406MOh, 1);
                    int i2 = c4406MOh.A01;
                    if (i2 <= 0 || (i = c4406MOh.A00) <= 0) {
                        jA06 = 9221401712017801216L;
                    } else {
                        List list = c4406MOh.A02;
                        if (list.isEmpty()) {
                            jA06 = 9221401712017801216L;
                        } else {
                            if (fA01 > 4096.0f) {
                                fA01 = 4096.0f;
                            }
                            boolean zA0p = 002.A0p(((AbstractC1601L6u.A03(r10, 1, C3458LtO.A0B) * i) > fA01 ? 1 : ((AbstractC1601L6u.A03(r10, 1, C3458LtO.A0B) * i) == fA01 ? 0 : -1)));
                            MY0 my0 = (!z || interfaceC6707NSb == null) ? null : (MY0) 1DJ.A06(interfaceC6707NSb, 131209);
                            int i3 = 0;
                            for (int i4 = 0; i4 < i2; i4++) {
                                int iA00 = 0;
                                for (int i5 = 0; i5 < i; i5++) {
                                    InterfaceC6703NRx interfaceC6703NRx = (InterfaceC6703NRx) QJb.A13(list, (i * i4) + i5);
                                    if (interfaceC6703NRx == null) {
                                    }
                                    if (zA0p) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                    } else {
                                        float f = fA01 / i;
                                        if (f != -1.0f) {
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) f, 1073741824);
                                        } else {
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                        }
                                    }
                                    int i6 = iA00;
                                    if (my0 != null) {
                                        C6234N7m c6234N7m = (C6234N7m) interfaceC6703NRx;
                                        C6234N7m c6234N7m2 = (C6234N7m) interfaceC6703NRx;
                                        Object[] objArr = {c6234N7m.A02, Boolean.valueOf(c6234N7m.A04), Boolean.valueOf(zA0p), Integer.valueOf(iMakeMeasureSpec), Float.valueOf(18l.A09(r10.A0B).fontScale), interfaceC6702NRw != null ? 001.A0e(interfaceC6702NRw) : null, Boolean.valueOf(002.A0o(c6234N7m2.A01)), Boolean.valueOf(002.A0o(c6234N7m2.A00)), str};
                                        StringBuilder sb = new StringBuilder(96);
                                        int i7 = 0;
                                        do {
                                            Object obj3 = objArr[i7];
                                            if (i7 > 0) {
                                                sb.append((char) 1);
                                            }
                                            sb.append(String.valueOf(obj3));
                                            i7++;
                                        } while (i7 < 9);
                                        String string = sb.toString();
                                        Object obj4 = my0.A01;
                                        synchronized (obj4) {
                                            vvu = my0.A00;
                                            num = (Integer) vvu.get(string);
                                        }
                                        if (num != null) {
                                            iA00 = num.intValue();
                                        } else {
                                            int i8 = c4406MOh.A01;
                                            int i9 = c4406MOh.A00;
                                            C3458LtO c3458LtO = new C3458LtO();
                                            c3458LtO.A03 = interfaceC6703NRx;
                                            c3458LtO.A01 = i8;
                                            c3458LtO.A00 = i9;
                                            c3458LtO.A0A = zA0p;
                                            c3458LtO.A07 = false;
                                            c3458LtO.A08 = false;
                                            c3458LtO.A09 = false;
                                            c3458LtO.A02 = interfaceC6702NRw;
                                            c3458LtO.A04 = str;
                                            c3458LtO.A05 = null;
                                            c3458LtO.A06 = null;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            1Nv r15 = new 1Nv();
                                            c3458LtO.measure(r10, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0), r15);
                                            iA00 = 4HW.A00(r15.A00);
                                            synchronized (obj4) {
                                                001.A1H(string, vvu, iA00);
                                            }
                                        }
                                    } else {
                                        int i10 = c4406MOh.A01;
                                        int i11 = c4406MOh.A00;
                                        C3458LtO c3458LtO2 = new C3458LtO();
                                        c3458LtO2.A03 = interfaceC6703NRx;
                                        c3458LtO2.A01 = i10;
                                        c3458LtO2.A00 = i11;
                                        c3458LtO2.A0A = zA0p;
                                        c3458LtO2.A07 = false;
                                        c3458LtO2.A08 = false;
                                        c3458LtO2.A09 = false;
                                        c3458LtO2.A02 = interfaceC6702NRw;
                                        c3458LtO2.A04 = str;
                                        c3458LtO2.A05 = null;
                                        c3458LtO2.A06 = null;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        1Nv r14 = new 1Nv();
                                        c3458LtO2.measure(r10, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0), r14);
                                        iA00 = 4HW.A00(r14.A00);
                                    }
                                    if (i6 >= iA00) {
                                        iA00 = i6;
                                    }
                                    break;
                                }
                                i3 += iA00;
                            }
                            jA06 = Fv5.A06(i3);
                        }
                    }
                    return Integer.valueOf(r11.Fzs(jA06));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMH(int i, long j, Object obj, Object obj2) {
        super(0);
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = j;
    }
}
