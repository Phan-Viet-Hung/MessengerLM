package X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.task.service.TaskNetworkService;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import com.meta.metaai.task.topicsubscriptions.viewmodel.TopicSubscriptionsViewModel;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6562NMk extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6562NMk(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public static MetaAINuxArgs A00(Fragment fragment) {
        return (MetaAINuxArgs) C4003M8a.A01(fragment).A02.getValue();
    }

    public static C5518MrB A01(AbstractC1735LCe abstractC1735LCe) {
        Context applicationContext = abstractC1735LCe.requireContext().getApplicationContext();
        csz.A0a(applicationContext);
        InterfaceC6707NSb interfaceC6707NSb = ((C6052N0a) abstractC1735LCe.A0D()).A00.A00;
        C5175MiF c5175MiF = ((C6052N0a) abstractC1735LCe.A0D()).A00.A02;
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC1735LCe);
        C5518MrB c5518MrB = new C5518MrB();
        c5518MrB.A00 = applicationContext;
        c5518MrB.A02 = interfaceC6707NSb;
        c5518MrB.A03 = c5175MiF;
        c5518MrB.A01 = lifecycleScope;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5518MrB;
    }

    public static List A02(Context context, LDZ ldz) {
        return Collections.singletonList(new 02y(context.getString(2132029661), ldz.A03.A0B));
    }

    public static 0V3 A03(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new C6562NMk(obj, i));
    }

    public static C6562NMk A04(Object obj, int i) {
        return new C6562NMk(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:166:0x0898  */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:189:0x0930  */
    /* JADX WARN: Code duplicated, block: B:286:0x0d6f  */
    /* JADX WARN: Code duplicated, block: B:297:0x0de8  */
    /* JADX WARN: Code duplicated, block: B:362:0x10f8 A[PHI: r2
      0x10f8: PHI (r2v60 X.7HS) = (r2v55 X.7HS), (r2v61 X.7HS) binds: [B:366:0x1141, B:361:0x10f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:400:0x1290  */
    /* JADX WARN: Code duplicated, block: B:459:0x1479  */
    /* JADX WARN: Code duplicated, block: B:468:0x149f A[PHI: r0
      0x149f: PHI (r0v677 kotlin.jvm.functions.Function0) = 
      (r0v231 kotlin.jvm.functions.Function0)
      (r0v462 kotlin.jvm.functions.Function0)
      (r0v508 kotlin.jvm.functions.Function0)
      (r0v657 kotlin.jvm.functions.Function0)
      (r0v669 kotlin.jvm.functions.Function0)
      (r0v680 kotlin.jvm.functions.Function0)
     binds: [B:445:0x1406, B:467:0x149d, B:226:0x0a6f, B:95:0x03df, B:91:0x03c2, B:84:0x0395] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:538:0x16c2  */
    /* JADX WARN: Code duplicated, block: B:619:0x18d1  */
    /* JADX WARN: Code duplicated, block: B:622:0x18d7  */
    /* JADX WARN: Failed to find 'out' block for switch in B:358:0x10ed. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v68, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v69, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v71, types: [java.lang.Integer] */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        Function1 function1;
        Object obj;
        Object objA0z;
        fum fumVar;
        List listA1O;
        boolean z;
        Function0 function0;
        C3536Luf c3536Luf;
        long jA0J;
        Window window;
        View decorView;
        0OP r0;
        boolean z2;
        String str;
        LDZ ldz;
        7HS r2;
        int i;
        7HS r3;
        int i2;
        int i3;
        Window window2;
        View decorView2;
        0OP r1;
        boolean z3;
        MGY mgy;
        C5341Mml c5341Mml;
        Integer num;
        C6055N0d c6055N0dA01;
        Object value;
        C5308Mm6 c5308Mm6A0q;
        M9X m9x;
        InterfaceC6707NSb interfaceC6707NSb;
        Context contextRequireContext;
        NSY nsyA00;
        int i4;
        boolean z4;
        Yoq yoq;
        Object obj2;
        Yoq yoq2;
        Object obj3;
        Fuk fuk;
        C5161Mi0 c5161Mi0;
        MGW mgw;
        boolean z5;
        int i5;
        Object obj4;
        NR7 n0z;
        5zU viewModelScope;
        fum ni8;
        Window window3;
        View decorView3;
        0OP r4;
        C6403NEb c6403NEb;
        boolean z6;
        switch (this.$t) {
            case 0:
                return Fv3.A0K(C6563NMl.A03(this.A00, 169));
            case TonePalette.NEUTRAL /* 1 */:
                EnumC4083MBd enumC4083MBd = ((C3606Lvn) this.A00).A02.A00;
                if (enumC4083MBd == null || enumC4083MBd == EnumC4083MBd.FETCHING) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AoM aoMA00 = AoL.A00(C3637LwJ.A07);
                AbstractC4953MeN.A01(aoMA00, "website");
                C3637LwJ c3637LwJ = (C3637LwJ) this.A00;
                aoMA00.A05(c3637LwJ.A00);
                aoMA00.A03();
                function1 = c3637LwJ.A06;
                obj = c3637LwJ.A01;
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 3:
                AoM aoMA01 = AoL.A00(C3637LwJ.A07);
                AbstractC4953MeN.A01(aoMA01, "call");
                C3637LwJ c3637LwJ2 = (C3637LwJ) this.A00;
                aoMA01.A05(c3637LwJ2.A00);
                aoMA01.A03();
                function1 = c3637LwJ2.A03;
                obj = c3637LwJ2.A01;
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 4:
                return Fv3.A08(AbstractC5346Mmq.A05((2Gk) this.A00, MGY.A2j));
            case 5:
                C6607NOe.A03((2Vu) this.A00, 38);
                return Unit.INSTANCE;
            case 6:
                Activity activityA00 = 1QE.A00(Fv3.A06(this.A00));
                objA0z = 18l.A0X();
                if (activityA00 != null && (window3 = activityA00.getWindow()) != null && (decorView3 = window3.getDecorView()) != null && (r4 = 0OO.A00(decorView3)) != null) {
                    return Integer.valueOf(AbstractC1602L6v.A0A(r4));
                }
                return objA0z;
            case 7:
                return ((C3028LmS) this.A00).A05 ? C4027M8y.A00 : C4028M8z.A00;
            case 8:
                List list = (List) this.A00;
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj5 : list) {
                    if (((C4443MPs) ((1xS) obj5).A01).A00 == 0Rv.A1P) {
                        arrayListA0z.add(obj5);
                    }
                }
                HashSet hashSetA13 = 001.A13();
                objA0z = 001.A0z();
                for (Object obj6 : arrayListA0z) {
                    C4443MPs c4443MPs = (C4443MPs) ((1xS) obj6).A01;
                    7Bt.A1R(AbstractC5311MmE.A04(c4443MPs.A02, c4443MPs.A03), obj6, hashSetA13, (AbstractCollection) objA0z);
                }
                return objA0z;
            case 9:
                return QJb.A1O(QJb.A1a(((C3585LvS) this.A00).A00));
            case 10:
                List list2 = (List) this.A00;
                objA0z = 001.A0z();
                for (Object obj7 : list2) {
                    if (((C4443MPs) ((1xS) obj7).A01).A00 != 0Rv.A1P) {
                        objA0z.add(obj7);
                    }
                }
                return objA0z;
            case 11:
                if (AbstractC5346Mmq.A0P((2Gk) this.A00, MGU.A0K) && ValueAnimator.areAnimatorsEnabled()) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                return Fv7.A0w(AbstractC5346Mmq.A02((2Gk) this.A00, MGW.A0X));
            case 13:
                LD6 ld6 = ((C2645LgH) this.A00).A00;
                if (ld6 != null) {
                    ld6.A02.getValue();
                }
                return Unit.INSTANCE;
            case 14:
                2Gk r5 = (2Gk) this.A00;
                MGY mgy2 = MGY.A2T;
                return new int[]{AbstractC5346Mmq.A06(r5, mgy2, null) & 16777215, 1xk.A06(AbstractC5346Mmq.A06(r5, mgy2, null), 105)};
            case 15:
                ShapeDrawable shapeDrawableA0O = AbstractC1602L6v.A0O();
                shapeDrawableA0O.getPaint().setColor(AbstractC5346Mmq.A05((2Gk) this.A00, MGY.A2A));
                return shapeDrawableA0O;
            case 16:
                return AbstractC5346Mmq.A0A((2Gk) this.A00, MGY.A3h);
            case 17:
                return AbstractC5346Mmq.A0A((2Gk) this.A00, MGY.A06);
            case 18:
                return ((69K) this.A00).A01;
            case 19:
                if (this.A00 != null) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 20:
                return Boolean.valueOf(((69K) this.A00).A05);
            case 21:
                return new G2g(0Rv.A00, Fv3.A00((2Gk) this.A00, 2J6.A0U()));
            case 22:
                return ((69K) this.A00).A02;
            case 23:
                return AbstractC5192Mic.A02(((C2900LkO) this.A00).A02);
            case 24:
                return AbstractC5192Mic.A02(((C3172Lom) this.A00).A04);
            case 25:
                ComponentHost componentHost = (View) this.A00;
                if (componentHost instanceof ComponentHost) {
                    componentHost.A0a((Function3) null);
                } else {
                    componentHost.setOnKeyListener(null);
                }
                return Unit.INSTANCE;
            case 26:
                List list3 = AbstractC4599MVy.A00;
                NTY nty = (NTY) this.A00;
                objA0z = 39B.A02(list3);
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    001.A1M((AbstractCollection) objA0z, (int) nty.G1M(it.next()).A00);
                }
                return objA0z;
            case 27:
                return C6403NEb.A00(null, ((C3378Ls6) this.A00).A01, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, -570425345, -1, -1, false, false, false, false, false, false, false, false, false);
            case 28:
                fumVar = MJV.A02;
                if (fumVar != null) {
                    fumVar.invoke(MAU.CHAT, this.A00);
                }
                return Unit.INSTANCE;
            case 29:
                fumVar = MJV.A01;
                if (fumVar != null) {
                    fumVar.invoke(MAU.CHAT, this.A00);
                }
                return Unit.INSTANCE;
            case 30:
                M26 m26 = new M26();
                2Gk r6 = (2Gk) this.A00;
                m26.A01(AbstractC5346Mmq.A01(r6, MCQ.ShimmerBaseColorOpacity));
                m26.A03(AbstractC5346Mmq.A01(r6, MCQ.ShimmerHighlightColorOpacity));
                7eu r7 = m26.A00;
                r7.A0H = true;
                m26.A07(AbstractC5346Mmq.A06(r6, MGY.A2w, null));
                r7.A09 = AbstractC5346Mmq.A06(r6, MGY.A2x, null);
                Integer num2 = 0Rv.A0C;
                csz.A0n(r6);
                m26.A05(AbstractC5253Mkf.A01(r6).Ajq(num2));
                m26.A02(AbstractC5346Mmq.A01(r6, MCQ.ShimmerGradientDropOff));
                r7.A02 = 0.1f;
                r7.A0E = 300L;
                return m26.A00();
            case 31:
                return ((C3247Lpz) this.A00).A00;
            case 32:
                ((LithoView) ((M29) this.A00).A00.getValue()).A13((ComponentTree) null);
                return Unit.INSTANCE;
            case 33:
                ((ShimmerFrameLayout) this.A00).A02(null);
                return Unit.INSTANCE;
            case 34:
                1PS r8 = ((2Gk) this.A00).A0D;
                20b r9 = ComponentTree.A05(1PS.A01(r8));
                r9.A02(r8.A03.A01.A0O);
                return r9.A00();
            case 35:
                2JR r32 = 2JR.A06;
                2JS r31 = 2JS.A04;
                long jA09 = 2J6.A09();
                C2902LkQ c2902LkQ = (C2902LkQ) this.A00;
                20X r10 = c2902LkQ.A00;
                if (r10 == null) {
                    r10 = 1Rt.A02;
                }
                1S9 r27 = 1S9.A06(jA09);
                ArrayList arrayListA0z2 = 001.A0z();
                List list4 = c2902LkQ.A03;
                if (list4 != null && !list4.isEmpty()) {
                    List list5 = c2902LkQ.A03;
                    List list6 = c2902LkQ.A02;
                    InterfaceC6707NSb interfaceC6707NSb2 = c2902LkQ.A01;
                    C5167Mi6 c5167Mi6A0C = 1Y8.A0C();
                    if (C5267Mkt.A00()) {
                        c5167Mi6A0C = new C5167Mi6(false, false, true, true, true, true, true, false, true, false, true, false, true, false, false, false, false, false);
                    }
                    C5309Mm7 c5309Mm7A17 = Fv8.A17();
                    C3568LvB c3568LvB = new C3568LvB();
                    c3568LvB.A06 = null;
                    c3568LvB.A05 = list5;
                    c3568LvB.A09 = c5309Mm7A17;
                    c3568LvB.A08 = null;
                    c3568LvB.A03 = null;
                    c3568LvB.A04 = list6;
                    c3568LvB.A01 = c5167Mi6A0C;
                    c3568LvB.A00 = interfaceC6707NSb2;
                    c3568LvB.A07 = null;
                    c3568LvB.A0A = null;
                    c3568LvB.A02 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3568LvB);
                }
                return new 2JV(r10, r27, (1S9) null, (1S9) null, (2JS) null, r31, r32, (5tT) null, (String) null, arrayListA0z2, false);
            case 36:
                C3568LvB c3568LvB2 = (C3568LvB) this.A00;
                NEU neu = c3568LvB2.A08;
                if (neu == null || (c6403NEb = c3568LvB2.A02) == null) {
                    return null;
                }
                String str2 = neu.A00;
                if (c6403NEb.A0N != null) {
                    z6 = str2 != null;
                }
                AbstractC5276Ml3.A02(c6403NEb, str2, neu, false, z6);
                return null;
            case 37:
                return ((C2979Llf) this.A00).A00;
            case 38:
            case 43:
                C4658MYg c4658MYg = (C4658MYg) this.A00;
                if (c4658MYg != null) {
                    synchronized (c4658MYg.A00) {
                        java.util.Map map = c4658MYg.A02;
                        listA1O = QJb.A1O(map.values());
                        map.clear();
                    }
                    Iterator it2 = listA1O.iterator();
                    while (it2.hasNext()) {
                        Dhh.A1E(it2.next());
                    }
                }
                return Unit.INSTANCE;
            case 39:
                return Fv3.A0K(A04(this.A00, 38));
            case 40:
            case 48:
                return this.A00;
            case 41:
                C3614Lvv c3614Lvv = (C3614Lvv) this.A00;
                if (c3614Lvv.A02.A1T) {
                    csz.A0n(c3614Lvv.A00);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 42:
                return 001.A0L();
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                return Fv3.A0K(A04(this.A00, 43));
            case 45:
                Dhh.A1Q((5Jf) ((1G5) this.A00).element);
                return Unit.INSTANCE;
            case 46:
                return this.A00;
            case 47:
                return ((MetaAIRichTextComponentV2) this.A00).A05;
            case 49:
                return Integer.valueOf(((C3379Ls7) this.A00).A03.length());
            case 50:
                return Integer.valueOf(((C3128Lo4) this.A00).A05.length());
            case 51:
                return QJa.A00;
            case 52:
                return Boolean.valueOf(((C3128Lo4) this.A00).A07);
            case 53:
                return Long.valueOf(((C3128Lo4) this.A00).A04);
            case 54:
                ((LBX) this.A00).A08 = null;
                return Unit.INSTANCE;
            case 55:
                ((LBX) this.A00).A09 = true;
                return Unit.INSTANCE;
            case 56:
                ((LBY) this.A00).A08 = null;
                return Unit.INSTANCE;
            case 57:
                ((LBY) this.A00).A09 = true;
                return Unit.INSTANCE;
            case 58:
                Function0 function2 = ((C3477Lth) this.A00).A01;
                if (function2 == null) {
                    return null;
                }
                function2.invoke();
                return null;
            case 59:
                2Gk r11 = (2Gk) this.A00;
                MGY mgy3 = AbstractC5015MfO.A09;
                float fA02 = Fv5.A02(r11, 12.0d);
                C1715LBh c1715LBh = new C1715LBh();
                c1715LBh.A00 = fA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c1715LBh;
            case 60:
                function0 = ((C3323LrD) this.A00).A02;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 61:
                NTX ntx = ((C3902M3s) this.A00).A00;
                if (ntx != null) {
                    ntx.ElR();
                }
                return Unit.INSTANCE;
            case 62:
                NTX ntx2 = ((C3902M3s) this.A00).A00;
                if (ntx2 != null) {
                    ntx2.EOM();
                }
                return Unit.INSTANCE;
            case 63:
                c3536Luf = (C3536Luf) this.A00;
                function1 = c3536Luf.A01;
                if (function1 != null) {
                    obj = c3536Luf.A00;
                    function1.invoke(obj);
                }
                return Unit.INSTANCE;
            case 64:
                c3536Luf = (C3536Luf) this.A00;
                function1 = c3536Luf.A03;
                if (function1 != null) {
                    obj = c3536Luf.A00;
                    function1.invoke(obj);
                }
                return Unit.INSTANCE;
            case 65:
                C3536Luf c3536Luf2 = (C3536Luf) this.A00;
                function1 = c3536Luf2.A02;
                obj = c3536Luf2.A00;
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 66:
                C2727Lhb c2727Lhb = (C2727Lhb) this.A00;
                int iIntValue = c2727Lhb.A01.intValue();
                if (iIntValue == 1) {
                    return new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, 8f3.A04(c2727Lhb.A00.A02, (java.util.Map) null), (1Jx) null, (1Rt) null, MC9.PHOTO, (CharSequence) null, (Object) null, "FeedbackImagePreviewComponent", (Function1) null, 0, true, false, true, false, false);
                }
                if (iIntValue != 2) {
                    return AbstractC1600L6t.A0P();
                }
                FeedbackMedia feedbackMedia = c2727Lhb.A00;
                return new TjU((Drawable) null, (1Rt) null, (Integer) null, (Integer) null, feedbackMedia.A02, feedbackMedia.A01, (Function1) null, 0L, true, true, false);
            case 67:
                function0 = ((C3688Lx8) this.A00).A04;
                function0.invoke();
                return Unit.INSTANCE;
            case 68:
                LC8.A06((LC8) this.A00);
                return Unit.INSTANCE;
            case 69:
                return MEJ.Default;
            case 70:
                List list7 = (List) this.A00;
                ArrayList arrayListA0z3 = 001.A0z();
                for (Object obj8 : list7) {
                    if (((C4825McH) ((1xS) obj8).A01).A00 == 0Rv.A1P) {
                        arrayListA0z3.add(obj8);
                    }
                }
                HashSet hashSetA14 = 001.A13();
                objA0z = 001.A0z();
                for (Object obj9 : arrayListA0z3) {
                    C4825McH c4825McH = (C4825McH) ((1xS) obj9).A01;
                    7Bt.A1R(AbstractC5311MmE.A04(c4825McH.A04, c4825McH.A06), obj9, hashSetA14, (AbstractCollection) objA0z);
                }
                return objA0z;
            case 71:
                return QJb.A1O(QJb.A1a(((C3613Lvu) this.A00).A03));
            case 72:
                List list8 = (List) this.A00;
                objA0z = 001.A0z();
                for (Object obj10 : list8) {
                    if (((C4825McH) ((1xS) obj10).A01).A00 != 0Rv.A1P) {
                        objA0z.add(obj10);
                    }
                }
                return objA0z;
            case 73:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 74:
                return new LER((C5737Muj) this.A00);
            case 75:
                Context contextA06 = Fv3.A06(this.A00);
                csz.A0n(contextA06);
                C5737Muj c5737Muj = new C5737Muj();
                c5737Muj.A02 = -1;
                c5737Muj.A03 = AbstractC1601L6u.A01(contextA06);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5737Muj;
            case 76:
            case 82:
            case 92:
            case 97:
            case 106:
            case 112:
            case 120:
            case 163:
                return this.A00;
            case 77:
            case 83:
            case 93:
            case 98:
            case 107:
            case 113:
            case 121:
            case 164:
                return ((Function0) this.A00).invoke();
            case 78:
            case 84:
            case 94:
            case 99:
            case 108:
            case 114:
            case 122:
            case 165:
            default:
                return Fv8.A0C(this.A00);
            case 79:
                AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) this.A00;
                Application applicationA0A = AbstractC1603L6w.A0A(abstractC1735LCe);
                InterfaceC6707NSb interfaceC6707NSbA0F = abstractC1735LCe.A0F();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC1735LCe);
                long j = ((M96) abstractC1735LCe.A0D()).A00;
                C5506Mqz c5506Mqz = new C5506Mqz();
                c5506Mqz.A01 = applicationA0A;
                c5506Mqz.A03 = interfaceC6707NSbA0F;
                c5506Mqz.A02 = lifecycleScope;
                c5506Mqz.A00 = j;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5506Mqz;
            case 80:
                2Gk r12 = (2Gk) this.A00;
                Activity activityA01 = 1QE.A00(r12.A0D.A0B);
                jA0J = (activityA01 == null || (window = activityA01.getWindow()) == null || (decorView = window.getDecorView()) == null || (r0 = 0OO.A00(decorView)) == null) ? 2J6.A0J() : Fv5.A06(AbstractC1602L6v.A0A(r0) + r12.Fzs(C3261LqD.A02));
                return 1S9.A06(jA0J);
            case 81:
                AbstractC1734LCd abstractC1734LCd = (AbstractC1734LCd) this.A00;
                if (A00(abstractC1734LCd).A02.A04) {
                    str = A00(abstractC1734LCd).A02.A00;
                    z2 = true;
                    if (str == null) {
                        z2 = false;
                        str = "";
                    }
                } else {
                    z2 = false;
                    str = "";
                }
                return new C5341Mml(null, null, 2H1.A0a(1Rt.A02, Fv5.A0o(), Fv5.A0l()), null, abstractC1734LCd.A09(), null, null, M9I.A00, null, MGY.A2d, null, MGV.A0b, str, null, null, QJa.A00, null, null, null, 2J6.A08(), false, false, false, false, z2, false, false, false, true, false);
            case 85:
                Fragment fragment = (Fragment) this.A00;
                Application applicationA0A2 = AbstractC1603L6w.A0A(fragment);
                InterfaceC6707NSb interfaceC6707NSbA0F2 = C4003M8a.A01(fragment).A0F();
                EnumC4132MDb enumC4132MDb = A00(fragment).A01;
                String str3 = A00(fragment).A05;
                String str4 = A00(fragment).A06;
                MetaAILoggingParams metaAILoggingParams = A00(fragment).A00;
                7HQ r13 = C4003M8a.A01(fragment).A01;
                boolean z7 = A00(fragment).A0A;
                A00(fragment);
                return new C5519MrC(applicationA0A2, interfaceC6707NSbA0F2, r13, metaAILoggingParams, enumC4132MDb, null, str3, str4, false ? 1 : 0, 20992, z7, false, A00(fragment).A02.A03);
            case 86:
                return AbstractC1600L6t.A0d(this.A00);
            case 87:
                LDZ ldz2 = ((C4020M8r) this.A00).A03;
                if (ldz2 == null) {
                    csz.A0x("nuxViewModel");
                    throw 0S4.createAndThrow();
                }
                ldz2.A0I(false);
                return 001.A0M();
            case 88:
                ldz = ((C2824LjA) this.A00).A02;
                ldz.A0I(true);
                return Unit.INSTANCE;
            case 89:
                ldz = ((C3292Lqi) this.A00).A01;
                ldz.A0I(true);
                return Unit.INSTANCE;
            case 90:
                ((C3292Lqi) this.A00).A01.A0G();
                return Unit.INSTANCE;
            case 91:
                LDZ ldz3 = ((C3292Lqi) this.A00).A01;
                switch (ldz3.A07.ordinal()) {
                    case 0:
                        int iOrdinal = ImagineSource.valueOf(ldz3.A0A).ordinal();
                        switch (iOrdinal) {
                            case 24:
                            case 28:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 36:
                            case 38:
                            case 39:
                            case 70:
                            case 71:
                            case 74:
                                r2 = 7HS.A0s;
                                break;
                            default:
                                r2 = 7HS.A2E;
                                break;
                        }
                        Application application = ldz3.A00;
                        switch (iOrdinal) {
                            case 5:
                            case 29:
                                i = 2132029647;
                                break;
                            case 6:
                            case 18:
                            case 20:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 36:
                            case 38:
                            case 39:
                            case 70:
                            case 71:
                            case 74:
                                i = 2132029648;
                                break;
                            case 7:
                                i = 2132029649;
                                break;
                            case 8:
                            case 9:
                            case 25:
                            case 26:
                            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                            case 45:
                                i = 2132029655;
                                break;
                            case 27:
                                i = 2132029658;
                                break;
                            case 41:
                                i = 2132029650;
                                break;
                            default:
                                i = 2132029659;
                                break;
                        }
                        C4787Mbe c4787Mbe = new C4787Mbe(r2, new C4795Mbm(null, null, application.getString(i), null), null);
                        switch (iOrdinal) {
                            case 0:
                            case 25:
                            case 26:
                            case 41:
                            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                            case 45:
                                r3 = 7HS.A0U;
                                break;
                            case 3:
                            case 6:
                            case 8:
                            case 9:
                            case 18:
                            case 20:
                            case 24:
                            case 28:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 36:
                            case 38:
                            case 39:
                            case 70:
                            case 71:
                            case 74:
                                r3 = 7HS.A1Z;
                                i2 = iOrdinal != 7 ? 2132029656 : 2132029645;
                                break;
                            default:
                                r3 = 7HS.A0U;
                                if (iOrdinal != 7) {
                                }
                                break;
                        }
                        return new C5131MhV(null, null, Arrays.asList(c4787Mbe, new C4787Mbe(r3, new C4795Mbm(null, null, application.getString(i2), null), null), new C4787Mbe(7HS.A0E, new C4795Mbm(null, null, application.getString(2132029657), Collections.singletonList(02y.A00(application.getString(2132029663), ldz3.A03.A0A))), null)), false);
                    case TonePalette.NEUTRAL /* 1 */:
                        csz.A0q(ldz3.A02, 0);
                        7HS r14 = 7HS.A0T;
                        Application application2 = ldz3.A00;
                        return new C5131MhV(null, null, Arrays.asList(new C4787Mbe(r14, new C4795Mbm(null, null, application2.getString(2132029728), null), new C4795Mbm(null, null, application2.getString(2132029729), null)), new C4787Mbe(7HS.A2E, new C4795Mbm(null, null, application2.getString(2132029730), null), new C4795Mbm(null, null, application2.getString(2132029731), null)), new C4787Mbe(7HS.A0E, new C4795Mbm(null, null, application2.getString(2132029732), null), new C4795Mbm(null, null, application2.getString(2132029733), null))), false);
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    case 6:
                        Integer numA00 = AbstractC4964MeY.A00(ldz3.A0A);
                        ArrayList arrayListA0z4 = 001.A0z();
                        csz.A0n(ldz3.A02);
                        C3916M4g c3916M4g = C3916M4g.A00;
                        7HS r15 = 7HS.A1b;
                        boolean z8 = ldz3.A0H;
                        Application application3 = ldz3.A00;
                        if (!z8) {
                            switch (numA00.intValue()) {
                                case 0:
                                case TonePalette.NEUTRAL /* 1 */:
                                case 5:
                                    i3 = 2132029665;
                                    break;
                                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                case 6:
                                case 7:
                                case 13:
                                case 15:
                                case 18:
                                case 19:
                                default:
                                    i3 = 2132029679;
                                    break;
                                case 3:
                                    i3 = 2132029669;
                                    break;
                                case 4:
                                    i3 = 2132029670;
                                    break;
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 16:
                                case 17:
                                case 20:
                                    csz.A0n(ldz3.A02);
                                    i3 = 2132029674;
                                    break;
                                case 12:
                                case 14:
                                    i3 = 2132029672;
                                    break;
                            }
                        } else {
                            i3 = 2132029676;
                        }
                        arrayListA0z4.add(new C4787Mbe(r15, new C4795Mbm(null, null, application3.getString(i3), null), null));
                        return new C5131MhV(null, null, QJb.A1O(arrayListA0z4), false);
                    case 4:
                        7HS r16 = 7HS.A2E;
                        Application application4 = ldz3.A00;
                        return new C5131MhV(null, null, Arrays.asList(new C4787Mbe(r16, new C4795Mbm(null, null, application4.getString(2132029646), null), null), new C4787Mbe(7HS.A0U, new C4795Mbm(null, null, application4.getString(2132029654), null), null)), true);
                    case 5:
                        7HS r17 = 7HS.A2E;
                        Application application5 = ldz3.A00;
                        return new C5131MhV(null, null, Arrays.asList(new C4787Mbe(r17, new C4795Mbm(null, null, application5.getString(2132029652), null), null), new C4787Mbe(7HS.A0U, new C4795Mbm(null, null, application5.getString(2132029651), null), null), new C4787Mbe(7HS.A0D, new C4795Mbm(null, null, application5.getString(2132029653), Collections.singletonList(02y.A00(application5.getString(2132029663), ldz3.A03.A0A))), null)), true);
                    case 7:
                    case 13:
                    case 14:
                    case 16:
                    case 17:
                    case 18:
                        return new C5131MhV(null, null, QJa.A00, false);
                    case 8:
                        7HS r18 = 7HS.A1V;
                        Application application6 = ldz3.A00;
                        return new C5131MhV(null, null, Arrays.asList(new C4787Mbe(r18, new C4795Mbm(null, null, application6.getString(2132029619), null), null), new C4787Mbe(7HS.A0R, new C4795Mbm(null, null, application6.getString(2132029618), null), null)), false);
                    case 9:
                        Application application7 = ldz3.A00;
                        return new C5131MhV(null, new C4795Mbm(null, null, AbstractC1600L6t.A11(application7.getString(2132029937), application7.getString(2132029936)), A02(application7, ldz3)), null, false);
                    case 10:
                        csz.A0q(ldz3.A02, 0);
                        Application application8 = ldz3.A00;
                        return new C5131MhV(new C4795Mbm(null, null, AbstractC1600L6t.A11("", application8.getString(2132029276)), A02(application8, ldz3)), null, null, false);
                    case 11:
                        Application application9 = ldz3.A00;
                        return new C5131MhV(new C4795Mbm(null, null, AbstractC1600L6t.A11(application9.getString(2132019745), application9.getString(2132019746)), A02(application9, ldz3)), null, null, false);
                    case 12:
                        Application application10 = ldz3.A00;
                        return new C5131MhV(new C4795Mbm(null, MGV.A02, application10.getString(2132029902), A02(application10, ldz3)), null, null, false);
                    case 15:
                        csz.A0q(ldz3.A02, 0);
                        return new C5131MhV(new C4795Mbm(MGY.A2p, MGV.A05, "", null), null, null, false);
                    default:
                        throw 18k.A1A();
                }
            case 95:
                AbstractC1735LCe abstractC1735LCe2 = (AbstractC1735LCe) this.A00;
                M98 m98 = (M98) abstractC1735LCe2.A0D();
                InterfaceC6707NSb interfaceC6707NSbA0F3 = abstractC1735LCe2.A0F();
                C4843Mca c4843Mca = m98.A02;
                String str5 = m98.A03;
                csz.A0o(c4843Mca);
                C5500Mqt c5500Mqt = new C5500Mqt();
                c5500Mqt.A00 = interfaceC6707NSbA0F3;
                c5500Mqt.A01 = c4843Mca;
                c5500Mqt.A02 = str5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5500Mqt;
            case 96:
                if (MJS.A00 != null) {
                    Context context = (Context) this.A00;
                    csz.A0q(context, 0);
                    UvK uvK = new UvK();
                    uvK.A03 = T1m.A04;
                    T1o t1oA04 = uvK.A04();
                    SsJ ssJA01 = Utr.A00.A01(context, (5KX) null, true);
                    java.util.Map mapA04 = 39C.A04("previous_surface", "onboarding_payment_screen", 02y.A00("entry_point", AbstractC4575MVa.A00));
                    new BitSet(0);
                    new V2k(true, (Integer) null, "com.bloks.www.meta_subs.meta_plus.welcome_explore_carousel_with_tour.screen.query", (String) null, (String) null, mapA04, 4NS.A0N(), 719983200, 0L, true).FIM(context, ssJA01, new ViM[]{t1oA04});
                } else {
                    0sS.A0F("BenefitQuotaGate", "No MetaAiWelcomeCarouselOpener registered for this host");
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                AbstractC1735LCe abstractC1735LCe3 = (AbstractC1735LCe) this.A00;
                M9C m9c = (M9C) abstractC1735LCe3.A0D();
                InterfaceC6707NSb interfaceC6707NSbA0F4 = abstractC1735LCe3.A0F();
                String str6 = m9c.A03;
                MGZ mgz = m9c.A02;
                csz.A0o(str6);
                csz.A0f(mgz);
                C5501Mqu c5501Mqu = new C5501Mqu();
                c5501Mqu.A00 = interfaceC6707NSbA0F4;
                c5501Mqu.A02 = str6;
                c5501Mqu.A01 = mgz;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5501Mqu;
            case 101:
                2Gk r19 = (2Gk) this.A00;
                Activity activityA02 = 1QE.A00(r19.A0D.A0B);
                jA0J = (activityA02 == null || (window2 = activityA02.getWindow()) == null || (decorView2 = window2.getDecorView()) == null || (r1 = 0OO.A00(decorView2)) == null) ? 2J6.A0J() : Fv5.A06(AbstractC1602L6v.A0A(r1) + r19.Fzs(C3635LwH.A09));
                return 1S9.A06(jA0J);
            case 102:
                String str7 = ((MPB) this.A00).A01;
                if (str7 != null) {
                    return 8f3.A03(09E.A04(str7), (java.util.Map) null);
                }
                return null;
            case 103:
                function0 = AbstractC1601L6u.A0w((M42) this.A00).A04.A0D;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 104:
                M42 m42 = (M42) this.A00;
                0V3 r20 = m42.A01;
                TaskViewModel taskViewModel = (TaskViewModel) r20.getValue();
                Context context2 = m42.getContext();
                if (context2 == null) {
                    1Rt r21 = null;
                    c5341Mml = new C5341Mml(r21, r21, r21, r21, "", r21, r21, 1073741822, false);
                } else {
                    String string = context2.getString(AbstractC6053N0b.A01(m42).A07 ? 2132029842 : 2132029841);
                    String string2 = AbstractC6053N0b.A01(m42).A05;
                    if (string2 == null) {
                        string2 = context2.getString(2132029526);
                    }
                    String string3 = context2.getString(2132029840);
                    Integer num3 = AbstractC6053N0b.A01(m42).A04;
                    7HS r22 = AbstractC6053N0b.A01(m42).A01;
                    C6609NOg c6609NOgA01 = C6609NOg.A01(m42, 21);
                    MGY mgy4 = MGY.A2b;
                    C5161Mi0 c5161Mi1 = new C5161Mi0(r22, mgy4, null, null, null, MGV.A02, string3, num3, c6609NOgA01, 2132029840);
                    Integer num4 = 0Rv.A01;
                    MGV mgv = MGV.A1l;
                    TaskViewModel taskViewModel2 = (TaskViewModel) r20.getValue();
                    boolean z9 = AbstractC6053N0b.A01(m42).A07;
                    Yoq yoq3 = taskViewModel2.A07;
                    if (!z9 || (num = ((C5308Mm6) yoq3.getValue()).A07) == null) {
                        C4816Mc8 c4816Mc8A00 = C5308Mm6.A00(yoq3);
                        if (c4816Mc8A00 == null || c4816Mc8A00.A04.length() <= 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                    } else {
                        int iIntValue2 = num.intValue();
                        C4816Mc8 c4816Mc8A01 = C5308Mm6.A00(yoq3);
                        if (c4816Mc8A01 == null || c4816Mc8A01.equals(TaskViewModel.A01(taskViewModel2, iIntValue2))) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                    }
                    NPS nps = new NPS(m42, 25);
                    if (z3) {
                        mgy = MGY.A2U;
                    } else {
                        mgy4 = MGY.A1M;
                        mgy = mgy4;
                    }
                    c5341Mml = new C5341Mml(null, null, null, null, MEJ.Default, null, c5161Mi1, AbstractC6053N0b.A01(m42).A02, null, MGY.A2d, null, MGV.A0E, string2, null, null, Collections.singletonList(new C4838McU(null, mgy4, mgy, null, MGT.A0G, MGX.A1J, null, mgv, string, num4, string, nps, z3)), null, null, null, 2J6.A06(), false, AbstractC6053N0b.A01(m42).A0A, false, true, true, false, false, false, true, false);
                }
                C3246Lpy c3246LpyA00 = C6208N6m.A00(c5341Mml, m42, 8);
                boolean z10 = AbstractC6053N0b.A01(m42).A07;
                C6609NOg c6609NOgA02 = C6609NOg.A01(m42, 23);
                C6609NOg c6609NOgA03 = C6609NOg.A01(m42, 24);
                boolean z11 = AbstractC6053N0b.A01(m42).A08;
                20X r23 = 1Rt.A02;
                csz.A0n(taskViewModel);
                C3537Lug c3537Lug = new C3537Lug();
                c3537Lug.A02 = taskViewModel;
                c3537Lug.A01 = c3246LpyA00;
                c3537Lug.A05 = z10;
                c3537Lug.A03 = c6609NOgA02;
                c3537Lug.A04 = c6609NOgA03;
                c3537Lug.A06 = z11;
                c3537Lug.A00 = r23;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3537Lug;
            case 105:
            case 109:
                c6055N0dA01 = M42.A01((M42) this.A00);
                c6055N0dA01.A00(null);
                return Unit.INSTANCE;
            case 110:
                M42 m43 = (M42) this.A00;
                m43.A00 = true;
                return A01(m43);
            case 111:
                C6562NMk c6562NMkA04 = A04(this.A00, 117);
                C2649LgL c2649LgL = new C2649LgL();
                c2649LgL.A00 = c6562NMkA04;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2649LgL;
            case 115:
            case 116:
                C3905M3v c3905M3v = (C3905M3v) this.A00;
                if (c3905M3v.A0E() instanceof C6055N0d) {
                    c6055N0dA01 = AbstractC1735LCe.A0C(c3905M3v);
                } else {
                    NR8 nr8A0E = c3905M3v.A0E();
                    if (nr8A0E == null) {
                        throw 001.A0P();
                    }
                    c6055N0dA01 = new C6055N0d(nr8A0E);
                }
                c6055N0dA01.A00(null);
                return Unit.INSTANCE;
            case 117:
                C3905M3v c3905M3v2 = (C3905M3v) this.A00;
                TaskViewModel.A09((TaskViewModel) c3905M3v2.A00.getValue(), A04(c3905M3v2, 115), A04(c3905M3v2, 116));
                return Unit.INSTANCE;
            case 118:
                return A01((AbstractC1735LCe) this.A00);
            case 119:
                M43 m44 = (M43) this.A00;
                TaskViewModel taskViewModel3 = (TaskViewModel) m44.A01.getValue();
                C3246Lpy c3246LpyA01 = C6208N6m.A00(new C5341Mml(null, null, null, null, MEJ.Default, null, AbstractC6053N0b.A01(m44).A09 ? new C5161Mi0(7HS.A0k, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132029840) : null, AbstractC6053N0b.A01(m44).A02, null, MGY.A2d, null, MGV.A0E, m44.requireContext().getString(2132029845), null, null, AbstractC6053N0b.A01(m44).A06 ? Collections.singletonList(new C4838McU(7HS.A1h, MGY.A2b, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, null, 0Rv.A00, m44.requireContext().getString(2132029841), new NPS(m44, 26), true)) : QJa.A00, null, null, null, 2J6.A06(), false, false, false, true, true, false, false, false, true, false), m44, 9);
                float f = AbstractC6053N0b.A01(m44).A00;
                C6609NOg c6609NOgA04 = C6609NOg.A01(m44, 26);
                C6609NOg c6609NOgA05 = C6609NOg.A01(m44, 27);
                C6562NMk c6562NMkA05 = A04(m44, 123);
                csz.A0q(taskViewModel3, 0);
                C3380Ls8 c3380Ls8 = new C3380Ls8();
                c3380Ls8.A02 = taskViewModel3;
                c3380Ls8.A01 = c3246LpyA01;
                c3380Ls8.A00 = f;
                c3380Ls8.A05 = c6609NOgA04;
                c3380Ls8.A04 = c6609NOgA05;
                c3380Ls8.A03 = c6562NMkA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3380Ls8;
            case 123:
                M43.A01((M43) this.A00, null, false);
                return Unit.INSTANCE;
            case 124:
                M43 m45 = (M43) this.A00;
                m45.A00 = true;
                return A01(m45);
            case 125:
            case 127:
                ((C3537Lug) this.A00).A03.invoke((Object) null);
                return Unit.INSTANCE;
            case 126:
                C3537Lug c3537Lug2 = (C3537Lug) this.A00;
                TaskViewModel taskViewModel4 = c3537Lug2.A02;
                C6562NMk c6562NMkA06 = A04(c3537Lug2, 125);
                Yoq yoq4 = taskViewModel4.A07;
                C4816Mc8 c4816Mc8A02 = C5308Mm6.A00(yoq4);
                if (c4816Mc8A02 != null) {
                    C5030Mfh c5030Mfh = taskViewModel4.A02;
                    C5030Mfh.A00(EnumC4224MGz.TASKS, C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_CLICK, EnumC4233MHi.BOTTOM_SHEET, EnumC4234MHj.SUBMIT, c5030Mfh, c4816Mc8A02.A03, null, c4816Mc8A02.A04, null);
                    do {
                        value = yoq4.getValue();
                        c5308Mm6A0q = AbstractC1600L6t.A0q(yoq4);
                        N79 n79 = new N79();
                        n79.A00 = c4816Mc8A02;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        m9x = new M9X();
                        m9x.A00 = n79;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!yoq4.AYl(value, C5308Mm6.A01(null, m9x, null, null, null, c5308Mm6A0q, null, null, 1021, false)));
                    TaskViewModel.A06(taskViewModel4);
                    1G9.A07(new NID(c6562NMkA06, taskViewModel4, (5Bx) null, 15), taskViewModel4.A00);
                }
                return Unit.INSTANCE;
            case 128:
                C3537Lug c3537Lug3 = (C3537Lug) this.A00;
                TaskViewModel taskViewModel5 = c3537Lug3.A02;
                1G9.A07(new NHr(A04(c3537Lug3, 127), taskViewModel5, null, 8), taskViewModel5.A00);
                return Unit.INSTANCE;
            case 129:
                return AbstractC5346Mmq.A0C((2Gk) this.A00, 7HS.A1w);
            case 130:
                function0 = (Function0) this.A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 131:
            case 132:
                ((1X3) this.A00).invoke((Object) null, 001.A0L(), (Object) null, (Object) null);
                return Unit.INSTANCE;
            case 133:
            case 134:
                18l.A1V(false, (Function1) this.A00);
                return Unit.INSTANCE;
            case 135:
                M46 m46 = (M46) this.A00;
                interfaceC6707NSb = ((N0Z) m46.A0D()).A01;
                contextRequireContext = m46.requireContext();
                nsyA00 = CdsBottomSheetDimmingBehaviour.A00(m46.requireContext(), 0.85f);
                LDC ldc = m46.A03;
                if (ldc == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                String str8 = ((C5290Mle) ldc.A08.getValue()).A04;
                csz.A0o(str8);
                N0R n0r = new N0R();
                n0r.A00 = interfaceC6707NSb;
                n0r.A01 = str8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                i4 = 64;
                n0z = n0r;
                AbstractC4944MeE.A00(contextRequireContext, n0z, nsyA00, interfaceC6707NSb, C1655L8w.A01(i4));
                return Unit.INSTANCE;
            case 136:
                M46 m47 = (M46) this.A00;
                Context contextRequireContext2 = m47.requireContext();
                Number numberA10 = AbstractC1602L6v.A10(AbstractC1600L6t.A0r());
                if (m47.A03 == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                List<MDR> listAsList = Arrays.asList(MDR.DAILY, MDR.WEEKLY, MDR.MONTHLY);
                ArrayList arrayListA02 = 39B.A02(listAsList);
                for (MDR mdr : listAsList) {
                    arrayListA02.add(contextRequireContext2.getString(mdr.ordinal() == 3 ? 2132039756 : mdr.displayNameRes));
                }
                LDC ldc2 = m47.A03;
                if (ldc2 == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                AbstractC1603L6w.A09(contextRequireContext2, numberA10).setTitle(contextRequireContext2.getString(2132039787)).setSingleChoiceItems((CharSequence[]) arrayListA02.toArray(new String[0]), listAsList.indexOf(((C5290Mle) ldc2.A08.getValue()).A01), new DialogInterfaceOnClickListenerC5366MnC(m47, listAsList, 6)).show();
                return Unit.INSTANCE;
            case 137:
                M46 m48 = (M46) this.A00;
                LDC ldc3 = m48.A03;
                if (ldc3 == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                MDR mdr2 = ((C5290Mle) ldc3.A06.getValue()).A01;
                if (mdr2 != MDR.WEEKLY) {
                    z4 = mdr2 == MDR.MONTHLY;
                }
                LDC ldc4 = m48.A03;
                if (z4) {
                    if (ldc4 == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                    yoq = ldc4.A05;
                    Long l = ((C5290Mle) ldc4.A06.getValue()).A03;
                    N7L n7l = new N7L();
                    n7l.A00 = l;
                    obj2 = n7l;
                } else {
                    if (ldc4 == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                    yoq = ldc4.A05;
                    Long l2 = ((C5290Mle) ldc4.A06.getValue()).A02;
                    N7N n7n = new N7N();
                    n7n.A00 = l2;
                    obj2 = n7n;
                }
                AbstractC1602L6v.A1P(yoq, obj2);
                return Unit.INSTANCE;
            case 138:
                M46 m49 = (M46) this.A00;
                C5227Mk6 c5227Mk6 = m49.A02;
                if (c5227Mk6 == null) {
                    csz.A0x("logger");
                    throw 0S4.createAndThrow();
                }
                C5227Mk6.A01(c5227Mk6, null, ((N0Z) m49.A0D()).A08, null, null, 128, 0);
                LDC ldc5 = m49.A03;
                if (ldc5 == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                if (ldc5.A03 != null) {
                    yoq2 = ldc5.A05;
                    obj3 = N7S.A00;
                    yoq2.Fpa(obj3);
                }
                return Unit.INSTANCE;
            case 139:
                M46 m410 = (M46) this.A00;
                LDC ldc6 = m410.A03;
                if (ldc6 == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                Context contextRequireContext3 = m410.requireContext();
                LDC ldc7 = m410.A03;
                if (ldc7 == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                Integer num5 = ldc7.A02;
                Integer num6 = 0Rv.A0C;
                if (num5 == num6) {
                    fuk = null;
                    mgw = null;
                    c5161Mi0 = new C5161Mi0(7HS.A11, MGY.A2b, null, null, null, MGV.A02, contextRequireContext3.getString(2132039761), 0Rv.A01, C6607NOe.A01(), 2132039761);
                } else {
                    fuk = null;
                    mgw = null;
                    c5161Mi0 = new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132039754);
                }
                C3246Lpy c3246LpyA02 = C6208N6m.A00(new C5341Mml(fuk, fuk, fuk, fuk, MEJ.Default, fuk, c5161Mi0, M9I.A00, fuk, MGY.A2d, mgw, MGV.A0E, contextRequireContext3.getString(2132039789), fuk, fuk, QJa.A00, fuk, fuk, fuk, 2J6.A06(), false, true, false, true, true, false, false, false, true, false), m410, 10);
                LDC ldc8 = m410.A03;
                if (ldc8 == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                Integer num7 = ldc8.A02;
                if (num7 != 0Rv.A01) {
                    z5 = num7 == num6;
                }
                boolean zA1W = 001.A1W(num7, num6);
                C6562NMk c6562NMkA07 = A04(m410, 135);
                C6562NMk c6562NMkA08 = A04(m410, 136);
                C6562NMk c6562NMkA09 = A04(m410, 137);
                C6562NMk c6562NMkA010 = A04(m410, 138);
                C3096LnY c3096LnY = new C3096LnY();
                c3096LnY.A01 = ldc6;
                c3096LnY.A00 = c3246LpyA02;
                c3096LnY.A07 = z5;
                c3096LnY.A06 = zA1W;
                c3096LnY.A02 = c6562NMkA07;
                c3096LnY.A04 = c6562NMkA08;
                c3096LnY.A05 = c6562NMkA09;
                c3096LnY.A03 = c6562NMkA010;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3096LnY;
            case 140:
                C3908M3y c3908M3y = (C3908M3y) this.A00;
                String string4 = c3908M3y.requireContext().getString(2132039764);
                long jA07 = 2J6.A07();
                M9I m9i = M9I.A00;
                1Rt r24 = 2H1.A0R(1Rt.A02, Fv5.A0n());
                String string5 = c3908M3y.requireContext().getString(2132039754);
                Integer num8 = 0Rv.A00;
                7HS r28 = 7HS.A11;
                MGY mgy5 = MGY.A2b;
                C3246Lpy c3246LpyA03 = C6208N6m.A00(new C5341Mml(null, null, r24, null, MEJ.Default, null, new C5161Mi0(r28, mgy5, null, null, null, MGV.A02, string5, num8, C6607NOe.A01(), 2132039754), m9i, null, MGY.A2d, null, MGV.A0E, string4, null, null, Collections.singletonList(new C4838McU(null, mgy5, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, c3908M3y.requireContext().getString(2132039762), 0Rv.A01, "Done", new NPS(c3908M3y, 27), true)), null, null, null, jA07, true, false, false, true, true, false, false, false, true, false), c3908M3y, 11);
                String str9 = c3908M3y.A00;
                C6609NOg c6609NOgA06 = C6609NOg.A01(c3908M3y, 33);
                csz.A0q(str9, 1);
                C2825LjB c2825LjB = new C2825LjB();
                c2825LjB.A00 = c3246LpyA03;
                c2825LjB.A01 = str9;
                c2825LjB.A02 = c6609NOgA06;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2825LjB;
            case 141:
                M44 m411 = (M44) this.A00;
                LDB ldb = m411.A02;
                if (ldb == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                i5 = 0;
                C3246Lpy c3246LpyA04 = C6208N6m.A00(new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132039754), M9I.A00, null, MGY.A2d, null, MGV.A0E, m411.requireContext().getString(2132039789), null, null, QJa.A00, null, null, null, 2J6.A06(), false, true, false, true, true, false, false, false, true, false), m411, 12);
                C6609NOg c6609NOgA07 = C6609NOg.A01(m411, 34);
                NPS nps2 = new NPS(m411, 28);
                C2906LkU c2906LkU = new C2906LkU();
                c2906LkU.A01 = ldb;
                c2906LkU.A00 = c3246LpyA04;
                c2906LkU.A02 = c6609NOgA07;
                c2906LkU.A03 = nps2;
                obj4 = c2906LkU;
                $StoreFenceHelper.DUMMY_VOLATILE = i5;
                return obj4;
            case 142:
                c6055N0dA01 = C3909M3z.A01((C3909M3z) this.A00);
                c6055N0dA01.A00(null);
                return Unit.INSTANCE;
            case 143:
                AbstractC1735LCe abstractC1735LCe4 = (AbstractC1735LCe) this.A00;
                interfaceC6707NSb = ((N0Y) abstractC1735LCe4.A0D()).A01;
                String str10 = ((N0Y) abstractC1735LCe4.A0D()).A02;
                contextRequireContext = abstractC1735LCe4.requireContext();
                nsyA00 = CdsBottomSheetDimmingBehaviour.A00(abstractC1735LCe4.requireContext(), 1.0f);
                i4 = 66;
                n0z = new N0Z(((N0Y) abstractC1735LCe4.A0D()).A00, interfaceC6707NSb, null, 0Rv.A00, null, null, str10, null, null, null, ((N0Y) abstractC1735LCe4.A0D()).A03);
                AbstractC4944MeE.A00(contextRequireContext, n0z, nsyA00, interfaceC6707NSb, C1655L8w.A01(i4));
                return Unit.INSTANCE;
            case 144:
                C3909M3z c3909M3z = (C3909M3z) this.A00;
                TopicSubscriptionsViewModel topicSubscriptionsViewModel = c3909M3z.A00;
                if (topicSubscriptionsViewModel == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                C5247MkX c5247MkX = (C5247MkX) topicSubscriptionsViewModel.A07.getValue();
                List list9 = c5247MkX.A05;
                ArrayList arrayListA0z5 = 001.A0z();
                for (Object obj11 : list9) {
                    if (c5247MkX.A07.contains(((C4821McD) obj11).A02)) {
                        arrayListA0z5.add(obj11);
                    }
                }
                MJT.A00 = arrayListA0z5;
                interfaceC6707NSb = ((N0Y) c3909M3z.A0D()).A01;
                String str11 = ((N0Y) c3909M3z.A0D()).A02;
                contextRequireContext = c3909M3z.requireContext();
                nsyA00 = CdsBottomSheetDimmingBehaviour.A00(c3909M3z.requireContext(), 1.0f);
                boolean z12 = ((N0Y) c3909M3z.A0D()).A03;
                7HZ r25 = ((N0Y) c3909M3z.A0D()).A00;
                Fv6.A17(0, interfaceC6707NSb, str11, r25);
                N0S n0s = new N0S();
                n0s.A01 = interfaceC6707NSb;
                n0s.A02 = str11;
                n0s.A03 = z12;
                n0s.A00 = r25;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                i4 = 67;
                n0z = n0s;
                AbstractC4944MeE.A00(contextRequireContext, n0z, nsyA00, interfaceC6707NSb, C1655L8w.A01(i4));
                return Unit.INSTANCE;
            case 145:
                C3909M3z c3909M3z2 = (C3909M3z) this.A00;
                TopicSubscriptionsViewModel topicSubscriptionsViewModel2 = c3909M3z2.A00;
                if (topicSubscriptionsViewModel2 == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                i5 = 0;
                C3246Lpy c3246LpyA05 = C6208N6m.A00(new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A11, MGY.A2b, null, null, null, MGV.A02, c3909M3z2.requireContext().getString(2132039761), 0Rv.A01, C6607NOe.A01(), 2132039761), M9I.A00, null, MGY.A2d, null, MGV.A0E, c3909M3z2.requireContext().getString(2132039789), null, null, QJa.A00, null, null, null, 2J6.A06(), false, true, false, true, true, false, false, false, true, false), c3909M3z2, 13);
                C6562NMk c6562NMkA011 = A04(c3909M3z2, 142);
                C6562NMk c6562NMkA012 = A04(c3909M3z2, 143);
                C6562NMk c6562NMkA013 = A04(c3909M3z2, 144);
                C6609NOg c6609NOgA08 = C6609NOg.A01(c3909M3z2, 36);
                C3034LmY c3034LmY = new C3034LmY();
                c3034LmY.A01 = topicSubscriptionsViewModel2;
                c3034LmY.A00 = c3246LpyA05;
                c3034LmY.A02 = c6562NMkA011;
                c3034LmY.A03 = c6562NMkA012;
                c3034LmY.A04 = c6562NMkA013;
                c3034LmY.A05 = c6609NOgA08;
                obj4 = c3034LmY;
                $StoreFenceHelper.DUMMY_VOLATILE = i5;
                return obj4;
            case 146:
                ((Fragment) this.A00).getParentFragmentManager().A0v();
                return Unit.INSTANCE;
            case 147:
                AbstractC1735LCe abstractC1735LCe5 = (AbstractC1735LCe) this.A00;
                interfaceC6707NSb = ((N0T) abstractC1735LCe5.A0D()).A01;
                String str12 = ((N0T) abstractC1735LCe5.A0D()).A02;
                if (str12 != null) {
                    contextRequireContext = abstractC1735LCe5.requireContext();
                    nsyA00 = CdsBottomSheetDimmingBehaviour.A00(abstractC1735LCe5.requireContext(), 1.0f);
                    boolean z13 = ((N0T) abstractC1735LCe5.A0D()).A03;
                    7HZ r26 = ((N0T) abstractC1735LCe5.A0D()).A00;
                    csz.A0q(interfaceC6707NSb, 0);
                    csz.A0g(r26);
                    N0Y n0y = new N0Y();
                    n0y.A01 = interfaceC6707NSb;
                    n0y.A02 = str12;
                    n0y.A03 = z13;
                    n0y.A00 = r26;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    i4 = 69;
                    n0z = n0y;
                    AbstractC4944MeE.A00(contextRequireContext, n0z, nsyA00, interfaceC6707NSb, C1655L8w.A01(i4));
                }
                return Unit.INSTANCE;
            case 148:
                C3903M3t c3903M3t = (C3903M3t) this.A00;
                TopicSubscriptionsViewModel topicSubscriptionsViewModel3 = (TopicSubscriptionsViewModel) c3903M3t.A00.getValue();
                C6562NMk c6562NMkA014 = A04(c3903M3t, 146);
                C6562NMk c6562NMkA015 = A04(c3903M3t, 147);
                C6609NOg c6609NOgA09 = C6609NOg.A01(c3903M3t, 38);
                csz.A0n(topicSubscriptionsViewModel3);
                C2907LkV c2907LkV = new C2907LkV();
                c2907LkV.A00 = topicSubscriptionsViewModel3;
                c2907LkV.A02 = c6562NMkA014;
                c2907LkV.A01 = c6562NMkA015;
                c2907LkV.A03 = c6609NOgA09;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2907LkV;
            case 149:
                AbstractC1735LCe abstractC1735LCe6 = (AbstractC1735LCe) this.A00;
                InterfaceC6707NSb interfaceC6707NSb3 = ((N0T) abstractC1735LCe6.A0D()).A01;
                TopicSubscriptionsNetworkService topicSubscriptionsNetworkService = new TopicSubscriptionsNetworkService(1dJ.A00(interfaceC6707NSb3), new TaskNetworkService(interfaceC6707NSb3));
                String str13 = ((N0T) abstractC1735LCe6.A0D()).A02;
                if (str13 != null) {
                    return new TopicSubscriptionsViewModel(topicSubscriptionsNetworkService, str13);
                }
                throw 001.A0O("threadId is required");
            case 150:
                C3096LnY c3096LnY2 = (C3096LnY) this.A00;
                boolean z14 = c3096LnY2.A07;
                LDC ldc9 = c3096LnY2.A01;
                if (z14) {
                    if (ldc9.A02 != 0Rv.A0C) {
                        yoq2 = ldc9.A05;
                        obj3 = N7T.A00;
                        yoq2.Fpa(obj3);
                    } else {
                        String str14 = ldc9.A03;
                        if (str14 == null) {
                            0sS.A0E("EditTopicViewModel", "saveSchedule: taskId is null in EDIT_SUBSCRIPTION mode — no-op");
                        } else {
                            C5227Mk6.A01(ldc9.A00, null, str14, C5290Mle.A01(ldc9), "EDIT_SUBSCRIPTION", 128, 0);
                            C4856Mcn c4856Mcn = new C4856Mcn();
                            viewModelScope = ViewModelKt.getViewModelScope(ldc9);
                            ni8 = new NI6(c4856Mcn, ldc9, str14, null, 4);
                        }
                    }
                    return Unit.INSTANCE;
                }
                C5227Mk6.A01(ldc9.A00, null, null, C5290Mle.A01(ldc9), "CREATE_CUSTOM", 128, 0);
                C4856Mcn c4856Mcn2 = new C4856Mcn();
                viewModelScope = ViewModelKt.getViewModelScope(ldc9);
                ni8 = new NI8(c4856Mcn2, ldc9, null, 7);
                1G9.A07(ni8, viewModelScope);
                return Unit.INSTANCE;
            case 151:
                function0 = ((C3096LnY) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 152:
                return ((3OA) this.A00).A00;
            case 153:
                C2826LjC c2826LjC = (C2826LjC) this.A00;
                function1 = c2826LjC.A01;
                obj = c2826LjC.A00.A00.A02;
                function1.invoke(obj);
                return Unit.INSTANCE;
            case 154:
                function0 = ((C3034LmY) this.A00).A04;
                function0.invoke();
                return Unit.INSTANCE;
            case 155:
                List list10 = ((C5247MkX) this.A00).A05;
                objA0z = 001.A0z();
                for (Object obj12 : list10) {
                    if (((C4821McD) obj12).A00 == EnumC4087MBh.INFERRED) {
                        objA0z.add(obj12);
                    }
                }
                return objA0z;
            case 156:
                function0 = ((C3034LmY) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 157:
                List list11 = ((C5247MkX) this.A00).A05;
                objA0z = 001.A0z();
                for (Object obj13 : list11) {
                    if (((C4821McD) obj13).A00 == EnumC4087MBh.TRENDING) {
                        objA0z.add(obj13);
                    }
                }
                return objA0z;
            case 158:
                ((C3490Ltu) this.A00).A00.A07();
                return Unit.INSTANCE;
            case 159:
                return ((C3445LtB) this.A00).A01;
            case 160:
                return ((N0U) AbstractC1600L6t.A0d(this.A00)).A01.A00;
            case 161:
                return new 1wq(((Fragment) this.A00).requireContext(), false);
            case 162:
                VoiceCardFragment voiceCardFragment = (VoiceCardFragment) this.A00;
                0V3 r29 = voiceCardFragment.A0B;
                InterfaceC6707NSb interfaceC6707NSb4 = (InterfaceC6707NSb) r29.getValue();
                LDY ldyA02 = VoiceCardFragment.A02(voiceCardFragment);
                boolean z15 = N0X.A00(voiceCardFragment).A03.A03;
                voiceCardFragment.A0D();
                Fuk fuk2 = N0X.A00(voiceCardFragment).A0K;
                C3915M4f c3915M4f = new C3915M4f(voiceCardFragment);
                voiceCardFragment.A0D();
                FbUserSession fbUserSessionA0F = voiceCardFragment.A0F();
                csz.A0n(fbUserSessionA0F);
                195.A02(81950);
                boolean z16 = 1x5.A02(fbUserSessionA0F) ? false : true;
                AbstractC1602L6v.A1L(voiceCardFragment);
                FbUserSession fbUserSessionA0F2 = voiceCardFragment.A0F();
                csz.A0n(fbUserSessionA0F2);
                195.A02(81950);
                boolean z17 = 1x5.A02(fbUserSessionA0F2) ? false : true;
                FbUserSession fbUserSessionA0F3 = voiceCardFragment.A0F();
                csz.A0n(fbUserSessionA0F3);
                195.A02(81950);
                boolean z18 = 1x5.A02(fbUserSessionA0F3) ? false : true;
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean z19 = 18k.A1Y(1B2.A09(), 36318707313096529L) || 18k.A1Y(1B2.A06(), 72340701103856448L);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean z20 = 18k.A1Y(1B2.A09(), 36318707314014043L) || 18k.A1Y(1B2.A06(), 72340701104905032L);
                csz.A0n(voiceCardFragment.A0F());
                195.A02(81950);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean zA1Y = 18k.A1Y(1B2.A06(), 72340701103201085L);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean z21 = 18k.A1Y(1B2.A09(), 36318707313162066L) || 18k.A1Y(1B2.A06(), 72340701103987521L);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean zA1Y2 = 18k.A1Y(1B2.A09(), 36318707313555287L);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean z22 = 18k.A1Y(1B2.A09(), 36318707313030992L) || 18k.A1Y(1B2.A06(), 72340701105101641L);
                FbUserSession fbUserSessionA0F4 = voiceCardFragment.A0F();
                csz.A0n(fbUserSessionA0F4);
                195.A02(81950);
                boolean zA02 = 1x5.A02(fbUserSessionA0F4);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean z23 = 18k.A1Y(1B2.A09(), 36318707314210652L) || 18k.A1Y(1B2.A06(), 72340701105691472L);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean zA1Y3 = 18k.A1Y(1B2.A09(), 36318707314407261L);
                String str15 = N0X.A00(voiceCardFragment).A0C;
                FbUserSession fbUserSessionA0F5 = voiceCardFragment.A0F();
                csz.A0n(fbUserSessionA0F5);
                boolean zA05 = ((1x5) 195.A02(81950)).A05(fbUserSessionA0F5);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean zA1Y4 = 18k.A1Y(1B2.A09(), 36320618571907262L);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean zA1Y5 = 18k.A1Y(1B2.A09(), 36321808277849408L);
                csz.A0n(voiceCardFragment.A0F());
                19H.A02(98868);
                boolean zA1Y6 = 18k.A1Y(1B2.A09(), 36321808277914945L);
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean zA1Y7 = 18k.A1Y(1B2.A09(), 36321808278308167L);
                C4844Mcb c4844Mcb = new C4844Mcb();
                c4844Mcb.A04 = z16;
                c4844Mcb.A05 = true;
                c4844Mcb.A06 = z17;
                c4844Mcb.A0B = z18;
                c4844Mcb.A0E = z19;
                c4844Mcb.A0C = z20;
                c4844Mcb.A0I = true;
                c4844Mcb.A0K = zA1Y;
                c4844Mcb.A0F = z21;
                c4844Mcb.A0H = zA1Y2;
                c4844Mcb.A00 = 350L;
                c4844Mcb.A09 = z22;
                c4844Mcb.A0G = zA02;
                c4844Mcb.A03 = z23;
                c4844Mcb.A0A = zA1Y3;
                c4844Mcb.A01 = str15;
                c4844Mcb.A07 = zA05;
                c4844Mcb.A08 = zA1Y4;
                c4844Mcb.A02 = zA1Y5;
                c4844Mcb.A0D = zA1Y6;
                c4844Mcb.A0J = zA1Y7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                7HZ r30 = N0X.A00(voiceCardFragment).A01;
                N50 n50A00 = AbstractC4531MTi.A00((InterfaceC6707NSb) r29.getValue(), null);
                NMD nmdA00 = NMD.A00(voiceCardFragment, 4);
                voiceCardFragment.A0D();
                boolean z24 = N0X.A00(voiceCardFragment).A03.A02;
                boolean z25 = N0X.A00(voiceCardFragment).A0R;
                Fuk fuk3 = N0X.A00(voiceCardFragment).A0I;
                Fuk fuk4 = N0X.A00(voiceCardFragment).A0J;
                7Bs.A1O(interfaceC6707NSb4, ldyA02, fuk2);
                C3573LvG c3573LvG = new C3573LvG();
                c3573LvG.A01 = interfaceC6707NSb4;
                c3573LvG.A03 = ldyA02;
                c3573LvG.A0B = z15;
                c3573LvG.A09 = fuk2;
                c3573LvG.A02 = c3915M4f;
                c3573LvG.A05 = c4844Mcb;
                c3573LvG.A00 = r30;
                c3573LvG.A04 = n50A00;
                c3573LvG.A06 = nmdA00;
                c3573LvG.A0A = z24;
                c3573LvG.A0C = z25;
                c3573LvG.A07 = fuk3;
                c3573LvG.A08 = fuk4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3573LvG;
            case 166:
                C5212Mjo.A00(MA5.A00, N0U.A00((AbstractC1735LCe) this.A00));
                return Unit.INSTANCE;
            case 167:
                ((N0U) AbstractC1600L6t.A0d(this.A00)).A00.A00();
                return Unit.INSTANCE;
            case 168:
                VoiceCardFragment voiceCardFragment2 = (VoiceCardFragment) this.A00;
                VoiceCardFragment.A02(voiceCardFragment2).A0D(true);
                LDY.A08(VoiceCardFragment.A02(voiceCardFragment2), true);
                voiceCardFragment2.A0A.A00((short) 2);
                return Unit.INSTANCE;
            case 169:
                VoiceCardFragment voiceCardFragment3 = (VoiceCardFragment) this.A00;
                AbstractC1601L6u.A1X(N0U.A00(voiceCardFragment3), new C5212Mjo(C4044M9p.A00, MA6.A00));
                VoiceCardFragment.A02(voiceCardFragment3).A0B(6VF.A04);
                VoiceCardFragment.A02(voiceCardFragment3).A0A();
                return Unit.INSTANCE;
        }
    }
}
