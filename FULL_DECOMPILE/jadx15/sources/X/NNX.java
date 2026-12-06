package X;

import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.bottomsheet.FDSBottomSheet;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNX extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNX(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(1);
        this.$t = i;
        this.A05 = obj4;
        this.A04 = obj3;
        this.A01 = obj2;
        this.A02 = obj5;
        this.A00 = obj;
        this.A03 = obj6;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x05b1  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        5Yu r1;
        GalleryMediaItem galleryMediaItemA05;
        fum fumVar;
        Integer numValueOf;
        Object objValueOf;
        2Vu r2;
        int i;
        C6608NOf c6608NOfA01;
        1PS r5;
        20q r3;
        View viewCJm;
        Lc3 lc3;
        Wpn wpn;
        XcC xcC;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        switch (this.$t) {
            case 0:
                float fA02 = 18k.A02(obj);
                2np r7 = (2np) this.A01;
                long jA04 = 001.A04(Fv3.A0u(r7));
                if (jA04 > 0) {
                    long j = (long) (jA04 * fA02);
                    XcC xcC2 = (XcC) this.A02;
                    long j2 = j;
                    synchronized (xcC2.A05) {
                        if (!xcC2.A08 && (mediaPlayer2 = xcC2.A06) != null) {
                            if (j < 0) {
                                j2 = 0;
                            }
                            try {
                                mediaPlayer2.seekTo((int) j2);
                                break;
                            } catch (IllegalStateException unused) {
                            }
                        }
                    }
                    ((2Vu) this.A00).A02(Long.valueOf(j));
                    Fv4.A1G((1PX) this.A03, fA02);
                }
                2Vu r6 = (2Vu) this.A04;
                Object value = r6.getValue();
                2np r8 = (2np) this.A05;
                if (Fv7.A1a(r8) && ((value == (wpn = Wpn.A06) || value == Wpn.A05) && (mediaPlayer = (xcC = (XcC) this.A02).A06) != null)) {
                    2Vu r4 = (2Vu) this.A00;
                    1PX r0 = (1PX) this.A03;
                    try {
                        mediaPlayer.start();
                        r6.A02(wpn);
                        WYy.A05(xcC, r0, r7, r4);
                        break;
                    } catch (IllegalStateException unused2) {
                    }
                }
                r8.A02();
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                65P r9 = (65P) obj;
                2JS r15 = Fv3.A0r(r9, 0);
                1Rt r10 = 20Y.A0R(2Jv.A07(Fv3.A0U(1Rt.A02), (CharSequence) this.A00), "autofill-virtual-card-soft-keyboard-pill");
                C3597Lve c3597Lve = (C3597Lve) this.A05;
                1Rt r11 = C6610NOh.A00(r10, c3597Lve, 64);
                WsZ wsZ = (WsZ) this.A02;
                2Qp r12 = (2Qp) this.A01;
                CharSequence charSequence = (CharSequence) this.A04;
                CharSequence charSequence2 = (CharSequence) this.A03;
                ArrayList arrayListA0z = 001.A0z();
                1Nm r13 = C3597Lve.A03(c3597Lve, r12, r9, wsZ);
                if (r13 != null) {
                    arrayListA0z.add(r13);
                }
                arrayListA0z.add(C3597Lve.A04(c3597Lve, r9, charSequence, charSequence2));
                return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C3069Ln7 c3069Ln7 = (C3069Ln7) this.A05;
                FbUserSession fbUserSession = c3069Ln7.A01;
                String str = c3069Ln7.A06;
                String str2 = c3069Ln7.A04;
                String str3 = c3069Ln7.A07;
                Object obj2 = this.A01;
                Object obj3 = this.A00;
                Object obj4 = this.A02;
                2Vu r14 = (2Vu) this.A03;
                072 r16 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "condition_name");
                072.A00(r16, (Object) null, "experiment_name");
                072.A00(r16, (Object) null, "qe_universe");
                072.A00(r16, (Object) null, "user_id");
                072.A00(r16, str, "qe_universe");
                072.A00(r16, str2, "experiment_name");
                072.A00(r16, str3, "condition_name");
                1Cz r17 = ANS.A0J();
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                GraphQlQueryParamSet.A00(r16, graphQlQueryParamSetA0Q, "data");
                SettableFuture settableFutureA0k = 7Bt.A0k(1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2133LTa.class, "FBDogfoodingAssistantQuickExperimentOverrideMutation", (String) null, (String) null, "fbandroid", C6456NId.A00, 1964839257, 0, 1394716843L, 1394716843L, false)), fbUserSession);
                r14.A00();
                19I.A0H(c3069Ln7.A02);
                0K2 r18 = 1Nf.A00(fbUserSession).A5Z("dogfooding_assistant");
                if (r18.isSampled()) {
                    r18.A9w("activity_type", "override_quick_experiment");
                    r18.EAs();
                }
                r17.A02(new Pni(obj3, obj4, obj2, str2, str3, 0), settableFutureA0k);
                return Unit.INSTANCE;
            case 3:
                Uic uic = (Uic) obj;
                if (!((AtomicBoolean) Fv3.A0w(this.A03)).get()) {
                    ((AtomicReference) Fv3.A0w(this.A00)).set(null);
                    String strA00 = uic.A00();
                    MXL.A01.incrementAndGet();
                    MXL mxl = new MXL();
                    mxl.A00 = strA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Function1 function1 = ((LHW) this.A05).A03;
                    RunnableC6238N7r runnableC6238N7r = new RunnableC6238N7r();
                    runnableC6238N7r.A00 = mxl;
                    runnableC6238N7r.A01 = function1;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    2Vu r19 = (2Vu) this.A01;
                    Runnable runnable = (Runnable) ((AtomicReference) r19.getValue()).getAndSet(runnableC6238N7r);
                    if (runnable != null) {
                        ((Handler) Fv3.A0w(this.A02)).removeCallbacks(runnable);
                    }
                    if (((AtomicReference) r19.getValue()).get() == runnableC6238N7r) {
                        if (4HW.A12(strA00).length() == 0) {
                            runnableC6238N7r.run();
                        } else {
                            ((Handler) Fv3.A0w(this.A02)).postDelayed(runnableC6238N7r, 250L);
                        }
                        if (((AtomicReference) r19.getValue()).get() == runnableC6238N7r) {
                            Fv4.A1H((2Vu) this.A04, 002.A0p(strA00.length()));
                        }
                    }
                }
                return Unit.INSTANCE;
            case 4:
                GraphQlCallInput graphQlCallInput = (GraphQlCallInput) obj;
                csz.A0q(graphQlCallInput, 0);
                1dx r110 = 1cj.A00(AbstractC1602L6v.A0V(graphQlCallInput), new 1cl(ZaU.class, "MSGRAltTextMutation", (String) null, (String) null, "fbandroid", NJV.A00, 1377063835, 0, 2492960318L, 2492960318L, false));
                C3545Luo c3545Luo = (C3545Luo) this.A05;
                ConcurrentHashMap concurrentHashMap = C3545Luo.A07;
                3ET r111 = c3545Luo.A02;
                FbUserSession fbUserSession2 = c3545Luo.A00;
                Object obj5 = this.A01;
                return r111.A07(fbUserSession2, new C5640MtA(obj5, 2), new KGk(1, obj5, this.A02, this.A04, this.A03, this.A00), r110, "msgr_alt_text_desc", c3545Luo.A06);
            case 5:
                2np r20 = (2np) this.A03;
                Object objA0u = Fv3.A0u(r20);
                if (objA0u != null) {
                    WUn wUn = (WUn) ((Xzu) this.A05).A0D.getValue();
                    List list = wUn != null ? wUn.A0C : null;
                    if (!18n.A1X((Fuk) this.A00) || list == null || ((list instanceof Collection) && list.isEmpty())) {
                        r20.A03((Object) null);
                    } else {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (objA0u.equals(((Ulg) it.next()).A0B())) {
                                Object obj6 = this.A01;
                                if (obj6 == list && csz.areEqual(obj, obj6)) {
                                    r20.A03((Object) null);
                                    XfU xfU = (XfU) this.A04;
                                    if (xfU != null) {
                                        xfU.A06();
                                    }
                                    ((62i) this.A02).A05(0Rv.A00, objA0u, 0);
                                }
                            }
                        }
                        r20.A03((Object) null);
                    }
                }
                return Unit.INSTANCE;
            case 6:
                int iA00 = 001.A00(obj);
                2np r21 = (2np) this.A00;
                Object objA0u2 = Fv3.A0u(r21);
                C3461LtR c3461LtR = (C3461LtR) this.A05;
                List list2 = c3461LtR.A02;
                Integer numValueOf2 = Integer.valueOf(iA00);
                csz.A0q(list2, 1);
                if (csz.areEqual(objA0u2, list2) && iA00 >= 0 && iA00 < list2.size()) {
                    2np r22 = (2np) this.A03;
                    r22.A03(numValueOf2);
                    2np r23 = (2np) this.A04;
                    AbstractC1600L6t.A1T(r23, AbstractC1602L6v.A0C(r23) + 1);
                    int iA0C = AbstractC1602L6v.A0C(r23);
                    62i r24 = (62i) this.A02;
                    RecyclerView recyclerViewA00 = r24.A00();
                    if (recyclerViewA00 != null) {
                        Integer numA00 = AbstractC4920Mdp.A00(recyclerViewA00);
                        if (numA00 == null || numA00.intValue() != iA00) {
                            recyclerViewA00.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5451Mq6(recyclerViewA00, r23, r22, r21, r24, c3461LtR, (Function1) this.A01, iA00, 1, iA0C));
                            r24.A02(iA00, 0);
                        } else {
                            ANR.A1M(this.A01, numValueOf2);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 7:
                C3191Lp5 c3191Lp5 = (C3191Lp5) this.A05;
                if (c3191Lp5.A0A == null && 18m.A1b(c3191Lp5.A0E) && ((Set) this.A01).isEmpty() && ((Set) this.A02).isEmpty() && (lc3 = (Lc3) QJb.A0y((List) this.A04)) != null) {
                    C5306Mm3 c5306Mm3 = (C5306Mm3) this.A00;
                    Function1 function2 = (Function1) this.A03;
                    if (c5306Mm3 != null) {
                        c5306Mm3.A03();
                    }
                    function2.invoke(lc3.A04);
                }
                return Unit.INSTANCE;
            case 8:
                csz.A0q(obj, 0);
                ML6 ml6 = (ML6) this.A00;
                ml6.A02.remove(obj);
                Set set = (Set) this.A01;
                set.remove(obj);
                Set set2 = (Set) this.A02;
                set2.remove(obj);
                Set setA1Z = QJb.A1Z(set);
                Set setA1Z2 = QJb.A1Z(set2);
                C6614NOl.A04((2Vu) this.A04, setA1Z2, 61);
                18l.A1V(false, ((C3191Lp5) this.A05).A0G);
                fumVar = (fum) this.A03;
                numValueOf = Integer.valueOf(ml6.A00);
                objValueOf = 1F8.A00(setA1Z2, setA1Z);
                fumVar.invoke(numValueOf, objValueOf);
                return Unit.INSTANCE;
            case 9:
                C2476Lck c2476Lck = (C2476Lck) obj;
                csz.A0n(c2476Lck);
                String str4 = c2476Lck.A01;
                TkZ tkZ = (TkZ) this.A05;
                PlayerOrigin playerOrigin = TkZ.A0n;
                if (csz.areEqual(str4, tkZ.A0B.A03)) {
                    List list3 = (List) this.A02;
                    ArrayList arrayListA02 = 39B.A02(list3);
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayListA02.add(((Zy3) it2.next()).A08);
                    }
                    Object objPrevious = c2476Lck.A02;
                    boolean z = c2476Lck.A03;
                    if (objPrevious == null || !arrayListA02.contains(objPrevious)) {
                        if (z) {
                            ListIterator listIteratorA0x = 18l.A0x(arrayListA02);
                            do {
                                if (listIteratorA0x.hasPrevious()) {
                                    objPrevious = listIteratorA0x.previous();
                                }
                            } while (objPrevious == null);
                        }
                    }
                    Fv3.A1Y(this.A04, objPrevious);
                    Fv4.A1H((2Vu) this.A03, z);
                    C6608NOf.A02((2Vu) this.A00, 72);
                    r2 = (2Vu) this.A01;
                    c6608NOfA01 = C6608NOf.A01(73);
                    r2.A04(c6608NOfA01);
                }
                return Unit.INSTANCE;
            case 10:
                if (((AtomicBoolean) this.A04).compareAndSet(false, true)) {
                    ((C3162Loc) this.A05).A0C.invoke();
                }
                C3162Loc c3162Loc = (C3162Loc) this.A05;
                if (c3162Loc.A08 != null && (r3 = (r5 = ((2Gk) this.A01).A0D).A0C) != null && (viewCJm = r3.A02.CJm()) != null && viewCJm.isShown() && ((AtomicBoolean) this.A03).compareAndSet(false, true)) {
                    String str5 = c3162Loc.A08;
                    Integer num = 0Rv.A00;
                    Integer num2 = 0Rv.A0C;
                    2np r25 = (2np) this.A02;
                    UiY uiY = new UiY(r5, num, num2, str5, C6569NMr.A03(r25, c3162Loc, 111), true);
                    r25.A03(uiY);
                    uiY.A00((1Pz) this.A00, 16);
                    Function0 function0 = c3162Loc.A0A;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 11:
                1R2 r26 = (1R2) obj;
                csz.A0q(r26, 0);
                MotionEvent motionEventA00 = r26.A00();
                View viewA01 = r26.A01();
                int action = motionEventA00.getAction();
                boolean zA1X = false;
                if (action == 0) {
                    AbstractC1600L6t.A1U((2Vu) this.A00, motionEventA00.getRawX());
                    AbstractC1600L6t.A1U((2Vu) this.A01, motionEventA00.getRawY());
                    AbstractC1600L6t.A1U((2Vu) this.A03, motionEventA00.getRawX());
                    AbstractC1600L6t.A1U((2Vu) this.A04, motionEventA00.getRawY());
                    AbstractC1602L6v.A1D(viewA01, true);
                } else if (action == 1) {
                    AbstractC1602L6v.A1D(viewA01, false);
                    2Vu r27 = (2Vu) this.A02;
                    zA1X = 4HX.A1X(r27);
                    r27.A01();
                } else if (action == 2) {
                    AbstractC1602L6v.A1D(viewA01, true);
                    2Vu r28 = (2Vu) this.A02;
                    if (4HX.A1X(r28)) {
                        zA1X = true;
                    } else {
                        float fA00 = ANR.A00(motionEventA00.getRawX(), Fv7.A02((2Vu) this.A00));
                        float fA01 = ANR.A00(motionEventA00.getRawY(), Fv7.A02((2Vu) this.A01));
                        0V3 r29 = (0V3) this.A05;
                        if (fA00 > 18m.A05(r29) || fA01 > 18m.A05(r29)) {
                            r28.A00();
                            zA1X = true;
                        }
                    }
                } else if (action == 3) {
                    AbstractC1602L6v.A1D(viewA01, false);
                    2Vu r210 = (2Vu) this.A02;
                    zA1X = 4HX.A1X(r210);
                    r210.A01();
                }
                return Boolean.valueOf(zA1X);
            case 12:
                if (obj == null) {
                    ((AtomicReference) this.A03).set(null);
                    Qqe qqe = (Qqe) this.A05;
                    long j3 = Qqe.A0M;
                    if (qqe.A09 != null) {
                        C6608NOf.A02((2Vu) this.A04, 127);
                    }
                    C6608NOf.A02((2Vu) this.A01, 128);
                    r2 = (2Vu) this.A02;
                    i = 129;
                } else {
                    Qqe qqe2 = (Qqe) this.A05;
                    long j4 = Qqe.A0M;
                    boolean z2 = false;
                    if (qqe2.A09 == null) {
                        z2 = true;
                        boolean z3 = ((MsgrQuicksnapArchive) this.A00).A0G;
                        Sef sef = qqe2.A05;
                        if (z3) {
                            sef.EFu();
                        } else {
                            sef.EFo();
                        }
                    }
                    ((AtomicReference) this.A03).set(Dhh.A0s(obj, z2));
                    if (!z2) {
                        L8W.A04((2Vu) this.A04, obj, 39);
                    }
                    C6608NOf.A02((2Vu) this.A02, 130);
                    r2 = (2Vu) this.A01;
                    i = 131;
                }
                c6608NOfA01 = C6608NOf.A01(i);
                r2.A04(c6608NOfA01);
                return Unit.INSTANCE;
            case 13:
                int iA01 = 001.A00(obj);
                List list4 = (List) this.A04;
                List list5 = (List) this.A02;
                C2405LbS c2405LbSA00 = AbstractC4478MRd.A00(list4, list5, (List) this.A00, (java.util.Map) Fv4.A0k(this.A01), iA01);
                Fv3.A1Y(this.A05, c2405LbSA00);
                String str6 = c2405LbSA00.A01;
                if (str6 != null) {
                    fumVar = (fum) this.A03;
                    numValueOf = Integer.valueOf(iA01);
                    objValueOf = Integer.valueOf(list5.indexOf(str6));
                    fumVar.invoke(numValueOf, objValueOf);
                }
                return Unit.INSTANCE;
            case 14:
                C3636LwI c3636LwI = (C3636LwI) this.A05;
                5aO r30 = (5aO) this.A04;
                1PS r112 = (1PS) this.A01;
                XJU xju = (XJU) this.A02;
                Activity activity = (Activity) this.A00;
                XWI.A00(c3636LwI.A00, (Boolean) null, Double.valueOf(0.0d), 0SF.A0b(c3636LwI.A02.A04, "_view_details"), 0L);
                C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false);
                2JS r52 = 2JS.A08;
                20X r31 = 1Rt.A02;
                ArrayList arrayListA0z2 = 001.A0z();
                1Rt r32 = Fv6.A0N(r31, 2ZT.A06(r30));
                2IF r33 = 2IF.A0F;
                1Rt r41 = r32.A01(new 38n(r33, 15.0f));
                2JR r47 = 2JR.A03;
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(new FDSProfilePhoto(2ZT.A0F(r30, 2132541578), C3636LwI.A04, 1js.A2N, null, null, MI2.SIZE_72, EnumC4057MAc.NON_ACTOR, null, null, 0SF.A0V("res:/", 2132541578), "Threads app", null, false));
                arrayListA0z2.add(new 2JV(r41, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r47, (5tT) null, (String) null, arrayListA0z3, false));
                1Rt r42 = Fv6.A0S(r31, 2ZT.A0C(r30, 2132410381)).A01(new 38n(r33, 15.0f));
                ArrayList arrayListA0z4 = 001.A0z();
                Integer num3 = 0Rv.A0C;
                String strA0I = 2ZT.A0I(r30, 2132021412);
                Integer num4 = 0Rv.A00;
                arrayListA0z4.add(new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, L78.A02(L78.A00, null, null, null, Fv6.A0y(r30), null, 1S9.A06(2ZT.A03(r30))), C5072MgU.A00(r30, 2132021410), C5078Mgb.A00(strA0I, null, num4), xju != null ? new C2454LcL(Fv5.A0y(r30, xju.A01, xju.A00, 2132021411), 0Rv.A01) : new C2454LcL("", 0Rv.A01), MBF.ON_SURFACE, c2496Ld7, c2496Ld7, c2496Ld7, num3, num4, false, true));
                arrayListA0z2.add(new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r47, (5tT) null, (String) null, arrayListA0z4, false));
                new FDSBottomSheet(activity, null, null, new 2IP(r31, (1S9) null, (1S9) null, r52, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), r112, num4, null, "", null, null, 0, false, false).A04();
                return Unit.INSTANCE;
            case 15:
                C0S c0s = (C0S) obj;
                csz.A0n(c0s);
                NQ9 nq9 = new 19T() { // from class: X.NQ9
                    {
                        ANQ.A00(9);
                    }

                    public Object get(Object obj7) {
                        return ((CallModel) obj7).remoteParticipants;
                    }
                };
                NP9 np9 = new NP9(4, this.A00, this.A03, this.A01, this.A02, this.A05, this.A04);
                02k.A05("SubscriptionInitializerV3.selectProperty", 15918881);
                try {
                    AbstractC1603L6w.A1O(c0s, AbstractC1603L6w.A0l(c0s.A02, CallModel.class), nq9, new DCy(np9, 7));
                    int i2 = -1094016971;
                    return Unit.INSTANCE;
                } finally {
                    02k.A00(-1775661116);
                }
            case 16:
                int iA02 = 001.A00(obj);
                if (iA02 >= 0 && (r1 = (5Yu) this.A01) != null && (galleryMediaItemA05 = r1.A05(iA02)) != null) {
                    Fwl.A03((Handler) this.A03, (2np) this.A00, (2np) this.A02, (2np) this.A04, (2Vu) this.A05, new Date(galleryMediaItemA05.A03));
                }
                return Unit.INSTANCE;
            case 17:
                2J3 r34 = (2J3) obj;
                csz.A0n(r34);
                1Jx r35 = (1Jx) this.A02;
                List list6 = r34.A01;
                Fv4.A1E(r35, r34, (String) null, list6);
                long j5 = C3460LtQ.A0B;
                C5242MkQ c5242MkQ = (C5242MkQ) this.A03;
                String str7 = c5242MkQ.A00;
                MNW mnw = (MNW) this.A01;
                boolean z4 = mnw.A01;
                boolean z5 = !c5242MkQ.A03;
                int i3 = mnw.A00;
                L9P l9p = (L9P) this.A04;
                LDO ldo = ((C2637Lg9) this.A05).A00;
                NIY niyA13 = AbstractC1600L6t.A13(ldo, 86);
                NIU niuA14 = AbstractC1600L6t.A14(ldo, 106);
                NIU niuA15 = AbstractC1600L6t.A14(ldo, 107);
                List list7 = (List) this.A00;
                NIY niyA14 = AbstractC1600L6t.A13(ldo, 87);
                20X r36 = 1Rt.A02;
                csz.A0n(str7);
                csz.A0h(l9p);
                csz.A0l(list7);
                C3460LtQ c3460LtQ = new C3460LtQ();
                c3460LtQ.A03 = str7;
                c3460LtQ.A0A = z4;
                c3460LtQ.A09 = z5;
                c3460LtQ.A00 = i3;
                c3460LtQ.A02 = l9p;
                c3460LtQ.A08 = niyA13;
                c3460LtQ.A06 = niuA14;
                c3460LtQ.A05 = niuA15;
                c3460LtQ.A04 = list7;
                c3460LtQ.A07 = niyA14;
                c3460LtQ.A01 = r36;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Fv4.A1E(c3460LtQ, r34, (String) null, list6);
                return Unit.INSTANCE;
            case 18:
                AoM aoMA00 = AoL.A00(0Rv.A03);
                N6H n6h = (N6H) this.A00;
                String str8 = n6h.A05;
                if (str8 != null) {
                    aoMA00.A09("media_id", str8);
                }
                aoMA00.A05(((C4837McT) this.A05).A03);
                aoMA00.A03();
                InterfaceC7025Nbu interfaceC7025Nbu = (InterfaceC7025Nbu) this.A04;
                if (interfaceC7025Nbu != null) {
                    interfaceC7025Nbu.Ezw((Context) this.A01, (InterfaceC6707NSb) this.A02, n6h.A03);
                }
                return Unit.INSTANCE;
            case 19:
                csz.A0n(obj);
                ((Function3) this.A05).invoke(obj, ((Function1) this.A04).invoke(this.A01), ((fum) this.A00).invoke(this.A03, this.A02));
                return Unit.INSTANCE;
            default:
                Throwable th = (Throwable) obj;
                csz.A0q(th, 0);
                5z9 r37 = (5z9) this.A01;
                Unit unit = Unit.INSTANCE;
                Dhg.A1J(r37, unit);
                8Zh r38 = 8Zh.A00;
                LinkConnectionJob linkConnectionJob = (LinkConnectionJob) this.A05;
                String str9 = linkConnectionJob.A0A;
                UUID uuid = (UUID) this.A03;
                r38.e(str9, 001.A0j("] LinkSecurerForStream error", 001.A0t(uuid, "[session=")), th);
                if (((AtomicBoolean) this.A02).compareAndSet(false, true)) {
                    Zys zys = new Zys(0SF.A0b("LinkSecurerForStream error: ", th.getMessage()), 1, 0Rv.A01);
                    bJW bjw = linkConnectionJob.A05;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Zx5 zx5 = linkConnectionJob.A07;
                    UUID uuid2 = zx5.A02;
                    int i4 = zx5.A00;
                    int i5 = linkConnectionJob.A01;
                    String str10 = zys.A02;
                    csz.A0q(uuid, 0);
                    csz.A0f(uuid2);
                    bJW.A01(ads.A0B, bjw, 1, str10, uuid2, uuid, i4, i5, jCurrentTimeMillis);
                    LinkConnectionJob.A02(zys, linkConnectionJob, (cNy) this.A04, (5Bx) this.A00);
                }
                return unit;
        }
    }
}
