package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.ListPopupWindow;
import android.widget.PopupWindow;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSListCell;
import com.facebook.fds.bottomsheet.FDSBottomSheet;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.marketplace.banner.messagingcommerce.MarkAsShippedShipmentDetailsFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.attachreceipt.ui.PhotoPermissionRequestView;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.ui.search.SearchEditText;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.google.common.collect.ImmutableMap;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6616NOn extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6616NOn(2Vu r2, 2Vu r3, int i) {
        super(1);
        this.$t = i;
        switch (i) {
            case 21:
            case 43:
                this.A01 = r2;
                this.A00 = r3;
                break;
            default:
                this.A00 = r2;
                this.A01 = r3;
                break;
        }
    }

    public static 1Rt A00(1Rt r1, Object obj, Object obj2, int i) {
        return 20Y.A0T(r1, new C6616NOn(obj, obj2, i));
    }

    public static Function1 A01(2Gk r1, Object obj, Object obj2, int i) {
        Function1 function1A01 = 2Vi.A01(r1, new C6616NOn(obj, obj2, i));
        r1.A07();
        return function1A01;
    }

    public static C6616NOn A02(Object obj, Object obj2, int i) {
        return new C6616NOn(obj, obj2, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:301:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:424:0x13b2  */
    /* JADX WARN: Code duplicated, block: B:543:0x16d0  */
    /* JADX WARN: Code duplicated, block: B:576:0x183f  */
    /* JADX WARN: Code duplicated, block: B:588:0x188e  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        boolean zAreEqual;
        QkS qkS;
        1VZ r14;
        boolean z;
        dOp dopA00;
        String str;
        Integer num;
        int iA06;
        InterfaceC6743NTl interfaceC6743NTl;
        Function0 function0;
        Object next;
        Function1 function1;
        fum fumVar;
        1PS r1;
        1Pz r0;
        fum fumVar2;
        2Vu r3;
        Object objValueOf;
        Object objA0t;
        Function1 function2;
        Function1 function3;
        Object obj2;
        2Vu r2;
        int i;
        int i2;
        fum fumVar3;
        String str2;
        MDB mdb;
        Function0 function4;
        5jK r4;
        Object obj3;
        CharSequence string;
        String str3;
        switch (this.$t) {
            case 0:
                3i9 r5 = (3i9) obj;
                csz.A0n(r5);
                0JY r6 = r5.A02;
                if (r6 == null) {
                    csz.A0x("superDelegate");
                    throw 0S4.createAndThrow();
                }
                View view = r5.A00;
                if (view == null) {
                    csz.A0x("host");
                    throw 0S4.createAndThrow();
                }
                AccessibilityEvent accessibilityEvent = r5.A01;
                if (accessibilityEvent == null) {
                    csz.A0x("event");
                    throw 0S4.createAndThrow();
                }
                r6.onPopulateAccessibilityEvent(view, accessibilityEvent);
                AccessibilityEvent accessibilityEvent2 = r5.A01;
                if (accessibilityEvent2 == null) {
                    csz.A0x("event");
                    throw 0S4.createAndThrow();
                }
                if (accessibilityEvent2.getEventType() == 1) {
                    C3227Lpf.A03((C3227Lpf) this.A01);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                Uic uic = (Uic) obj;
                csz.A0q(uic, 0);
                18l.A1V(false, (Function1) this.A01);
                Fv6.A1H(uic, this.A00);
                return Unit.INSTANCE;
            case 4:
                1PO r7 = (1PO) obj;
                zAreEqual = false;
                csz.A0q(r7, 0);
                r7.A01().setBackground(C3392LsK.A03((C3392LsK) this.A01, (2Gk) this.A00, Integer.valueOf(AbstractC1601L6u.A05(r7))));
                return Boolean.valueOf(zAreEqual);
            case 5:
                1R7 r8 = (1R7) obj;
                csz.A0q(r8, 0);
                C3116Lns c3116Lns = (C3116Lns) this.A01;
                Context context = c3116Lns.A00.A00;
                if (context != null) {
                    ListPopupWindow listPopupWindow = new ListPopupWindow(Fv3.A06(this.A00));
                    listPopupWindow.setAnchorView(r8.A00());
                    listPopupWindow.setModal(true);
                    listPopupWindow.setPromptPosition(0);
                    listPopupWindow.setInputMethodMode(2);
                    emx emxVar = c3116Lns.A00;
                    List list = c3116Lns.A04;
                    Integer num2 = c3116Lns.A01;
                    Function1 function5 = c3116Lns.A06;
                    String str4 = c3116Lns.A02;
                    java.util.Map map = c3116Lns.A05;
                    HqC.A1D(1, 2, emxVar, list, function5);
                    csz.A0j(map);
                    G2j g2j = new G2j(context, 0, QJb.A1D(QJb.A1O(map.keySet()), QJb.A1D(list, Collections.singletonList(str4))));
                    g2j.A01 = emxVar;
                    g2j.A04 = list;
                    g2j.A02 = num2;
                    g2j.A06 = function5;
                    g2j.A03 = str4;
                    g2j.A05 = map;
                    g2j.A00 = str4 != null ? 1 : 0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    listPopupWindow.setAdapter(g2j);
                    listPopupWindow.setBackgroundDrawable(Fv3.A08(C4850Mch.A00(c3116Lns.A00.A0O, 1js.A0M)));
                    listPopupWindow.setOnItemClickListener(new XnS(c3116Lns, listPopupWindow, 3));
                    listPopupWindow.setOnDismissListener(new V1U(c3116Lns, 2));
                    listPopupWindow.show();
                    18l.A1V(true, c3116Lns.A07);
                }
                return Unit.INSTANCE;
            case 6:
                r1 = ((2Gk) this.A00).A0D;
                r0 = ((C3486Ltq) this.A01).A00;
                APp.A09(r1, r0);
                return Unit.INSTANCE;
            case 7:
                function3 = (Function1) this.A00;
                obj2 = ((C2739Lhn) this.A01).A02;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 8:
                function3 = (Function1) this.A00;
                obj2 = ((C2740Lho) this.A01).A02;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 9:
                function3 = (Function1) this.A00;
                obj2 = ((C2741Lhp) this.A01).A02;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 10:
                C2743Lhr c2743Lhr = (C2743Lhr) this.A01;
                if (c2743Lhr.A02.isEnabled()) {
                    function3 = (Function1) this.A00;
                    obj2 = c2743Lhr.A02;
                    function3.invoke(obj2);
                }
                return Unit.INSTANCE;
            case 11:
                function3 = (Function1) this.A00;
                obj2 = ((C2743Lhr) this.A01).A02;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 12:
                ((2Vu) this.A00).A04(C6610NOh.A03(this.A01, 77));
                return Unit.INSTANCE;
            case 13:
                C2748Lhw c2748Lhw = (C2748Lhw) this.A01;
                FbUserSession fbUserSession = c2748Lhw.A00;
                Message message = c2748Lhw.A02;
                C5032Mfj c5032Mfj = c2748Lhw.A01;
                csz.A0n(fbUserSession);
                csz.A0o(message);
                String str5 = message.A1m;
                if (str5 != null && str5.length() != 0) {
                    0V3 r9 = c5032Mfj.A02;
                    if (!((List) r9.getValue()).contains(str5)) {
                        ((List) r9.getValue()).add(str5);
                        5jn r10 = c5032Mfj.A00.edit();
                        r10.FOy(3fl.A00, C5032Mfj.A03.join((Iterable) r9.getValue()));
                        r10.commit();
                    }
                }
                return Unit.INSTANCE;
            case 14:
                C2918Lkg c2918Lkg = (C2918Lkg) this.A01;
                Context contextA06 = Fv3.A06(this.A00);
                switch (c2918Lkg.A04.intValue()) {
                    case TonePalette.NEUTRAL /* 1 */:
                        str3 = "messenger_for_android";
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        str3 = "pages_manager_for_android";
                        break;
                    case 3:
                        str3 = "weave-for-android";
                        break;
                    default:
                        str3 = "facebook_for_android";
                        break;
                }
                0e7.A0A(contextA06, 4HW.A0F(09E.A04(0SF.A0b("https://www.internalfb.com/intern/mobile_builds/", str3))));
                19I.A0H(c2918Lkg.A03);
                0K2 r11 = 18l.A0G(c2918Lkg.A01).A5Z("dogfooding_assistant");
                if (r11.isSampled()) {
                    r11.A9w("activity_type", "update_app");
                    r11.EAs();
                }
                return Unit.INSTANCE;
            case 15:
                C5115MhF c5115MhF = (C5115MhF) obj;
                csz.A0q(c5115MhF, 0);
                C5115MhF.A00(c5115MhF);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA0B = Fv8.A0B(c5115MhF);
                FDSListCell fDSListCell = (FDSListCell) this.A01;
                accessibilityNodeInfoCompatA0B.A0O(fDSListCell.A0B.booleanValue());
                c5115MhF.A03().A02.setEnabled(fDSListCell.A0J);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA03 = c5115MhF.A03();
                C1836LHj c1836LHj = fDSListCell.A06;
                if (c1836LHj == null || (string = c1836LHj.A00.A04) == null) {
                    C5078Mgb c5078Mgb = fDSListCell.A08;
                    CharSequence charSequence = c5078Mgb != null ? c5078Mgb.A00 : null;
                    C5072MgU c5072MgU = fDSListCell.A07;
                    CharSequence charSequence2 = c5072MgU != null ? c5072MgU.A00 : null;
                    C2454LcL c2454LcL = fDSListCell.A09;
                    string = 2Jt.A03(new CharSequence[]{charSequence, charSequence2, c2454LcL != null ? c2454LcL.A00 : null}).toString();
                }
                accessibilityNodeInfoCompatA03.A0H(string);
                return Unit.INSTANCE;
            case 16:
                1RE r12 = (1RE) obj;
                csz.A0q(r12, 0);
                C2415Lbc c2415Lbc = (C2415Lbc) this.A00;
                L7H.A03(r12, c2415Lbc, new Object[]{c2415Lbc}, 0);
                C3663Lwj c3663Lwj = (C3663Lwj) this.A01;
                r12.A00(Boolean.valueOf(c3663Lwj.A04), false, NKN.A00);
                r12.A00(Boolean.valueOf(c3663Lwj.A05), true, NKO.A00);
                r12.A00(c3663Lwj.A02, (Object) null, NKP.A00);
                r12.A00(c3663Lwj.A01, (Object) null, NKQ.A00);
                L7H.A03(r12, c3663Lwj, new Object[]{c3663Lwj.A03}, 2);
                L7H.A03(r12, c3663Lwj, ANR.A1b(c3663Lwj.A06), 3);
                return Unit.INSTANCE;
            case 17:
                4MF r13 = (4MF) obj;
                csz.A0n(r13);
                Context context2 = (Context) this.A01;
                1js r15 = (1js) this.A00;
                csz.A0n(context2);
                csz.A0f(r15);
                iA06 = APm.A00(context2, r15, r13);
                return Integer.valueOf(iA06);
            case 18:
                4MF r16 = (4MF) obj;
                csz.A0n(r16);
                iA06 = r16.A06((Context) this.A01, (4MH) this.A00);
                return Integer.valueOf(iA06);
            case 19:
                C5115MhF c5115MhF2 = (C5115MhF) obj;
                csz.A0n(c5115MhF2);
                2Gk r17 = (2Gk) this.A00;
                C5115MhF.A00(c5115MhF2);
                c5115MhF2.A03().A0P(true);
                0Ia r18 = 0Ia.A04;
                c5115MhF2.A03().A0D(new 0Ia(16, 2ZT.A0I(r17, 2132022452)));
                return Unit.INSTANCE;
            case 20:
                csz.A0q(obj, 0);
                ((5nA) this.A00).A00(new Object[]{obj}[0]);
                NQO nqo = (NQO) this.A01;
                if (nqo != null) {
                    ((C5618Mso) nqo).A00.A00();
                }
                return Unit.INSTANCE;
            case 21:
                csz.A0n(obj);
                Fv3.A1Y(this.A01, obj);
                r3 = (2Vu) this.A00;
                objValueOf = EnumC4091MBl.GENERATING;
                r3.A02(objValueOf);
                return Unit.INSTANCE;
            case 22:
                C3371Lrz c3371Lrz = (C3371Lrz) this.A01;
                C4351MLy c4351MLy = c3371Lrz.A04;
                Object obj4 = c3371Lrz.A03.A00;
                if (obj4 != null) {
                    MYO myo = new MYO();
                    myo.A00 = obj4;
                    myo.A03 = false;
                    c4351MLy.A00(myo);
                }
                return Unit.INSTANCE;
            case 23:
                csz.A0q(obj, 0);
                1kA r19 = (1kA) this.A01;
                1G5 r20 = 7Br.A1D();
                C1839LHr c1839LHr = (C1839LHr) this.A00;
                3DF r21 = c1839LHr.A04;
                if (r21 == null) {
                    return null;
                }
                r20.element = r21;
                NTL ntl = r19.A00;
                boolean zE2A = ntl.E2A();
                if (zE2A) {
                    r21.A1m(c1839LHr.A0A);
                    r21.A1y(true);
                    r21.A1o(c1839LHr.A0D);
                    r21.A20(c1839LHr.A0G);
                } else {
                    ntl.G0G("fds_pressed_state_experimental_basic_setup", C6569NMr.A03(r20, c1839LHr, 24));
                }
                C5237MkH c5237MkH = ((AbstractC1820LGm) c1839LHr).A02;
                if (c5237MkH != null && (num = c5237MkH.A09) != null && AbstractC4865Mcw.A01(num)) {
                    if (zE2A) {
                        1PS r110 = c1839LHr.A05;
                        csz.A0q(r110, 0);
                        3DF r22 = (3DF) r20.element;
                        csz.A0q(r22, 0);
                        float f = c5237MkH.A02;
                        5eT r23 = c5237MkH.A06;
                        csz.A0q(r23, 0);
                        AbstractC5181MiQ.A02(r23, r22, r110, f);
                        r20.element = r22;
                    } else {
                        ntl.G0G("fds_pressed_state_experimental_shadow_creation", new C6571NMt(c1839LHr, c5237MkH, r20, 11));
                    }
                }
                5nA r111 = c1839LHr.A06;
                2LP r24 = r111 != null ? new 2LP((1PS) null, (Function0) null, L89.A00(r111, ((AbstractC1820LGm) c1839LHr).A01, 18v.A00(65598), 8)) : null;
                if (c1839LHr.A06 != null) {
                    if (zE2A) {
                        3DF r25 = ((AbstractC1820LGm) c1839LHr).A03;
                        LGO lgo = ((AbstractC1820LGm) c1839LHr).A00;
                        if (r25 == null || r25 == c1839LHr.A04 || lgo == null) {
                            StateListDrawable stateListDrawableA04 = C5323MmS.A04(lgo, c1839LHr.A05);
                            3DF r112 = (3DF) r20.element;
                            r112.A1N((5nA) null);
                            r112.A1C(C5323MmS.A02(stateListDrawableA04, ((AbstractC1820LGm) c1839LHr).A00, c5237MkH, c1839LHr.A05, c1839LHr.A09));
                            r112.A1E(stateListDrawableA04);
                            r112.A0d(AbstractC1603L6w.A02(c5237MkH != null ? c5237MkH.A03(c1839LHr.A05) : null, c1839LHr, c5237MkH, r112));
                        } else {
                            9A6 r113 = lgo.A00();
                            r113.setAlpha(0);
                            r25.A1E(r113);
                            3DF r114 = (3DF) r20.element;
                            r114.A1N((5nA) null);
                            r114.A1C(C5323MmS.A03(lgo, c5237MkH, c1839LHr.A05, r113, c1839LHr.A09));
                            r114.A0d(AbstractC1603L6w.A02(c5237MkH != null ? c5237MkH.A03(c1839LHr.A05) : null, c1839LHr, c5237MkH, r114));
                        }
                    } else {
                        ntl.G0G("fds_pressed_state_experimental_click_handler_setup", new C6571NMt(c1839LHr, c5237MkH, r20, 12));
                    }
                }
                5nA r26 = c1839LHr.A07 != null ? new 2LP((1PS) null, (Function0) null, C6610NOh.A03(c1839LHr, 111)) : null;
                if (c1839LHr.A0F) {
                    if (!(c1839LHr.A06 == null && c1839LHr.A07 == null) && 18k.A1Y(AbstractC1603L6w.A0S(), 72339837814247674L)) {
                        C5719MuR c5719MuR = new C5719MuR(c1839LHr.A05, c1839LHr.A08, 001.A1T(r24), r26 != null);
                        3DF r27 = (3DF) r20.element;
                        AbstractC1603L6w.A1J(r27, c5719MuR);
                        if (r24 != null) {
                            r27.A1I(r24);
                        }
                    } else if (r24 != null) {
                        3DF r28 = (3DF) r20.element;
                        r28.A1I(r24);
                        r28.A1Q(c1839LHr.A08);
                    }
                    if (r26 != null) {
                        ((3DF) r20.element).A1O(r26);
                    }
                } else {
                    1PS r29 = c1839LHr.A05;
                    csz.A0q(r29, 0);
                    C5717MuP c5717MuP = new C5717MuP();
                    c5717MuP.A00 = r29;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC1603L6w.A1J((3DF) r20.element, c5717MuP);
                }
                if (c1839LHr.A0C != null || c1839LHr.A0B != null || !c1839LHr.A0E.isEmpty()) {
                    if (zE2A) {
                        ((3DF) r20.element).A1P(ANR.A0T(C6610NOh.A03(c1839LHr, 110)));
                    } else {
                        ntl.G0G("fds_pressed_state_experimental_accessibility_setup", C6569NMr.A03(r20, c1839LHr, 25));
                    }
                }
                3DF r30 = (3DF) r20.element;
                c1839LHr.A0Y(r30);
                return r30;
            case 24:
                1R7 r31 = Fv3.A0L(obj);
                1PS r32 = ((2Gk) this.A01).A0D;
                2Vu r33 = (2Vu) this.A00;
                APp.A0B(r32, (1Pz) r33.getValue(), "");
                APp.A09(r32, (1Pz) r33.getValue());
                2Jt.A07(r31.A00(), r32.A0E.A09(2132017931));
                return Unit.INSTANCE;
            case 25:
                r1 = ((2Gk) this.A01).A0D;
                r0 = (1Pz) Fv3.A0w(this.A00);
                APp.A09(r1, r0);
                return Unit.INSTANCE;
            case 26:
                1RE r34 = (1RE) obj;
                csz.A0q(r34, 0);
                C3667Lwn c3667Lwn = (C3667Lwn) this.A01;
                r34.A03(new C6630NPb(this.A00, c3667Lwn, 0), new Object[]{c3667Lwn.A08, Integer.valueOf(c3667Lwn.A04)});
                return Unit.INSTANCE;
            case 27:
                function3 = ((C2618Lfp) this.A01).A00;
                obj2 = this.A00;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 28:
                csz.A0n(obj);
                MWU mwu = (MWU) this.A01;
                FDSBottomSheet fDSBottomSheet = mwu.A00;
                if (fDSBottomSheet != null) {
                    fDSBottomSheet.A02();
                }
                mwu.A00 = null;
                obj3 = this.A00;
                ANR.A1M(obj3, obj);
                return Unit.INSTANCE;
            case 29:
                C3578LvL c3578LvL = (C3578LvL) this.A01;
                c3578LvL.A07.A01(c3578LvL.A02, c3578LvL.A0E, null);
                18l.A1N((0Jy) this.A00);
                C5334Mme.A00(AbstractC1603L6w.A0D(c3578LvL.A09), c3578LvL.A04, c3578LvL.A05, c3578LvL.A06, c3578LvL.A0B, c3578LvL.A0C, c3578LvL.A0D, c3578LvL.A01, c3578LvL.A00);
                return Unit.INSTANCE;
            case 30:
                18l.A1N((0Jy) this.A00);
                C3578LvL c3578LvL2 = (C3578LvL) this.A01;
                C5334Mme.A01(AbstractC1603L6w.A0D(c3578LvL2.A09), c3578LvL2.A04, c3578LvL2.A05, c3578LvL2.A06, c3578LvL2.A0B, c3578LvL2.A0C, c3578LvL2.A0D, c3578LvL2.A01, c3578LvL2.A00);
                return Unit.INSTANCE;
            case 31:
                C3603Lvk c3603Lvk = (C3603Lvk) this.A01;
                c3603Lvk.A09.A01(c3603Lvk.A02, c3603Lvk.A0G, null);
                18l.A1N((0Jy) this.A00);
                C5334Mme.A00(AbstractC1603L6w.A0D(c3603Lvk.A0C), c3603Lvk.A05, c3603Lvk.A06, c3603Lvk.A07, c3603Lvk.A0D, c3603Lvk.A0E, c3603Lvk.A0F, c3603Lvk.A01, c3603Lvk.A00);
                return Unit.INSTANCE;
            case 32:
                18l.A1N((0Jy) this.A00);
                C3603Lvk c3603Lvk2 = (C3603Lvk) this.A01;
                C5334Mme.A01(AbstractC1603L6w.A0D(c3603Lvk2.A0C), c3603Lvk2.A05, c3603Lvk2.A06, c3603Lvk2.A07, c3603Lvk2.A0D, c3603Lvk2.A0E, c3603Lvk2.A0F, c3603Lvk2.A01, c3603Lvk2.A00);
                return Unit.INSTANCE;
            case 33:
                C3618Lvz c3618Lvz = (C3618Lvz) this.A01;
                MQP mqp = c3618Lvz.A08;
                long j = c3618Lvz.A02;
                mqp.A01(j, c3618Lvz.A0G, null);
                0Jy r35 = (0Jy) this.A00;
                18l.A1N(r35);
                FbUserSession fbUserSession2 = c3618Lvz.A07;
                long j2 = c3618Lvz.A00;
                String str6 = c3618Lvz.A0H;
                String str7 = c3618Lvz.A0D;
                int i3 = c3618Lvz.A01;
                MH9 mh9 = c3618Lvz.A06;
                JGj jGjA0D = AbstractC1603L6w.A0D(c3618Lvz.A0B);
                7HZ r36 = c3618Lvz.A05;
                C5334Mme.A00(jGjA0D, r36, mh9, fbUserSession2, str6, str7, c3618Lvz.A0E, i3, j2);
                if (c3618Lvz.A0J && c3618Lvz.A0I) {
                    18l.A1N(r35);
                    String strValueOf = String.valueOf(j);
                    0K2 r37 = 18l.A0G(fbUserSession2).A5Z("messenger_ai_home_agent_click");
                    if (r37.isSampled()) {
                        AbstractC1603L6w.A1C(r37, 39F.A0A(strValueOf), str6, str7);
                        4HW.A1L(r37, "screen_type", 5);
                        r37.A9w("extra_section_name", "SUGGESTED");
                        AbstractC1601L6u.A1M(r36, r37);
                    }
                }
                return Unit.INSTANCE;
            case 34:
                C2920Lki c2920Lki = (C2920Lki) this.A01;
                c2920Lki.A04.invoke(c2920Lki.A02.A03, Fv4.A04(this.A00));
                return Unit.INSTANCE;
            case 35:
                C3150LoQ c3150LoQ = (C3150LoQ) this.A01;
                C2495Ld6 c2495Ld6 = c3150LoQ.A02;
                if (c2495Ld6 == null || (str = c2495Ld6.A0P) == null) {
                    str = "";
                }
                int iChL = c3150LoQ.A03.ChL();
                1Rt r38 = Fv3.A0T();
                boolean z2 = c3150LoQ.A0C;
                XLx xLx = (XLx) this.A00;
                2Qs r39 = 2Qs.A08;
                C3551Luu c3551Luu = new C3551Luu();
                c3551Luu.A05 = str;
                c3551Luu.A00 = iChL;
                c3551Luu.A02 = r38;
                c3551Luu.A04 = xLx;
                c3551Luu.A03 = r39;
                c3551Luu.A01 = 45L;
                c3551Luu.A07 = z2;
                c3551Luu.A06 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3551Luu;
            case 36:
                csz.A0n(obj);
                4HW.A1R(this.A00);
                ((ML5) this.A01).A03.invoke(obj);
                return Unit.INSTANCE;
            case 37:
                if (!18m.A1V(obj, false)) {
                    C5985Mym c5985Mym = (C5985Mym) this.A01;
                    int i4 = C5985Mym.A0l;
                    if (c5985Mym.A02 == null || c5985Mym.A05 == null) {
                        c5985Mym.Aei(5M9.A04, 100.0f);
                    }
                    5M9 r40 = 5M9.A04;
                    c5985Mym.A0N = r40;
                    Fragment fragment = c5985Mym.A05;
                    AbstractC1603L6w.A0v(fragment instanceof VoiceCardFragment ? 1 : 0, fragment);
                    c5985Mym.A0O.AmZ(new AiVoiceSessionStatusUpdateEvent(true, false));
                    C5249Mkb.A00(c5985Mym, true);
                    ((1wE) 19I.A0F(c5985Mym.A0H)).A05(true);
                    LinearLayout linearLayout = c5985Mym.A04;
                    if (linearLayout != null) {
                        linearLayout.post(new N8E(c5985Mym));
                    }
                    C5985Mym.A0E(c5985Mym, r40);
                    C5985Mym.A07((C2370Lat) this.A00, c5985Mym, false);
                }
                return Unit.INSTANCE;
            case 38:
                1RE r41 = AbstractC1601L6u.A0j(obj);
                C3674Lwu c3674Lwu = (C3674Lwu) this.A01;
                long j3 = C3674Lwu.A01;
                L81.A0L(r41, this.A00, c3674Lwu, new Object[]{c3674Lwu.A00}, 2);
                return Unit.INSTANCE;
            case 39:
                if (obj == null) {
                    Fv3.A1W(this.A00);
                } else {
                    obj3 = this.A01;
                    ANR.A1M(obj3, obj);
                }
                return Unit.INSTANCE;
            case 40:
                ML3 ml3 = (ML3) obj;
                csz.A0n(ml3);
                GZK gzk = (GZK) this.A01;
                long j4 = GZK.A0B;
                if (gzk.A0A) {
                    long jA00 = 1MO.A00(200);
                    C5013MfM c5013MfM = Yh4.A00;
                    Yh4 yh4 = C5013MfM.A03;
                    ml3.A00 = 4xw.A01(new Xz7(yh4, jA00, 0L));
                    r4 = 4xw.A05(new Xz7(yh4, 1MO.A00(200), 0L));
                } else {
                    long jA01 = 1MO.A00(180);
                    C5013MfM c5013MfM2 = Yh4.A00;
                    Xz7 xz7 = new Xz7(C5013MfM.A01, jA01, 0L);
                    Object obj5 = this.A00;
                    csz.A0g(obj5);
                    ml3.A00 = new 60O(new 4pG((6Zw) null, new 5XL(xz7, (Function1) null, new NN0(obj5, 1, 0), true)));
                    csz.A0g(obj5);
                    r4 = new 5jK(new 4pG((6Zw) null, new 5XL(xz7, (Function1) null, new NN0(obj5, -1, 0), true)));
                }
                ml3.A01 = r4;
                return Unit.INSTANCE;
            case 41:
                View view2 = (View) obj;
                csz.A0n(view2);
                Activity activityA00 = 09Y.A00(18l.A08(view2));
                if (activityA00 != null) {
                    C5234MkE.A02.A02(activityA00, view2, (0YG) this.A01, (C2479Lcn) this.A00);
                }
                return Unit.INSTANCE;
            case 42:
                String strA0u = ANR.A0u(obj);
                C2479Lcn c2479Lcn = (C2479Lcn) this.A01;
                if (c2479Lcn != null) {
                    MRJ.A00(c2479Lcn, "BAD_SUGGESTION", strA0u);
                }
                C5234MkE.A02.A01((Activity) this.A00);
                return Unit.INSTANCE;
            case 43:
                1PN r42 = (1PN) obj;
                csz.A0q(r42, 0);
                if (AbstractC5193MjV.A01(r42.A00)) {
                    Fv3.A1X(this.A01);
                    r2 = (2Vu) this.A00;
                    i = 48;
                    C6608NOf.A02(r2, i);
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                AbstractC1600L6t.A1X(this.A01, bool);
                NOI.A00((2Vu) this.A00, 1, zBooleanValue);
                return Unit.INSTANCE;
            case 45:
                int iA00 = 001.A00(obj);
                if (QJb.A13(((C3461LtR) this.A01).A02, iA00) != null) {
                    Yoq yoq = ((C4282MJf) this.A00).A00;
                    if (001.A00(yoq.getValue()) != iA00) {
                        Dhh.A1I(yoq, Integer.valueOf(iA00));
                    }
                }
                return Unit.INSTANCE;
            case 46:
                Fv3.A1W(this.A00);
                function0 = ((C3414Lsg) this.A01).A02;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 47:
                ((PopupWindow) this.A01).dismiss();
                obj3 = this.A00;
                ANR.A1M(obj3, obj);
                return Unit.INSTANCE;
            case 48:
                csz.A0n(obj);
                ANR.A1M(this.A00, obj);
                function0 = ((C4343MLo) this.A01).A09;
                function0.invoke();
                return Unit.INSTANCE;
            case 49:
                csz.A0n(obj);
                function4 = ((C4343MLo) this.A01).A08;
                function4.invoke();
                obj3 = this.A00;
                ANR.A1M(obj3, obj);
                return Unit.INSTANCE;
            case 50:
                csz.A0n(obj);
                function4 = ((C4343MLo) this.A01).A07;
                function4.invoke();
                obj3 = this.A00;
                ANR.A1M(obj3, obj);
                return Unit.INSTANCE;
            case 51:
                2J3 r43 = (2J3) obj;
                csz.A0n(r43);
                1Jx r44 = (1Jx) this.A01;
                List list2 = r43.A01;
                Fv4.A1E(r44, r43, (String) null, list2);
                Fv4.A1E((1Jx) this.A00, r43, (String) null, list2);
                return Unit.INSTANCE;
            case 52:
                ((C3583LvQ) this.A01).A0W.invoke(((Lc5) this.A00).A06, obj);
                return Unit.INSTANCE;
            case 53:
                Lc5 lc5 = (Lc5) QJb.A13(((C2439Lc0) this.A00).A06, 001.A00(obj));
                if (lc5 != null && (next = lc5.A06) != null) {
                    function1 = ((C3583LvQ) this.A01).A0U;
                    if (function1 != null) {
                        function1.invoke(next);
                    }
                }
                return Unit.INSTANCE;
            case 54:
                fum fumVar4 = ((C3583LvQ) this.A01).A0X;
                if (fumVar4 != null) {
                    Lc5 lc6 = (Lc5) this.A00;
                    fumVar4.invoke(lc6 != null ? lc6.A05 : null, obj);
                }
                return Unit.INSTANCE;
            case 55:
                1RE r45 = AbstractC1601L6u.A0j(obj);
                C3661Lwh c3661Lwh = (C3661Lwh) this.A01;
                L81.A0L(r45, this.A00, c3661Lwh, new Object[]{Integer.valueOf(c3661Lwh.A00), Integer.valueOf(c3661Lwh.A03), Integer.valueOf(c3661Lwh.A01), c3661Lwh.A05}, 3);
                return Unit.INSTANCE;
            case 56:
                StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = (StatusElementModel) obj;
                csz.A0n(statusPhotoElementModel);
                if (statusPhotoElementModel instanceof StatusElementModel.StatusPhotoElementModel) {
                    Tjs tjs = (Tjs) this.A01;
                    Fuk fuk = Tjs.A0g;
                    fumVar3 = tjs.A0X;
                    if (fumVar3 != null) {
                        str2 = statusPhotoElementModel.A05;
                        mdb = MDB.PHOTO;
                        fumVar3.invoke(str2, mdb);
                    }
                } else if (statusPhotoElementModel instanceof StatusElementModel.StatusGifElementModel) {
                    Tjs tjs2 = (Tjs) this.A01;
                    Fuk fuk2 = Tjs.A0g;
                    fumVar3 = tjs2.A0X;
                    if (fumVar3 != null) {
                        str2 = ((StatusElementModel.StatusGifElementModel) statusPhotoElementModel).A05;
                        mdb = MDB.GIF;
                        fumVar3.invoke(str2, mdb);
                    }
                } else if (statusPhotoElementModel instanceof StatusElementModel.StatusActivityElementModel) {
                    r2 = (2Vu) this.A00;
                    i = 70;
                    C6608NOf.A02(r2, i);
                }
                return Unit.INSTANCE;
            case 57:
                ((Handler) this.A00).removeCallbacks((Runnable) this.A01);
                return Unit.INSTANCE;
            case 58:
                ((C4806Mby) this.A00).A01((AvatarAudioMessagePose) this.A01);
                return Unit.INSTANCE;
            case 59:
                Uic uic2 = (Uic) obj;
                csz.A0n(uic2);
                String strA00 = uic2.A00();
                StringBuilder sbA0q = 001.A0q();
                int length = strA00.length();
                for (int i5 = 0; i5 < length; i5++) {
                    char cCharAt = strA00.charAt(i5);
                    if (AbstractC4922Mdr.A01(cCharAt)) {
                        sbA0q.append(cCharAt);
                    }
                }
                next = sbA0q.toString();
                Fv3.A1Y(this.A00, next);
                function1 = ((TkC) this.A01).A0C;
                if (function1 != null) {
                    function1.invoke(next);
                }
                return Unit.INSTANCE;
            case 60:
                C3539Lui c3539Lui = (C3539Lui) this.A01;
                FbUserSession fbUserSession3 = c3539Lui.A00;
                6jF r46 = (6jF) ANS.A0j(this.A00);
                C2436Lbx c2436Lbx = c3539Lui.A01;
                6jF.A01(6Vp.A02, 5yD.A05, fbUserSession3, r46, (Long) null, c2436Lbx.A03, (String) null, c2436Lbx.A02, (String) null);
                return Unit.INSTANCE;
            case 61:
                csz.A0n(obj);
                C6614NOl.A04((2Vu) this.A00, obj, 111);
                ((C3439Lt5) this.A01).A08.invoke(obj);
                return Unit.INSTANCE;
            case 62:
                csz.A0n(obj);
                if (obj.equals(((C3439Lt5) this.A01).A02)) {
                    2Vu r47 = (2Vu) this.A00;
                    if (!obj.equals(r47.getValue())) {
                        r47.A02(obj);
                    }
                }
                return Unit.INSTANCE;
            case 63:
                View view3 = (View) this.A01;
                view3.post(new NAG(view3, (V19) this.A00));
                return Unit.INSTANCE;
            case 64:
                function3 = ((C3167Loh) this.A01).A0A;
                obj2 = this.A00;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 65:
                r3 = (2Vu) this.A00;
                Object value = r3.getValue();
                C3481Ltl c3481Ltl = (C3481Ltl) this.A01;
                List list3 = C3481Ltl.A0H;
                objValueOf = !csz.areEqual(value, c3481Ltl.A01) ? c3481Ltl.A01 : C5768MvE.A00;
                r3.A02(objValueOf);
                return Unit.INSTANCE;
            case 66:
                C3481Ltl c3481Ltl2 = (C3481Ltl) this.A01;
                List list4 = C3481Ltl.A0H;
                c3481Ltl2.A08.invoke();
                ((62i) this.A00).A02(1, 0);
                return Unit.INSTANCE;
            case 67:
                C3481Ltl c3481Ltl3 = (C3481Ltl) this.A01;
                List list5 = C3481Ltl.A0H;
                function3 = c3481Ltl3.A09;
                obj2 = this.A00;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 68:
                C3481Ltl c3481Ltl4 = (C3481Ltl) this.A01;
                List list6 = C3481Ltl.A0H;
                function3 = c3481Ltl4.A0A;
                obj2 = this.A00;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 69:
                C2925Lkn c2925Lkn = (C2925Lkn) this.A01;
                C5773MvJ c5773MvJ = c2925Lkn.A01;
                Object obj6 = this.A00;
                Function0 function6 = c2925Lkn.A03;
                csz.A0n(obj6);
                csz.A0o(function6);
                c5773MvJ.A03.put(obj6, function6);
                C5773MvJ.A00(c5773MvJ);
                return Unit.INSTANCE;
            case 70:
                C5773MvJ c5773MvJ2 = ((C2925Lkn) this.A01).A01;
                Object obj7 = this.A00;
                csz.A0n(obj7);
                c5773MvJ2.A03.remove(obj7);
                return Unit.INSTANCE;
            case 71:
                if (18m.A1Z((AtomicBoolean) this.A00)) {
                    function0 = ((C3162Loc) this.A01).A0C;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 72:
                String strA0u2 = ANR.A0u(obj);
                ((M7G) this.A01).A05.invoke();
                MRU.A00(((C4339MLk) this.A00).A05, strA0u2);
                return Unit.INSTANCE;
            case 73:
                1R7 r48 = Fv3.A0L(obj);
                C3381Ls9 c3381Ls9 = (C3381Ls9) this.A01;
                FbUserSession fbUserSession4 = c3381Ls9.A01;
                View.OnClickListener onClickListener = c3381Ls9.A00;
                String str8 = c3381Ls9.A05;
                View viewA00 = r48.A00();
                190.A03(99374);
                onClickListener.onClick(viewA00);
                7ip.A00(fbUserSession4, 0Rv.A05, str8);
                return Unit.INSTANCE;
            case 74:
                1R7 r49 = (1R7) obj;
                csz.A0q(r49, 0);
                C3456LtM c3456LtM = (C3456LtM) this.A01;
                FbUserSession fbUserSession5 = c3456LtM.A02;
                37K r50 = c3456LtM.A03;
                String str9 = c3456LtM.A08;
                String str10 = c3456LtM.A09;
                String str11 = c3456LtM.A06;
                String str12 = c3456LtM.A05;
                String str13 = c3456LtM.A07;
                String str14 = c3456LtM.A04;
                0YG r51 = c3456LtM.A01;
                String str15 = c3456LtM.A0A;
                View.OnClickListener onClickListener2 = c3456LtM.A00;
                View viewA01 = r49.A00();
                190.A03(99374);
                onClickListener2.onClick(viewA01);
                7ip.A00(fbUserSession5, 0Rv.A0E, str10);
                try {
                    i2 = Integer.parseInt(str11);
                    break;
                } catch (NumberFormatException unused) {
                    i2 = -1;
                }
                String strA0V = r50.A0V();
                if (strA0V != null) {
                    csz.A0q(str15, 0);
                    csz.A0q(str9, 0);
                    csz.A0q(str13, 0);
                    ((XLX) 195.A02(131381)).A00(fbUserSession5, WtJ.A02, WtI.A04, new McomThreadIds(str14, str13, strA0V, i2, str9, str10, str15), (ImmutableMap) null, 7Bq.A00(1377));
                    Bundle bundleA06 = 001.A06();
                    bundleA06.putParcelableArrayList("BUNDLE_KEY_CARRIERS", 001.A11(K5v.A00(r50)));
                    bundleA06.putString("BUNDLE_KEY_MESSAGE_THREAD_ID", str9);
                    bundleA06.putString("BUNDLE_KEY_ATTACHED_INVOICE_ID", str14);
                    bundleA06.putString("BUNDLE_KEY_SESSION_ID", str15);
                    bundleA06.putString("BUNDLE_KEY_BUYER_FIRST_NAME", str12);
                    bundleA06.putString("BUNDLE_KEY_LISTING_INVENTORY_TYPE", str13);
                    bundleA06.putInt("BUNDLE_KEY_BUYER_ID", i2);
                    bundleA06.putBoolean("BUNDLE_KEY_SHOULD_UPDATE_THREAD_LABEL", false);
                    MarkAsShippedShipmentDetailsFragment markAsShippedShipmentDetailsFragment = new MarkAsShippedShipmentDetailsFragment();
                    markAsShippedShipmentDetailsFragment.setArguments(bundleA06);
                    markAsShippedShipmentDetailsFragment.A1L(r51, 7Bq.A00(858));
                }
                return Unit.INSTANCE;
            case 75:
                1R7 r52 = Fv3.A0L(obj);
                C3456LtM c3456LtM2 = (C3456LtM) this.A01;
                FbUserSession fbUserSession6 = c3456LtM2.A02;
                View.OnClickListener onClickListener3 = c3456LtM2.A00;
                String str16 = c3456LtM2.A09;
                View viewA02 = r52.A00();
                190.A03(99374);
                onClickListener3.onClick(viewA02);
                7ip.A00(fbUserSession6, 0Rv.A0D, str16);
                return Unit.INSTANCE;
            case 76:
                ((C3101Lnd) this.A01).A02.onClick(Fv3.A0L(obj).A00());
                return Unit.INSTANCE;
            case 77:
                csz.A0n(obj);
                ANR.A0T(A02(this.A00, this.A01, 76)).A00(obj);
                return Unit.INSTANCE;
            case 78:
                C6608NOf.A02((2Vu) this.A00, 107);
                function0 = ((C2927Lkp) this.A01).A01;
                function0.invoke();
                return Unit.INSTANCE;
            case 79:
                MK1 mk1 = (MK1) obj;
                csz.A0n(mk1);
                C6614NOl.A04((2Vu) this.A00, mk1, 145);
                18l.A1V(mk1.A01, ((C2927Lkp) this.A01).A02);
                return Unit.INSTANCE;
            case 80:
                MZN mzn = (MZN) obj;
                csz.A0n(mzn);
                C3599Lvg c3599Lvg = (C3599Lvg) this.A01;
                View viewA03 = mzn.A00();
                7Gy r53 = c3599Lvg.A03;
                zAreEqual = false;
                if (r53 != null) {
                    MontageBucketPreview montageBucketPreview = r53.A08;
                    boolean zA01 = montageBucketPreview != null ? montageBucketPreview.A01() : false;
                    FbUserSession fbUserSession7 = c3599Lvg.A00;
                    boolean zA04 = ((1gy) 1DJ.A06(fbUserSession7, 98939)).A04("STORY_PREVIEW");
                    boolean zA1Y = 18k.A1Y(1B2.A06(), 72342633837506324L);
                    if (montageBucketPreview == null) {
                        zAreEqual = c3599Lvg.A02.EME(viewA03, r53);
                    } else {
                        if (zA01 && (zA04 || zA1Y)) {
                            zAreEqual = true;
                        }
                        String str17 = montageBucketPreview.A09.id;
                        if (!zAreEqual || str17 == null) {
                            zAreEqual = c3599Lvg.A02.EME(viewA03, r53);
                        } else {
                            zAreEqual = ((JU6) 1DJ.A06(fbUserSession7, 115831)).A00(str17, new HqO(viewA03, 26), C6569NMr.A03(r53, c3599Lvg, 118), C6571NMt.A02(viewA03, r53, c3599Lvg, 38));
                        }
                    }
                }
                return Boolean.valueOf(zAreEqual);
            case 81:
                1xS r54 = (1xS) obj;
                csz.A0n(r54);
                int i6 = r54.A00;
                02y r55 = (02y) r54.A01;
                7da r56 = (7da) r55.first;
                RankingLoggingItem rankingLoggingItem = (RankingLoggingItem) r55.second;
                User user = r56.A01;
                boolean z3 = false;
                if (!user.A0D() && !user.A0A() && !user.A03 && !user.A04) {
                    5Yo r57 = r56.A00;
                    if (r57.A01 || r57.A00 > 0) {
                        z3 = true;
                    }
                }
                if (!z3 || !((Set) this.A00).add(user.A0p)) {
                    return null;
                }
                csz.A0o(rankingLoggingItem);
                C2404LbR c2404LbR = new C2404LbR();
                c2404LbR.A02 = r56;
                c2404LbR.A01 = rankingLoggingItem;
                c2404LbR.A00 = i6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2404LbR;
            case 82:
                5aO r58 = (5aO) obj;
                20X r59 = Fv3.A0S(r58, 0);
                1Rt r310 = 2H1.A0s(r59, Fv5.A0m(), Fv5.A0o(), Fv5.A0t());
                C3152LoS c3152LoS = (C3152LoS) this.A01;
                Function1 function7 = (Function1) this.A00;
                ArrayList arrayListA0z = 001.A0z();
                String strA0I = 2ZT.A0I(r58, 2132030328);
                20V r115 = 20V.A08;
                2QF r116 = 2QF.A0B;
                MigColorScheme migColorScheme = c3152LoS.A03;
                arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, Fv6.A0M(r59, 2J6.A0H()), (2Qs) null, 2QN.A04, r116, (5Dq) null, r115, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, true, false));
                if (c3152LoS.A0C) {
                    int i7 = c3152LoS.A00;
                    List list7 = c3152LoS.A04;
                    csz.A0q(list7, 1);
                    MMT mmt = new MMT();
                    mmt.A00 = i7;
                    mmt.A01 = list7;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    1Rt r117 = 2H1.A02(r59);
                    AtomicLong atomicLong = dOp.A08;
                    dopA00 = new dOp(r117, 0Rv.A00, mmt, "AnimatedContent", C6608NOf.A01(115), C6608NOf.A01(18), (Function1) null, L81.A0K(function7, c3152LoS, 4));
                } else {
                    dopA00 = MRW.A00(c3152LoS.A01, migColorScheme, c3152LoS.A04, function7, c3152LoS.A0A, c3152LoS.A0B);
                }
                arrayListA0z.add(dopA00);
                return new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 83:
                Asl asl = (Asl) obj;
                csz.A0n(asl);
                C1731LCa c1731LCa = (C1731LCa) this.A01;
                float f2 = NestedScrollView.A0T;
                c1731LCa.A0L.A0u();
                c1731LCa.A0A = false;
                c1731LCa.A08 = AbstractC1602L6v.A18(c1731LCa.A08);
                C1731LCa.A04(c1731LCa, 1000L);
                ((NSH) this.A00).Ey8(asl);
                return Unit.INSTANCE;
            case 84:
                1RE r60 = AbstractC1601L6u.A0j(obj);
                C3652LwY c3652LwY = (C3652LwY) this.A01;
                Float fValueOf = Float.valueOf(c3652LwY.A00);
                int[] iArr = (int[]) this.A00;
                L81.A0L(r60, iArr, c3652LwY, new Object[]{fValueOf, iArr}, 6);
                return Unit.INSTANCE;
            case 85:
                function3 = ((C3562Lv5) this.A01).A08;
                obj2 = ((Qku) this.A00).A01;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 86:
                2J3 r61 = (2J3) obj;
                csz.A0q(r61, 0);
                C2853Ljd c2853Ljd = (C2853Ljd) this.A01;
                Fv4.A1E(c2853Ljd.A02, r61, (String) null, r61.A01);
                1Rt r62 = 20Y.A0G(Fv4.A0S(1Rt.A02, 2J6.A0I()), c2853Ljd.A00);
                AU4 au4 = AU3.A00;
                r61.A00(new 2JV(Fv8.A0T(2QL.A06(20Y.A0d(Fv6.A0U(r62, 2J6.A0d(9)), true)), 2J6.A0d(7)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), (String) null, 1);
                r61.A00(Fv6.A0k(1i4.A47, 1zw.A05, (1Rt) this.A00, 2sS.A05, c2853Ljd.A03), (String) null, 2);
                return Unit.INSTANCE;
            case 87:
                OMl oMl = (OMl) this.A01;
                User user2 = oMl.A05;
                ThreadSummary threadSummary = oMl.A02;
                InterfaceC6725NSt interfaceC6725NSt = oMl.A03;
                if (user2 != null) {
                    interfaceC6725NSt.FEp(user2);
                } else if (threadSummary != null) {
                    interfaceC6725NSt.EhU(threadSummary);
                }
                return Unit.INSTANCE;
            case 88:
                NTD ntd = ((C2930Lks) this.A01).A01;
                if (ntd != null) {
                    ntd.ETG();
                }
                return Unit.INSTANCE;
            case 89:
                1PO r63 = (1PO) obj;
                csz.A0q(r63, 0);
                int iA05 = AbstractC1601L6u.A05(r63);
                if (iA05 == 0) {
                    ((Iy2) this.A01).A04.invoke(true);
                    return true;
                }
                if (iA05 != 1 && iA05 != 3) {
                    return true;
                }
                18l.A1V(false, ((Iy2) this.A01).A04);
                if (r63.A00().getEventTime() - r63.A00().getDownTime() >= 200) {
                    return true;
                }
                4HW.A1R(this.A00);
                return true;
            case 90:
                long jUptimeMillis = SystemClock.uptimeMillis();
                2np r64 = (2np) this.A00;
                Number number = (Number) Fv3.A0u(r64);
                if (number == null || jUptimeMillis - number.longValue() > ViewConfiguration.getDoubleTapTimeout()) {
                    r64.A03(Long.valueOf(jUptimeMillis));
                } else {
                    r64.A00();
                    C3419Lsl c3419Lsl = (C3419Lsl) this.A01;
                    2Qp r65 = C3419Lsl.A08;
                    function3 = c3419Lsl.A02;
                    obj2 = c3419Lsl.A00.A06;
                    function3.invoke(obj2);
                }
                return Unit.INSTANCE;
            case 91:
                QqK qqK = (QqK) this.A01;
                Function1 function8 = qqK.A0M;
                2np r66 = (2np) this.A00;
                02y r67 = 02y.A00(obj, Long.valueOf(qqK.A01));
                if (!csz.areEqual(Fv3.A0u(r66), r67)) {
                    r66.A03(r67);
                    function8.invoke(obj);
                }
                return Unit.INSTANCE;
            case 92:
                ((ComponentTree) this.A01).A0U(obj != null ? new 2tA(Fv3.A0T(), L81.A0K(this.A00, obj, 10)) : AbstractC1600L6t.A0P());
                return Unit.INSTANCE;
            case 93:
                r3 = (2Vu) this.A01;
                objValueOf = this.A00;
                r3.A02(objValueOf);
                return Unit.INSTANCE;
            case 94:
                2np r68 = (2np) this.A00;
                1PX r69 = (1PX) this.A01;
                Dhj.A14(r68);
                r68.A00();
                Fv4.A1G(r69, 0.0f);
                return Unit.INSTANCE;
            case 95:
                int iA04 = Fv7.A04((2Vu) this.A00);
                C3438Lt4 c3438Lt4 = (C3438Lt4) this.A01;
                5jK r70 = C3438Lt4.A0C;
                function0 = iA04 == 0 ? c3438Lt4.A05 : c3438Lt4.A06;
                function0.invoke();
                return Unit.INSTANCE;
            case 96:
                2np r71 = (2np) this.A00;
                if (!Fv7.A1a(r71)) {
                    r71.A01();
                    function0 = ((C3565Lv8) this.A01).A06;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 97:
                if (18m.A1b(((C2933Lkv) this.A01).A04)) {
                    ((RqB) 195.A02(100231)).A04();
                    r2 = (2Vu) this.A00;
                    i = 154;
                    C6608NOf.A02(r2, i);
                }
                return Unit.INSTANCE;
            case 98:
                2Vu r72 = (2Vu) this.A00;
                objA0t = Fv3.A0t(4HX.A1X(r72));
                r72.A02(objA0t);
                function2 = ((C3527LuW) this.A01).A05;
                function2.invoke(objA0t);
                return Unit.INSTANCE;
            case 99:
                csz.A0n(obj);
                L8W.A04((2Vu) this.A00, obj, 67);
                r2 = (2Vu) this.A01;
                i = 161;
                C6608NOf.A02(r2, i);
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                1RE r73 = AbstractC1601L6u.A0j(obj);
                r73.A01 = true;
                C3644LwQ c3644LwQ = (C3644LwQ) this.A01;
                L81.A0L(r73, this.A00, c3644LwQ, new Object[]{c3644LwQ.A01}, 13);
                return Unit.INSTANCE;
            case 101:
                Uqe uqe = (Uqe) obj;
                csz.A0q(uqe, 0);
                MWW mww = (MWW) this.A00;
                if (uqe.A00 == 16) {
                    SearchEditText searchEditText = mww.A00;
                    if (searchEditText != null) {
                        SearchEditText.A02(searchEditText, false);
                    }
                    zAreEqual = true;
                } else {
                    zAreEqual = Uqe.A00(uqe);
                }
                return Boolean.valueOf(zAreEqual);
            case 102:
                C4626MXa c4626MXa = (C4626MXa) obj;
                csz.A0n(c4626MXa);
                NTE nte = ((C3472Ltc) this.A01).A00;
                CharSequence charSequence3 = c4626MXa.A01;
                csz.A0Z(charSequence3);
                nte.Eyh(charSequence3);
                return Unit.INSTANCE;
            case 103:
                1R5 r74 = (1R5) obj;
                csz.A0n(r74);
                if (r74.A00 == null) {
                    csz.A0x("view");
                    throw 0S4.createAndThrow();
                }
                return Unit.INSTANCE;
            case 104:
            case 105:
                return Unit.INSTANCE;
            case 106:
                1R7 r75 = Fv3.A0L(obj);
                C3624Lw5 c3624Lw5 = (C3624Lw5) this.A01;
                c3624Lw5.A03.Dk8(r75.A00(), c3624Lw5.A00, c3624Lw5.A01, c3624Lw5.A02);
                return Unit.INSTANCE;
            case 107:
                Uic uic3 = (Uic) obj;
                csz.A0n(uic3);
                Fv6.A1H(uic3, this.A00);
                C3386LsE c3386LsE = (C3386LsE) this.A01;
                int i8 = C3386LsE.A07;
                c3386LsE.A01.ES3(uic3.A00());
                return Unit.INSTANCE;
            case 108:
                Fv3.A1W(this.A00);
                function0 = ((C3235Lpn) this.A01).A01;
                function0.invoke();
                return Unit.INSTANCE;
            case 109:
                Fv3.A1X(this.A00);
                function0 = ((C3235Lpn) this.A01).A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 110:
                function3 = ((C3382LsA) this.A01).A05;
                if (function3 != null) {
                    obj2 = this.A00;
                    function3.invoke(obj2);
                }
                return Unit.INSTANCE;
            case 111:
                function3 = ((C3382LsA) this.A01).A04;
                if (function3 != null) {
                    obj2 = this.A00;
                    function3.invoke(obj2);
                }
                return Unit.INSTANCE;
            case 112:
                MIL mil = (MIL) this.A00;
                if (mil instanceof C3841Lzf) {
                    C3326LrG c3326LrG = (C3326LrG) this.A01;
                    long j5 = C3326LrG.A04;
                    LDP ldp = c3326LrG.A02;
                    String str18 = ((C3841Lzf) mil).A00;
                    csz.A0n(str18);
                    ldp.A08.A00(str18);
                    NHX.A00(ldp, str18, ViewModelKt.getViewModelScope(ldp), 7);
                }
                return Unit.INSTANCE;
            case 113:
                MIL mil2 = (MIL) this.A00;
                if (mil2 instanceof C3841Lzf) {
                    C3326LrG c3326LrG2 = (C3326LrG) this.A01;
                    long j6 = C3326LrG.A04;
                    c3326LrG2.A02.A01(((C3841Lzf) mil2).A00);
                }
                return Unit.INSTANCE;
            case 114:
                MZN mzn2 = (MZN) obj;
                csz.A0q(mzn2, 0);
                C3600Lvh c3600Lvh = (C3600Lvh) this.A01;
                View viewA04 = mzn2.A00();
                7Gy r76 = c3600Lvh.A03;
                boolean z4 = false;
                if (r76 != null) {
                    MontageBucketPreview montageBucketPreview2 = r76.A08;
                    boolean zA02 = montageBucketPreview2 != null ? montageBucketPreview2.A01() : false;
                    FbUserSession fbUserSession8 = c3600Lvh.A00;
                    1gy r77 = (1gy) 1DJ.A06(fbUserSession8, 98939);
                    String str19 = null;
                    try {
                        r14 = (1VZ) 1DJ.A06(fbUserSession8, 131094);
                        r14.A00.A02();
                    } catch (Exception e) {
                        0sS.A0I("InboxTrayStoryPreviewPog", "Story Preview startup diagnostic failed", e);
                        r14 = null;
                    }
                    boolean zA05 = r77.A04("STORY_PREVIEW");
                    boolean zA1Y2 = 18k.A1Y(1B2.A06(), 72342633837506324L);
                    if (montageBucketPreview2 != null && zA02 && (zA05 || zA1Y2)) {
                        z = true;
                    } else {
                        z = false;
                        if (montageBucketPreview2 != null) {
                        }
                        if (r14 != null) {
                            if (zA02 && str19 != null) {
                                z4 = true;
                            }
                            try {
                                r14.A00.A03(zA05, 4NS.A0M(new 02y[]{ANS.A10("content_eligible", z4), ANS.A10("mc_bypass_enabled", zA1Y2)}));
                            } catch (Exception e2) {
                                0sS.A0I("InboxTrayStoryPreviewPog", "Story Preview startup diagnostic failed", e2);
                            }
                        }
                        if (z || str19 == null) {
                            zAreEqual = c3600Lvh.A02.EME(viewA04, r76);
                        } else {
                            zAreEqual = ((JU6) 1DJ.A06(fbUserSession8, 115831)).A00(str19, new HqV(viewA04, 8), C1664L9f.A03(r76, c3600Lvh, 2), C6571NMt.A02(viewA04, r76, c3600Lvh, 50));
                        }
                    }
                    str19 = montageBucketPreview2.A09.id;
                    if (r14 != null) {
                        if (zA02) {
                            z4 = true;
                        }
                        r14.A00.A03(zA05, 4NS.A0M(new 02y[]{ANS.A10("content_eligible", z4), ANS.A10("mc_bypass_enabled", zA1Y2)}));
                    }
                    if (z) {
                        zAreEqual = c3600Lvh.A02.EME(viewA04, r76);
                    } else {
                        zAreEqual = c3600Lvh.A02.EME(viewA04, r76);
                    }
                    break;
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            case 115:
                C3104Lng c3104Lng = (C3104Lng) this.A01;
                PHB.A02(c3104Lng.A00, OdD.A02, c3104Lng.A07, c3104Lng.A06, c3104Lng.A05, c3104Lng.A04, false);
                ((MessengerBrowserLauncher) 190.A03(166016)).A0J(Fv3.A06(this.A00), 09E.A04(EQM.A00(18j.A00(838), "message_lightbox")), c3104Lng.A00, 4uX.A0m, Hso.A00);
                return Unit.INSTANCE;
            case 116:
                objA0t = ((C2388LbB) this.A00).A00;
                if (objA0t != null) {
                    function2 = ((C2859Ljj) this.A01).A03;
                    function2.invoke(objA0t);
                }
                return Unit.INSTANCE;
            case 117:
                C3636LwI.A09((Context) this.A00, ANR.A0u(obj));
                return Unit.INSTANCE;
            case 118:
                C3636LwI.A09((Context) this.A00, ANR.A0u(obj));
                return Unit.INSTANCE;
            case 119:
                1R7 r78 = Fv3.A0L(obj);
                C2861Ljl c2861Ljl = (C2861Ljl) this.A01;
                java.util.Map map2 = c2861Ljl.A02;
                aYi ayi = c2861Ljl.A01;
                View viewA05 = r78.A00();
                if (map2.containsKey(ayi)) {
                    Object obj8 = map2.get(ayi);
                    csz.A0p(obj8);
                    ((bEy) obj8).A04().onClick(viewA05);
                }
                return Unit.INSTANCE;
            case 120:
                1R7 r79 = Fv3.A0L(obj);
                View.OnClickListener onClickListener4 = ((C2773LiL) this.A01).A00;
                View viewA06 = r79.A00();
                if (onClickListener4 != null) {
                    onClickListener4.onClick(viewA06);
                }
                return Unit.INSTANCE;
            case 121:
                ((View.OnClickListener) this.A00).onClick(((PhotoPermissionRequestView) this.A01).A00);
                return Unit.INSTANCE;
            case 122:
                User user3 = (User) obj;
                csz.A0n(user3);
                ((Uis) 190.A03(180827)).A00((Context) this.A00, (FbUserSession) this.A01, (ThreadKey) null, user3, "notes_mention", (Function0) null, (Function0) null);
                return Unit.INSTANCE;
            case 123:
                C3105Lnh c3105Lnh = (C3105Lnh) this.A01;
                2np r80 = (2np) this.A00;
                AbstractC1603L6w.A1K(r80);
                r80.A00();
                NotesMusicGrootComponent.Companion.A00(c3105Lnh.A03, c3105Lnh.A07);
                return Unit.INSTANCE;
            case 124:
                ((C3532Lub) this.A01).A05.invoke(obj, Fv4.A0k(this.A00));
                return Unit.INSTANCE;
            case 125:
                int iA01 = 001.A00(obj);
                C3532Lub c3532Lub = (C3532Lub) this.A01;
                c3532Lub.A04.invoke(c3532Lub.A03.get(iA01), Fv4.A0k(this.A00));
                return Unit.INSTANCE;
            case 126:
                1PO r81 = (1PO) obj;
                zAreEqual = false;
                csz.A0q(r81, 0);
                if (AbstractC1601L6u.A05(r81) == 2) {
                    2np r82 = (2np) this.A01;
                    if (!Fv7.A1a(r82)) {
                        r82.A01();
                        ((C4690MZx) this.A00).A00(Unit.INSTANCE);
                    }
                }
                return Boolean.valueOf(zAreEqual);
            case 127:
                2Vu r83 = (2Vu) this.A00;
                if (4HX.A1X(r83)) {
                    r83.A01();
                    C3328LrI c3328LrI = (C3328LrI) this.A01;
                    long j7 = C3328LrI.A04;
                    C1789LFg c1789LFg = c3328LrI.A02.A00;
                    int i9 = C1789LFg.A0K;
                    Nsm nsm = c1789LFg.A04;
                    if (nsm != null) {
                        nsm.A1l("");
                    }
                    InputMethodManager inputMethodManager = c1789LFg.A01;
                    if (inputMethodManager == null) {
                        AbstractC1600L6t.A1G();
                        throw 0S4.createAndThrow();
                    }
                    LithoView lithoView = c1789LFg.A03;
                    inputMethodManager.hideSoftInputFromWindow(lithoView != null ? lithoView.getWindowToken() : null, 0);
                } else {
                    C3328LrI c3328LrI2 = (C3328LrI) this.A01;
                    long j8 = C3328LrI.A04;
                    c3328LrI2.A02.A00.EPP();
                }
                return Unit.INSTANCE;
            case 128:
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                csz.A0n(abstractCollection);
                NotesSettingsCreationController notesSettingsCreationController = (NotesSettingsCreationController) this.A01;
                ArrayList arrayListA02 = 39B.A02(abstractCollection);
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(Long.valueOf(((ThreadKey) it.next()).A12()));
                }
                notesSettingsCreationController.A01 = arrayListA02;
                1G5 r84 = (1G5) this.A00;
                int size = abstractCollection.size();
                C2544LeS c2544LeS = new C2544LeS();
                c2544LeS.A00 = size;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r84.element = c2544LeS;
                return Unit.INSTANCE;
            case 129:
                C3169Loj c3169Loj = (C3169Loj) this.A01;
                65P r85 = (65P) this.A00;
                190.A03(116080);
                Context contextA05 = Fv3.A05(r85);
                User user4 = c3169Loj.A0B;
                FbUserSession fbUserSession9 = c3169Loj.A04;
                boolean zA1U = 18m.A1U(contextA05, user4);
                csz.A0q(fbUserSession9, 2);
                18w r86 = 18w.A00(131424);
                18w r87 = 18w.A00(246847);
                1EB.A00(contextA05, 116078);
                C5764MvA c5764MvA = new C5764MvA(c3169Loj);
                0YG r88 = c3169Loj.A01;
                int i10 = c3169Loj.A00;
                2qm r118 = c3169Loj.A06;
                int iOrdinal = r118.ordinal();
                3FW r119 = iOrdinal != zA1U ? iOrdinal != 2 ? 3FW.A03 : 3FW.A04 : 3FW.A01;
                csz.A0q(r88, zA1U ? 1 : 0);
                r87.get();
                eSf esf = new eSf(contextA05, fbUserSession9, user4, zA1U ? 1 : 0);
                if (JYT.A00()) {
                    HideContactNuxFragment hideContactNuxFragmentA03 = HideContactNuxFragment.A03(r119, user4, "note_consumption", i10);
                    hideContactNuxFragmentA03.A04 = esf;
                    hideContactNuxFragmentA03.A03 = c5764MvA;
                    hideContactNuxFragmentA03.A1L(r88, "hide_contact_confirmation_nux_fragment");
                } else {
                    r86.get();
                    C4923Mds.A00(contextA05, r119, fbUserSession9, c5764MvA, esf, user4, "note_consumption", i10);
                }
                c3169Loj.A0C.invoke();
                4ax r120 = c3169Loj.A09;
                8eU r89 = c3169Loj.A02;
                UAF uaf = c3169Loj.A03;
                boolean z5 = c3169Loj.A0E;
                Note note = c3169Loj.A08;
                4ax.A06(2lG.A11, r89, 2bM.A0D, uaf, 2bQ.A16, r118, r120, (Integer) null, i10, note.A05, 7Bs.A07(user4), note.A07, z5, c3169Loj.A0D);
                return Unit.INSTANCE;
            case 130:
                C3169Loj c3169Loj2 = (C3169Loj) this.A01;
                InterfaceC0804Kpu interfaceC0804KpuA00 = ((7gs) 190.A03(99372)).A00(Fv3.A05((65P) this.A00));
                FbUserSession fbUserSession10 = c3169Loj2.A04;
                0YG r90 = c3169Loj2.A01;
                ThreadKey threadKey = c3169Loj2.A05;
                Note note2 = c3169Loj2.A08;
                long j9 = note2.A05;
                interfaceC0804KpuA00.FtG(r90, fbUserSession10, threadKey, Long.valueOf(j9));
                c3169Loj2.A0C.invoke();
                4ax.A06(2lG.A1f, c3169Loj2.A02, 2bM.A0D, c3169Loj2.A03, 2bQ.A0X, c3169Loj2.A06, c3169Loj2.A09, (Integer) null, c3169Loj2.A00, j9, 7Bs.A07(c3169Loj2.A0B), note2.A07, c3169Loj2.A0E, c3169Loj2.A0D);
                return Unit.INSTANCE;
            case 131:
                C3119Lnv c3119Lnv = (C3119Lnv) this.A01;
                2Gk r91 = (2Gk) this.A00;
                4ax r92 = c3119Lnv.A07;
                long j10 = c3119Lnv.A01;
                r92.A0M(2bM.A0D, 2bQ.A0k, j10, c3119Lnv.A00);
                AbstractC4495MRv.A00(r91.A0D.A0B, c3119Lnv.A02, c3119Lnv.A04, c3119Lnv.A06, C1617L7k.A04(c3119Lnv, 143), j10);
                return Unit.INSTANCE;
            case 132:
                C3119Lnv c3119Lnv2 = (C3119Lnv) this.A01;
                2Gk r93 = (2Gk) this.A00;
                4ax r94 = c3119Lnv2.A07;
                long j11 = c3119Lnv2.A01;
                r94.A0N(2bQ.A0k, j11, c3119Lnv2.A00);
                ((7gs) 190.A03(99372)).A00(r93.A0D.A0B).FtG(c3119Lnv2.A03, c3119Lnv2.A04, c3119Lnv2.A05, Long.valueOf(j11));
                18l.A1V(false, c3119Lnv2.A08);
                return Unit.INSTANCE;
            case 133:
                C3044Lmi c3044Lmi = (C3044Lmi) this.A01;
                InterfaceC0804Kpu interfaceC0804KpuA01 = ((7gs) 190.A03(99372)).A00(Fv3.A05((65P) this.A00));
                4ax r95 = c3044Lmi.A05;
                NotePromptResponse notePromptResponse = c3044Lmi.A04;
                long j12 = notePromptResponse.A01;
                r95.A0N(2bQ.A0l, j12, AbstractC1603L6w.A08(notePromptResponse.A03));
                interfaceC0804KpuA01.FtG(c3044Lmi.A00, c3044Lmi.A01, c3044Lmi.A02, Long.valueOf(j12));
                function0 = c3044Lmi.A06;
                function0.invoke();
                return Unit.INSTANCE;
            case 134:
                csz.A0n(obj);
                4ax r96 = (4ax) ANS.A0j(this.A00);
                C3135LoB c3135LoB = (C3135LoB) this.A01;
                GDF gdf = c3135LoB.A03;
                8eU r97 = gdf.A03;
                Integer num3 = gdf.A0A;
                UAF uaf2 = gdf.A04;
                boolean z6 = gdf.A0C;
                long j13 = c3135LoB.A02.A05;
                long jA0H = AbstractC1602L6v.A0H(gdf);
                long j14 = c3135LoB.A02.A07;
                GDF gdf2 = c3135LoB.A03;
                4ax.A07(r97, uaf2, 2bQ.A0X, gdf2.A00(), r96, (C2407LbU) null, num3, gdf2.A00, j13, jA0H, j14, z6, gdf2.A0B, true);
                return Unit.INSTANCE;
            case 135:
                qkS = (QkS) obj;
                csz.A0n(qkS);
                NotesCreationFragment.A0Y((NotesCreationFragment) this.A01);
                zAreEqual = ((InterfaceC6726NSu) this.A00).Fsp(qkS);
                return Boolean.valueOf(zAreEqual);
            case 136:
                Throwable th = (Throwable) obj;
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A01;
                Dialog dialog = (Dialog) notesCreationFragment.A1F.getValue();
                if (th != null) {
                    dialog.dismiss();
                    C5218Mjw.A00.A01((Activity) this.A00, C2461LcT.A00(th));
                } else {
                    dialog.dismiss();
                    NotesCreationFragment.A0a(notesCreationFragment);
                    190.A03(213720);
                    Context context3 = notesCreationFragment.A00;
                    if (context3 == null) {
                        csz.A0x("context");
                        throw 0S4.createAndThrow();
                    }
                    AbstractC1600L6t.A1I(context3, 2132033217);
                }
                return Unit.INSTANCE;
            case 137:
                NotesCreationFragment.A0K(C2524Lds.A03((C2524Lds) this.A00, null, null, null, null, (List) obj, 65023, false, false, false, false), (NotesCreationFragment) this.A01);
                return Unit.INSTANCE;
            case 138:
                Uic uic4 = (Uic) obj;
                csz.A0n(uic4);
                Fv6.A1H(uic4, this.A00);
                ((C3619Lw0) this.A01).A0G.FB8(uic4.A00());
                return Unit.INSTANCE;
            case 139:
                2lG r98 = (2lG) this.A00;
                if (r98 != null) {
                    C3348Lrc c3348Lrc = (C3348Lrc) this.A01;
                    4aA r99 = c3348Lrc.A02;
                    2bM r100 = 2bM.A0s;
                    C2524Lds c2524Lds = c3348Lrc.A03;
                    r99.A0A(r98, c2524Lds.A00, c2524Lds.A01, r100, (Long) null);
                }
                return Unit.INSTANCE;
            case 140:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                C3106Lni c3106Lni = (C3106Lni) this.A01;
                c3106Lni.A08.invoke(bool2);
                if (zBooleanValue2) {
                    ((4aA) ((0Jy) this.A00).DRE()).A0C(c3106Lni.A03.A01);
                }
                return Unit.INSTANCE;
            case 141:
                C3045Lmj c3045Lmj = (C3045Lmj) this.A01;
                4ax r101 = c3045Lmj.A04;
                NotePrompt notePrompt = c3045Lmj.A03;
                r101.A0G(notePrompt.A03, AbstractC1603L6w.A08(notePrompt.A06));
                r1 = ((65P) this.A00).BMg();
                r0 = c3045Lmj.A01;
                APp.A09(r1, r0);
                return Unit.INSTANCE;
            case 142:
                Uic uic5 = (Uic) obj;
                csz.A0n(uic5);
                Fv6.A1H(uic5, this.A00);
                ((C3145LoL) this.A01).A09.FB8(uic5.A00());
                return Unit.INSTANCE;
            case 143:
            case 144:
            case 145:
            case 146:
            default:
                function3 = (Function1) this.A00;
                obj2 = ((AbstractC4854Mcl) this.A01).A03;
                function3.invoke(obj2);
                return Unit.INSTANCE;
            case 147:
                Bundle bundle = (Bundle) this.A00;
                bundle.putSerializable("notes_nux_result_action", EnumC4072MAs.Dismiss);
                09m r102 = (09m) this.A01;
                r102.getParentFragmentManager().A1T("notes_nux_result_key", bundle);
                r102.A1O();
                return Unit.INSTANCE;
            case 148:
                Uic uic6 = (Uic) obj;
                csz.A0n(uic6);
                String strA01 = uic6.A00();
                ANR.A1M(this.A00, strA01);
                ((C3617Lvy) this.A01).A0D.invoke(strA01);
                return Unit.INSTANCE;
            case 149:
            case 150:
                int iA02 = 001.A00(obj);
                2np r103 = (2np) this.A01;
                r3 = (2Vu) this.A00;
                if (iA02 > 0 && Math.abs(iA02 - AbstractC1602L6v.A0C(r103)) > 2) {
                    objValueOf = Integer.valueOf(iA02);
                    r103.A03(objValueOf);
                    r3.A02(objValueOf);
                }
                return Unit.INSTANCE;
            case 151:
                1PO r104 = (1PO) obj;
                csz.A0n(r104);
                zAreEqual = ((MMF) this.A00).A00(r104.A00(), r104.A01(), ((C2863Ljn) this.A01).A03);
                return Boolean.valueOf(zAreEqual);
            case 152:
                csz.A0n(obj);
                fumVar2 = ((C3633LwF) this.A01).A0L;
                fumVar2.invoke(this.A00, obj);
                return Unit.INSTANCE;
            case 153:
                fumVar2 = ((C3633LwF) this.A01).A0K;
                fumVar2.invoke(this.A00, obj);
                return Unit.INSTANCE;
            case 154:
            case 155:
                Dhh.A1G(this.A00);
                C5326MmW c5326MmW = (C5326MmW) this.A01;
                if (c5326MmW != null) {
                    c5326MmW.A08();
                }
                return Unit.INSTANCE;
            case 156:
                qkS = (QkS) obj;
                csz.A0n(qkS);
                C1791LFi c1791LFi = (C1791LFi) this.A01;
                C1791LFi.A0T(c1791LFi);
                C1791LFi.A0S(c1791LFi);
                zAreEqual = ((InterfaceC6726NSu) this.A00).Fsp(qkS);
                return Boolean.valueOf(zAreEqual);
            case 157:
                List list8 = (List) obj;
                csz.A0n(list8);
                C2353Lac c2353Lac = (C2353Lac) this.A00;
                C5421Mpc c5421Mpc = c2353Lac.A02;
                List list9 = c5421Mpc.A0C;
                list9.clear();
                list9.addAll(list8);
                c5421Mpc.A02 = null;
                C4712MaO c4712MaO = c5421Mpc.A01;
                if (c4712MaO != null) {
                    c4712MaO.A00();
                }
                C1791LFi.A06((C1791LFi) this.A01).A0i(c2353Lac.A03, list8);
                return Unit.INSTANCE;
            case 158:
                1RE r105 = AbstractC1601L6u.A0j(obj);
                C3683Lx3 c3683Lx3 = (C3683Lx3) this.A01;
                r105.A02(new NmB(this.A00, c3683Lx3, 21), new Object[]{c3683Lx3.A01, Integer.valueOf(c3683Lx3.A00)});
                return Unit.INSTANCE;
            case 159:
                78v r106 = (78v) obj;
                csz.A0n(r106);
                AbstractC1600L6t.A1X(this.A01, r106);
                if (Fv7.A1a((2np) this.A00)) {
                    r106.FcU(0.0f);
                    r106.FL5();
                }
                return Unit.INSTANCE;
            case 160:
                r1 = ((2Gk) this.A01).A0D;
                r0 = (1Pz) this.A00;
                APp.A09(r1, r0);
                return Unit.INSTANCE;
            case 161:
                StatusElementModel statusElementModel = (StatusElementModel) obj;
                csz.A0n(statusElementModel);
                Object obj9 = this.A00;
                if (obj9 == null || (fumVar = ((C3192Lp6) this.A01).A0J) == null) {
                    Function1 function9 = ((C3192Lp6) this.A01).A0D;
                    M1N m1n = new M1N();
                    m1n.A00 = statusElementModel;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function9.invoke(m1n);
                } else {
                    fumVar.invoke(obj9, statusElementModel);
                }
                return Unit.INSTANCE;
            case 162:
                C2451LcI c2451LcI = (C2451LcI) obj;
                csz.A0n(c2451LcI);
                for (Object obj10 : (List) this.A01) {
                    if (csz.areEqual(((C2451LcI) obj10).A02, c2451LcI.A02)) {
                        if (obj10 != null) {
                            ANR.A1M(this.A00, obj10);
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            case 163:
                C2451LcI c2451LcI2 = (C2451LcI) obj;
                csz.A0n(c2451LcI2);
                Iterator it2 = ((List) this.A00).iterator();
                do {
                    if (it2.hasNext()) {
                        next = it2.next();
                    }
                    return Unit.INSTANCE;
                } while (!csz.areEqual(((C2451LcI) next).A02, c2451LcI2.A02));
                if (next != null) {
                    function1 = ((C3192Lp6) this.A01).A0G;
                    if (function1 != null) {
                        function1.invoke(next);
                    }
                }
                return Unit.INSTANCE;
            case 164:
                C2451LcI c2451LcI3 = (C2451LcI) QJb.A13((List) this.A01, 001.A00(obj));
                zAreEqual = csz.areEqual(c2451LcI3 != null ? c2451LcI3.A02 : null, Fv4.A0k(this.A00));
                return Boolean.valueOf(zAreEqual);
            case 165:
                function0 = (Function0) obj;
                csz.A0n(function0);
                if (18m.A1b((Function0) this.A00)) {
                    function0 = (Function0) this.A01;
                }
                function0.invoke();
                return Unit.INSTANCE;
            case 166:
                C3588LvV c3588LvV = (C3588LvV) this.A01;
                2Vu r107 = (2Vu) this.A00;
                if (!4HX.A1X(r107) && (interfaceC6743NTl = c3588LvV.A00) != null) {
                    L82.A02(r107, 36);
                    interfaceC6743NTl.F3X(new C5849MwY(r107));
                }
                return Unit.INSTANCE;
            case 167:
                InterfaceC6743NTl interfaceC6743NTl2 = ((C3625Lw6) this.A01).A01;
                if (interfaceC6743NTl2 != null) {
                    interfaceC6743NTl2.EUb();
                }
                return Unit.INSTANCE;
            case 168:
                InterfaceC6743NTl interfaceC6743NTl3 = ((C3625Lw6) this.A01).A01;
                if (interfaceC6743NTl3 != null) {
                    interfaceC6743NTl3.FB2();
                }
                return Unit.INSTANCE;
            case 169:
                InterfaceC6743NTl interfaceC6743NTl4 = ((C3625Lw6) this.A01).A01;
                if (interfaceC6743NTl4 != null) {
                    interfaceC6743NTl4.F5e();
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6616NOn(2Vu r2, C3439Lt5 c3439Lt5, int i) {
        super(1);
        this.$t = i;
        if (61 - i != 0) {
            this.A01 = c3439Lt5;
            this.A00 = r2;
        } else {
            this.A00 = r2;
            this.A01 = c3439Lt5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6616NOn(2Vu r2, Function1 function1, int i) {
        super(1);
        this.$t = i;
        switch (i) {
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                this.A01 = function1;
                this.A00 = r2;
                break;
            default:
                this.A00 = r2;
                this.A01 = function1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6616NOn(C2743Lhr c2743Lhr, Function1 function1, int i) {
        super(1);
        this.$t = i;
        if (10 - i != 0) {
            this.A00 = function1;
            this.A01 = c2743Lhr;
        } else {
            this.A01 = c2743Lhr;
            this.A00 = function1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6616NOn(Object obj, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6616NOn(C4343MLo c4343MLo, Function1 function1, int i) {
        super(1);
        this.$t = i;
        if (48 - i != 0) {
            this.A01 = c4343MLo;
            this.A00 = function1;
        } else {
            this.A00 = function1;
            this.A01 = c4343MLo;
        }
    }
}
