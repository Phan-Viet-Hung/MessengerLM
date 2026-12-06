package X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.presence.status.data.model.StatusElementType;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.unifiedintent.UnifiedIntentParams;
import java.util.AbstractCollection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L8a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1633L8a extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1633L8a(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj4;
        this.A04 = obj5;
        this.A07 = obj7;
        this.A06 = obj8;
        this.A03 = obj2;
        this.A05 = obj6;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x05f3 A[PHI: r0
      0x05f3: PHI (r0v14 boolean) = (r0v13 boolean), (r0v16 boolean) binds: [B:161:0x05ea, B:163:0x05ed] A[DONT_GENERATE, DONT_INLINE]] */
    public final Object invoke() {
        Object objG0G;
        boolean z;
        Drawable.ConstantState constantState;
        int i;
        L75 sXn;
        boolean z2;
        EnumC4094MBo enumC4094MBo;
        Activity activity;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        Window window;
        Window window2;
        switch (this.$t) {
            case 0:
                AbstractC1828LGu abstractC1828LGu = (AbstractC1828LGu) this.A07;
                1js r3 = abstractC1828LGu.A04;
                MCB mcb = (r3 == null || !((r3 == 1js.A1K || r3 == 1js.A1g || r3 == 1js.A2B) && abstractC1828LGu.A05 == MCB.ON_SURFACE)) ? abstractC1828LGu.A05 : MCB.ON_MEDIA;
                int iA00 = r3 == null ? abstractC1828LGu.A00 : ((C4439MPo) this.A00).A00(r3);
                C5077MgZ c5077MgZ = (C5077MgZ) this.A02;
                EnumC4250MHz enumC4250MHz = (EnumC4250MHz) this.A04;
                EnumC4248MHx enumC4248MHx = (EnumC4248MHx) this.A03;
                C4714MaR c4714MaR = new C4714MaR(c5077MgZ, enumC4248MHx, enumC4250MHz, mcb, iA00);
                1kA r4 = (1kA) this.A05;
                r4.A01("icon_name", c5077MgZ.toString());
                r4.A01("icon_variant", enumC4250MHz.toString());
                r4.A01("icon_size", enumC4248MHx.toString());
                0oh r1 = AbstractC5011MfK.A00;
                AbstractC1603L6w.A1D(r1, r4);
                if (c5077MgZ.A00 == null) {
                    return AbstractC1828LGu.A01(c5077MgZ, (InterfaceC6752NTz) this.A01, enumC4248MHx, enumC4250MHz, r4, abstractC1828LGu, c4714MaR, mcb, iA00);
                }
                NTL ntl = r4.A00;
                boolean zE2A = ntl.E2A();
                Object obj = this.A06;
                if (zE2A) {
                    Resources resources = (Resources) obj;
                    Drawable.ConstantState constantState2 = (Drawable.ConstantState) r1.A03(c4714MaR);
                    objG0G = constantState2 != null ? constantState2.newDrawable(resources) : null;
                    r4.A01("cache_hit", String.valueOf(001.A1T(objG0G)));
                } else {
                    objG0G = ntl.G0G("fds_icon_cache_lookup", C6571NMt.A02(r4, c4714MaR, obj, 13));
                }
                if (objG0G == null) {
                    if (!zE2A) {
                        return ntl.G0G("fds_icon_create_and_cache", new NMY(iA00, 0, c5077MgZ, this.A01, enumC4248MHx, enumC4250MHz, this.A00, r4, abstractC1828LGu, c4714MaR, mcb));
                    }
                    int iA02 = r1.A02();
                    int iA01 = AbstractC5011MfK.A00();
                    Drawable drawableA01 = AbstractC1828LGu.A01(c5077MgZ, (InterfaceC6752NTz) this.A01, enumC4248MHx, enumC4250MHz, r4, abstractC1828LGu, c4714MaR, mcb, iA00);
                    if (drawableA01 != null && (constantState = drawableA01.getConstantState()) != null) {
                        r1.A05(c4714MaR, constantState);
                    }
                    int iA03 = r1.A02();
                    boolean z3 = false;
                    if (iA02 >= iA01) {
                        z3 = true;
                        z = iA03 == iA02;
                    }
                    AbstractC1603L6w.A1F(r4, z, z3);
                    return drawableA01;
                }
                return objG0G;
            case TonePalette.NEUTRAL /* 1 */:
                2Vu r7 = (2Vu) this.A01;
                String str = (String) ((AtomicReference) r7.getValue()).get();
                Boolean boolA0M = 001.A0M();
                objG0G = null;
                if (str != null) {
                    CharSequence charSequenceA07 = APp.A07(((2Gk) this.A06).A0D, (1Pz) Fv3.A0w(this.A05));
                    String strA0b = 0SF.A0b(" ", str);
                    if (charSequenceA07 != null && QJX.A1G(charSequenceA07, strA0b)) {
                        ((1X3) this.A04).invoke("", AbstractC1601L6u.A0x(AbstractC1601L6u.A12(charSequenceA07, 0, charSequenceA07.length() - strA0b.length())), Integer.valueOf(charSequenceA07.length()), boolA0M);
                        ((AtomicReference) r7.getValue()).set(null);
                    }
                }
                return objG0G;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Ulg ulg = (Ulg) QJb.A0y((List) this.A06);
                String strA0B = ulg != null ? ulg.A0B() : null;
                boolean z4 = false;
                if (strA0B != null && ((Ygh) this.A00).Fa0()) {
                    Fv3.A1X(this.A02);
                    AbstractC1600L6t.A1X(this.A05, null);
                    AbstractC1600L6t.A1X(this.A04, strA0B);
                    NOJ.A00((2Vu) this.A07, strA0B, 2);
                    C6608NOf.A02((2Vu) this.A03, 53);
                    Fv3.A1X(this.A01);
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 3:
                ((Handler) this.A04).removeCallbacks((Runnable) this.A03);
                ((eyo) this.A00).A00();
                2np r2 = (2np) this.A01;
                2Vu r5 = (2Vu) this.A05;
                Boolean boolA0L = 001.A0L();
                r2.A03(boolA0L);
                r5.A02(boolA0L);
                return Unit.INSTANCE;
            case 4:
                YA5 ya5 = new YA5();
                2np r6 = (2np) this.A03;
                ya5.element = AbstractC1602L6v.A06(r6);
                YA5 ya6 = new YA5();
                2np r8 = (2np) this.A04;
                ya6.element = AbstractC1602L6v.A06(r8);
                Qqs qqs = (Qqs) this.A07;
                RBw rBw = Qqs.A0s;
                r6.A03(Float.valueOf(qqs.A03));
                r8.A03(Float.valueOf(qqs.A04));
                2np r9 = (2np) this.A01;
                if (Fv7.A1a(r9)) {
                    r9.A02();
                    if (qqs.A0h) {
                        float f = qqs.A03;
                        ya5.element = f + (f >= 0.0f ? 4.0f : -4.0f);
                        ya6.element = qqs.A04 - 0.05f;
                        if (!((Qkq) this.A05).A05 || (ya5.element == qqs.A03 && ya6.element == qqs.A04)) {
                            i = 112;
                        } else {
                            2np r11 = (2np) this.A06;
                            Dhj.A14(r11);
                            AtomicReference atomicReference = (AtomicReference) this.A02;
                            atomicReference.set(true);
                            RF7 rf7 = (RF7) this.A00;
                            Fv4.A1G(rf7.A03, ya5.element);
                            Fv4.A1G(rf7.A04, ya6.element);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(Qqs.A0s.A02);
                            valueAnimatorOfFloat.addUpdateListener(new C5353Mmx(2, qqs, ya5, ya6, rf7));
                            valueAnimatorOfFloat.addListener(new RsC(1, r11, rf7, qqs, atomicReference));
                            0Hq.A00(valueAnimatorOfFloat);
                            r11.A03(valueAnimatorOfFloat);
                            sXn = new SXn(atomicReference, r11, 123);
                        }
                    } else {
                        i = 111;
                    }
                    sXn = L75.A04(i);
                } else {
                    if (((Qkq) this.A05).A05) {
                    }
                    i = 112;
                    sXn = L75.A04(i);
                }
                return Fv3.A0K(sXn);
            case 5:
                L8Y l8y = (L8Y) this.A07;
                2Gk r10 = (2Gk) this.A04;
                2np r12 = (2np) this.A01;
                1PX r13 = (1PX) this.A05;
                1PX r14 = (1PX) this.A06;
                1PX r15 = (1PX) this.A00;
                1PX r16 = (1PX) this.A02;
                1PX r17 = (1PX) this.A03;
                boolean z5 = l8y.A01;
                1KF r0 = 1KD.A00;
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(AbstractC1602L6v.A05(r13), 1KD.A01.A06(0, Fv5.A02(r10, z5 ? 22.0f : 44.0f)));
                valueAnimatorOfFloat2.setDuration(1700L);
                L7F.A01(valueAnimatorOfFloat2, r13, 28);
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(AbstractC1602L6v.A05(r14), -330.0f);
                valueAnimatorOfFloat3.setDuration(2000L);
                L7F.A01(valueAnimatorOfFloat3, r14, 29);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(AbstractC1602L6v.A05(r15), 0.0f);
                valueAnimatorOfFloat4.setDuration(1700L);
                valueAnimatorOfFloat4.setInterpolator(new AccelerateInterpolator());
                L7F.A01(valueAnimatorOfFloat4, r15, 24);
                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(AbstractC1602L6v.A05(r16), 30.0f, -30.0f);
                valueAnimatorOfFloat5.setDuration(1300L);
                L7F.A01(valueAnimatorOfFloat5, r16, 27);
                float f2 = l8y.A02 ? 0.6f : 1.0f;
                ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], AbstractC1602L6v.A05(r17), f2, 1);
                valueAnimatorA09.setDuration(200L);
                L7F.A01(valueAnimatorA09, r17, 26);
                ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(f2, 0.3f);
                valueAnimatorOfFloat6.setDuration(1500L);
                valueAnimatorOfFloat6.setInterpolator(new AccelerateInterpolator());
                L7F.A01(valueAnimatorOfFloat6, r17, 25);
                AnimatorSet animatorSetA0I = AbstractC1602L6v.A0I(valueAnimatorA09, valueAnimatorOfFloat6);
                Dhj.A14(r12);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5, animatorSetA0I);
                0Hq.A00(animatorSet);
                r12.A03(animatorSet);
                return C1617L7k.A00(r12, 152);
            case 6:
                2Vu r18 = (2Vu) this.A06;
                AbstractCollection abstractCollection = (AbstractCollection) r18.getValue();
                C5018MfR c5018MfR = (C5018MfR) ANS.A0j(this.A01);
                C3619Lw0 c3619Lw0 = (C3619Lw0) this.A07;
                MusicData musicData = c3619Lw0.A0F;
                Object obj2 = this.A02;
                Object objA0w = Fv3.A0w(this.A00);
                NoteEasterEggManager noteEasterEggManager = (NoteEasterEggManager) ANS.A0j(this.A03);
                synchronized (noteEasterEggManager.A02) {
                    z2 = noteEasterEggManager.A06;
                }
                csz.A0n(abstractCollection);
                190.A03(98853);
                EnumC4094MBo enumC4094MBo2 = EnumC4094MBo.AddMusic;
                boolean zContains = abstractCollection.contains(enumC4094MBo2);
                if (musicData != null) {
                    if (!zContains) {
                        abstractCollection.add(enumC4094MBo2);
                    } else if (abstractCollection.contains(enumC4094MBo2) && csz.areEqual(obj2, objA0w)) {
                        abstractCollection.remove(EnumC4094MBo.AddMusicEasterEgg);
                    }
                    if (23E.A03(c5018MfR.A00)) {
                        abstractCollection.add(EnumC4094MBo.AddMusicCustomization);
                    }
                } else if (zContains) {
                    abstractCollection.remove(enumC4094MBo2);
                    abstractCollection.remove(EnumC4094MBo.AddMusicCustomization);
                    abstractCollection.remove(EnumC4094MBo.AddMusicEasterEgg);
                }
                if (!csz.areEqual(obj2, objA0w)) {
                    if (obj2 != null) {
                        if (z2) {
                            abstractCollection.remove(EnumC4094MBo.AddMusicCustomization);
                            enumC4094MBo = EnumC4094MBo.AddMusicEasterEgg;
                        } else {
                            enumC4094MBo = EnumC4094MBo.AddTextEasterEgg;
                        }
                        abstractCollection.remove(enumC4094MBo);
                        abstractCollection.add(enumC4094MBo);
                    } else {
                        abstractCollection.remove(EnumC4094MBo.AddTextEasterEgg);
                    }
                }
                if (!abstractCollection.equals(abstractCollection)) {
                    L8W.A04(r18, abstractCollection, 168);
                }
                L8W.A04((2Vu) this.A05, abstractCollection, 169);
                ((2Vu) this.A04).A02(c3619Lw0.A0F);
                return null;
            case 7:
                2np r19 = (2np) this.A05;
                if (Fv7.A1a(r19)) {
                    2Vu r20 = (2Vu) this.A07;
                    if (r20.getValue() != null) {
                        r19.A02();
                        2np r21 = (2np) this.A06;
                        Dhj.A14(r21);
                        r21.A03(AbstractC5194MjW.A00((1PX) this.A01, (1PX) this.A00, (1PX) this.A04, C6559NMh.A02(this.A02, 45), C6571NMt.A02(r21, this.A03, r20, 55)));
                    }
                }
                return L7B.A00(11);
            case 8:
                Context contextA06 = Fv3.A06(this.A05);
                View decorView = null;
                if (contextA06 instanceof Activity) {
                    activity = (Activity) contextA06;
                    if (activity != null && (window2 = activity.getWindow()) != null) {
                        decorView = window2.getDecorView();
                    }
                } else {
                    activity = null;
                }
                boolean zA1W = 001.A1W(((C3605Lvm) this.A07).A05.A03, StatusElementType.EMOJI);
                if (activity != null && (window = activity.getWindow()) != null) {
                    window.setSoftInputMode(zA1W ? 48 : 16);
                }
                if (decorView != null) {
                    1G5 r22 = (1G5) this.A01;
                    08T.A00(decorView, new C5473MqS(decorView, (2Vu) this.A03, (2Vu) this.A02, (2Vu) this.A04, (Function0) this.A06, zA1W));
                    if (zA1W && (onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) r22.element) != null) {
                        decorView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
                    }
                }
                return C1664L9f.A00(this.A00, decorView, 57);
            case 9:
                ((2np) this.A01).A01();
                if (Fv7.A1a((2np) this.A02) || Fv4.A0k(this.A06) != null) {
                    AbstractC4932Me2.A01((String) Fv4.A0k(this.A00), (List) this.A03, (ConcurrentHashMap) this.A04, ((C3170Lok) this.A07).A0E);
                } else {
                    ((Function1) this.A05).invoke(((C3170Lok) this.A07).A05);
                }
                return Unit.INSTANCE;
            case 10:
                Object obj3 = this.A05;
                Object obj4 = this.A03;
                C6571NMt c6571NMtA02 = C6571NMt.A02(this.A04, obj4, obj3, 81);
                1PS r23 = ((2Gk) this.A06).A0D;
                Object objA0L = r23.A0L(C4364MMq.class);
                if (objA0L == null) {
                    throw 001.A0Q("Required value was null.");
                }
                C4364MMq c4364MMq = (C4364MMq) objA0L;
                Object objA0L2 = r23.A0L(C6025MzZ.class);
                if (objA0L2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                L7G l7gA03 = L7G.A03(obj3, 136);
                L7G l7gA04 = L7G.A03(c6571NMtA02, 137);
                L8U l8uA00 = L8U.A00(objA0L2, this.A01, obj4, c6571NMtA02, 43);
                C5283MlA c5283MlA = (C5283MlA) this.A02;
                csz.A0h(c5283MlA);
                C5090Mgp c5090Mgp = new C5090Mgp();
                c5090Mgp.A02 = c4364MMq;
                c5090Mgp.A03 = l7gA03;
                c5090Mgp.A04 = l7gA04;
                c5090Mgp.A05 = l8uA00;
                c5090Mgp.A01 = c5283MlA;
                c5090Mgp.A00 = new SettableFuture();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5090Mgp;
            case 11:
                Context context = (Context) this.A00;
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                UnifiedIntentParams unifiedIntentParams = (UnifiedIntentParams) this.A07;
                Object obj5 = this.A02;
                C1612L7f c1612L7fA03 = C1612L7f.A03(this.A06, 137);
                C1612L7f c1612L7fA04 = C1612L7f.A03(this.A03, 138);
                C1618L7l c1618L7lA04 = C1618L7l.A04(this.A05, 132);
                Object obj6 = this.A04;
                boolean zA1a = ANT.A1a(context, interfaceC6707NSb, unifiedIntentParams);
                6wt r24 = AbstractC1600L6t.A0r();
                MGY mgy = MGY.A1t;
                AbstractC4944MeE.A00(context, unifiedIntentParams, AbstractC5336Mmg.A04(7Br.A0M(r24.AYS(mgy, false), r24.AYS(mgy, zA1a)), CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0), T0l.A04, T1o.A0d, T1o.A0e, T0C.A00, unifiedIntentParams.A00, AbstractC1603L6w.A0d(), 0Rv.A00, zA1a), interfaceC6707NSb, new NMU(13, obj5, c1612L7fA03, c1612L7fA04, c1618L7lA04, obj6, unifiedIntentParams));
                return Unit.INSTANCE;
            case 12:
                AbstractC5301Mlw.A00((Context) this.A01, (InterfaceC6707NSb) this.A02, (ImagineCanvasParams) this.A00, (NRZ) this.A03, (Function0) this.A05, (Function0) this.A04, (Function1) this.A07, (Function1) this.A06);
                return Unit.INSTANCE;
            case 13:
                MVY.A00((Context) this.A00, (NR6) this.A03, (InterfaceC6707NSb) this.A02, (ImagineEditCanvasParams) this.A01, (NRZ) this.A04, (Function0) this.A05, (Function1) this.A07, (Function1) this.A06);
                return Unit.INSTANCE;
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1633L8a(Context context, 2Gk r3, 2Vu r4, 2Vu r5, 2Vu r6, C2631Lg2 c2631Lg2, C5283MlA c5283MlA) {
        super(0);
        this.$t = 10;
        this.A06 = r3;
        this.A02 = c5283MlA;
        this.A00 = null;
        this.A07 = c2631Lg2;
        this.A05 = r4;
        this.A03 = r5;
        this.A04 = r6;
        this.A01 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1633L8a(Context context, InterfaceC6707NSb interfaceC6707NSb, NRZ nrz, UnifiedIntentParams unifiedIntentParams, NT7 nt7, Function1 function1) {
        super(0);
        this.$t = 11;
        this.A00 = context;
        this.A01 = interfaceC6707NSb;
        this.A07 = unifiedIntentParams;
        this.A02 = nrz;
        this.A04 = null;
        this.A06 = nt7;
        this.A03 = null;
        this.A05 = function1;
    }
}
