package X;

import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.Shape;
import android.net.Uri;
import android.os.Handler;
import android.text.DynamicLayout;
import android.text.TextPaint;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6568NMq extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public static Object A00(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C6568NMq(r1, obj, i), objArr);
    }

    public static C6568NMq A01(Object obj, Object obj2, int i) {
        return new C6568NMq(obj, obj2, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:206:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:208:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:211:0x05db  */
    /* JADX WARN: Code duplicated, block: B:288:0x0882  */
    /* JADX WARN: Code duplicated, block: B:411:0x0d11  */
    /* JADX WARN: Code duplicated, block: B:435:0x0d8a  */
    /* JADX WARN: Code duplicated, block: B:510:0x0fb1  */
    /* JADX WARN: Code duplicated, block: B:520:0x0ffc  */
    /* JADX WARN: Code duplicated, block: B:523:0x1006  */
    /* JADX WARN: Code duplicated, block: B:535:0x1033 A[PHI: r0
      0x1033: PHI (r0v10 kotlin.jvm.functions.Function0) = (r0v8 kotlin.jvm.functions.Function0), (r0v17 kotlin.jvm.functions.Function0) binds: [B:530:0x1023, B:525:0x100e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:562:? A[LOOP:5: B:289:0x088e->B:562:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:206:0x05c1, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up {
        Function0 function0;
        boolean zA1b;
        ShapeDrawable shapeDrawableA0B;
        Paint paint;
        2Gk r7;
        MGY mgy;
        C6403NEb c6403NEb;
        7HS r0;
        Function1 function1;
        Float fValueOf;
        Function0 function2;
        7HS r2;
        Object obj;
        7HS r1;
        Shape ovalShape;
        String str;
        M26 m26;
        long j;
        String str2;
        Object obj2;
        MB7 mb7;
        C4816Mc8 c4816Mc8A00;
        Yoq yoq;
        Dialog timePickerDialog;
        C5132MhW c5132MhW;
        C5132MhW c5132MhW2;
        Object objA02;
        MI5 mi5;
        Fqo fqoA04;
        String str3;
        boolean z;
        C6223N7b c6223N7b;
        float fA04;
        double d;
        Runnable runnable;
        Handler handler;
        int length;
        String strA0b;
        int iA01;
        AbstractC5149Mho abstractC5149Mho;
        AbstractC5149Mho abstractC5149Mho2;
        String strA0b2;
        int iA02;
        Object obj3;
        Object obj4;
        Object obj5;
        Integer numValueOf;
        float f;
        switch (this.$t) {
            case 0:
                4HW.A1R(this.A00);
                ((C6209N6n) this.A01).A04 = null;
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                C6209N6n c6209N6n = (C6209N6n) this.A01;
                Function1 function3 = (Function1) this.A00;
                InterfaceC7004NbZ interfaceC7004NbZ = c6209N6n.A00;
                if (interfaceC7004NbZ instanceof C6024MzY) {
                    ((C6024MzY) interfaceC7004NbZ).A01(function3);
                } else {
                    interfaceC7004NbZ.FLY();
                }
                c6209N6n.A03.A0W();
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                function0 = ((C5168Mi7) this.A00).A0B;
                if (function0 == null) {
                    C6209N6n.A01((C6209N6n) this.A01, null);
                    zA1b = true;
                } else {
                    zA1b = 18m.A1b(function0);
                }
                return Boolean.valueOf(zA1b);
            case 3:
                function0 = ((C5168Mi7) this.A00).A0B;
                if (function0 == null) {
                    C6209N6n c6209N6n2 = ((C4718MaV) this.A01).A03;
                    if (c6209N6n2 != null) {
                        C6209N6n.A01(c6209N6n2, null);
                    }
                    zA1b = true;
                } else {
                    zA1b = 18m.A1b(function0);
                }
                return Boolean.valueOf(zA1b);
            case 4:
                shapeDrawableA0B = Fv7.A0B();
                paint = shapeDrawableA0B.getPaint();
                r7 = (2Gk) this.A00;
                mgy = MGY.A2u;
                C3390LsI c3390LsI = (C3390LsI) this.A01;
                Integer num = C3390LsI.A0A;
                c6403NEb = c3390LsI.A00;
                if (c6403NEb != null) {
                    str = c6403NEb.A0S;
                } else {
                    str = null;
                }
                paint.setColor(AbstractC5346Mmq.A06(r7, mgy, str));
                return shapeDrawableA0B;
            case 5:
                C3390LsI c3390LsI2 = (C3390LsI) this.A01;
                Integer num2 = C3390LsI.A0A;
                if (c3390LsI2.A01.A0T) {
                    return AbstractC5346Mmq.A0C((2Gk) this.A00, 7HS.A2P);
                }
                return null;
            case 6:
                shapeDrawableA0B = Fv7.A0B();
                paint = shapeDrawableA0B.getPaint();
                r7 = (2Gk) this.A00;
                mgy = MGY.A2u;
                C3409Lsb c3409Lsb = (C3409Lsb) this.A01;
                Integer num3 = C3409Lsb.A09;
                c6403NEb = c3409Lsb.A02;
                if (c6403NEb != null) {
                    str = c6403NEb.A0S;
                } else {
                    str = null;
                }
                paint.setColor(AbstractC5346Mmq.A06(r7, mgy, str));
                return shapeDrawableA0B;
            case 7:
                C3409Lsb c3409Lsb2 = (C3409Lsb) this.A01;
                Integer num4 = C3409Lsb.A09;
                EnumC4084MBe enumC4084MBe = c3409Lsb2.A03.A00;
                if (enumC4084MBe == null) {
                    r0 = 7HS.A1m;
                } else {
                    int iOrdinal = enumC4084MBe.ordinal();
                    if (iOrdinal == 0) {
                        r0 = 7HS.A03;
                    } else if (iOrdinal == 1) {
                        r0 = 7HS.A05;
                    } else if (iOrdinal == 2) {
                        r0 = 7HS.A08;
                    } else {
                        r0 = 7HS.A1m;
                    }
                }
                2Gk r3 = (2Gk) this.A00;
                MGY mgy2 = MGY.A2W;
                Drawable drawableA0D = AbstractC5346Mmq.A0D(r3, r0, mgy2);
                C6403NEb c6403NEb2 = c3409Lsb2.A02;
                drawableA0D.setTint(AbstractC5346Mmq.A06(r3, mgy2, c6403NEb2 != null ? c6403NEb2.A0S : null));
                return drawableA0D;
            case 8:
                C3409Lsb c3409Lsb3 = (C3409Lsb) this.A01;
                Integer num5 = C3409Lsb.A09;
                if (c3409Lsb3.A03.A07) {
                    return AbstractC5346Mmq.A0C((2Gk) this.A00, 7HS.A2P);
                }
                return null;
            case 9:
                C3140LoG c3140LoG = (C3140LoG) this.A01;
                2Gk r4 = (2Gk) this.A00;
                int iA06 = AbstractC5346Mmq.A06(r4, c3140LoG.A0A ? MGY.A3J : MGY.A0N, null);
                int iA00 = (int) AbstractC5346Mmq.A00(r4, MGT.A0h);
                GradientDrawable gradientDrawableA09 = Fv7.A09();
                gradientDrawableA09.setColor(iA06);
                Fv4.A0w(gradientDrawableA09, r4, Fv3.A04(iA00));
                return gradientDrawableA09;
            case 10:
            case 17:
                function1 = (Function1) this.A01;
                objA02 = this.A00;
                function1.invoke(objA02);
                return Unit.INSTANCE;
            case 11:
                ((View) this.A01).setKeepScreenOn(false);
                ((MXG) this.A00).A00 = null;
                return Unit.INSTANCE;
            case 12:
                Context contextA06 = Fv3.A06(this.A00);
                C3554Lux c3554Lux = (C3554Lux) this.A01;
                Set set = C3554Lux.A09;
                return new M7T(contextA06, c3554Lux, 0, c3554Lux.A02).A00();
            case 13:
                AoM aoMA00 = AoL.A00(C3612Lvt.A09);
                AbstractC4953MeN.A01(aoMA00, "see_more");
                2Gk r9 = (2Gk) this.A00;
                AbstractC5256Mki.A01(r9, aoMA00);
                aoMA00.A03();
                C3612Lvt c3612Lvt = (C3612Lvt) this.A01;
                Fxr fxr = c3612Lvt.A01;
                if (fxr != null) {
                    fxr.A00(0, 60, "rich_response_code_open_cta");
                }
                C4023M8u.A05.A00(r9.A0D.A0B, new C4790Mbh(c3612Lvt.A00, new C4791Mbi(c3612Lvt.A02, c3612Lvt.A03, C6567NMp.A08(134), c3612Lvt.A04), null, AbstractC5346Mmq.A0P(r9, MGU.A0e)));
                return Unit.INSTANCE;
            case 14:
                C3608Lvp c3608Lvp = (C3608Lvp) this.A01;
                2Vu r5 = (2Vu) this.A00;
                long j2 = C3608Lvp.A05;
                r5.getValue();
                csz.A0q(c3608Lvp.A01, 0);
                Objects.requireNonNull("NOOP");
                throw AbstractC1603L6w.A0j("NOOP");
            case 15:
                C3608Lvp c3608Lvp2 = (C3608Lvp) this.A01;
                long j3 = C3608Lvp.A05;
                csz.A0q(c3608Lvp2.A01, 0);
                Objects.requireNonNull("NOOP");
                throw AbstractC1603L6w.A0j("NOOP");
            case 16:
                C3608Lvp c3608Lvp3 = (C3608Lvp) this.A01;
                Context contextA04 = Fv4.A04(this.A00);
                long j4 = C3608Lvp.A05;
                csz.A0n(c3608Lvp3.A01);
                csz.A0f(contextA04);
                Objects.requireNonNull("NOOP");
                throw AbstractC1603L6w.A0j("NOOP");
            case 18:
                2Vu r6 = (2Vu) this.A00;
                InterfaceC6714NSi interfaceC6714NSi = (InterfaceC6714NSi) r6.getValue();
                if (interfaceC6714NSi != null) {
                    interfaceC6714NSi.cancel();
                }
                ((2Vu) this.A01).A02((Object) null);
                r6.A02((Object) null);
                return Unit.INSTANCE;
            case 19:
                C3586LvT c3586LvT = (C3586LvT) this.A01;
                java.util.Map map = C3586LvT.A04;
                N6F n6f = c3586LvT.A00.A01;
                Float fValueOf2 = null;
                if (n6f != null) {
                    C5152Mhr c5152Mhr = n6f.A06;
                    fValueOf2 = Float.valueOf(c5152Mhr.A01);
                    fValueOf = Float.valueOf(c5152Mhr.A00);
                } else {
                    fValueOf = null;
                }
                float fA02 = AbstractC5346Mmq.A02((2Gk) this.A00, MGW.A0G);
                if (fValueOf2 != null && fValueOf != null) {
                    float fFloatValue = fValueOf2.floatValue();
                    if (fFloatValue > 0.0f) {
                        float fFloatValue2 = fValueOf.floatValue();
                        if (fFloatValue2 > 0.0f) {
                            fA02 = fFloatValue / fFloatValue2;
                        }
                    }
                }
                return Float.valueOf(fA02);
            case 20:
                return new C5633Mt3((2Vu) this.A00, (C4713MaP) this.A01);
            case 21:
                ((View) this.A01).setOnTouchListener(null);
                View view = (View) this.A00;
                if (view != null) {
                    view.setOnTouchListener(null);
                }
                return Unit.INSTANCE;
            case 22:
                AoM aoMA01 = AoL.A00(C3555Luy.A09);
                AbstractC4953MeN.A01(aoMA01, "map");
                65P r8 = (65P) this.A00;
                AbstractC5256Mki.A01(r8, aoMA01);
                aoMA01.A03();
                C3555Luy.A03(r8.BMg(), (C3555Luy) this.A01);
                return Unit.INSTANCE;
            case 23:
            case 24:
                Function1 function4 = (Function1) this.A00;
                if (function4 != null) {
                    function4.invoke((Object) null);
                }
                function2 = (Function0) this.A01;
                function2.invoke();
                return Unit.INSTANCE;
            case 25:
                Context contextA07 = Fv3.A06(this.A00);
                C3564Lv7 c3564Lv7 = (C3564Lv7) this.A01;
                return new M7T(contextA07, c3564Lv7, 3, c3564Lv7.A07).A00();
            case 26:
                C3368Lrw c3368Lrw = (C3368Lrw) this.A01;
                long j5 = C3368Lrw.A05;
                EnumC4084MBe enumC4084MBe2 = c3368Lrw.A01.A06;
                if (enumC4084MBe2 == null) {
                    r2 = 7HS.A1m;
                } else {
                    int iOrdinal2 = enumC4084MBe2.ordinal();
                    if (iOrdinal2 == 0) {
                        r2 = 7HS.A03;
                    } else if (iOrdinal2 == 1) {
                        r2 = 7HS.A05;
                    } else if (iOrdinal2 == 2) {
                        r2 = 7HS.A08;
                    } else {
                        r2 = 7HS.A1m;
                    }
                }
                return AbstractC5346Mmq.A0D((2Gk) this.A00, r2, MGY.A2W);
            case 27:
                shapeDrawableA0B = Fv7.A0B();
                paint = shapeDrawableA0B.getPaint();
                r7 = (2Gk) this.A00;
                mgy = MGY.A2u;
                C3368Lrw c3368Lrw2 = (C3368Lrw) this.A01;
                long j6 = C3368Lrw.A05;
                c6403NEb = c3368Lrw2.A00;
                if (c6403NEb != null) {
                    str = c6403NEb.A0S;
                } else {
                    str = null;
                }
                paint.setColor(AbstractC5346Mmq.A06(r7, mgy, str));
                return shapeDrawableA0B;
            case 28:
                C3368Lrw c3368Lrw3 = (C3368Lrw) this.A01;
                long j7 = C3368Lrw.A05;
                if (c3368Lrw3.A01.A0T) {
                    return AbstractC5346Mmq.A0C((2Gk) this.A00, 7HS.A2P);
                }
                return null;
            case 29:
                return Unit.INSTANCE;
            case 30:
                C3609Lvq c3609Lvq = (C3609Lvq) this.A01;
                long j8 = C3609Lvq.A0B;
                obj = null;
                if (c3609Lvq.A01.A06 == EnumC4084MBe.THREADS) {
                    return AbstractC5346Mmq.A0A((2Gk) this.A00, MGY.A2b);
                }
                return obj;
            case 31:
                C3609Lvq c3609Lvq2 = (C3609Lvq) this.A01;
                long j9 = C3609Lvq.A0B;
                EnumC4084MBe enumC4084MBe3 = c3609Lvq2.A01.A06;
                if (enumC4084MBe3 == null) {
                    r1 = 7HS.A08;
                } else {
                    int iOrdinal3 = enumC4084MBe3.ordinal();
                    if (iOrdinal3 == 0) {
                        r1 = 7HS.A04;
                    } else if (iOrdinal3 == 1) {
                        r1 = 7HS.A06;
                    } else {
                        r1 = 7HS.A08;
                    }
                }
                return AbstractC5346Mmq.A0C((2Gk) this.A00, r1);
            case 32:
                ovalShape = new OvalShape();
                shapeDrawableA0B = new ShapeDrawable(ovalShape);
                paint = shapeDrawableA0B.getPaint();
                r7 = (2Gk) this.A00;
                mgy = MGY.A2u;
                C3609Lvq c3609Lvq3 = (C3609Lvq) this.A01;
                long j10 = C3609Lvq.A0B;
                c6403NEb = c3609Lvq3.A00;
                if (c6403NEb != null) {
                    str = c6403NEb.A0S;
                } else {
                    str = null;
                }
                paint.setColor(AbstractC5346Mmq.A06(r7, mgy, str));
                return shapeDrawableA0B;
            case 33:
                C3609Lvq c3609Lvq4 = (C3609Lvq) this.A01;
                long j11 = C3609Lvq.A0B;
                String str4 = c3609Lvq4.A01.A0K;
                if (str4.length() <= 0) {
                    return null;
                }
                Uri uriA04 = 09E.A04(str4);
                2Gk r10 = (2Gk) this.A00;
                return 8f3.A03(uriA04, 39C.A04("meta_ai_max_width", Integer.valueOf(r10.Fzs(C3609Lvq.A0A)), 02y.A00("meta_ai_max_height", Integer.valueOf(r10.Fzs(AbstractC5346Mmq.A08(r10, MGW.A1c))))));
            case 34:
                ovalShape = new RectShape();
                shapeDrawableA0B = new ShapeDrawable(ovalShape);
                paint = shapeDrawableA0B.getPaint();
                r7 = (2Gk) this.A00;
                mgy = MGY.A2u;
                C3609Lvq c3609Lvq5 = (C3609Lvq) this.A01;
                long j12 = C3609Lvq.A0B;
                c6403NEb = c3609Lvq5.A00;
                if (c6403NEb != null) {
                    str = c6403NEb.A0S;
                } else {
                    str = null;
                }
                paint.setColor(AbstractC5346Mmq.A06(r7, mgy, str));
                return shapeDrawableA0B;
            case 35:
                C3609Lvq c3609Lvq6 = (C3609Lvq) this.A01;
                long j13 = C3609Lvq.A0B;
                if (c3609Lvq6.A01.A0T) {
                    return AbstractC5346Mmq.A0C((2Gk) this.A00, 7HS.A2P);
                }
                return null;
            case 36:
                InterfaceC7028Nbx interfaceC7028Nbx = (InterfaceC7028Nbx) this.A00;
                if (interfaceC7028Nbx != null) {
                    5lx r11 = C3634LwG.A05;
                    C6406NEe c6406NEe = (C6406NEe) interfaceC7028Nbx;
                    C5280Ml7 c5280Ml7A00 = C6406NEe.A00(c6406NEe);
                    AZ7 az7 = c6406NEe.A01.A01;
                    csz.A0n(az7);
                    C5280Ml7.A01(c5280Ml7A00, new LcV(((4w8) az7).A08, ((4w8) az7).A0A), new NOJ(null, 13), true);
                }
                return Unit.INSTANCE;
            case 37:
                ((InterfaceC7027Nbw) this.A00).Ez0(((C4837McT) this.A01).A02);
                return Unit.INSTANCE;
            case 38:
                C3247Lpz c3247Lpz = (C3247Lpz) this.A01;
                2Gk r12 = (2Gk) this.A00;
                MJB mjb = c3247Lpz.A01;
                if (mjb instanceof M90) {
                    M90 m90 = (M90) mjb;
                    m26 = new M26();
                    m26.A07(m90.A03);
                    m26.A01(1.0f);
                    int i = m90.A04;
                    7eu r13 = m26.A00;
                    r13.A09 = i;
                    r13.A0H = m90.A07;
                    m26.A05(m90.A05);
                    m26.A02(m90.A00);
                    r13.A03 = m90.A02;
                    float f2 = m90.A01;
                    if (f2 < 0.0f) {
                        throw 001.A0O(0SF.A0T("Given invalid intensity value: ", f2));
                    }
                    r13.A02 = f2;
                    j = m90.A06;
                    if (j < 0) {
                        throw 7Bs.A0e("Given a negative repeat delay: ", j);
                    }
                } else {
                    if (mjb != null) {
                        throw 18k.A1A();
                    }
                    m26 = new 7et();
                    m26.A01(AbstractC5346Mmq.A01(r12, MCQ.ShimmerBaseColorOpacity));
                    m26.A03(AbstractC5346Mmq.A01(r12, MCQ.ShimmerHighlightColorOpacity));
                    7eu r14 = m26.A00;
                    r14.A0H = true;
                    Integer num6 = 0Rv.A0C;
                    csz.A0n(r12);
                    m26.A05(AbstractC5253Mkf.A01(r12).Ajq(num6));
                    m26.A02(AbstractC5346Mmq.A01(r12, MCQ.ShimmerGradientOverlayDropOff));
                    r14.A03 = AbstractC5346Mmq.A02(r12, MGW.A1p);
                    r14.A02 = 0.1f;
                    j = 300;
                }
                m26.A00.A0E = j;
                return m26.A00();
            case 39:
                View viewA0G = Fv5.A0G((Context) this.A00);
                ((ViewGroup) this.A01).addView(viewA0G);
                return viewA0G;
            case 40:
                Integer num7 = 0Rv.A00;
                C4713MaP c4713MaP = (C4713MaP) this.A00;
                C3030LmU c3030LmU = (C3030LmU) this.A01;
                Integer num8 = c3030LmU.A04;
                Integer num9 = c3030LmU.A03;
                MYZ myz = new MYZ();
                myz.A02 = num7;
                myz.A00 = c4713MaP;
                myz.A03 = num8;
                myz.A01 = num9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myz;
            case 41:
                Integer num10 = 0Rv.A01;
                C4713MaP c4713MaP2 = (C4713MaP) this.A00;
                C3031LmV c3031LmV = (C3031LmV) this.A01;
                Integer num11 = c3031LmV.A04;
                Integer num12 = c3031LmV.A03;
                MYZ myz2 = new MYZ();
                myz2.A02 = num10;
                myz2.A00 = c4713MaP2;
                myz2.A03 = num11;
                myz2.A01 = num12;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myz2;
            case 42:
                ViewOnAttachStateChangeListenerC5435Mpq viewOnAttachStateChangeListenerC5435Mpq = (ViewOnAttachStateChangeListenerC5435Mpq) this.A00;
                View view2 = (View) this.A01;
                csz.A0n(view2);
                view2.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5435Mpq);
                viewOnAttachStateChangeListenerC5435Mpq.onViewDetachedFromWindow(view2);
                1F0.A05(viewOnAttachStateChangeListenerC5435Mpq.A01);
                return Unit.INSTANCE;
            case 43:
                AbstractC5256Mki.A03(AbstractC1601L6u.A0u(C3543Lum.A07), this.A00);
                Fxr fxr2 = ((C3543Lum) this.A01).A01;
                if (fxr2 != null) {
                    fxr2.A00(1, 59, (String) null);
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                if (!((C3614Lvv) this.A01).A02.A14) {
                    return null;
                }
                MZc mZc = (MZc) ((0Jy) this.A00).DRE();
                Integer num13 = AbstractC5273Mkz.A00;
                return mZc.A00(AbstractC1603L6w.A0u());
            case 45:
                return new C6060N0i((2Gk) this.A00, (C3614Lvv) this.A01);
            case 46:
                if (!((MetaAIRichTextComponentV2) this.A01).A02.A14) {
                    return null;
                }
                MZc mZc2 = (MZc) ((0Jy) this.A00).DRE();
                Integer num14 = AbstractC5273Mkz.A00;
                return mZc2.A00(AbstractC1603L6w.A0u());
            case 47:
                LBX lbx = (LBX) this.A00;
                ValueAnimator valueAnimator = lbx.A05;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                lbx.A05 = null;
                C3665Lwl c3665Lwl = (C3665Lwl) this.A01;
                1PX r15 = c3665Lwl.A04;
                Float fA0d = 7Bs.A0d();
                r15.A00(fA0d);
                c3665Lwl.A05.A00(fA0d);
                lbx.A06 = null;
                lbx.A07 = null;
                return Unit.INSTANCE;
            case 48:
            case 50:
            default:
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                2Gk r16 = (2Gk) this.A01;
                Number number = (Number) this.A00;
                gradientDrawableA010.setCornerRadius(r16.A0D.A0E.A03(18.0f));
                gradientDrawableA010.setColor(18n.A01(number));
                return gradientDrawableA010;
            case 49:
                LBY lby = (LBY) this.A00;
                ValueAnimator valueAnimator2 = lby.A05;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                lby.A05 = null;
                C3666Lwm c3666Lwm = (C3666Lwm) this.A01;
                1PX r17 = c3666Lwm.A04;
                Float fA0d2 = 7Bs.A0d();
                r17.A00(fA0d2);
                c3666Lwm.A05.A00(fA0d2);
                lby.A06 = null;
                lby.A07 = null;
                return Unit.INSTANCE;
            case 51:
                C3477Lth c3477Lth = (C3477Lth) this.A01;
                c3477Lth.A02.invoke(((FeedbackBadOption) this.A00).A01, c3477Lth.A00);
                return Unit.INSTANCE;
            case 52:
                4HW.A1R(this.A00);
                ((PopupWindow) this.A01).dismiss();
                return Unit.INSTANCE;
            case 53:
                if (((C3686Lx6) this.A01).A05) {
                    ((C1710LBa) this.A00).A02();
                }
                C1710LBa c1710LBa = (C1710LBa) this.A00;
                c1710LBa.A0B = AbstractC1602L6v.A18(c1710LBa.A0B);
                c1710LBa.A02();
                return Unit.INSTANCE;
            case 54:
                C3478Lti c3478Lti = (C3478Lti) this.A01;
                1Rt r18 = c3478Lti.A0D ? c3478Lti.A03 : Fv7.A0W(1Rt.A02);
                Function1 function5 = c3478Lti.A08;
                if (csz.areEqual(c3478Lti.A04, C6220N6y.A00) && function5 != null) {
                    return function5.invoke(r18);
                }
                String str5 = c3478Lti.A05;
                if (str5 == null || (str2 = c3478Lti.A06) == null) {
                    return AbstractC1600L6t.A0P();
                }
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new TjU((Drawable) null, 2QR.A01(r18, C6609NOg.A01(c3478Lti, 3)), (Integer) null, (Integer) null, str5, str2, c3478Lti.A09, c3478Lti.A01, c3478Lti.A0B, c3478Lti.A0A, c3478Lti.A0C));
                1Jx r19 = c3478Lti.A02;
                if (r19 != null) {
                    arrayListA0z.add(r19);
                }
                return new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 55:
                ((2Vu) this.A00).A04(C6609NOg.A01(this.A01, 4));
                return null;
            case 56:
                C3261LqD c3261LqD = (C3261LqD) this.A01;
                long j14 = C3261LqD.A02;
                function1 = c3261LqD.A00;
                objA02 = this.A00;
                function1.invoke(objA02);
                return Unit.INSTANCE;
            case 57:
                2Gk r20 = (2Gk) this.A00;
                return AbstractC5346Mmq.A0E(r20, ((C2823Lj9) this.A01).A00, AbstractC5346Mmq.A0N(r20, MGY.A2n, null));
            case 58:
                Context context = (Context) this.A00;
                C3635LwH c3635LwH = (C3635LwH) this.A01;
                float[] fArr = C3635LwH.A0E;
                InterfaceC6707NSb interfaceC6707NSb = c3635LwH.A00;
                String str6 = c3635LwH.A04;
                C5309Mm7 c5309Mm7 = c3635LwH.A07;
                if (c5309Mm7 != null) {
                    Iterator itA0i = Fv9.A0i(InterfaceC7010Nbf.class, c5309Mm7);
                    while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7010Nbf.class, itA0i)) {
                    }
                }
                C5219Mjx.A00(context, interfaceC6707NSb, 0Rv.A0Y, str6);
                return Unit.INSTANCE;
            case 59:
                Fragment fragment = (Fragment) this.A01;
                fragment.requireContext();
                N0O n0o = (N0O) this.A00;
                boolean z2 = n0o.A02;
                MGV mgv = n0o.A03 ? MGV.A0e : MGV.A1T;
                C5161Mi0 c5161Mi0 = z2 ? null : new C5161Mi0(7HS.A11, MGY.A1b, null, MGW.A22, MGX.A25, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132029188);
                String strA0m = Fv4.A0m(fragment, 2132029528);
                long jA06 = 2J6.A06();
                return C6208N6m.A00(new C5341Mml(null, null, 2H1.A0N(1Rt.A02, Fv7.A0w(AbstractC1600L6t.A0r().FvB(MGX.A21))), 1S9.A06(jA06), MEJ.Default, null, c5161Mi0, M9I.A00, null, MGY.A2d, MGW.A21, mgv, strA0m, null, null, QJa.A00, null, null, null, jA06, true, false, false, false, true, false, false, false, true, false), fragment, 7);
            case 60:
                C3900M3q c3900M3q = (C3900M3q) this.A01;
                N0O n0o2 = (N0O) this.A00;
                C6568NMq c6568NMq = new C6568NMq(c3900M3q, n0o2, 59);
                Function0 function6 = n0o2.A01;
                csz.A0o(function6);
                C2719LhT c2719LhT = new C2719LhT();
                c2719LhT.A01 = c6568NMq;
                c2719LhT.A00 = function6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2719LhT;
            case 61:
                obj2 = this.A00;
                mb7 = MB7.ONLY_YOU;
                if (obj2 != mb7) {
                    TaskViewModel taskViewModel = ((C3537Lug) this.A01).A02;
                    c4816Mc8A00 = TaskViewModel.A00(taskViewModel);
                    yoq = taskViewModel.A07;
                    while (!yoq.AYl(yoq.getValue(), C5308Mm6.A01(new C4816Mc8(c4816Mc8A00.A01, mb7, c4816Mc8A00.A03, c4816Mc8A00.A04, c4816Mc8A00.A05, c4816Mc8A00.A00), null, null, null, null, AbstractC1600L6t.A0q(yoq), null, null, 1019, false))) {
                    }
                }
                return Unit.INSTANCE;
            case 62:
                obj2 = this.A00;
                mb7 = MB7.ALL_CHAT_MEMBERS;
                if (obj2 != mb7) {
                    TaskViewModel taskViewModel2 = ((C3537Lug) this.A01).A02;
                    c4816Mc8A00 = TaskViewModel.A00(taskViewModel2);
                    yoq = taskViewModel2.A07;
                    while (!yoq.AYl(yoq.getValue(), C5308Mm6.A01(new C4816Mc8(c4816Mc8A00.A01, mb7, c4816Mc8A00.A03, c4816Mc8A00.A04, c4816Mc8A00.A05, c4816Mc8A00.A00), null, null, null, null, AbstractC1600L6t.A0q(yoq), null, null, 1019, false))) {
                    }
                }
                return Unit.INSTANCE;
            case 63:
                ((L9P) this.A00).A09((C5413MpU) this.A01);
                return Unit.INSTANCE;
            case 64:
                C5413MpU c5413MpU = new C5413MpU(this.A01, 6);
                L9P l9p = (L9P) this.A00;
                l9p.A08(c5413MpU);
                return Fv3.A0K(A01(l9p, c5413MpU, 63));
            case 65:
                C3033LmX c3033LmX = (C3033LmX) this.A01;
                Context contextA08 = Fv3.A06(this.A00);
                C4816Mc8 c4816Mc8 = c3033LmX.A01;
                Integer num15 = c3033LmX.A03;
                TaskViewModel taskViewModel3 = c3033LmX.A02;
                if (!taskViewModel3.A04.A0J) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(6, 1);
                    if (c4816Mc8 != null) {
                        calendar.setTime(c4816Mc8.A05);
                    }
                    C6636NPh c6636NPh = new C6636NPh(c3033LmX, c4816Mc8, 2);
                    DatePickerDialog datePickerDialog = num15 != null ? new DatePickerDialog(contextA08, num15.intValue(), new C5359Mn5(c6636NPh, 2), calendar.get(1), calendar.get(2), calendar.get(5)) : new DatePickerDialog(contextA08, new C5359Mn5(c6636NPh, 2), calendar.get(1), calendar.get(2), calendar.get(5));
                    Calendar calendar2 = Calendar.getInstance();
                    long timeInMillis = calendar2.getTimeInMillis();
                    calendar2.add(6, 18k.A09(AbstractC1600L6t.A0V(taskViewModel3.A01), 72622025755329619L));
                    long timeInMillis2 = calendar2.getTimeInMillis();
                    datePickerDialog.getDatePicker().setMinDate(timeInMillis);
                    if (18k.A1Y(18l.A0M(taskViewModel3.A01), 72340550778558993L)) {
                        datePickerDialog.getDatePicker().setMaxDate(timeInMillis2);
                    }
                    datePickerDialog.getDatePicker().setDescendantFocusability(393216);
                    timePickerDialog = datePickerDialog;
                    timePickerDialog.show();
                }
                return Unit.INSTANCE;
            case 66:
                C3033LmX c3033LmX2 = (C3033LmX) this.A01;
                Context contextA09 = Fv3.A06(this.A00);
                C4816Mc8 c4816Mc9 = c3033LmX2.A01;
                Integer num16 = c3033LmX2.A03;
                if (!c3033LmX2.A02.A04.A0J) {
                    Calendar calendar3 = Calendar.getInstance();
                    calendar3.set(11, 9);
                    calendar3.set(12, 0);
                    calendar3.set(13, 0);
                    if (c4816Mc9 != null) {
                        calendar3.setTime(c4816Mc9.A05);
                    }
                    NPZ npz = new NPZ(c3033LmX2, 19);
                    timePickerDialog = num16 != null ? new TimePickerDialog(contextA09, num16.intValue(), new C5361Mn7(npz, 3), calendar3.get(11), calendar3.get(12), DateFormat.is24HourFormat(contextA09)) : new TimePickerDialog(contextA09, new C5361Mn7(npz, 3), calendar3.get(11), calendar3.get(12), DateFormat.is24HourFormat(contextA09));
                    timePickerDialog.show();
                }
                return Unit.INSTANCE;
            case 67:
                C2905LkT c2905LkT = (C2905LkT) this.A01;
                if (!c2905LkT.A02.A04.A0J) {
                    List listAsList = Arrays.asList(MDQ.ONE_TIME, MDQ.DAILY, MDQ.WEEKLY);
                    C4816Mc8 c4816Mc10 = c2905LkT.A01;
                    int iIndexOf = c4816Mc10 != null ? listAsList.indexOf(c4816Mc10.A01) : 0;
                    Integer num17 = c2905LkT.A03;
                    2Gk r21 = (2Gk) this.A00;
                    AlertDialog.Builder builder = num17 != null ? new AlertDialog.Builder(r21.A0D.A0B, num17.intValue()) : new AlertDialog.Builder(r21.A0D.A0B);
                    builder.setTitle(2ZT.A0I(r21, 2132029859));
                    ArrayList arrayListA02 = 39B.A02(listAsList);
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        arrayListA02.add(2ZT.A0I(r21, ((MDQ) it.next()).displayNameRes));
                    }
                    builder.setSingleChoiceItems((CharSequence[]) arrayListA02.toArray(new String[0]), iIndexOf, new DialogInterfaceOnClickListenerC5366MnC(c2905LkT, listAsList, 5));
                    builder.show();
                }
                return Unit.INSTANCE;
            case 68:
                C2906LkU c2906LkU = (C2906LkU) this.A01;
                fum fumVar = c2906LkU.A03;
                C4765MbI c4765MbI = (C4765MbI) this.A00;
                Integer numA0i = 7Bs.A0i(c4765MbI.A00);
                MO0 mo0 = (MO0) QJb.A0y(c4765MbI.A00);
                fumVar.invoke(numA0i, (mo0 == null || (c5132MhW2 = mo0.A01) == null) ? null : c5132MhW2.A00.name());
                LDB ldb = c2906LkU.A01;
                C4856Mcn c4856Mcn = new C4856Mcn();
                Yoq yoq2 = ldb.A05;
                int size = ((C4765MbI) yoq2.getValue()).A00.size();
                MO0 mo1 = (MO0) QJb.A0y(((C4765MbI) yoq2.getValue()).A00);
                1G9.A07(new Kf5(c4856Mcn, ldb, (mo1 == null || (c5132MhW = mo1.A01) == null) ? null : c5132MhW.A00.name(), (5Bx) null, size), ViewModelKt.getViewModelScope(ldb));
                return Unit.INSTANCE;
            case 69:
                function1 = ((C2730Lhe) this.A01).A01;
                objA02 = L9P.A02((L9P) this.A00);
                function1.invoke(objA02);
                return Unit.INSTANCE;
            case 70:
                return AbstractC5346Mmq.A0E((2Gk) this.A00, ((C2982Lli) this.A01).A00, null);
            case 71:
                return AbstractC5346Mmq.A0E((2Gk) this.A00, ((C2982Lli) this.A01).A01, null);
            case 72:
                return AbstractC5346Mmq.A0D((2Gk) this.A00, 7HS.A1M, ((C3445LtB) this.A01).A09 ? MGY.A2b : MGY.A1c);
            case 73:
                InterfaceC6699NRt interfaceC6699NRt = ((C3445LtB) this.A01).A04;
                obj = null;
                if ((interfaceC6699NRt instanceof MI5) && (mi5 = (MI5) interfaceC6699NRt) != null) {
                    return AbstractC5346Mmq.A0D((2Gk) this.A00, mi5.iconName, mi5.color);
                }
                return obj;
            case 74:
                C3445LtB c3445LtB = (C3445LtB) this.A01;
                InterfaceC6699NRt interfaceC6699NRt2 = c3445LtB.A04;
                String str7 = (!(interfaceC6699NRt2 instanceof C6223N7b) || (c6223N7b = (C6223N7b) interfaceC6699NRt2) == null) ? null : c6223N7b.A00;
                String str8 = c3445LtB.A07;
                if (str8 == null) {
                    if (str7 == null) {
                        fqoA04 = 8f3.A04;
                    }
                    Drawable drawable = (Drawable) this.A00;
                    str3 = c3445LtB.A07;
                    if (str3 != null) {
                        z = str3.length() == 0;
                    }
                    csz.A0o(drawable);
                    C4404MOf c4404MOf = new C4404MOf();
                    c4404MOf.A01 = fqoA04;
                    c4404MOf.A00 = drawable;
                    c4404MOf.A02 = z;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c4404MOf;
                }
                str7 = str8;
                if (str7.length() != 0) {
                    fqoA04 = 8f3.A04(str7, (java.util.Map) null);
                } else {
                    fqoA04 = 8f3.A04;
                }
                Drawable drawable2 = (Drawable) this.A00;
                str3 = c3445LtB.A07;
                if (str3 != null) {
                    if (str3.length() == 0) {
                    }
                }
                csz.A0o(drawable2);
                C4404MOf c4404MOf2 = new C4404MOf();
                c4404MOf2.A01 = fqoA04;
                c4404MOf2.A00 = drawable2;
                c4404MOf2.A02 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4404MOf2;
            case 75:
                function1 = ((C2829LjF) this.A01).A01;
                objA02 = this.A00;
                function1.invoke(objA02);
                return Unit.INSTANCE;
            case 76:
                function1 = ((C2829LjF) this.A01).A02;
                objA02 = this.A00;
                function1.invoke(objA02);
                return Unit.INSTANCE;
            case 77:
                Resources resourcesA06 = Fv4.A06(this.A00);
                int i2 = (int) (resourcesA06.getDisplayMetrics().widthPixels / resourcesA06.getDisplayMetrics().density);
                return AbstractC1603L6w.A0s((i2 - 44) / 2, i2 - 32);
            case 78:
                2Gk r22 = (2Gk) this.A00;
                GradientDrawable gradientDrawableA011 = Fv3.A09();
                gradientDrawableA011.setShape(0);
                gradientDrawableA011.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawableA011.setColors(new int[]{AbstractC5346Mmq.A06(r22, MGY.A0Q, null), AbstractC5346Mmq.A06(r22, MGY.A0P, null), AbstractC5346Mmq.A06(r22, MGY.A0O, null), AbstractC5346Mmq.A06(r22, MGY.A3k, null)});
                long jA0G = 2J6.A0G();
                float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                AbstractC1603L6w.A1X(fArr2, Fv3.A00(r22, jA0G), Fv3.A00(r22, jA0G), Fv3.A00(r22, jA0G), Fv3.A00(r22, jA0G));
                gradientDrawableA011.setCornerRadii(fArr2);
                return gradientDrawableA011;
            case 79:
                return Integer.valueOf(((NTY) this.A01).AYS(MGY.A0i, ((NS1) this.A00).DwR()));
            case 80:
                Dhh.A1E(this.A00);
                ((C4817Mc9) Fv3.A0w(this.A01)).A03.clear();
                return Unit.INSTANCE;
            case 81:
                3CK r23 = 1GE.A00;
                1F2 r24 = 1F0.A02(1vc.A00);
                Object obj6 = this.A00;
                return Fv3.A0K(A01(1G9.A05(new NHo(obj6, this.A01, null, 30), r24), obj6, 80));
            case 82:
                C3300Lqq c3300Lqq = (C3300Lqq) this.A01;
                Set set2 = C3300Lqq.A03;
                String str9 = c3300Lqq.A02;
                3CK r25 = 1GE.A00;
                return Fv3.A0K(NMD.A00(1G9.A05(new C6451NHy(this.A00, c3300Lqq, str9, null, 8), 1F0.A02(1vc.A00)), 6));
            case 83:
                Object obj7 = this.A00;
                if (obj7 == null) {
                    d = 0.0d;
                } else {
                    if (obj7 instanceof N1O) {
                        fA04 = AbstractC1603L6w.A04((2Gk) this.A01) * 0.9f;
                        if (fA04 > 350.0f) {
                            fA04 = 350.0f;
                        }
                    } else {
                        boolean z3 = obj7 instanceof N1K;
                        fA04 = 100.0f;
                        if (z3) {
                            fA04 = 245.0f;
                        }
                    }
                    d = fA04;
                }
                return 4HX.A0R(d);
            case 84:
                LDY ldy = ((C3573LvG) this.A01).A03;
                Context contextA05 = Fv4.A04(this.A00);
                csz.A0n(contextA05);
                ldy.A03.E90(contextA05);
                return Unit.INSTANCE;
            case 85:
                LDY ldy2 = ((C3573LvG) this.A01).A03;
                int i3 = ((C5338Mmi) this.A00).A00 + 1;
                MKW mkw = ldy2.A08;
                C3916M4g c3916M4g = C3916M4g.A00;
                mkw.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).edit().putInt("voice_text_hints_impression_count", i3).commit();
                return Unit.INSTANCE;
            case 86:
                2Gk r26 = (2Gk) this.A00;
                GradientDrawable gradientDrawableA012 = Fv7.A09();
                AbstractC5346Mmq.A0O(gradientDrawableA012, r26, MGY.A1R);
                gradientDrawableA012.setStroke(Fv4.A01(r26, 1), AbstractC5346Mmq.A06(r26, MGY.A1N, null));
                Fv4.A0w(gradientDrawableA012, r26, 2J6.A0d(50));
                return gradientDrawableA012;
            case 87:
                return new RunnableC6320NAv((Handler) this.A01, (Runnable) this.A00);
            case 88:
                C2909LkX c2909LkX = (C2909LkX) this.A01;
                if (c2909LkX.A03 || c2909LkX.A00.A02) {
                    function2 = c2909LkX.A01;
                    function2.invoke();
                    return Unit.INSTANCE;
                }
                function1 = c2909LkX.A02;
                objA02 = 2ZT.A0I((2Gk) this.A00, 2132035657);
                function1.invoke(objA02);
                return Unit.INSTANCE;
            case 89:
                AbstractC5149Mho abstractC5149Mho3 = (AbstractC5149Mho) this.A00;
                String strA0b3 = ((C3097LnZ) this.A01).A05;
                if (abstractC5149Mho3 instanceof M4W) {
                    M4W m4w = (M4W) abstractC5149Mho3;
                    if (strA0b3 == null || strA0b3.length() == 0) {
                        runnable = m4w.A03;
                        abstractC5149Mho = m4w;
                        if (runnable != null) {
                            handler = m4w.A00;
                            abstractC5149Mho2 = m4w;
                            handler.removeCallbacks(runnable);
                            abstractC5149Mho = abstractC5149Mho2;
                        }
                        abstractC5149Mho.A03();
                    } else {
                        String str10 = m4w.A05;
                        if (!strA0b3.equals(str10)) {
                            csz.A0o(str10);
                            if (strA0b3.startsWith(str10)) {
                                String strSubstring = strA0b3.substring(m4w.A05.length());
                                strA0b2 = 0SF.A0b(m4w.A06, strSubstring);
                                m4w.A06 = strA0b2;
                                strA0b3 = 0SF.A0b(m4w.A05, strSubstring);
                            } else {
                                m4w.A03();
                                m4w.A06 = strA0b3;
                                strA0b2 = strA0b3;
                            }
                            m4w.A05 = strA0b3;
                            C4428MPd c4428MPd = m4w.A01;
                            DynamicLayout dynamicLayoutA00 = AbstractC5149Mho.A00(c4428MPd.A05, strA0b2, c4428MPd.A00, c4428MPd.A01, c4428MPd.A03);
                            int lineCount = dynamicLayoutA00.getLineCount();
                            for (int i4 = 0; i4 < lineCount; i4++) {
                                if (i4 % c4428MPd.A02 == 0 && (iA02 = m4w.A01(dynamicLayoutA00.getLineStart(i4) + ((AbstractC5149Mho) m4w).A01)) != -1) {
                                    List list = m4w.A07;
                                    Integer numValueOf2 = Integer.valueOf(iA02);
                                    if (!list.contains(numValueOf2)) {
                                        list.add(numValueOf2);
                                    }
                                }
                            }
                            if (m4w.A04 == null) {
                                m4w.A04();
                            }
                        }
                    }
                } else {
                    M4X m4x = (M4X) abstractC5149Mho3;
                    if (strA0b3 == null || (length = strA0b3.length()) == 0) {
                        runnable = m4x.A03;
                        abstractC5149Mho = m4x;
                        if (runnable != null) {
                            handler = m4x.A00;
                            abstractC5149Mho2 = m4x;
                            handler.removeCallbacks(runnable);
                            abstractC5149Mho = abstractC5149Mho2;
                        }
                        abstractC5149Mho.A03();
                    } else {
                        String str11 = m4x.A05;
                        if (!strA0b3.equals(str11)) {
                            csz.A0o(str11);
                            int iMin = 0;
                            while (true) {
                                int length2 = str11.length();
                                if (iMin >= length) {
                                    iMin = Math.min(length, length2);
                                } else if (iMin < length2 && strA0b3.codePointAt(iMin) == str11.codePointAt(iMin)) {
                                    iMin++;
                                }
                            }
                            if (iMin != 0) {
                                strA0b = 0SF.A0b(m4x.A06, strA0b3.substring(iMin));
                                m4x.A06 = strA0b;
                            } else {
                                m4x.A03();
                                m4x.A06 = strA0b3;
                                strA0b = strA0b3;
                            }
                            m4x.A05 = strA0b3;
                            C4428MPd c4428MPd2 = m4x.A01;
                            DynamicLayout dynamicLayoutA01 = AbstractC5149Mho.A00(c4428MPd2.A05, strA0b, c4428MPd2.A00, c4428MPd2.A01, c4428MPd2.A03);
                            int lineCount2 = dynamicLayoutA01.getLineCount();
                            for (int i5 = 0; i5 < lineCount2; i5++) {
                                if (i5 >= c4428MPd2.A02 && (iA01 = m4x.A01(dynamicLayoutA01.getLineStart(i5) + ((AbstractC5149Mho) m4x).A01)) != -1) {
                                    List list2 = m4x.A07;
                                    Integer numValueOf3 = Integer.valueOf(iA01);
                                    if (!list2.contains(numValueOf3)) {
                                        list2.add(numValueOf3);
                                        ((AbstractC5149Mho) m4x).A00++;
                                        ((AbstractC5149Mho) m4x).A01 = iA01;
                                        m4x.A06 = m4x.A05.substring(iA01);
                                    }
                                }
                            }
                            if (m4x.A04 == null) {
                                m4x.A04();
                            }
                        }
                    }
                }
                return Fv3.A0K(C1655L8w.A01(85));
            case 90:
                C3097LnZ c3097LnZ = (C3097LnZ) this.A01;
                boolean z4 = c3097LnZ.A07;
                2Gk r27 = (2Gk) this.A00;
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(c3097LnZ.A00);
                float fA00 = MUM.A00(r27) * 0.88f;
                if (345.0f <= fA00) {
                    fA00 = 345.0f;
                }
                int i6 = c3097LnZ.A01;
                long j15 = c3097LnZ.A02;
                C4428MPd c4428MPd3 = new C4428MPd();
                c4428MPd3.A05 = textPaint;
                c4428MPd3.A03 = (int) fA00;
                c4428MPd3.A00 = 10.0f;
                c4428MPd3.A01 = 1.0f;
                c4428MPd3.A02 = i6;
                c4428MPd3.A04 = j15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (z4) {
                    M4X m4x2 = new M4X();
                    m4x2.A01 = c4428MPd3;
                    m4x2.A00 = 001.A07();
                    obj3 = m4x2;
                } else {
                    M4W m4w2 = new M4W();
                    m4w2.A01 = c4428MPd3;
                    m4w2.A00 = 001.A07();
                    obj3 = m4w2;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 91:
                switch (((MCO) this.A00).ordinal()) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                        C3035LmZ c3035LmZ = (C3035LmZ) this.A01;
                        return new C3292Lqi(c3035LmZ.A00, c3035LmZ.A02, c3035LmZ.A03);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 7:
                    case 8:
                        return new 2JV(1Rt.A02, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                    case 4:
                    case 5:
                    case 6:
                        LDN ldn = ((C3035LmZ) this.A01).A05;
                        csz.A0n(ldn);
                        C3224Lpc c3224Lpc = new C3224Lpc();
                        c3224Lpc.A00 = ldn;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c3224Lpc;
                    default:
                        throw 18k.A1A();
                }
            case 92:
                1L5 r28 = 3Bc.A0J(((C2833LjJ) this.A01).A00);
                2Vu r29 = (2Vu) this.A00;
                ArrayList arrayListA03 = 39B.A02(r28);
                Iterator it2 = r28.iterator();
                while (it2.hasNext()) {
                    float f3 = 0.0f;
                    if (18k.A06(it2) == Fv7.A04(r29)) {
                        f3 = 1.0f;
                    }
                    arrayListA03.add(Fv6.A0H(f3));
                }
                return arrayListA03;
            case 93:
                LDN ldn2 = ((C3224Lpc) this.A01).A00;
                LDN.A00(ldn2);
                3Bf.A00((Object) null, EnumC4089MBj.SKIPPED, ldn2.A09);
                N50.A00(null, 4So.A02, null, (N50) ((InterfaceC6738NTg) this.A00), "skip", null, 0, 76, 7);
                return Unit.INSTANCE;
            case 94:
                ((C2983Llj) this.A01).A00.A0B(((C5163Mi2) this.A00).A04);
                return Unit.INSTANCE;
            case 95:
                ((2Vu) this.A01).A04(C6609NOg.A01(this.A00, 78));
                return Unit.INSTANCE;
            case 96:
                L9P l9p2 = (L9P) this.A00;
                l9p2.A06();
                String strA12 = 4HW.A12(l9p2.A04());
                C3455LtL c3455LtL = (C3455LtL) this.A01;
                boolean z5 = c3455LtL.A07;
                boolean z6 = true;
                Function3 function7 = c3455LtL.A06;
                if (z5) {
                    if (function7 != null) {
                        function7.invoke(c3455LtL.A01.A04, strA12, Boolean.valueOf(strA12.length() == 0));
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                if (function7 != null) {
                    int length3 = strA12.length();
                    if (length3 <= 0) {
                        InterfaceC6719NSn interfaceC6719NSn = c3455LtL.A01.A04;
                        obj5 = interfaceC6719NSn;
                        obj4 = interfaceC6719NSn;
                        if (length3 != 0) {
                        }
                        function7.invoke(obj4, (Object) null, Boolean.valueOf(z6));
                        return Unit.INSTANCE;
                    }
                    C6229N7h c6229N7h = new C6229N7h();
                    c6229N7h.A00 = strA12;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj5 = c6229N7h;
                    z6 = false;
                    obj4 = obj5;
                    function7.invoke(obj4, (Object) null, Boolean.valueOf(z6));
                    return Unit.INSTANCE;
                }
                return null;
            case 97:
                C3455LtL c3455LtL2 = (C3455LtL) this.A01;
                if (c3455LtL2.A01.A00.A00) {
                    return null;
                }
                if (c3455LtL2.A08) {
                    001.A07().post(new RunnableC6279N9g((L9P) this.A00));
                }
                if (!c3455LtL2.A07) {
                    return null;
                }
                ((L9P) this.A00).A05();
                return null;
            case 98:
                C3036Lma c3036Lma = (C3036Lma) this.A01;
                InterfaceC6707NSb interfaceC6707NSb2 = c3036Lma.A01;
                2Gk r30 = (2Gk) this.A00;
                return 1Y8.A0B(interfaceC6707NSb2, new C6062N0k(r30, c3036Lma), AbstractC5346Mmq.A0N(r30, MGY.A2d, c3036Lma.A02.A0S));
            case 99:
                C3036Lma c3036Lma2 = (C3036Lma) this.A01;
                2Gk r31 = (2Gk) this.A00;
                MGV mgv2 = c3036Lma2.A03;
                if (mgv2 != null) {
                    float f4 = AbstractC5346Mmq.A0F(r31, mgv2).A00;
                    Resources resourcesA04 = r31.A0D.A04();
                    float f5 = f4 * resourcesA04.getDisplayMetrics().scaledDensity;
                    2RC r32 = AbstractC5346Mmq.A0F(r31, mgv2).A02;
                    if (r32 instanceof 2RC) {
                        f = r32.A00 * resourcesA04.getDisplayMetrics().scaledDensity;
                    } else {
                        if (!(r32 instanceof C1662L9d)) {
                            throw 18k.A1A();
                        }
                        f = ((C1662L9d) r32).A00 * f5;
                    }
                    numValueOf = Integer.valueOf((int) f);
                } else {
                    numValueOf = null;
                }
                Context context2 = r31.A0D.A0B;
                int iA07 = AbstractC5346Mmq.A06(r31, MGY.A2d, null);
                MGY mgy3 = MGY.A2p;
                int iA08 = AbstractC5346Mmq.A06(r31, mgy3, null);
                int iA09 = AbstractC5346Mmq.A06(r31, mgy3, null);
                int iIntValue = numValueOf != null ? numValueOf.intValue() / 2 : 0;
                return new 2o3(context2, new 4oP(numValueOf != null ? numValueOf.intValue() : -1, true, true, true), new 5Zw(4NS.A0N(), iIntValue, iIntValue, 4, 204), iA07, iA08, iA09, -1, 1, -1, true, true, true, true, false, true, false, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(int i, Function0 function0) {
        super(0);
        this.$t = i;
        this.A00 = null;
        this.A01 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(2Gk r2, C3368Lrw c3368Lrw, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 26:
            case 28:
                this.A01 = c3368Lrw;
                this.A00 = r2;
                break;
            case 27:
            default:
                this.A00 = r2;
                this.A01 = c3368Lrw;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(2Gk r2, C3609Lvq c3609Lvq, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 30:
            case 31:
            case 33:
            case 35:
                this.A01 = c3609Lvq;
                this.A00 = r2;
                break;
            case 32:
            case 34:
            default:
                this.A00 = r2;
                this.A01 = c3609Lvq;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(Object obj, Object obj2, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(2Gk r2, C3390LsI c3390LsI, int i) {
        super(0);
        this.$t = i;
        if (4 - i != 0) {
            this.A01 = c3390LsI;
            this.A00 = r2;
        } else {
            this.A00 = r2;
            this.A01 = c3390LsI;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(2Gk r2, C3409Lsb c3409Lsb, int i) {
        super(0);
        this.$t = i;
        if (6 - i != 0) {
            this.A01 = c3409Lsb;
            this.A00 = r2;
        } else {
            this.A00 = r2;
            this.A01 = c3409Lsb;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(2Gk r2, C3445LtB c3445LtB, int i) {
        super(0);
        this.$t = i;
        if (72 - i != 0) {
            this.A01 = c3445LtB;
            this.A00 = r2;
        } else {
            this.A00 = r2;
            this.A01 = c3445LtB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(L9P l9p, C3455LtL c3455LtL, int i) {
        super(0);
        this.$t = i;
        if (96 - i != 0) {
            this.A01 = c3455LtL;
            this.A00 = l9p;
        } else {
            this.A00 = l9p;
            this.A01 = c3455LtL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6568NMq(C3900M3q c3900M3q, N0O n0o, int i) {
        super(0);
        this.$t = i;
        if (59 - i != 0) {
            this.A00 = n0o;
            this.A01 = c3900M3q;
        } else {
            this.A01 = c3900M3q;
            this.A00 = n0o;
        }
    }
}
