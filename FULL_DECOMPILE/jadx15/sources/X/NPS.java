package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.LithoView;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import com.meta.metaai.aistudio.immersivethread.view.StackedImageView;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPS extends Vuw implements fum {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPS(Object obj, int i) {
        super(2);
        this.$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, Object obj2, NPS nps) {
        csz.A0n(obj);
        csz.A0o(obj2);
        return nps.A00;
    }

    public static void A01(1RE r1, Object obj, Object[] objArr, int i) {
        r1.A02(new NPS(obj, i), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:122:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:123:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:200:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:205:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:209:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:228:0x0a48 A[DONT_INVERT, PHI: r3
      0x0a48: PHI (r3v19 boolean) = (r3v17 boolean), (r3v17 boolean), (r3v20 boolean) binds: [B:261:0x0a9a, B:263:0x0aa0, B:227:0x0a46] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:247:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:257:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:274:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:287:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:288:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:38:0x0345  */
    /* JADX WARN: Code duplicated, block: B:416:0x0f47  */
    /* JADX WARN: Code duplicated, block: B:423:0x0f69  */
    /* JADX WARN: Code duplicated, block: B:42:0x03a6 A[LOOP:1: B:42:0x03a6->B:438:?, LOOP_START] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v62, types: [android.view.View, android.widget.ImageView, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4, 0Up {
        C5324MmT c5324MmT;
        QuickPerformanceLogger quickPerformanceLogger;
        QuickPerformanceLogger quickPerformanceLogger2;
        MAE mae;
        1Jx lhr;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int i2;
        boolean zA0q;
        ImmersiveVideoPlayerView immersiveVideoPlayerView;
        C5246MkW c5246MkW;
        ImmersiveVideoPlayerView immersiveVideoPlayerView2;
        Function0 function0A01;
        Object obj3;
        Object obj4;
        Object obj5;
        List<C4762MbE> listSingletonList;
        int iA02;
        String str;
        2Vu r3;
        int i3;
        TimeZone timeZone;
        String str2;
        ScheduleMessageViewModel scheduleMessageViewModel;
        Yoq yoq;
        C5331Mmb c5331Mmb;
        TimeZone timeZone2;
        Object value;
        Calendar calendar;
        Object value2;
        Date time;
        boolean zA00;
        C3485Ltp c3485LtpA0N;
        try {
            switch (this.$t) {
                case 0:
                    timeZone = (TimeZone) obj;
                    str2 = (String) obj2;
                    18n.A19(timeZone, str2);
                    C3025LmP c3025LmP = (C3025LmP) this.A00;
                    C5305Mm2 c5305Mm2 = c3025LmP.A00;
                    if (c5305Mm2 != null) {
                        String id = timeZone.getID();
                        csz.A0a(id);
                        c5305Mm2.A03("time_zone_changed", 39C.A04("time_zone_offset_seconds", String.valueOf(timeZone.getRawOffset() / 1000), 02y.A00("time_zone_descriptor", id)));
                    }
                    scheduleMessageViewModel = c3025LmP.A01;
                    yoq = scheduleMessageViewModel.A08;
                    c5331Mmb = (C5331Mmb) yoq.getValue();
                    timeZone2 = c5331Mmb.A09;
                    if (csz.areEqual(timeZone2.getID(), timeZone.getID())) {
                        do {
                            value = yoq.getValue();
                        } while (!yoq.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, null, null, null, null, null, 0, 0, 0, 327679, false, false, false, false, false, true, false)));
                    } else {
                        Calendar calendar2 = Calendar.getInstance(timeZone2);
                        calendar2.setTime(c5331Mmb.A08);
                        int i4 = calendar2.get(1);
                        int i5 = calendar2.get(2);
                        int i6 = calendar2.get(5);
                        calendar = Calendar.getInstance(timeZone);
                        calendar.set(i4, i5, i6, c5331Mmb.A01, c5331Mmb.A02, 0);
                        calendar.set(14, 0);
                        do {
                            value2 = yoq.getValue();
                            time = calendar.getTime();
                            csz.A0a(time);
                        } while (!yoq.AYl(value2, C5331Mmb.A00(null, null, (C5331Mmb) value2, null, null, str2, time, timeZone, 0, 0, 0, 16381, false, false, false, false, false, true, true)));
                    }
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL /* 1 */:
                    timeZone = (TimeZone) obj;
                    str2 = (String) obj2;
                    scheduleMessageViewModel = ((C2971LlX) A00(timeZone, str2, this)).A01;
                    yoq = scheduleMessageViewModel.A08;
                    c5331Mmb = (C5331Mmb) yoq.getValue();
                    timeZone2 = c5331Mmb.A09;
                    if (csz.areEqual(timeZone2.getID(), timeZone.getID())) {
                        Calendar calendar3 = Calendar.getInstance(timeZone2);
                        calendar3.setTime(c5331Mmb.A08);
                        int i7 = calendar3.get(1);
                        int i8 = calendar3.get(2);
                        int i9 = calendar3.get(5);
                        calendar = Calendar.getInstance(timeZone);
                        calendar.set(i7, i8, i9, c5331Mmb.A01, c5331Mmb.A02, 0);
                        calendar.set(14, 0);
                        do {
                            value2 = yoq.getValue();
                            time = calendar.getTime();
                            csz.A0a(time);
                        } while (!yoq.AYl(value2, C5331Mmb.A00(null, null, (C5331Mmb) value2, null, null, str2, time, timeZone, 0, 0, 0, 16381, false, false, false, false, false, true, true)));
                    } else {
                        do {
                            value = yoq.getValue();
                        } while (!yoq.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, null, null, null, null, null, 0, 0, 0, 327679, false, false, false, false, false, true, false)));
                    }
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    InterfaceC7006Nbb interfaceC7006Nbb = (InterfaceC7006Nbb) A00(obj, obj2, this);
                    interfaceC7006Nbb.Ee0();
                    interfaceC7006Nbb.Bjn().A06(0Rv.A00, null, C6571NMt.A02(obj, obj2, interfaceC7006Nbb, 136));
                    return Unit.INSTANCE;
                case 3:
                    MCP mcp = (MCP) obj;
                    csz.A0n(mcp);
                    C4024M8v c4024M8v = (C4024M8v) this.A00;
                    MXF mxf = c4024M8v.A01;
                    if (mxf != null) {
                        AbstractC1601L6u.A1X(mxf.A00, new C4547MTy());
                    }
                    LDQ ldq = c4024M8v.A04;
                    if (ldq == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    C4667MYp c4667MYp = c4024M8v.A02;
                    ldq.A05(mcp, c4667MYp.A05, c4667MYp.A06, null);
                    return Unit.INSTANCE;
                case 4:
                    dsy dsyVar = (dsy) obj2;
                    C3684Lx4 c3684Lx4 = (C3684Lx4) A00(obj, dsyVar, this);
                    Fuk fuk = C3684Lx4.A05;
                    dsyVar.A0B = c3684Lx4.A04;
                    dsyVar.A0K();
                    function0A01 = C6563NMl.A03(dsyVar, 150);
                    return AbstractC1600L6t.A0a(function0A01);
                case 5:
                    2tQ r0 = (2tQ) obj;
                    csz.A0q(r0, 0);
                    Integer num2 = C3612Lvt.A09;
                    long jA0E = 2J6.A0E();
                    r0.A08(97177119);
                    ViewOutlineProvider viewOutlineProvider = (ViewOutlineProvider) 2Gp.A00(r0, new HiT(r0, jA0E), new Object[]{null, 1S9.A06(jA0E)});
                    r0.A07();
                    boolean zA0P = AbstractC5346Mmq.A0P(r0, MGU.A0g);
                    long jA09 = !zA0P ? 2J6.A09() : ANS.A07();
                    20X r10 = 1Rt.A02;
                    long jA010 = 2J6.A09();
                    1Rt r2 = 2H1.A07(AbstractC1602L6v.A0d(r10, 1S9.A06(jA010), jA09), 100.0f);
                    C3612Lvt c3612Lvt = (C3612Lvt) this.A00;
                    1Rt r39 = 2QR.A07(r2, C6615NOm.A04(r0, c3612Lvt, 115), 0.0f, 0.0f);
                    long jA08 = AbstractC5346Mmq.A08(r0, MGW.A0z);
                    1PS r15 = ((2Gk) r0).A0D;
                    1PW r13 = r15.A0E;
                    csz.A0q(r13, 1);
                    long j = C3612Lvt.A08;
                    if (2J6.A00(r13, jA08) >= 2J6.A00(r13, j)) {
                        jA08 = j;
                    }
                    if (2J6.A00(r13, jA08) == 0) {
                        jA08 = j;
                    }
                    C6568NMq c6568NMqA01 = C6568NMq.A01(r0, c3612Lvt, 13);
                    r0.A08(97177120);
                    1Rt r11 = (1Rt) C6571NMt.A00(r0, c6568NMqA01, c3612Lvt, new Object[]{Boolean.valueOf(c3612Lvt.A06), c3612Lvt.A02}, 142);
                    r0.A07();
                    1Rt r14 = 2H1.A07(AbstractC1601L6u.A0R(viewOutlineProvider, r10), 100.0f);
                    9BM r16 = 1Oi.A01(r15);
                    2J8 r12 = 2J8.A02;
                    MGY mgy = MGY.A1n;
                    C6403NEb c6403NEb = c3612Lvt.A03;
                    r16.A07(r12, AbstractC5346Mmq.A06(r0, mgy, c6403NEb != null ? c6403NEb.A0S : null));
                    MGW mgw = MGW.A0y;
                    r16.A06(r12, AbstractC5346Mmq.A02(r0, mgw));
                    1Rt r17 = AbstractC1602L6v.A0a(r16, r14, 8.0f);
                    ArrayList arrayListA0z = 001.A0z();
                    ArrayList arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(C3612Lvt.A04(r0, r11, c3612Lvt));
                    arrayListA0z2.add(C3612Lvt.A03(r0, c3612Lvt, c6568NMqA01, jA08, zA0P));
                    arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    2IP r18 = new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    1Nv r4 = new 1Nv();
                    AbstractC1602L6v.A1J(r18, r15, r4);
                    if (r4.A00 < r0.Fzs(jA08)) {
                        return r18;
                    }
                    1Rt r41 = r17.A00(2H1.A0A(r10, jA08));
                    ArrayList arrayListA0z3 = 001.A0z();
                    ArrayList arrayListA0z4 = 001.A0z();
                    arrayListA0z4.add(C3612Lvt.A04(r0, r11, c3612Lvt));
                    arrayListA0z4.add(C3612Lvt.A03(r0, c3612Lvt, c6568NMqA01, jA08, zA0P));
                    if (zA0P) {
                        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                        int iA06 = AbstractC5346Mmq.A06(r0, c3612Lvt.A05 ? MGY.A3M : MGY.A3L, c6403NEb != null ? c6403NEb.A0S : null);
                        MGY mgy2 = MGY.A3c;
                        arrayListA0z4.add(new 2JV(20Y.A02(new GradientDrawable(orientation, new int[]{iA06, AbstractC5346Mmq.A06(r0, mgy2, c6403NEb != null ? c6403NEb.A0S : null), AbstractC5346Mmq.A06(r0, mgy2, c6403NEb != null ? c6403NEb.A0S : null)}), AbstractC1601L6u.A0U(2QL.A08(2QL.A06(r10), Fv8.A0o()), 2J6.A0B())), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    } else {
                        1Rt r19 = Fv6.A0X(2QL.A0Q(Fv5.A0U(AbstractC5346Mmq.A0H(r0, r10, MGY.A0V, c6403NEb != null ? c6403NEb.A0S : null), 52), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), jA010);
                        9BM r8 = 1Oi.A01(r15);
                        2J8 r5 = 2J8.A09;
                        r8.A06(r5, AbstractC5346Mmq.A02(r0, mgw));
                        1Rt r43 = Fv7.A0S(r8, r19, r5, AbstractC5346Mmq.A06(r0, mgy, c6403NEb != null ? c6403NEb.A0S : null));
                        ArrayList arrayListA0z5 = 001.A0z();
                        String strA0I = 2ZT.A0I(r0, 2132029193);
                        Integer num3 = 0Rv.A00;
                        MGY mgy3 = MGY.A2j;
                        MGV mgv = MGV.A03;
                        MGY mgy4 = MGY.A1m;
                        C6563NMl c6563NMlA03 = C6563NMl.A03(c6568NMqA01, 153);
                        Integer numA0w = AbstractC1600L6t.A0w();
                        arrayListA0z5.add(new C3485Ltp(null, null, null, mgy3, mgy4, null, null, mgv, strA0I, num3, num3, num3, numA0w, numA0w, c6563NMlA03, true, false));
                        arrayListA0z4.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                    }
                    arrayListA0z3.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    return new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                case 6:
                    str = (String) obj;
                    r3 = (2Vu) A00(str, obj2, this);
                    i3 = 26;
                    r3.A04(new NOZ(str, obj2, i3));
                    return Unit.INSTANCE;
                case 7:
                    Dhg.A1I(obj);
                    C4843Mca c4843Mca = (C4843Mca) obj2;
                    csz.A0o(c4843Mca);
                    AoM aoMA00 = AoL.A00(C3555Luy.A09);
                    AbstractC4953MeN.A01(aoMA00, "marker");
                    AbstractC4953MeN.A00(aoMA00, c4843Mca.A00);
                    AbstractC5256Mki.A02(aoMA00, this.A00);
                    aoMA00.A03();
                    return Unit.INSTANCE;
                case 8:
                    View view = (View) obj;
                    MotionEvent motionEvent = (MotionEvent) obj2;
                    boolean zA1Q = 18m.A1Q(view, motionEvent);
                    Function1 function1 = ((C3606Lvn) this.A00).A0C;
                    if (function1 != null) {
                        function1.invoke(motionEvent);
                    } else {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            AbstractC1602L6v.A1D(view, zA1Q);
                        } else if (action == zA1Q) {
                            AbstractC1602L6v.A1D(view, false);
                        } else if (action == 2) {
                            AbstractC1602L6v.A1D(view, zA1Q);
                        } else if (action == 3) {
                            AbstractC1602L6v.A1D(view, false);
                        }
                    }
                    return B5E.A02;
                case 9:
                    str = (String) obj;
                    r3 = (2Vu) A00(str, obj2, this);
                    i3 = 27;
                    r3.A04(new NOZ(str, obj2, i3));
                    return Unit.INSTANCE;
                case 10:
                    return ((fum) this.A00).invoke(obj, Integer.valueOf(Dhh.A0C(obj2, obj)));
                case 11:
                    65P r1 = (65P) obj;
                    int iA00 = 001.A00(obj2);
                    csz.A0q(r1, 0);
                    String strA0V = 0SF.A0V("quiz-page-", iA00);
                    C2978Lle c2978Lle = (C2978Lle) this.A00;
                    1Ro r6 = AbstractC5327MmX.A00(r1, 20Y.A0c(2QL.A0Q(Fv4.A0R(Fv3.A0W(1Rt.A02, c2978Lle.A03), c2978Lle.A00), (1S9) null, (Float) null, ANR.A0i(), (Float) null), true), null, Integer.valueOf(c2978Lle.A02), new NOK(c2978Lle, iA00, 15), null, null, null, 1, ANS.A07(), AbstractC5346Mmq.A08(r1, MGW.A1N), true, true, true, false, false, true);
                    AjZ.A00(r6, strA0V);
                    return r6;
                case 12:
                    2Gk r7 = (2Gk) obj;
                    long j2 = ((2Zc) obj2).A00;
                    csz.A0q(r7, 0);
                    C2820Lj6 c2820Lj6 = (C2820Lj6) this.A00;
                    CharSequence charSequence = c2820Lj6.A00;
                    int iA01 = 2Zc.A01(j2);
                    csz.A0q(charSequence, 0);
                    if (iA01 <= 0 || !(charSequence instanceof Spanned)) {
                        listSingletonList = Collections.singletonList(new C4762MbE(charSequence, null));
                    } else {
                        Spanned spanned = (Spanned) charSequence;
                        int i10 = 0;
                        Object[] spans = spanned.getSpans(0, charSequence.length(), LB5.class);
                        csz.A0a(spans);
                        List<LB5> listA0D = 18r.A0D(new NCH(charSequence, 10), spans);
                        ArrayList arrayListA0z6 = 001.A0z();
                        for (LB5 lb5 : listA0D) {
                            int spanStart = spanned.getSpanStart(lb5);
                            int spanEnd = spanned.getSpanEnd(lb5);
                            C5229Mk8 c5229Mk8 = lb5.A00;
                            if (c5229Mk8 != null) {
                                float fA02 = 18k.A02(lb5.A01.getValue());
                                TextPaint textPaint = new TextPaint();
                                textPaint.setTextSize(c5229Mk8.A00);
                                textPaint.density = fA02;
                                iA02 = c5229Mk8.A03(textPaint, charSequence, spanStart, spanEnd, null);
                            } else {
                                iA02 = AbstractC1601L6u.A02(lb5.getDrawable());
                            }
                            if (iA02 > iA01 && spanStart >= i10 && spanEnd > spanStart) {
                                if (spanStart > i10) {
                                    arrayListA0z6.add(new C4762MbE(new SpannedString(charSequence.subSequence(i10, spanStart)), null));
                                }
                                arrayListA0z6.add(new C4762MbE(new SpannedString(charSequence.subSequence(spanStart, spanEnd)), AbstractC1600L6t.A0x(iA02)));
                                i10 = spanEnd;
                            }
                        }
                        if (i10 < charSequence.length()) {
                            arrayListA0z6.add(new C4762MbE(new SpannedString(charSequence.subSequence(i10, charSequence.length())), null));
                        }
                        boolean zIsEmpty = arrayListA0z6.isEmpty();
                        listSingletonList = arrayListA0z6;
                        if (zIsEmpty) {
                            listSingletonList = Collections.singletonList(new C4762MbE(charSequence, null));
                        }
                    }
                    if (!(listSingletonList instanceof Collection) || !listSingletonList.isEmpty()) {
                        Iterator it = listSingletonList.iterator();
                        while (it.hasNext()) {
                            if (((C4762MbE) it.next()).A01 != null) {
                                02y[] r9 = 02y.A01(AbstractC4583MVi.A00, (Object) null);
                                20X r110 = 1Rt.A02;
                                ArrayList arrayListA0z7 = 001.A0z();
                                for (C4762MbE c4762MbE : listSingletonList) {
                                    Integer num4 = c4762MbE.A01;
                                    arrayListA0z7.add(num4 == null ? new C3290Lqg(r110, c2820Lj6, c4762MbE.A00) : AP1.A02(r7, r110, new C6605NOc(30, c4762MbE, c2820Lj6, num4), AbstractC1600L6t.A0D()));
                                }
                                return Fv3.A0Y(new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false), (02y[]) null, r9);
                            }
                        }
                    }
                    return c2820Lj6.A01.invoke(r7, c2820Lj6.A00, 1Rt.A02);
                case 13:
                    LBX lbx = (LBX) obj2;
                    C3665Lwl c3665Lwl = (C3665Lwl) A00(obj, lbx, this);
                    lbx.A06 = c3665Lwl.A04;
                    lbx.A07 = c3665Lwl.A05;
                    i = 47;
                    obj5 = c3665Lwl;
                    obj4 = lbx;
                    function0A01 = C6568NMq.A01(obj4, obj5, i);
                    return AbstractC1600L6t.A0a(function0A01);
                case 14:
                    LBX lbx2 = (LBX) obj2;
                    lbx2.A08 = ((C3665Lwl) A00(obj, lbx2, this)).A07;
                    i2 = 54;
                    obj3 = lbx2;
                    function0A01 = C6562NMk.A04(obj3, i2);
                    return AbstractC1600L6t.A0a(function0A01);
                case 15:
                    LBX lbx3 = (LBX) obj2;
                    lbx3.A09 = ((C3665Lwl) A00(obj, lbx3, this)).A08;
                    i2 = 55;
                    obj3 = lbx3;
                    function0A01 = C6562NMk.A04(obj3, i2);
                    return AbstractC1600L6t.A0a(function0A01);
                case 16:
                    LBY lby = (LBY) obj2;
                    C3666Lwm c3666Lwm = (C3666Lwm) A00(obj, lby, this);
                    lby.A06 = c3666Lwm.A04;
                    lby.A07 = c3666Lwm.A05;
                    i = 49;
                    obj5 = c3666Lwm;
                    obj4 = lby;
                    function0A01 = C6568NMq.A01(obj4, obj5, i);
                    return AbstractC1600L6t.A0a(function0A01);
                case 17:
                    LBY lby2 = (LBY) obj2;
                    lby2.A08 = ((C3666Lwm) A00(obj, lby2, this)).A07;
                    i2 = 56;
                    obj3 = lby2;
                    function0A01 = C6562NMk.A04(obj3, i2);
                    return AbstractC1600L6t.A0a(function0A01);
                case 18:
                    LBY lby3 = (LBY) obj2;
                    lby3.A09 = ((C3666Lwm) A00(obj, lby3, this)).A08;
                    i2 = 57;
                    obj3 = lby3;
                    function0A01 = C6562NMk.A04(obj3, i2);
                    return AbstractC1600L6t.A0a(function0A01);
                case 19:
                    MCP mcp2 = (MCP) obj;
                    csz.A0n(mcp2);
                    NTX ntx = ((C3902M3s) this.A00).A00;
                    if (ntx != null) {
                        ntx.Erd(mcp2);
                    }
                    return Unit.INSTANCE;
                case 20:
                    View view2 = (View) obj2;
                    csz.A0n(obj);
                    csz.A0o(view2);
                    Drawable background = view2.getBackground();
                    csz.A0t(background, "null cannot be cast to non-null type com.meta.metaai.shared.litho.ui.gradient.LinearGradientComponent.Companion.LinearGradientDrawable");
                    C3692LxC c3692LxC = (C3692LxC) this.A00;
                    int[] iArr = c3692LxC.A03;
                    float[] fArr = c3692LxC.A02;
                    PointF pointF = c3692LxC.A01;
                    PointF pointF2 = c3692LxC.A00;
                    4HX.A1O(iArr, pointF, pointF2);
                    ((ShapeDrawable) background).setShaderFactory(new C1691LAh(pointF, pointF2, fArr, iArr));
                    function0A01 = C1655L8w.A01(32);
                    return AbstractC1600L6t.A0a(function0A01);
                case 21:
                    LC8 lc8 = (LC8) obj2;
                    boolean zA1S = 18m.A1S(obj, lc8);
                    C3688Lx8 c3688Lx8 = (C3688Lx8) this.A00;
                    lc8.A09 = C6562NMk.A04(c3688Lx8, 67);
                    C5158Mhx c5158Mhx = c3688Lx8.A01;
                    Function0 function0 = c3688Lx8.A03;
                    Function0 function2 = c3688Lx8.A02;
                    csz.A0q(c5158Mhx, 0);
                    int iA03 = HqC.A02(function0, function2, zA1S ? 1 : 0);
                    StackedImageView stackedImageView = lc8.A06;
                    String str3 = c5158Mhx.A01;
                    String str4 = c5158Mhx.A02;
                    C1612L7f c1612L7fA03 = C1612L7f.A03(function0, 113);
                    NPZ npz = new NPZ(function2, 10);
                    C1728LBw c1728LBw = stackedImageView.A01;
                    c1728LBw.A03 = c1612L7fA03;
                    c1728LBw.A04 = npz;
                    c1728LBw.setVisibility(001.A1T(str3) ? 0 : 8);
                    ?? r20 = stackedImageView.A02;
                    r20.setVisibility(str4 != null ? 0 : 8);
                    MZa mZa = c1728LBw.A01;
                    if (mZa.A00(str3)) {
                        Function1 function3 = c1728LBw.A03;
                        if (function3 != null) {
                            function3.invoke(str3);
                        }
                    } else {
                        List list = c1728LBw.A02;
                        ?? r21 = (NetworkImageView) list.get(0);
                        r21.getDrawable();
                        mZa.A00 = 02y.A00(Long.valueOf(002.A08()), str3);
                        list.get(zA1S ? 1 : 0);
                        r21.setAlpha(1.0f);
                        r21.A02 = c1728LBw.A03;
                        r21.A03 = c1728LBw.A04;
                        r21.A02(str3);
                    }
                    r20.A02(str4);
                    String str5 = c5158Mhx.A03;
                    boolean z4 = true;
                    if (str5 != null) {
                        z = str5.length() == 0;
                    }
                    String str6 = c5158Mhx.A00;
                    if (str6 != null) {
                        z2 = str6.length() == 0;
                    }
                    if (z) {
                        z3 = z2;
                    }
                    if (!c5158Mhx.A04 || z3) {
                        num = 0Rv.A0N;
                    } else if (c5158Mhx.A09) {
                        if (z) {
                            num = 0Rv.A01;
                        } else if (z2) {
                            num = 0Rv.A0C;
                        } else {
                            num = 0Rv.A00;
                        }
                    } else if (z) {
                        num = 0Rv.A01;
                    } else {
                        num = 0Rv.A0C;
                    }
                    int iIntValue = num.intValue();
                    if (iIntValue != 3) {
                        boolean z5 = c5158Mhx.A05;
                        if (iIntValue != 0) {
                            if (iIntValue != iA03) {
                                if (z5) {
                                    C5246MkW c5246MkW2 = lc8.A04;
                                    if (c5246MkW2 != null) {
                                        zA0q = 002.A0q(c5246MkW2.A08 ? 1 : 0, zA1S ? 1 : 0);
                                        LC8.A03(lc8);
                                        if (!lc8.A0G) {
                                            if (!zA0q) {
                                                z4 = false;
                                            }
                                        }
                                        lc8.A0G = z4;
                                    }
                                } else if (!lc8.A0F) {
                                    if (lc8.A0G) {
                                        c5246MkW = lc8.A04;
                                        if (c5246MkW != null) {
                                            c5246MkW.A03();
                                        }
                                        lc8.A0G = false;
                                    } else {
                                        LC8.A01(c5158Mhx, lc8, zA1S);
                                    }
                                }
                            } else if (z5) {
                                if (lc8.A05 != null) {
                                    LC8.A04(lc8);
                                    if (!lc8.A0G && ((immersiveVideoPlayerView2 = lc8.A05) == null || immersiveVideoPlayerView2.A09 != 0Rv.A0N)) {
                                        z4 = false;
                                    }
                                    lc8.A0G = z4;
                                }
                            } else if (!lc8.A0F) {
                                if (lc8.A0G) {
                                    ImmersiveVideoPlayerView immersiveVideoPlayerView3 = lc8.A05;
                                    if (immersiveVideoPlayerView3 != null) {
                                        immersiveVideoPlayerView3.A07();
                                    }
                                    lc8.A0G = false;
                                } else {
                                    LC8.A02(c5158Mhx, lc8, zA1S);
                                }
                            }
                        } else if (z5) {
                            if (lc8.A05 != null || lc8.A04 != null) {
                                C5246MkW c5246MkW3 = lc8.A04;
                                if (c5246MkW3 != null) {
                                    zA0q = c5246MkW3.A08 == zA1S;
                                }
                                LC8.A04(lc8);
                                LC8.A03(lc8);
                                if (!lc8.A0G && ((immersiveVideoPlayerView = lc8.A05) == null || immersiveVideoPlayerView.A09 != 0Rv.A0N)) {
                                    if (!zA0q) {
                                        z4 = false;
                                    }
                                }
                                lc8.A0G = z4;
                            }
                        } else if (!lc8.A0F) {
                            if (lc8.A0G) {
                                ImmersiveVideoPlayerView immersiveVideoPlayerView4 = lc8.A05;
                                if (immersiveVideoPlayerView4 != null) {
                                    immersiveVideoPlayerView4.A07();
                                }
                                c5246MkW = lc8.A04;
                                if (c5246MkW != null) {
                                    c5246MkW.A03();
                                }
                                lc8.A0G = false;
                            } else {
                                LC8.A02(c5158Mhx, lc8, false);
                                LC8.A01(c5158Mhx, lc8, false);
                            }
                        }
                    } else {
                        LC8.A06(lc8);
                    }
                    i2 = 68;
                    obj3 = lc8;
                    function0A01 = C6562NMk.A04(obj3, i2);
                    return AbstractC1600L6t.A0a(function0A01);
                case 22:
                    C1710LBa c1710LBa = (C1710LBa) obj2;
                    C3686Lx6 c3686Lx6 = (C3686Lx6) A00(obj, c1710LBa, this);
                    c1710LBa.A03(c3686Lx6.A02, c3686Lx6.A03, c3686Lx6.A00, c3686Lx6.A04);
                    if (c3686Lx6.A05) {
                        MB5 mb5 = c3686Lx6.A02;
                        csz.A0o(mb5);
                        Dhh.A1Q(c1710LBa.A0C);
                        c1710LBa.A0C = 1G9.A05(new SU4(c1710LBa, mb5, (5Bx) null, 1600L), c1710LBa.A0A);
                    }
                    i = 53;
                    obj5 = c3686Lx6;
                    obj4 = c1710LBa;
                    function0A01 = C6568NMq.A01(obj4, obj5, i);
                    return AbstractC1600L6t.A0a(function0A01);
                case 23:
                    return ((C3129Lo5) this.A00).A08.invoke(obj2);
                case 24:
                    View view3 = (View) obj;
                    String str7 = (String) obj2;
                    boolean zA1S2 = 18m.A1S(view3, str7);
                    csz.A0q(this.A00, zA1S2 ? 1 : 0);
                    if (str7.length() != 0) {
                        Context contextA08 = 18l.A08(view3);
                        Context baseContext = contextA08;
                        while (!(baseContext instanceof Activity)) {
                            if (baseContext instanceof ContextWrapper) {
                                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                                csz.A0a(baseContext);
                            }
                        }
                        MY5 my5 = new MY5();
                        List listSingletonList2 = Collections.singletonList(new C2463LcX(ady.AHn, baseContext.getString(2132029785), new C6553NMb(baseContext, my5, str7, 25)));
                        Integer num5 = 0Rv.A01;
                        Integer num6 = 0Rv.A00;
                        long j3 = my5.A01 + 1;
                        my5.A01 = j3;
                        C4839McW c4839McW = my5.A02;
                        if (c4839McW != null) {
                            my5.A02 = null;
                            c4839McW.A00();
                        }
                        if (j3 == my5.A01) {
                            QJa qJa = QJa.A00;
                            ArrayList arrayListA0z8 = 001.A0z();
                            Iterator it2 = listSingletonList2.iterator();
                            while (it2.hasNext()) {
                                ANR.A1T(arrayListA0z8, it2);
                            }
                            ArrayList arrayListA0z9 = 001.A0z();
                            Iterator it3 = qJa.iterator();
                            while (it3.hasNext()) {
                                ANR.A1T(arrayListA0z9, it3);
                            }
                            1PS r111 = new 1PS(contextA08, (1uG) null, (1Pk) null);
                            View lithoView = new LithoView(r111, (AttributeSet) null);
                            ArrayList arrayListA1D = QJb.A1D(arrayListA0z9, arrayListA0z8);
                            if (!(arrayListA1D instanceof Collection) || !arrayListA1D.isEmpty()) {
                                Iterator it4 = arrayListA1D.iterator();
                                while (it4.hasNext()) {
                                    it4.next();
                                }
                            }
                            if (arrayListA0z9.isEmpty()) {
                                C6557NMf c6557NMfA02 = C6557NMf.A02(my5, 74);
                                ArrayList arrayListA0z10 = 001.A0z();
                                Iterator it5 = arrayListA0z8.iterator();
                                while (it5.hasNext()) {
                                    ANR.A1T(arrayListA0z10, it5);
                                }
                                if (!(arrayListA0z10 instanceof Collection) || !arrayListA0z10.isEmpty()) {
                                    Iterator it6 = arrayListA0z10.iterator();
                                    while (it6.hasNext()) {
                                        it6.next();
                                    }
                                }
                                ArrayList arrayListA0z11 = 001.A0z();
                                for (Object obj6 : arrayListA0z10) {
                                    if (obj6 instanceof C2463LcX) {
                                        arrayListA0z11.add(obj6);
                                    }
                                }
                                QJZ qjz = QJZ.A00;
                                lhr = new LH7("FDSContextMenu");
                                lhr.A00 = arrayListA0z11;
                                lhr.A02 = c6557NMfA02;
                                lhr.A01 = qjz;
                            } else {
                                ArrayList arrayListA0z12 = 001.A0z();
                                for (Object obj7 : arrayListA0z8) {
                                    if (obj7 instanceof C2463LcX) {
                                        arrayListA0z12.add(obj7);
                                    }
                                }
                                ArrayList arrayListA0z13 = 001.A0z();
                                for (Object obj8 : arrayListA0z9) {
                                    if (obj8 instanceof C2463LcX) {
                                        arrayListA0z13.add(obj8);
                                    }
                                }
                                C6557NMf c6557NMfA03 = C6557NMf.A02(my5, 75);
                                QJZ qjz2 = QJZ.A00;
                                lhr = new LHR("FDSContextMenuExpandable");
                                lhr.A00 = arrayListA0z12;
                                lhr.A01 = arrayListA0z13;
                                lhr.A03 = c6557NMfA03;
                                lhr.A02 = qjz2;
                            }
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            20b r22 = new 20b(r111);
                            r22.A04 = lhr;
                            AbstractC1600L6t.A1S(r22, lithoView);
                            N85 n85 = new N85(my5);
                            EnumC4111MCg enumC4111MCg = EnumC4111MCg.A02;
                            C1726LBt c1726LBt = new C1726LBt(contextA08);
                            c1726LBt.A03 = view3;
                            c1726LBt.A02 = lithoView;
                            c1726LBt.A05 = num6;
                            c1726LBt.A07 = num5;
                            c1726LBt.A04 = enumC4111MCg;
                            c1726LBt.A01 = new Rect();
                            ViewOnClickListenerC5443Mpy.A00(c1726LBt, n85, 4);
                            AbstractC1601L6u.A1H(lithoView, -2);
                            c1726LBt.addView(lithoView);
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            my5.A00 = 1 + my5.A00;
                            C4839McW c4839McW2 = new C4839McW(18l.A08(c1726LBt));
                            1xf r112 = new 1xf();
                            1G5 r113 = 7Br.A1D();
                            c4839McW2.A0C = zA1S2;
                            c4839McW2.A0A = zA1S2;
                            c4839McW2.A09 = false;
                            c4839McW2.A05 = num5;
                            c4839McW2.A0B = zA1S2;
                            c4839McW2.A00 = 0;
                            c4839McW2.A02(c1726LBt);
                            c4839McW2.A01 = new C5626Msw(c1726LBt, my5, c4839McW2, r112, r113);
                            c1726LBt.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 48));
                            my5.A02 = c4839McW2;
                            c4839McW2.A01();
                        }
                    }
                    return Unit.INSTANCE;
                case 25:
                    M42 m42 = (M42) this.A00;
                    boolean z6 = AbstractC6053N0b.A01(m42).A07;
                    TaskViewModel taskViewModelA0w = AbstractC1601L6u.A0w(m42);
                    if (z6) {
                        C6609NOg c6609NOgA01 = C6609NOg.A01(m42, 22);
                        C1655L8w c1655L8wA01 = C1655L8w.A01(50);
                        TaskViewModel.A06(taskViewModelA0w);
                        1G9.A07(new NHk(c1655L8wA01, taskViewModelA0w, c6609NOgA01, null, 4), taskViewModelA0w.A00);
                    } else {
                        taskViewModelA0w.A0C(C6562NMk.A04(m42, 103), new C6635NPg(m42, 8));
                    }
                    return Unit.INSTANCE;
                case 26:
                    M43.A01((M43) this.A00, null, false);
                    return Unit.INSTANCE;
                case 27:
                    C3908M3y c3908M3y = (C3908M3y) this.A00;
                    0YG r23 = AbstractC1601L6u.A0H(c3908M3y);
                    Bundle bundleA06 = 001.A06();
                    bundleA06.putString("selected_emoji", c3908M3y.A00);
                    r23.A1T("emoji_picker_result", bundleA06);
                    C3908M3y.A01(c3908M3y).A00(null);
                    return Unit.INSTANCE;
                case 28:
                    int iA04 = 001.A00(obj);
                    String str8 = (String) obj2;
                    C5227Mk6 c5227Mk6 = ((M44) this.A00).A01;
                    if (c5227Mk6 == null) {
                        csz.A0x("logger");
                        throw 0S4.createAndThrow();
                    }
                    C5227Mk6.A01(c5227Mk6, Integer.valueOf(iA04), null, str8, null, 127, 0);
                    return Unit.INSTANCE;
                case 29:
                    String str9 = (String) obj;
                    MQ9 mq9 = (MQ9) obj2;
                    csz.A0o(mq9);
                    5MI r24 = mq9.A02;
                    5MI r25 = 5MI.A03;
                    C3602Lvj c3602Lvj = (C3602Lvj) this.A00;
                    1Rt r26 = C3602Lvj.A0I;
                    InterfaceC6738NTg interfaceC6738NTg = c3602Lvj.A09;
                    if (r24 == r25) {
                        AbstractC4522MSz.A00(new C6604NOb(19, interfaceC6738NTg, 001.A1T(c3602Lvj.A0C.invoke())));
                    } else {
                        7HZ r27 = c3602Lvj.A02;
                        String str10 = (String) c3602Lvj.A0C.invoke();
                        String str11 = mq9.A07;
                        long j4 = mq9.A00;
                        long j5 = mq9.A01;
                        N50 n50 = (N50) interfaceC6738NTg;
                        csz.A0f(str11);
                        int i11 = str10 != null ? 82 : 98;
                        C1776LEo c1776LEo = new C1776LEo();
                        c1776LEo.A07("local_call_id", str10);
                        C1775LEn c1775LEn = new C1775LEn();
                        c1775LEn.A07("id", str11);
                        c1775LEn.A07("category", str9);
                        c1775LEn.A06(18j.A00(291), Long.valueOf(j4));
                        c1775LEn.A06("relative_position", Long.valueOf(j5));
                        c1776LEo.A02(c1775LEn, "conversation_starter");
                        N50.A00(r27, null, c1776LEo, n50, "conversation_starter", null, 0, i11, Integer.MIN_VALUE);
                    }
                    c3602Lvj.A0G.invoke(mq9.A02 == r25 ? mq9.A0A : mq9.A08, mq9.A07, mq9.A05, r24);
                    return Unit.INSTANCE;
                case 30:
                    csz.A0o(obj2);
                    C3602Lvj c3602Lvj2 = (C3602Lvj) this.A00;
                    1Rt r28 = C3602Lvj.A0I;
                    c3602Lvj2.A0F.invoke(obj, obj2);
                    return Unit.INSTANCE;
                case 31:
                    String str12 = (String) obj;
                    csz.A0n(str12);
                    C4014M8l.A01((Fragment) this.A00).A0Q().A06(0Rv.A00, str12, (Function0) obj2);
                    return Unit.INSTANCE;
                case 32:
                    int iA05 = 001.A00(obj);
                    String str13 = (String) obj2;
                    csz.A0q(str13, 1);
                    WriteWithAICreationViewModel writeWithAICreationViewModel = ((C2983Llj) this.A00).A00;
                    Yoq yoq2 = writeWithAICreationViewModel.A0A;
                    AbstractC4348MLt abstractC4348MLt = AbstractC1600L6t.A0s(yoq2).A01;
                    String str14 = (!(abstractC4348MLt instanceof MAE) || (mae = (MAE) abstractC4348MLt) == null) ? null : mae.A01;
                    if (!writeWithAICreationViewModel.A0G && str14 != null && str14.length() != 0) {
                        writeWithAICreationViewModel.A0G = true;
                        C5231MkA c5231MkA = writeWithAICreationViewModel.A02;
                        C3916M4g c3916M4g = C3916M4g.A00;
                        if (18k.A1Y(1B2.A06(), 72341332462412227L)) {
                            c5231MkA.A04.A01(str14);
                        }
                    }
                    C5231MkA c5231MkA2 = writeWithAICreationViewModel.A02;
                    Set set = c5231MkA2.A07;
                    Integer numValueOf = Integer.valueOf(iA05);
                    if (!set.contains(numValueOf)) {
                        set.add(numValueOf);
                        C4437MPm c4437MPm = c5231MkA2.A05.A02;
                        C5231MkA.A00(str13.equals(c4437MPm.A02) ? MHV.SUGGESTED_CONTENT : null, EnumC4225MHa.SUGGESTED_PROMPT, c5231MkA2, Long.valueOf(iA05), "write_suggestion_impression", str13, null, c4437MPm.A03);
                    }
                    if (writeWithAICreationViewModel.A06.A0J) {
                        if (iA05 == 0) {
                            C5324MmT c5324MmT2 = writeWithAICreationViewModel.A03;
                            if (!c5324MmT2.A02.getAndSet(true)) {
                                C5324MmT.A03(c5324MmT2, "first_chunk_rendered");
                                C5324MmT.A02(c5324MmT2, "first_chunk_rendered");
                            }
                        }
                        if (!AbstractC1600L6t.A0s(yoq2).A01.A00()) {
                            c5324MmT = writeWithAICreationViewModel.A03;
                            C5324MmT.A02(c5324MmT, "rendered");
                            C5324MmT.A03(c5324MmT, "rendered");
                            if (!c5324MmT.A03.getAndSet(true)) {
                                quickPerformanceLogger2.markerEnd(325720704, (short) 2);
                            }
                            quickPerformanceLogger = c5324MmT.A00;
                            if (quickPerformanceLogger != null) {
                                quickPerformanceLogger.markerEnd(325713921, (short) 2);
                            }
                        }
                    } else {
                        c5324MmT = writeWithAICreationViewModel.A03;
                        C5324MmT.A02(c5324MmT, "rendered");
                        C5324MmT.A03(c5324MmT, "rendered");
                        if (!c5324MmT.A03.getAndSet(true) && (quickPerformanceLogger2 = c5324MmT.A00) != null) {
                            quickPerformanceLogger2.markerEnd(325720704, (short) 2);
                        }
                        quickPerformanceLogger = c5324MmT.A00;
                        if (quickPerformanceLogger != null) {
                            quickPerformanceLogger.markerEnd(325713921, (short) 2);
                        }
                    }
                    return Unit.INSTANCE;
                case 33:
                    int iA07 = 001.A00(obj);
                    C4768MbL c4768MbL = (C4768MbL) obj2;
                    csz.A0o(c4768MbL);
                    WriteWithAICreationViewModel writeWithAICreationViewModel2 = ((C2983Llj) this.A00).A00;
                    C5231MkA c5231MkA3 = writeWithAICreationViewModel2.A02;
                    String str15 = c4768MbL.A01;
                    C4437MPm c4437MPm2 = c5231MkA3.A05.A02;
                    C5231MkA.A00(str15.equals(c4437MPm2.A02) ? MHV.SUGGESTED_CONTENT : null, EnumC4225MHa.SUGGESTED_PROMPT, c5231MkA3, Long.valueOf(iA07), "write_suggestion_selected", str15, null, c4437MPm2.A03);
                    C5324MmT c5324MmT3 = writeWithAICreationViewModel2.A03;
                    C5324MmT.A03(c5324MmT3, "suggestion_selected");
                    C5324MmT.A02(c5324MmT3, "suggestion_selected");
                    String strValueOf = String.valueOf(iA07);
                    C5324MmT.A05(c5324MmT3, "selected_suggestion_id", strValueOf);
                    C5324MmT.A04(c5324MmT3, "selected_suggestion_id", strValueOf);
                    String strValueOf2 = String.valueOf(false);
                    C5324MmT.A05(c5324MmT3, "selected_suggestion_is_prefetched", strValueOf2);
                    C5324MmT.A04(c5324MmT3, "selected_suggestion_is_prefetched", strValueOf2);
                    1G9.A07(new NHo(c4768MbL, writeWithAICreationViewModel2, null, 33), ViewModelKt.getViewModelScope(writeWithAICreationViewModel2));
                    return Unit.INSTANCE;
                case 34:
                    WriteWithAICreationViewModel writeWithAICreationViewModel3 = (WriteWithAICreationViewModel) this.A00;
                    writeWithAICreationViewModel3.A0D(((C5163Mi2) writeWithAICreationViewModel3.A0D.getValue()).A04, 001.A0M(), null);
                    return Unit.INSTANCE;
                default:
                    2tQ r29 = (2tQ) obj;
                    long j6 = ((2Zc) obj2).A00;
                    1PS r30 = Fv3.A0N(r29);
                    NS1 ns1 = (NS1) r30.A0L(NS1.class);
                    if (ns1 != null) {
                        zA00 = ns1.DwR();
                    } else {
                        csz.A0n(r30.A0B);
                        zA00 = 1bu.A00();
                    }
                    InterfaceC6745NTo.A00((MGN) r30.A0L(MGN.class));
                    r29.A08(236609675);
                    C3471Ltb c3471Ltb = (C3471Ltb) this.A00;
                    long j7 = C3471Ltb.A0D;
                    int iA08 = Fv8.A03(r29, new NMH(11, j6, r29, c3471Ltb), new Object[]{c3471Ltb.A03, Integer.valueOf(2Zc.A01(j6))});
                    boolean zA1T = ANS.A1T(iA08, r29.Fzs(C3471Ltb.A0D));
                    Context context = r30.A0B;
                    String str16 = c3471Ltb.A04;
                    csz.A0n(context);
                    int iAYS = AbstractC6235N7n.A00(ns1, str16).AYS(MGY.A1n, zA00);
                    String str17 = c3471Ltb.A04;
                    csz.A0n(context);
                    float fFuR = AbstractC6235N7n.A00(ns1, str17).FuR(MGW.A0y);
                    r29.A08(236609676);
                    ViewOutlineProvider viewOutlineProvider2 = (ViewOutlineProvider) 2Gp.A00(r29, new C6552NMa(r29), new Object[]{Float.valueOf(8.0f)});
                    20X r31 = Fv3.A0R(r29);
                    long jA07 = C3471Ltb.A0G;
                    1S9 r32 = 1S9.A06(jA07);
                    if (c3471Ltb.A0A) {
                        jA07 = ANS.A07();
                    }
                    1Rt r114 = 2H1.A0j(r31, r32, 1S9.A06(jA07));
                    1Rt r115 = AbstractC1601L6u.A0R(viewOutlineProvider2, r31);
                    9BM r116 = 1Oi.A01(r30);
                    2J8 r33 = 2J8.A02;
                    r116.A07(r33, iAYS);
                    r116.A06(r33, fFuR);
                    1Rt r117 = AbstractC1602L6v.A0a(r116, r115, 8.0f);
                    if (!zA1T || !c3471Ltb.A0C) {
                        1Rt r210 = 2QR.A04(r114, C6609NOg.A01(c3471Ltb, 81));
                        ArrayList arrayListA0z14 = 001.A0z();
                        ArrayList arrayListA0z15 = 001.A0z();
                        C4406MOh c4406MOh = c3471Ltb.A03;
                        boolean z7 = c3471Ltb.A0B;
                        InterfaceC6702NRw interfaceC6702NRw = c3471Ltb.A02;
                        String str18 = c3471Ltb.A04;
                        1Rt r118 = 4HX.A0L(r31, iA08);
                        fum fumVar = c3471Ltb.A07;
                        fum fumVar2 = c3471Ltb.A08;
                        csz.A0q(c4406MOh, 0);
                        C3160Loa c3160Loa = new C3160Loa();
                        c3160Loa.A02 = c4406MOh;
                        c3160Loa.A0C = z7;
                        c3160Loa.A01 = interfaceC6702NRw;
                        c3160Loa.A05 = str18;
                        c3160Loa.A09 = false;
                        c3160Loa.A08 = true;
                        c3160Loa.A0A = false;
                        c3160Loa.A0B = false;
                        c3160Loa.A00 = r118;
                        c3160Loa.A04 = 0;
                        c3160Loa.A03 = 0;
                        c3160Loa.A06 = fumVar;
                        c3160Loa.A07 = fumVar2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z15.add(c3160Loa);
                        arrayListA0z14.add(new 2IP(r117, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z15, false));
                        return new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z14, false);
                    }
                    String str19 = c3471Ltb.A04;
                    csz.A0q(context, 0);
                    float fFuR2 = AbstractC6235N7n.A00(ns1, str19).FuR(MGW.A0z);
                    1Rt r38 = r117.A00(2H1.A0A(r31, Fv3.A03(fFuR2)));
                    1Rt r48 = 2QR.A07(r114, C6609NOg.A01(c3471Ltb, 80), 0.0f, 0.0f);
                    ArrayList arrayListA0z16 = 001.A0z();
                    ArrayList arrayListA0z17 = 001.A0z();
                    1Rt r211 = 2QL.A0Q(2H1.A0C(2H1.A0A(r31, Fv3.A03(fFuR2 - 52.0f)), C3471Ltb.A0F), (1S9) null, (Float) null, 7Bs.A0d(), (Float) null);
                    ArrayList arrayListA0z18 = 001.A0z();
                    C4406MOh c4406MOh2 = c3471Ltb.A03;
                    boolean z8 = c3471Ltb.A0B;
                    InterfaceC6702NRw interfaceC6702NRw2 = c3471Ltb.A02;
                    String str20 = c3471Ltb.A04;
                    fum fumVar3 = c3471Ltb.A07;
                    fum fumVar4 = c3471Ltb.A08;
                    csz.A0q(c4406MOh2, 0);
                    C3160Loa c3160Loa2 = new C3160Loa();
                    c3160Loa2.A02 = c4406MOh2;
                    c3160Loa2.A0C = z8;
                    c3160Loa2.A01 = interfaceC6702NRw2;
                    c3160Loa2.A05 = str20;
                    c3160Loa2.A09 = false;
                    c3160Loa2.A08 = false;
                    c3160Loa2.A0A = false;
                    c3160Loa2.A0B = false;
                    c3160Loa2.A00 = null;
                    c3160Loa2.A04 = 0;
                    c3160Loa2.A03 = 0;
                    c3160Loa2.A06 = fumVar3;
                    c3160Loa2.A07 = fumVar4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z18.add(c3160Loa2);
                    arrayListA0z17.add(new 2IP(r211, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z18, false));
                    1Rt r34 = Fv6.A0X(2QL.A0Q(Fv5.A0R(20Y.A0G(r31, AbstractC6235N7n.A00(ns1, c3471Ltb.A04).AYS(c3471Ltb.A0B ? MGY.A3S : MGY.A3R, zA00)), 52.0f), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), C3471Ltb.A0E);
                    9BM r35 = 1Oi.A01(r30);
                    2J8 r36 = 2J8.A09;
                    r35.A06(r36, fFuR);
                    1Rt r119 = Fv7.A0S(r35, r34, r36, iAYS);
                    ArrayList arrayListA0z19 = 001.A0z();
                    MXH mxh = c3471Ltb.A01;
                    if (mxh != null) {
                        NMD nmdA00 = NMD.A00(c3471Ltb, 54);
                        String strA0I2 = 2ZT.A0I(r29, 2132029818);
                        Integer num7 = 0Rv.A00;
                        MGY mgy5 = MGY.A2j;
                        MGV mgv2 = MGV.A03;
                        MGY mgy6 = MGY.A1m;
                        NMJ nmj = new NMJ(3, r29, mxh.A00, nmdA00);
                        Integer numA0w2 = AbstractC1600L6t.A0w();
                        c3485LtpA0N = new C3485Ltp(null, null, null, mgy5, mgy6, null, null, mgv2, strA0I2, num7, num7, num7, numA0w2, numA0w2, nmj, true, false);
                    } else {
                        c3485LtpA0N = 8hY.A0N(r29, C6609NOg.A00(r31, c3471Ltb, 79), "Open", 0, -4);
                    }
                    arrayListA0z19.add(c3485LtpA0N);
                    arrayListA0z17.add(new 2IP(r119, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z19, false));
                    arrayListA0z16.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z17, false));
                    return new 2IP(r48, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z16, false);
            }
        } catch (Throwable th) {
            obj.A07();
            throw th;
        }
    }
}
