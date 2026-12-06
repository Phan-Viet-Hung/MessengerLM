package X;

import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.msys.thread.arena.fragment.ArenaMarketBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.sticker.event.StickerStoreClickEvent;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L7f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1612L7f extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612L7f(int i) {
        super(1);
        this.$t = i;
        this.A00 = null;
    }

    public static 1Rt A00(1Rt r1, Object obj, int i) {
        return 20Y.A0T(r1, new C1612L7f(obj, i));
    }

    public static Object A01(Object obj, C1612L7f c1612L7f) {
        csz.A0n(obj);
        return c1612L7f.A00;
    }

    public static Function1 A02(2Gk r1, Object obj, int i) {
        Function1 function1A01 = 2Vi.A01(r1, new C1612L7f(obj, i));
        r1.A07();
        return function1A01;
    }

    public static C1612L7f A03(Object obj, int i) {
        return new C1612L7f(obj, i);
    }

    public static void A04(2Vu r1, Object obj, int i) {
        r1.A04(new C1612L7f(obj, i));
    }

    public static void A05(Object obj, C1612L7f c1612L7f) {
        M4Q m4q = (M4Q) obj;
        csz.A0n(m4q);
        ((C3174Loo) c1612L7f.A00).A0F.invoke(m4q.A03, m4q.A02, String.valueOf(m4q.A01));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x0412  */
    /* JADX WARN: Code duplicated, block: B:313:0x09e4 A[DONT_INVERT, PHI: r2 r3
      0x09e4: PHI (r2v54 X.NT7) = (r2v33 X.NT7), (r2v39 X.NT7), (r2v43 X.NT7), (r2v47 X.NT7), (r2v51 X.NT7), (r2v56 X.NT7) binds: [B:308:0x09d7, B:292:0x099c, B:281:0x0974, B:270:0x094b, B:259:0x0921, B:248:0x08f7] A[DONT_GENERATE, DONT_INLINE]
      0x09e4: PHI (r3v34 java.lang.Object) = 
      (r3v23 java.lang.Object)
      (r3v26 java.lang.Object)
      (r3v28 java.lang.Object)
      (r3v30 java.lang.Object)
      (r3v32 java.lang.Object)
      (r3v35 java.lang.Object)
     binds: [B:308:0x09d7, B:292:0x099c, B:281:0x0974, B:270:0x094b, B:259:0x0921, B:248:0x08f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:314:0x09e6 A[PHI: r2 r3
      0x09e6: PHI (r2v57 X.NT7) = (r2v35 X.NT7), (r2v37 X.NT7), (r2v41 X.NT7), (r2v45 X.NT7), (r2v49 X.NT7), (r2v53 X.NT7), (r2v54 X.NT7), (r2v60 X.NT7) binds: [B:303:0x09c4, B:298:0x09b1, B:287:0x0989, B:276:0x0961, B:265:0x0937, B:254:0x090d, B:313:0x09e4, B:243:0x08e3] A[DONT_GENERATE, DONT_INLINE]
      0x09e6: PHI (r3v36 java.lang.Object) = 
      (r3v24 java.lang.Object)
      (r3v25 java.lang.Object)
      (r3v27 java.lang.Object)
      (r3v29 java.lang.Object)
      (r3v31 java.lang.Object)
      (r3v33 java.lang.Object)
      (r3v34 java.lang.Object)
      (r3v38 java.lang.Object)
     binds: [B:303:0x09c4, B:298:0x09b1, B:287:0x0989, B:276:0x0961, B:265:0x0937, B:254:0x090d, B:313:0x09e4, B:243:0x08e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0326  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v203, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v86, types: [X.1Jx, X.Lm4] */
    /* JADX WARN: Type inference failed for: r0v87, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v89, types: [X.1Jx, X.LlB] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        boolean zA00;
        Hq8 hq8;
        5wd r0;
        Object value;
        float f;
        ?? c3004Lm4;
        Function0 function0;
        Object obj2;
        NT7 nt7;
        String str;
        fum fumVar;
        Function1 function1;
        Object obj3;
        String str2;
        String str3;
        Object value2;
        NTQ ntq;
        Object value3;
        C4827McJ c4827McJ;
        Object value4;
        C4775MbS c4775MbS;
        Function1 function2;
        C1747LDa c1747LDa;
        boolean z;
        C5080Mgd c5080Mgd;
        1X4 r2;
        fum fumVar2;
        Integer numValueOf;
        View view;
        switch (this.$t) {
            case 0:
                ((C2783LiV) A01(obj, this)).A00.A00(obj);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                ((C2948LlA) A01(obj, this)).A03.A00(obj);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C5223Mk2 c5223Mk2 = (C5223Mk2) this.A00;
                if (AbstractC1602L6v.A0n(c5223Mk2.A02).isMarkerOn(755121316)) {
                    C5223Mk2.A01(c5223Mk2, (short) 2);
                }
                return Unit.INSTANCE;
            case 3:
                C5223Mk2 c5223Mk3 = (C5223Mk2) this.A00;
                if (AbstractC1602L6v.A0n(c5223Mk3.A02).isMarkerOn(755121316)) {
                    C5223Mk2.A01(c5223Mk3, (short) 3);
                }
                return Unit.INSTANCE;
            case 4:
                Uqe uqe = (Uqe) obj;
                csz.A0n(uqe);
                if (uqe.A00 == 1048576) {
                    4HW.A1R(this.A00);
                    zA00 = true;
                } else {
                    zA00 = Uqe.A00(uqe);
                }
                return Boolean.valueOf(zA00);
            case 5:
                20X r3 = Fv3.A0S(obj, 0);
                C3165Lof c3165Lof = (C3165Lof) this.A00;
                1Rt r25 = 2H1.A09(Fv8.A0R(r3, c3165Lof.A00), 2J6.A0C());
                ArrayList arrayListA0z = 001.A0z();
                2JS r19 = 2JS.A04;
                1S9 r15 = 4HX.A0R(8.0d);
                1Rt r4 = 2QL.A06(r3);
                int i = 0;
                long jA07 = ANS.A07();
                1Rt r14 = 20Y.A0B(Fv6.A0O(5H5.A05(c3165Lof.A02, 2QL.A0M(r4, 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA07))), Fv6.A03()));
                ArrayList arrayListA0z2 = 001.A0z();
                List list = c3165Lof.A07;
                for (Object obj4 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    Dhg.A1I(obj4);
                    if (i == 0) {
                        1X4 r5 = c3165Lof.A0D;
                        int iA0A = 7Bt.A0A(list, i);
                        MLD mld = (MLD) c3165Lof.A08.get(i);
                        Function0 function3 = c3165Lof.A09;
                        int i3 = c3165Lof.A01;
                        7Bs.A17(0, r5, mld, function3);
                        c3004Lm4 = new C2949LlB();
                        c3004Lm4.A04 = r5;
                        c3004Lm4.A00 = iA0A;
                        c3004Lm4.A02 = mld;
                        c3004Lm4.A03 = function3;
                        c3004Lm4.A01 = i3;
                    } else {
                        MigColorScheme migColorScheme = c3165Lof.A05;
                        GD7 gd7 = (GD7) c3165Lof.A06.get(i - 1);
                        int iA0A2 = 7Bt.A0A(list, i);
                        MLD mld2 = (MLD) c3165Lof.A08.get(i);
                        fum fumVar3 = c3165Lof.A0B;
                        Function1 function4 = c3165Lof.A0A;
                        Fv6.A17(0, migColorScheme, gd7, mld2);
                        csz.A0h(fumVar3);
                        csz.A0i(function4);
                        c3004Lm4 = new C3004Lm4();
                        c3004Lm4.A01 = migColorScheme;
                        c3004Lm4.A02 = gd7;
                        c3004Lm4.A00 = iA0A2;
                        c3004Lm4.A03 = mld2;
                        c3004Lm4.A05 = fumVar3;
                        c3004Lm4.A04 = function4;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3004Lm4);
                    i = i2;
                }
                arrayListA0z.add(new 2JV(r14, r15, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 6:
                ((2np) this.A00).A02();
                return Unit.INSTANCE;
            case 7:
                int iA00 = 001.A00(obj);
                int i4 = ((C3004Lm4) this.A00).A00;
                if (i4 <= 0) {
                    f = 0.0f;
                } else {
                    if (iA00 < 0) {
                        iA00 = 0;
                    } else if (iA00 > i4) {
                        iA00 = i4;
                    }
                    f = iA00 / i4;
                }
                return Float.valueOf(f);
            case 8:
                boolean zA1V = 001.A1V(obj);
                View view2 = (View) Fv4.A0k(this.A00);
                if (view2 != null) {
                    view2.setPressed(zA1V);
                }
                return Unit.INSTANCE;
            case 9:
                ((6QX) this.A00).A0A.Amc(StickerStoreClickEvent.A03);
                return Unit.INSTANCE;
            case 10:
                NOI.A00((2Vu) this.A00, 14, 001.A1V(obj));
                return Unit.INSTANCE;
            case 11:
                C3491Ltv c3491Ltv = (C3491Ltv) this.A00;
                fu1 fu1Var = C3491Ltv.A0N;
                c3491Ltv.A0E.Amc(c3491Ltv.A0F);
                return Unit.INSTANCE;
            case 12:
                C3491Ltv c3491Ltv2 = (C3491Ltv) this.A00;
                fu1 fu1Var2 = C3491Ltv.A0N;
                c3491Ltv2.A0E.Amc(StickerStoreClickEvent.A03);
                return Unit.INSTANCE;
            case 13:
                function0 = ((C3533Luc) this.A00).A03.A07;
                function0.invoke();
                return Unit.INSTANCE;
            case 14:
                function0 = ((C3050Lmo) this.A00).A02.A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 15:
                function0 = ((C3453LtJ) this.A00).A08;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 16:
                1PO r1 = (1PO) obj;
                zA00 = false;
                csz.A0q(r1, 0);
                if (r1.A00().getActionMasked() == 0) {
                    4HW.A1R(this.A00);
                }
                return Boolean.valueOf(zA00);
            case 17:
                function1 = (Function1) this.A00;
                obj3 = 18n.A1U(obj) ? MC2.SAVED : MC2.FAILED;
                function1.invoke(obj3);
                return Unit.INSTANCE;
            case 18:
                69K r6 = (69K) obj;
                Integer num = (Integer) A01(r6, this);
                java.util.Map map = r6.A04;
                Integer num2 = r6.A00;
                Integer num3 = r6.A02;
                boolean z2 = r6.A05;
                boolean z3 = r6.A06;
                String str4 = r6.A03;
                csz.A0n(map);
                return new 69K(num2, num3, num, str4, map, z2, z3);
            case 19:
                69K r7 = (69K) obj;
                Integer num4 = (Integer) A01(r7, this);
                java.util.Map map2 = r7.A04;
                Integer num5 = r7.A00;
                Integer num6 = r7.A01;
                boolean z4 = r7.A05;
                boolean z5 = r7.A06;
                String str5 = r7.A03;
                csz.A0n(map2);
                return new 69K(num5, num4, num6, str5, map2, z4, z5);
            case 20:
                1RE r8 = AbstractC1601L6u.A0j(obj);
                C1613L7g c1613L7g = (C1613L7g) this.A00;
                L7H.A03(r8, c1613L7g, new Object[]{c1613L7g.A02, Float.valueOf(c1613L7g.A00), Integer.valueOf(c1613L7g.A01)}, 68);
                return Unit.INSTANCE;
            case 21:
                C4645MXt c4645MXt = (C4645MXt) obj;
                Fv3.A1Z((Function1) A01(c4645MXt, this), c4645MXt.A00);
                return Unit.INSTANCE;
            case 22:
                C3483Ltn c3483Ltn = (C3483Ltn) this.A00;
                CallerContext callerContext = C3483Ltn.A0G;
                c3483Ltn.A09.F0W(c3483Ltn.A08.A01);
                return Unit.INSTANCE;
            case 23:
                C3483Ltn c3483Ltn2 = (C3483Ltn) this.A00;
                CallerContext callerContext2 = C3483Ltn.A0G;
                c3483Ltn2.A09.EtX(c3483Ltn2.A0C);
                return Unit.INSTANCE;
            case 24:
                C4645MXt c4645MXt2 = (C4645MXt) obj;
                fumVar2 = (fum) A01(c4645MXt2, this);
                numValueOf = Integer.valueOf(c4645MXt2.A00);
                view = c4645MXt2.A01;
                if (view == null) {
                    csz.A0x("view");
                    throw 0S4.createAndThrow();
                }
                fumVar2.invoke(numValueOf, view);
                return Unit.INSTANCE;
            case 25:
                C4645MXt c4645MXt3 = (C4645MXt) obj;
                fumVar2 = (fum) A01(c4645MXt3, this);
                numValueOf = Integer.valueOf(c4645MXt3.A00);
                view = c4645MXt3.A01;
                if (view == null) {
                    csz.A0x("view");
                    throw 0S4.createAndThrow();
                }
                fumVar2.invoke(numValueOf, view);
                return Unit.INSTANCE;
            case 26:
                C4645MXt c4645MXt4 = (C4645MXt) obj;
                fumVar2 = (fum) A01(c4645MXt4, this);
                numValueOf = Integer.valueOf(c4645MXt4.A00);
                view = c4645MXt4.A01;
                if (view == null) {
                    csz.A0x("view");
                    throw 0S4.createAndThrow();
                }
                fumVar2.invoke(numValueOf, view);
                return Unit.INSTANCE;
            case 27:
                C5115MhF c5115MhF = (C5115MhF) obj;
                csz.A0q(c5115MhF, 0);
                C5115MhF.A00(c5115MhF);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA03 = c5115MhF.A03();
                AccessibilityNodeInfo.CollectionInfo collectionInfoObtain = AccessibilityNodeInfo.CollectionInfo.obtain(1, ((C3121Lnx) this.A00).A08.size(), false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                accessibilityNodeInfoCompatA03.A02.setCollectionInfo(collectionInfoObtain);
                return Unit.INSTANCE;
            case 28:
                3ji r9 = (3ji) obj;
                csz.A0q(r9, 0);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA00 = r9.A00();
                C3448LtE c3448LtE = (C3448LtE) this.A00;
                Rect rect = C3448LtE.A0A;
                accessibilityNodeInfoCompatA00.A0H(c3448LtE.A08);
                if (c3448LtE.A02 > 0) {
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA01 = r9.A00();
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfoObtain = AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, c3448LtE.A00, 1, false);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    accessibilityNodeInfoCompatA01.A02.setCollectionItemInfo(collectionItemInfoObtain);
                }
                return Unit.INSTANCE;
            case 29:
                C3470Lta c3470Lta = (C3470Lta) this.A00;
                String str6 = c3470Lta.A06;
                if (str6 != null && str6.length() != 0 && (r2 = c3470Lta.A09) != null) {
                    r2.invoke(str6, c3470Lta.A07, true, (Object) null, 1);
                }
                return Unit.INSTANCE;
            case 30:
                String str7 = ((C3470Lta) this.A00).A06;
                if (str7 != null && str7.length() != 0) {
                    B4G.A00(str7, "Overlay_Image_Invisible");
                }
                return Unit.INSTANCE;
            case 31:
                C3470Lta c3470Lta2 = (C3470Lta) this.A00;
                c3470Lta2.A08.invoke();
                String str8 = c3470Lta2.A06;
                if (str8 != null && str8.length() != 0) {
                    B4G.A01(str8, c3470Lta2.A0A);
                    B4G.A00(str8, "Overlay_Image_Clicked");
                }
                return Unit.INSTANCE;
            case 32:
                1RE r10 = (1RE) obj;
                csz.A0q(r10, 0);
                r10.A01 = true;
                C3668Lwo c3668Lwo = (C3668Lwo) this.A00;
                L7H.A03(r10, c3668Lwo, new Object[]{Float.valueOf(c3668Lwo.A00), c3668Lwo.A04, c3668Lwo.A05, c3668Lwo.A06, c3668Lwo.A02, null}, 69);
                L7H.A03(r10, c3668Lwo, new Object[]{c3668Lwo.A07, c3668Lwo.A03, Boolean.valueOf(c3668Lwo.A0B), Boolean.valueOf(c3668Lwo.A0A), false, null}, 70);
                return Unit.INSTANCE;
            case 33:
                function0 = ((C3589LvW) this.A00).A02.A06;
                function0.invoke();
                return Unit.INSTANCE;
            case 34:
                C5115MhF c5115MhF2 = (C5115MhF) obj;
                ANT.A1A(c5115MhF2);
                Fv8.A0B(c5115MhF2).A0O(((C2691Lh1) this.A00).A01.A05);
                return Unit.INSTANCE;
            case 35:
                function0 = ((C2691Lh1) this.A00).A01.A04;
                function0.invoke();
                return Unit.INSTANCE;
            case 36:
                return ((C3122Lny) this.A00).A01;
            case 37:
            case 57:
            case 69:
            case 109:
            case 111:
            case 113:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 38:
            case 39:
                function0 = ((C3154LoU) this.A00).A09;
                function0.invoke();
                return Unit.INSTANCE;
            case 40:
                Dhg.A1I(obj);
                return Unit.INSTANCE;
            case 41:
                function0 = ((C2954LlG) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 42:
                View view3 = (View) obj;
                BaseArenaMarketBottomSheetFragment baseArenaMarketBottomSheetFragment = (BaseArenaMarketBottomSheetFragment) A01(view3, this);
                C1747LDa c1747LDaA0l = AbstractC1601L6u.A0l(baseArenaMarketBottomSheetFragment);
                C5333Mmd c5333MmdA03 = C1747LDa.A03(c1747LDaA0l);
                EnumC4211MGe enumC4211MGe = EnumC4211MGe.A0Q;
                MHW mhwA02 = C1747LDa.A02(c5333MmdA03);
                String str9 = c1747LDaA0l.A0E;
                if (str9 != null) {
                    C1747LDa.A07(mhwA02, enumC4211MGe, c1747LDaA0l, c5333MmdA03, 0Rv.A00, str9, c5333MmdA03.A0B, 4NS.A0N());
                }
                NIU niuA14 = AbstractC1600L6t.A14(baseArenaMarketBottomSheetFragment, 71);
                T7o t7oA01 = ((UtS) 19I.A0F(((ArenaMarketBottomSheetFragment) baseArenaMarketBottomSheetFragment).A02)).A01(view3, 18m.A0H());
                ((XOG) t7oA01).A04.add(2132030256).setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC5434Mpp(niuA14, 0));
                t7oA01.A01();
                return Unit.INSTANCE;
            case 43:
                return Mm1.A00.A03((Context) this.A00, 001.A04(obj));
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                function2 = ((C3123Lnz) A01(obj, this)).A08;
                if (function2 != null) {
                    function2.invoke(obj);
                }
                return Unit.INSTANCE;
            case 45:
                c1747LDa = ((C2870Lju) this.A00).A00;
                z = true;
                c5080Mgd = c1747LDa.A03;
                if (c5080Mgd != null) {
                    c5080Mgd.A01(z);
                }
                return Unit.INSTANCE;
            case 46:
                c1747LDa = ((C2870Lju) this.A00).A00;
                z = false;
                c5080Mgd = c1747LDa.A03;
                if (c5080Mgd != null) {
                    c5080Mgd.A01(z);
                }
                return Unit.INSTANCE;
            case 47:
                return Fv4.A0o((2Gk) this.A00, 001.A00(obj), 2132019157);
            case 48:
                ((C3189Lp3) this.A00).A0I.invoke(MCT.valueOf(ANR.A0u(obj)));
                return Unit.INSTANCE;
            case 49:
                function0 = ((C3014LmE) this.A00).A05;
                function0.invoke();
                return Unit.INSTANCE;
            case 50:
                function0 = ((C3535Lue) this.A00).A01;
                function0.invoke();
                return Unit.INSTANCE;
            case 51:
                function0 = ((C3626Lw8) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 52:
                ((WYh) this.A00).A01.invoke(Fv3.A0L(obj).A00());
                return Unit.INSTANCE;
            case 53:
                function0 = ((C2871Ljv) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 54:
                function0 = ((C3474Lte) this.A00).A09;
                function0.invoke();
                return Unit.INSTANCE;
            case 55:
                C5115MhF c5115MhF3 = (C5115MhF) obj;
                csz.A0q(c5115MhF3, 0);
                C5115MhF.A00(c5115MhF3);
                c5115MhF3.A03().A02.setHintText((CharSequence) this.A00);
                c5115MhF3.A03().A02.setShowingHintText(false);
                return Unit.INSTANCE;
            case 56:
                Fv3.A1Y(A01(obj, this), obj);
                return Unit.INSTANCE;
            case 58:
                1RE r11 = AbstractC1601L6u.A0j(obj);
                C3678Lwy c3678Lwy = (C3678Lwy) this.A00;
                r11.A00(c3678Lwy.A01, ImageView.ScaleType.CENTER_CROP, NKT.A00);
                L7H.A03(r11, c3678Lwy, new Object[]{c3678Lwy.A00}, 72);
                return Unit.INSTANCE;
            case 59:
                Object objA0u = Fv3.A0u(((C3645LwR) this.A00).A00);
                if (objA0u == null) {
                    throw 001.A0P();
                }
                ((cPm) objA0u).resume();
                return Unit.INSTANCE;
            case 60:
                Object objA0u2 = Fv3.A0u(((C3645LwR) this.A00).A00);
                if (objA0u2 == null) {
                    throw 001.A0P();
                }
                ((cPm) objA0u2).pause();
                return Unit.INSTANCE;
            case 61:
                ((2Vu) A01(obj, this)).A03(obj);
                return Unit.INSTANCE;
            case 62:
                ANR.A1M(((Ftq) this.A00).getValue(), obj);
                return Unit.INSTANCE;
            case 63:
                function2 = (Function1) ((Ftq) this.A00).getValue();
                if (function2 != null) {
                    function2.invoke(obj);
                }
                return Unit.INSTANCE;
            case 64:
                csz.A0n(obj);
                function2 = (Function1) ((Ftq) this.A00).getValue();
                if (function2 != null) {
                    function2.invoke(obj);
                }
                return Unit.INSTANCE;
            case 65:
                csz.A0n(obj);
                function2 = (Function1) ((Ftq) this.A00).getValue();
                if (function2 != null) {
                    function2.invoke(obj);
                }
                return Unit.INSTANCE;
            case 66:
                E7B e7b = (E7B) obj;
                function1 = (Function1) A01(e7b, this);
                obj3 = e7b.A09;
                function1.invoke(obj3);
                return Unit.INSTANCE;
            case 67:
                LDD ldd = ((C3226Lpe) this.A00).A00;
                Yoq yoq = ldd.A09;
                if (!((C4827McJ) yoq.getValue()).A08) {
                    C5328MmY c5328MmY = ldd.A04;
                    Fuk fuk = ldd.A0B;
                    String str10 = ((C4827McJ) fuk.getValue()).A04;
                    String str11 = ((C4827McJ) fuk.getValue()).A05;
                    AoM aoMA00 = AoL.A00(c5328MmY.A01);
                    aoMA00.A07("102");
                    C5328MmY.A06(c5328MmY, aoMA00, "image_viewer_regenerate", str10);
                    if (str11 != null) {
                        aoMA00.A09("template_id", str11);
                    }
                    aoMA00.A03();
                    do {
                        value3 = yoq.getValue();
                        c4827McJ = (C4827McJ) value3;
                    } while (!yoq.AYl(value3, C4827McJ.A00(c4827McJ.A02, c4827McJ.A01, c4827McJ.A03, c4827McJ.A04, c4827McJ.A05, c4827McJ.A06, c4827McJ.A00, true, c4827McJ.A07)));
                    Yoq yoq2 = ldd.A08;
                    do {
                        value4 = yoq2.getValue();
                        c4775MbS = (C4775MbS) value4;
                    } while (!yoq2.AYl(value4, C4775MbS.A00(c4775MbS.A00, c4775MbS.A01)));
                    Object objA13 = QJb.A13(((C4827McJ) fuk.getValue()).A06, ((C4827McJ) fuk.getValue()).A00);
                    if (objA13 == null) {
                        objA13 = ldd.A02.A00;
                    }
                    NIA.A02(objA13, ldd, ldd.A00, 18);
                }
                return Unit.INSTANCE;
            case 68:
                LDD ldd2 = ((C3226Lpe) this.A00).A00;
                C5328MmY c5328MmY2 = ldd2.A04;
                Fuk fuk2 = ldd2.A0B;
                String str12 = ((C4827McJ) fuk2.getValue()).A04;
                String str13 = ((C4827McJ) fuk2.getValue()).A05;
                AoM aoMA05 = AoL.A05(c5328MmY2.A01, true);
                aoMA05.A07("102");
                C5328MmY.A06(c5328MmY2, aoMA05, "image", str12);
                if (str13 != null) {
                    aoMA05.A09("template_id", str13);
                }
                aoMA05.A03();
                return Unit.INSTANCE;
            case 70:
                List list2 = (List) obj;
                return AbstractC5272Mky.A02(list2, (List) A01(list2, this));
            case 71:
                List list3 = (List) obj;
                Set set = (Set) A01(list3, this);
                ArrayList arrayListA0z3 = 001.A0z();
                for (Object obj5 : list3) {
                    if (set.contains(((MO9) obj5).A01.A01)) {
                        arrayListA0z3.add(obj5);
                    }
                }
                return arrayListA0z3;
            case 72:
                List list4 = (List) obj;
                C2958LlK c2958LlK = (C2958LlK) A01(list4, this);
                return QJb.A1D(c2958LlK.A02, 3Bc.A0E(AbstractC5272Mky.A01(list4, c2958LlK.A02)));
            case 73:
                String strA0u = ANR.A0u(obj);
                M8B m8b = (M8B) this.A00;
                if (((C1739LCk) m8b.A02.getValue()).A01.A09(strA0u) != null) {
                    C4004M8b.A01(m8b);
                }
                return Unit.INSTANCE;
            case 74:
                NTQ ntq2 = C4004M8b.A01((Fragment) this.A00).A00;
                if (ntq2 != null) {
                    ntq2.Dij();
                }
                return Unit.INSTANCE;
            case 75:
                String str14 = (String) obj;
                csz.A0q(str14, 0);
                M88 m88 = (M88) this.A00;
                MQG mqgA09 = ((C1737LCi) m88.A02.getValue()).A01.A09(str14);
                if (mqgA09 != null && (ntq = C4004M8b.A01(m88).A00) != null) {
                    ntq.Dig(mqgA09, false);
                }
                return Unit.INSTANCE;
            case 76:
                Dhg.A1I(obj);
                return Integer.valueOf(((C3156LoW) this.A00).A01);
            case 77:
                C3156LoW c3156LoW = (C3156LoW) this.A00;
                c3156LoW.A04.A01(c3156LoW.A05);
                return Unit.INSTANCE;
            case 78:
                C2876Lk0 c2876Lk0 = (C2876Lk0) this.A00;
                c2876Lk0.A03.invoke(c2876Lk0.A01, 001.A0L());
                Long.parseLong(c2876Lk0.A01.A07);
                return Unit.INSTANCE;
            case 79:
                Long.parseLong(((C2876Lk0) this.A00).A01.A07);
                return Unit.INSTANCE;
            case 80:
                return Unit.INSTANCE;
            case 81:
                MOY moy = (MOY) obj;
                csz.A0n(moy);
                int i5 = moy.A00;
                if (i5 != -1) {
                    Fv3.A1Z(((C3109Lnl) this.A00).A05, i5);
                }
                return Unit.INSTANCE;
            case 82:
                ((C3109Lnl) this.A00).A06.invoke((Object) null);
                return Unit.INSTANCE;
            case 83:
                Dhg.A1I(obj);
                return Integer.valueOf(((C3184Loy) this.A00).A04);
            case 84:
                csz.A0q(obj, 0);
                ((C3184Loy) this.A00).A0E.invoke(obj, false);
                return Unit.INSTANCE;
            case 85:
                C2792Lie c2792Lie = (C2792Lie) this.A00;
                function1 = c2792Lie.A01;
                obj3 = c2792Lie.A00;
                function1.invoke(obj3);
                return Unit.INSTANCE;
            case 86:
                ((C3174Loo) this.A00).A08.A00(ANR.A0u(obj));
                return Unit.INSTANCE;
            case 87:
                ((C3174Loo) this.A00).A04.A01(null);
                return Unit.INSTANCE;
            case 88:
                A05(obj, this);
                return Unit.INSTANCE;
            case 89:
            case 90:
                M4P m4p = (M4P) obj;
                csz.A0q(m4p, 0);
                ((C3174Loo) this.A00).A0D.invoke(((MYH) m4p).A00, false, m4p.A01);
                return Unit.INSTANCE;
            case 91:
                M4N m4n = (M4N) obj;
                csz.A0q(m4n, 0);
                ((C3174Loo) this.A00).A0E.invoke(m4n.A04, false, m4n.A00);
                return Unit.INSTANCE;
            case 92:
                MYH myh = (MYH) obj;
                function1 = ((C3174Loo) A01(myh, this)).A0B;
                obj3 = myh.A00;
                function1.invoke(obj3);
                return Unit.INSTANCE;
            case 93:
                A05(obj, this);
                return Unit.INSTANCE;
            case 94:
                A05(obj, this);
                return Unit.INSTANCE;
            case 95:
                int iA01 = 001.A00(obj);
                C1739LCk c1739LCk = ((C3174Loo) this.A00).A07;
                if (iA01 >= 0) {
                    Yoq yoq3 = c1739LCk.A04;
                    do {
                        value2 = yoq3.getValue();
                    } while (!yoq3.AYl(value2, C5153Mhs.A00((C5153Mhs) value2, null, 0, iA01, 0, 0, 495, false)));
                }
                return Unit.INSTANCE;
            case 96:
                C4799Mbq c4799Mbq = (C4799Mbq) obj;
                csz.A0q(c4799Mbq, 0);
                C1739LCk c1739LCk2 = ((C3174Loo) this.A00).A07;
                if (c4799Mbq.A03 && (str3 = c4799Mbq.A01) != null && str3.length() != 0) {
                    C1739LCk.A00(c1739LCk2, c4799Mbq.A02, str3, false);
                }
                return Unit.INSTANCE;
            case 97:
                C1737LCi.A00(((C3018LmI) this.A00).A03);
                return Unit.INSTANCE;
            case 98:
                MYH myh2 = (MYH) obj;
                function1 = ((C3018LmI) A01(myh2, this)).A05;
                obj3 = myh2.A00;
                function1.invoke(obj3);
                return Unit.INSTANCE;
            case 99:
                C4799Mbq c4799Mbq2 = (C4799Mbq) obj;
                C1737LCi c1737LCi = ((C3018LmI) A01(c4799Mbq2, this)).A03;
                if (c4799Mbq2.A03 && (str2 = c4799Mbq2.A01) != null && str2.length() != 0) {
                    1G9.A07(new C6441NGm(c1737LCi, c4799Mbq2.A02, str2, null, 2), ViewModelKt.getViewModelScope(c1737LCi));
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                C1737LCi c1737LCi2 = ((C3018LmI) A01(obj, this)).A03;
                Set set2 = c1737LCi2.A03;
                set2.add(obj);
                if (set2.size() >= 10) {
                    C1737LCi.A00(c1737LCi2);
                }
                return Unit.INSTANCE;
            case 101:
                Dhg.A1I(obj);
                return Integer.valueOf(((C3175Lop) this.A00).A03);
            case 102:
                ((C3175Lop) this.A00).A05.A01(null);
                return Unit.INSTANCE;
            case 103:
                ((2np) this.A00).A01();
                return Unit.INSTANCE;
            case 104:
                C2700LhA c2700LhA = (C2700LhA) this.A00;
                function1 = c2700LhA.A01;
                obj3 = c2700LhA.A00;
                function1.invoke(obj3);
                return Unit.INSTANCE;
            case 105:
                String.valueOf(((C3019LmJ) this.A00).A03.A01);
                return Unit.INSTANCE;
            case 106:
                C3020LmK c3020LmK = (C3020LmK) this.A00;
                C4731Maj c4731Maj = c3020LmK.A01;
                String.valueOf(c3020LmK.A02.A01);
                String str15 = c3020LmK.A03;
                0K2 r12 = c4731Maj.A00.A5Z(18j.A00(2503));
                if (r12.isSampled()) {
                    Fv3.A1J(C4731Maj.A00(str15), r12);
                    r12.A7P("is_bloks", 001.A0L());
                    r12.EAs();
                }
                return Unit.INSTANCE;
            case 107:
                C3020LmK c3020LmK2 = (C3020LmK) this.A00;
                c3020LmK2.A04.invoke(Integer.valueOf(c3020LmK2.A00), c3020LmK2.A02);
                C4731Maj c4731Maj2 = c3020LmK2.A01;
                String strValueOf = String.valueOf(c3020LmK2.A02.A01);
                String str16 = c3020LmK2.A03;
                0K2 r13 = c4731Maj2.A00.A5Z(18j.A00(2502));
                if (r13.isSampled()) {
                    r13.A9w("extra_section_name", strValueOf);
                    Fv3.A1J(C4731Maj.A00(str16), r13);
                    r13.A7P("is_bloks", false);
                    r13.EAs();
                }
                return Unit.INSTANCE;
            case 108:
                ((C2701LhB) this.A00).A01.invoke((Object) null);
                return Unit.INSTANCE;
            case 110:
                return Fv3.A0t(QJX.A19((CharSequence) this.A00));
            case 112:
                ?? r16 = (String) obj;
                csz.A0q((Object) r16, 0);
                C4705MaH c4705MaH = ((LCC) this.A00).A06;
                if (c4705MaH != null) {
                    LDK ldkA0c = AbstractC1601L6u.A0c(c4705MaH.A00);
                    N1O n1o = ((Lc4) ldkA0c.A0D.getValue()).A04;
                    if (r16.equals(n1o != null ? n1o.A00 : null)) {
                        C5313MmG.A04(ldkA0c.A02, (C5313MmG) 19I.A0F(ldkA0c.A06), Long.valueOf(C5313MmG.A01(LDK.A00(ldkA0c).A0I)), Long.valueOf(C5313MmG.A00(String.valueOf(ldkA0c.A07.A01))), "voice_screen_image_xma_rendered", LDK.A00(ldkA0c).A0H, ((AiBotImmersiveRepository) 19I.A0F(ldkA0c.A05)).A05, C5313MmG.A03(true, LDK.A00(ldkA0c).A0e, LDK.A00(ldkA0c).A00()), 4NS.A0N(), 0);
                    }
                }
                return Unit.INSTANCE;
            case 114:
                M41.A01((M41) this.A00).A00(null);
                return Unit.INSTANCE;
            case 115:
                C2793Lif c2793Lif = (C2793Lif) A01(obj, this);
                C4855Mcm c4855Mcm = (C4855Mcm) QJb.A0x(c2793Lif.A02);
                InterfaceC6707NSb interfaceC6707NSb = c2793Lif.A00;
                csz.A0n(interfaceC6707NSb);
                return new C3569LvC(null, interfaceC6707NSb, null, null, null, C6407NEf.A02(interfaceC6707NSb), ANQ.A00(39), c4855Mcm, null, Fv8.A17(), MGN.A03, null);
            case 116:
                C3654Lwa c3654Lwa = (C3654Lwa) this.A00;
                M4T m4t = c3654Lwa.A01;
                Fuk fuk3 = c3654Lwa.A02;
                Fuk fuk4 = c3654Lwa.A03;
                csz.A0n(fuk3);
                csz.A0o(fuk4);
                5Jf r17 = m4t.A00;
                if (r17 != null) {
                    r17.AUe((CancellationException) null);
                }
                m4t.A00 = null;
                m4t.A00 = 1G9.A05(new NIC(fuk4, fuk3, m4t, null, 46), LifecycleOwnerKt.getLifecycleScope(m4t));
                return Unit.INSTANCE;
            case 117:
                M4T m4t2 = ((C3654Lwa) this.A00).A01;
                m4t2.A00 = AbstractC1602L6v.A18(m4t2.A00);
                return Unit.INSTANCE;
            case 118:
                C3450LtG c3450LtG = (C3450LtG) this.A00;
                float[] fArr = C3450LtG.A0M;
                function1 = c3450LtG.A09;
                obj3 = c3450LtG.A07;
                function1.invoke(obj3);
                return Unit.INSTANCE;
            case 119:
                C2877Lk1 c2877Lk1 = (C2877Lk1) this.A00;
                String str17 = c2877Lk1.A01;
                if (str17 != null && (fumVar = c2877Lk1.A02) != null) {
                    fumVar.invoke(str17, (Object) null);
                }
                return Unit.INSTANCE;
            case 120:
                return ((JSONArray) this.A00).optJSONObject(001.A00(obj));
            case 121:
                C4023M8u c4023M8u = (C4023M8u) this.A00;
                C4791Mbi c4791Mbi = c4023M8u.A01.A01;
                InterfaceC6707NSb interfaceC6707NSb2 = ((MmD) c4023M8u).A01;
                InterfaceC6685NRf interfaceC6685NRf = c4791Mbi.A00;
                Iterator itA0i = Fv9.A0i(Hq8.class, c4791Mbi.A03);
                do {
                    hq8 = null;
                    if (itA0i.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                        r0 = Fv3.A15(entryA1A);
                        value = entryA1A.getValue();
                    }
                    C6403NEb c6403NEb = c4791Mbi.A01;
                    C5309Mm7 c5309Mm7 = c4791Mbi.A03;
                    Function0 function5 = c4791Mbi.A02;
                    fum fumVar4 = c4023M8u.A01.A02;
                    boolean z6 = c4023M8u.A04;
                    C4812Mc4 c4812Mc4 = c4023M8u.A02;
                    C5124MhO c5124MhO = c4023M8u.A03;
                    csz.A0l(c4812Mc4);
                    csz.A0m(c5124MhO);
                    C3126Lo2 c3126Lo2 = new C3126Lo2();
                    c3126Lo2.A00 = interfaceC6707NSb2;
                    c3126Lo2.A02 = interfaceC6685NRf;
                    c3126Lo2.A01 = hq8;
                    c3126Lo2.A08 = c5309Mm7;
                    c3126Lo2.A04 = c6403NEb;
                    c3126Lo2.A06 = function5;
                    c3126Lo2.A07 = fumVar4;
                    c3126Lo2.A09 = z6;
                    c3126Lo2.A03 = c4812Mc4;
                    c3126Lo2.A05 = c5124MhO;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3126Lo2;
                } while (!Fv4.A1b(Hq8.class, r0));
                hq8 = (Hq8) (value instanceof Hq8 ? value : null);
                C6403NEb c6403NEb2 = c4791Mbi.A01;
                C5309Mm7 c5309Mm8 = c4791Mbi.A03;
                Function0 function6 = c4791Mbi.A02;
                fum fumVar5 = c4023M8u.A01.A02;
                boolean z7 = c4023M8u.A04;
                C4812Mc4 c4812Mc5 = c4023M8u.A02;
                C5124MhO c5124MhO2 = c4023M8u.A03;
                csz.A0l(c4812Mc5);
                csz.A0m(c5124MhO2);
                C3126Lo2 c3126Lo3 = new C3126Lo2();
                c3126Lo3.A00 = interfaceC6707NSb2;
                c3126Lo3.A02 = interfaceC6685NRf;
                c3126Lo3.A01 = hq8;
                c3126Lo3.A08 = c5309Mm8;
                c3126Lo3.A04 = c6403NEb2;
                c3126Lo3.A06 = function6;
                c3126Lo3.A07 = fumVar5;
                c3126Lo3.A09 = z7;
                c3126Lo3.A03 = c4812Mc5;
                c3126Lo3.A05 = c5124MhO2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3126Lo3;
            case 122:
                Fxr fxr = ((C3126Lo2) this.A00).A01;
                if (fxr != null) {
                    fxr.A00(1, 58, (String) null);
                }
                return Unit.INSTANCE;
            case 123:
                Fxr fxr2 = ((C3126Lo2) this.A00).A01;
                if (fxr2 != null) {
                    fxr2.A00(1, 57, (String) null);
                }
                return Unit.INSTANCE;
            case 124:
                C3126Lo2 c3126Lo4 = (C3126Lo2) this.A00;
                C6403NEb c6403NEb3 = c3126Lo4.A04;
                if (c6403NEb3 != null && (str = c6403NEb3.A0M) != null && str.length() > 0) {
                    Iterator itA0i2 = Fv9.A0i(InterfaceC7012Nbh.class, c3126Lo4.A08);
                    while (itA0i2.hasNext() && !Fv9.A1X(InterfaceC7012Nbh.class, itA0i2)) {
                    }
                }
                return Unit.INSTANCE;
            case 125:
                function0 = ((C2961LlN) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 126:
                obj2 = ((04J) obj).value;
                boolean z8 = obj2 instanceof 04K;
                boolean z9 = !z8;
                nt7 = (NT7) this.A00;
                if (z9) {
                    if (z8 || obj2 == null) {
                        throw 001.A0P();
                    }
                    nt7.onSuccess(obj2);
                } else {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 127:
                obj2 = ((04J) obj).value;
                boolean z10 = obj2 instanceof 04K;
                boolean z11 = !z10;
                nt7 = (NT7) this.A00;
                if (z11) {
                    if (nt7 != null) {
                        if (z10 || obj2 == null) {
                            throw 001.A0P();
                        }
                        nt7.onSuccess(obj2);
                    }
                } else if (nt7 != null) {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 128:
                obj2 = ((04J) obj).value;
                boolean z12 = obj2 instanceof 04K;
                boolean z13 = !z12;
                nt7 = (NT7) this.A00;
                if (z13) {
                    if (z12 || obj2 == null) {
                        throw 001.A0P();
                    }
                    nt7.onSuccess(obj2);
                } else {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 129:
                obj2 = ((04J) obj).value;
                boolean z14 = obj2 instanceof 04K;
                boolean z15 = !z14;
                nt7 = (NT7) this.A00;
                if (z15) {
                    if (nt7 != null) {
                        if (z14 || obj2 == null) {
                            throw 001.A0P();
                        }
                        nt7.onSuccess(obj2);
                    }
                } else if (nt7 != null) {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 130:
                obj2 = ((04J) obj).value;
                boolean z16 = obj2 instanceof 04K;
                boolean z17 = !z16;
                nt7 = (NT7) this.A00;
                if (z17) {
                    if (z16 || obj2 == null) {
                        throw 001.A0P();
                    }
                    nt7.onSuccess(obj2);
                } else {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 131:
                obj2 = ((04J) obj).value;
                boolean z18 = obj2 instanceof 04K;
                boolean z19 = !z18;
                nt7 = (NT7) this.A00;
                if (z19) {
                    if (nt7 != null) {
                        if (z18 || obj2 == null) {
                            throw 001.A0P();
                        }
                        nt7.onSuccess(obj2);
                    }
                } else if (nt7 != null) {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 132:
                obj2 = ((04J) obj).value;
                boolean z20 = obj2 instanceof 04K;
                boolean z21 = !z20;
                nt7 = (NT7) this.A00;
                if (z21) {
                    if (z20 || obj2 == null) {
                        throw 001.A0P();
                    }
                    nt7.onSuccess(obj2);
                } else {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 133:
                obj2 = ((04J) obj).value;
                boolean z22 = obj2 instanceof 04K;
                boolean z23 = !z22;
                nt7 = (NT7) this.A00;
                if (z23) {
                    if (nt7 != null) {
                        if (z22 || obj2 == null) {
                            throw 001.A0P();
                        }
                        nt7.onSuccess(obj2);
                    }
                } else if (nt7 != null) {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 134:
                obj2 = ((04J) obj).value;
                boolean z24 = obj2 instanceof 04K;
                boolean z25 = !z24;
                nt7 = (NT7) this.A00;
                if (z25) {
                    if (z24 || obj2 == null) {
                        throw 001.A0P();
                    }
                    nt7.onSuccess(obj2);
                } else {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 135:
                obj2 = ((04J) obj).value;
                boolean z26 = obj2 instanceof 04K;
                boolean z27 = !z26;
                nt7 = (NT7) this.A00;
                if (z27) {
                    if (nt7 != null) {
                        if (z26 || obj2 == null) {
                            throw 001.A0P();
                        }
                        nt7.onSuccess(obj2);
                    }
                } else if (nt7 != null) {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 136:
                obj2 = ((04J) obj).value;
                boolean z28 = obj2 instanceof 04K;
                boolean z29 = !z28;
                nt7 = (NT7) this.A00;
                if (z29) {
                    if (z28 || obj2 == null) {
                        throw 001.A0P();
                    }
                    nt7.onSuccess(obj2);
                } else {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 137:
                obj2 = ((04J) obj).value;
                boolean z30 = obj2 instanceof 04K;
                boolean z31 = !z30;
                nt7 = (NT7) this.A00;
                if (z31) {
                    if (z30 || obj2 == null) {
                        throw 001.A0P();
                    }
                    nt7.onSuccess(obj2);
                } else {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 138:
                obj2 = ((04J) obj).value;
                boolean z32 = obj2 instanceof 04K;
                boolean z33 = !z32;
                nt7 = (NT7) this.A00;
                if (z33) {
                    if (nt7 != null) {
                        if (z32 || obj2 == null) {
                            throw 001.A0P();
                        }
                        nt7.onSuccess(obj2);
                    }
                } else if (nt7 != null) {
                    nt7.Edf(04J.A00(obj2));
                }
                return Unit.INSTANCE;
            case 139:
                List list5 = (List) obj;
                M8L m8l = (M8L) A01(list5, this);
                if (18m.A05(m8l.A06) != 1) {
                    m8l.A02 = list5;
                    M8L.A03(m8l);
                } else if (!list5.isEmpty()) {
                    M8L.A04(m8l, list5);
                }
                return Unit.INSTANCE;
            case 140:
                AbstractC1734LCd abstractC1734LCd = (AbstractC1734LCd) this.A00;
                if (abstractC1734LCd.isAdded()) {
                    abstractC1734LCd.A0A(abstractC1734LCd.A0C());
                }
                return Unit.INSTANCE;
            case 141:
                ((C3127Lo3) A01(obj, this)).A08.invoke(obj);
                return Unit.INSTANCE;
            case 142:
                ANR.A1M(A01(obj, this), obj);
                MJR.A00 = null;
                return Unit.INSTANCE;
            case 143:
                ANR.A1M(A01(obj, this), obj);
                MJR.A00 = null;
                return Unit.INSTANCE;
            case 144:
                InterfaceC6716NSk interfaceC6716NSk = (InterfaceC6716NSk) obj;
                C6085N1j c6085N1j = (C6085N1j) ((NTZ) C3967M6l.A01((Fragment) A01(interfaceC6716NSk, this)).A0A.getValue());
                C6085N1j.A00(c6085N1j).put("current_screen", "results");
                C6085N1j.A02(c6085N1j, "nav_button_tap");
                interfaceC6716NSk.ErJ();
                return Unit.INSTANCE;
            case 145:
                Object obj6 = ((04J) obj).value;
                boolean z34 = obj6 instanceof 04K;
                boolean z35 = !z34;
                N5A n5a = (N5A) this.A00;
                if (!z35) {
                    n5a.Edf(04J.A00(obj6));
                } else {
                    if (z34 || obj6 == null) {
                        throw 001.A0P();
                    }
                    n5a.A00((MPP) obj6);
                }
                return Unit.INSTANCE;
            case 146:
                Object obj7 = ((04J) obj).value;
                boolean z36 = obj7 instanceof 04K;
                boolean z37 = !z36;
                N52 n52 = (N52) this.A00;
                if (z37) {
                    if (z36 || obj7 == null) {
                        throw 001.A0P();
                    }
                    ANR.A1M(n52.A00, obj7);
                }
                return Unit.INSTANCE;
            case 147:
                C5314MmH c5314MmH = (C5314MmH) obj;
                C5314MmH.A03(c5314MmH, A01(c5314MmH, this));
                return Unit.INSTANCE;
            case 148:
                C5314MmH c5314MmH2 = (C5314MmH) obj;
                C5314MmH.A04(c5314MmH2, A01(c5314MmH2, this));
                return Unit.INSTANCE;
            case 149:
                C5314MmH c5314MmH3 = (C5314MmH) obj;
                C5314MmH.A01(c5314MmH3, A01(c5314MmH3, this));
                return Unit.INSTANCE;
            case 150:
                C5314MmH c5314MmH4 = (C5314MmH) obj;
                C5314MmH.A02(c5314MmH4, A01(c5314MmH4, this));
                return Unit.INSTANCE;
            case 151:
                C5314MmH c5314MmH5 = (C5314MmH) obj;
                C5314MmH.A03(c5314MmH5, A01(c5314MmH5, this));
                return Unit.INSTANCE;
            case 152:
                C5314MmH c5314MmH6 = (C5314MmH) obj;
                C5314MmH.A04(c5314MmH6, A01(c5314MmH6, this));
                return Unit.INSTANCE;
            case 153:
                C5314MmH c5314MmH7 = (C5314MmH) obj;
                c5314MmH7.A03 = ((Context) A01(c5314MmH7, this)).getString(2132029705);
                c5314MmH7.A00 = EnumC4097MBr.PositiveFeedback;
                return Unit.INSTANCE;
            case 154:
                InterfaceC6716NSk interfaceC6716NSk2 = (InterfaceC6716NSk) obj;
                if (!((AbstractC1735LCe) A01(interfaceC6716NSk2, this)).A0I()) {
                    interfaceC6716NSk2.ErJ();
                }
                return Unit.INSTANCE;
            case 155:
                C4022M8t c4022M8t = (C4022M8t) this.A00;
                c4022M8t.A0M();
                C1746LCy c1746LCy = c4022M8t.A0A;
                if (c1746LCy == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                c1746LCy.A0G();
                return Unit.INSTANCE;
            case 156:
                AbstractC4273MIw abstractC4273MIw = (AbstractC4273MIw) obj;
                csz.A0q(abstractC4273MIw, 0);
                C4022M8t c4022M8t2 = (C4022M8t) this.A00;
                C1746LCy c1746LCy2 = c4022M8t2.A0A;
                if (c1746LCy2 == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                MBY mby = c1746LCy2.A08.A00;
                zA00 = false;
                if (mby == MBY.NOT_CREATED) {
                    zA00 = true;
                    C4022M8t.A08(c4022M8t2, abstractC4273MIw, false, false);
                }
                return Boolean.valueOf(zA00);
            case 157:
                NRK nrk = (NRK) obj;
                C1746LCy c1746LCy3 = ((C4022M8t) A01(nrk, this)).A0A;
                if (c1746LCy3 == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                c1746LCy3.A0F(nrk, true);
                return Unit.INSTANCE;
            case 158:
                L82.A04((MmD) this.A00, 135);
                return Unit.INSTANCE;
            case 159:
                C4022M8t c4022M8t3 = (C4022M8t) this.A00;
                boolean z38 = c4022M8t3.A0V;
                InterfaceC6707NSb interfaceC6707NSb3 = ((MmD) c4022M8t3).A01;
                LDZ ldz = c4022M8t3.A0H;
                if (!z38) {
                    if (ldz != null) {
                        return new C3292Lqi(interfaceC6707NSb3, c4022M8t3.A05, ldz);
                    }
                    csz.A0x("nuxViewModel");
                    throw 0S4.createAndThrow();
                }
                if (ldz == null) {
                    csz.A0x("nuxViewModel");
                    throw 0S4.createAndThrow();
                }
                7HQ r18 = c4022M8t3.A05;
                csz.A0f(r18);
                C2824LjA c2824LjA = new C2824LjA();
                c2824LjA.A00 = interfaceC6707NSb3;
                c2824LjA.A02 = ldz;
                c2824LjA.A01 = r18;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2824LjA;
            case 160:
                function0 = ((C2703LhD) this.A00).A01;
                function0.invoke();
                return Unit.INSTANCE;
            case 161:
                ((C3580LvN) A01(obj, this)).A0B.invoke(obj);
                return Unit.INSTANCE;
            case 162:
                ANR.A1M(A01(obj, this), obj);
                return Unit.INSTANCE;
            case 163:
                ANR.A1M(A01(obj, this), obj);
                return Unit.INSTANCE;
            case 164:
                ANR.A1M(A01(obj, this), obj);
                return Unit.INSTANCE;
            case 165:
                ANR.A1M(A01(obj, this), obj);
                return Unit.INSTANCE;
            case 166:
                ANR.A1M(A01(obj, this), obj);
                return Unit.INSTANCE;
            case 167:
                ((C3283LqZ) this.A00).A01.A06(C6092N1q.A00);
                return Unit.INSTANCE;
            case 168:
                CanvasCreationViewModel canvasCreationViewModel = ((C3283LqZ) A01(obj, this)).A01;
                canvasCreationViewModel.A02.EC3(canvasCreationViewModel.A00.getString(2132029182));
                NIA.A02(obj, canvasCreationViewModel, ViewModelKt.getViewModelScope(canvasCreationViewModel), 38);
                canvasCreationViewModel.A0D.invoke(obj);
                return Unit.INSTANCE;
            case 169:
                C4840McX c4840McX = (C4840McX) obj;
                CanvasCreationViewModel canvasCreationViewModel2 = ((C3283LqZ) A01(c4840McX, this)).A01;
                NTZ ntz = canvasCreationViewModel2.A02;
                Application application = canvasCreationViewModel2.A00;
                ntz.EC3(application.getString(2132029737));
                String str18 = c4840McX.A04;
                String strA0o = AbstractC1603L6w.A0o(str18, str18);
                MgP.A00.A00(application, c4840McX.A02, strA0o, c4840McX.A0C, 0SF.A0b("Imagine_", strA0o));
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612L7f(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }
}
