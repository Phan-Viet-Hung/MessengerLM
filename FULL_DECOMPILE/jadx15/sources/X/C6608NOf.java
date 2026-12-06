package X;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchMessage;
import com.facebook.xapp.messaging.feature.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import java.text.BreakIterator;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6608NOf extends Vuw implements Function1 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6608NOf(int i) {
        super(1);
        this.$t = i;
    }

    public static Long A00(Object obj) {
        C2488Lcw c2488Lcw = (C2488Lcw) obj;
        csz.A0n(c2488Lcw);
        return Long.valueOf(c2488Lcw.A00);
    }

    public static C6608NOf A01(int i) {
        return new C6608NOf(i);
    }

    public static void A02(2Vu r1, int i) {
        r1.A04(new C6608NOf(i));
    }

    public static void A03(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(new C2466Lca((9ef) it.next()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:136:0x0418  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14, types: [X.Ldn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v15, types: [X.Ldn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v41, types: [java.lang.Object, java.lang.String] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        View view;
        View viewFindViewWithTag;
        View viewFindViewWithTag2;
        ML3 ml3;
        Integer num;
        boolean z;
        long j;
        1MK r7;
        60O r9;
        Integer num2;
        5jK r6;
        Xz7 xz7A0f;
        Function1 function1;
        NN0 nn0;
        long jA03;
        Yh4 yh4;
        long jA04;
        Yh4 yh5;
        long jA05;
        Integer num3;
        long j2;
        1MK r8;
        60O r10;
        Integer num4;
        Function1 function2;
        Xz7 xz7;
        int i;
        View view2;
        switch (this.$t) {
            case 0:
            case 14:
            case 38:
            case 103:
            case 104:
            case 155:
            case 168:
                return Dhj.A0i(Byte.valueOf(((Number) obj).byteValue()));
            case TonePalette.NEUTRAL /* 1 */:
            case 4:
            case 5:
            case 9:
            case 10:
            case 24:
            case 35:
            case 36:
            case 57:
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
            case 111:
            case 116:
            case 132:
            case 134:
            case 140:
            case 141:
            case 162:
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 6:
            case 19:
            case 81:
            case 169:
                return Fv3.A0t(001.A1V(obj));
            case 7:
                MM6 mm6 = (MM6) obj;
                csz.A0n(mm6);
                return Short.valueOf(mm6.A00.A0K);
            case 8:
                MM6 mm7 = (MM6) obj;
                csz.A0n(mm7);
                return Long.valueOf(-(mm7.A00.A07 / 1000000));
            case 11:
                C5115MhF c5115MhF = (C5115MhF) obj;
                ANT.A1A(c5115MhF);
                Object parent = c5115MhF.A01().getParent();
                if ((parent instanceof View) && (view = (View) parent) != null && (viewFindViewWithTag = view.findViewWithTag("fds_bottom_add_on")) != null) {
                    c5115MhF.A03().A02.setTraversalAfter(viewFindViewWithTag);
                }
                return Unit.INSTANCE;
            case 12:
                6f1 r12 = (6f1) obj;
                csz.A0q(r12, 0);
                AccessibilityEvent accessibilityEvent = r12.A02;
                if (accessibilityEvent == null) {
                    csz.A0x("event");
                    throw 0S4.createAndThrow();
                }
                if (accessibilityEvent.getEventType() == 32768) {
                    View view3 = r12.A00;
                    if (view3 == null) {
                        csz.A0x("child");
                        throw 0S4.createAndThrow();
                    }
                    int width = view3.getWidth();
                    View view4 = r12.A00;
                    if (view4 == null) {
                        csz.A0x("child");
                        throw 0S4.createAndThrow();
                    }
                    view3.requestRectangleOnScreen(new Rect(0, 0, width, view4.getHeight()));
                }
                0JY r3 = r12.A03;
                if (r3 == null) {
                    csz.A0x("superDelegate");
                    throw 0S4.createAndThrow();
                }
                ViewGroup viewGroup = r12.A01;
                if (viewGroup == null) {
                    csz.A0x("host");
                    throw 0S4.createAndThrow();
                }
                View view5 = r12.A00;
                if (view5 == null) {
                    csz.A0x("child");
                    throw 0S4.createAndThrow();
                }
                AccessibilityEvent accessibilityEvent2 = r12.A02;
                if (accessibilityEvent2 != null) {
                    return Boolean.valueOf(r3.onRequestSendAccessibilityEvent(viewGroup, view5, accessibilityEvent2));
                }
                csz.A0x("event");
                throw 0S4.createAndThrow();
            case 13:
                C5115MhF c5115MhF2 = (C5115MhF) obj;
                ANT.A1A(c5115MhF2);
                if (c5115MhF2.A01().getParent() == null || !(c5115MhF2.A01().getParent() instanceof View)) {
                    viewFindViewWithTag2 = null;
                } else {
                    Object parent2 = c5115MhF2.A01().getParent();
                    csz.A0t(parent2, 18j.A00(2));
                    viewFindViewWithTag2 = ((View) parent2).findViewWithTag("fds_headline_text_component");
                }
                c5115MhF2.A03().A02.setTraversalAfter(viewFindViewWithTag2);
                return null;
            case 15:
                return new LN9(7Br.A0P(obj));
            case 16:
            case 17:
            case 89:
            case 92:
            case 146:
            case 147:
                return Integer.valueOf(001.A00(obj));
            case 18:
                return obj;
            case 20:
                return A00(obj);
            case 21:
                return A00(obj);
            case 22:
                return A00(obj);
            case 23:
                C2368Lar c2368Lar = (C2368Lar) obj;
                csz.A0n(c2368Lar);
                return c2368Lar.A00.A02;
            case 25:
                return A00(obj);
            case 26:
                return A00(obj);
            case 27:
                return A00(obj);
            case 28:
            case 31:
            case 34:
            case 51:
            case 56:
            case 63:
            case 68:
            case 101:
            case 129:
            case 131:
            case 164:
            case 165:
                return 001.A0L();
            case 29:
            case 30:
            case 32:
            case 33:
            case 54:
            case 64:
            case 65:
            case 67:
            case 80:
            case 102:
            case 107:
            case 124:
            case 128:
            case 130:
            case 150:
            case 152:
            case 163:
                return 001.A0M();
            case 37:
                PsiSearchMessage psiSearchMessage = (PsiSearchMessage) obj;
                csz.A0n(psiSearchMessage);
                return psiSearchMessage.A03;
            case 39:
                if (obj == 0) {
                    return EnumC4060MAf.FAILED;
                }
                return obj;
            case 40:
                C2522Ldn c2522Ldn = (C2522Ldn) obj;
                csz.A0n(c2522Ldn);
                return c2522Ldn.A00();
            case 41:
                C2522Ldn c2522Ldn2 = (C2522Ldn) obj;
                csz.A0n(c2522Ldn2);
                return c2522Ldn2.A00();
            case 42:
                C2522Ldn c2522Ldn3 = (C2522Ldn) obj;
                csz.A0n(c2522Ldn3);
                return c2522Ldn3.A00();
            case 43:
                C2522Ldn c2522Ldn4 = (C2522Ldn) obj;
                csz.A0n(c2522Ldn4);
                return c2522Ldn4.A00();
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                return C2522Ldn.A02;
            case 45:
            case 46:
            case 52:
            case 59:
            case 70:
            case 71:
            case 73:
            case 75:
            case 76:
            case 88:
            case 117:
            case 136:
            case 137:
            case 139:
            case 154:
                return AbstractC1600L6t.A0x(001.A00(obj));
            case 47:
                return Long.valueOf(001.A04(obj) + 1);
            case 48:
                obj = (C2522Ldn) obj;
                csz.A0q((Object) obj, 0);
                if (obj.A01) {
                    EnumC4061MAg enumC4061MAg = obj.A00;
                    if (enumC4061MAg == EnumC4061MAg.COMPLETE) {
                        return new C2522Ldn(enumC4061MAg, false);
                    }
                    return C2522Ldn.A02;
                }
                return obj;
            case 49:
                obj = (C2522Ldn) obj;
                csz.A0n((Object) obj);
                if (!obj.A01) {
                    return new C2522Ldn(obj.A00, true);
                }
                return obj;
            case 50:
            case 53:
            case 60:
            case 61:
            case 72:
            case 74:
            case 113:
                Dhg.A1I(obj);
                return 18l.A0X();
            case 55:
            case 62:
            case 66:
            case 127:
            default:
                return null;
            case 58:
                02y r13 = (02y) obj;
                csz.A0n(r13);
                return r13.first;
            case 69:
            case 114:
                Dhg.A1I(obj);
                return 1;
            case 77:
                return Integer.valueOf((int) (001.A00(obj) * 0.4f));
            case 78:
                return Integer.valueOf(-((int) (001.A00(obj) * 0.4f)));
            case 79:
                C2498Ld9 c2498Ld9 = (C2498Ld9) obj;
                csz.A0n(c2498Ld9);
                int i2 = c2498Ld9.A00 + 1;
                MBI mbi = c2498Ld9.A01;
                csz.A0o(mbi);
                C2498Ld9 c2498Ld10 = new C2498Ld9();
                c2498Ld10.A00 = i2;
                c2498Ld10.A01 = mbi;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2498Ld10;
            case 82:
                ml3 = (ML3) obj;
                csz.A0q(ml3, 0);
                Object obj2 = ml3.A02;
                Object obj3 = ml3.A03;
                boolean zA1Q = 18m.A1Q(obj2, obj3);
                1BH r1 = 1BH.A03;
                if (obj2 == r1 && obj3 == 1BH.A05) {
                    num = 0Rv.A00;
                } else {
                    num = (obj2 == 1BH.A05 && obj3 == r1) ? 0Rv.A01 : 0Rv.A0C;
                }
                int iIntValue = num.intValue();
                z = true;
                if (iIntValue != 0) {
                    if (iIntValue == zA1Q) {
                        j = 200;
                        r7 = 1MK.A05;
                        r9 = 4xw.A00(1MO.A03(200L));
                        num2 = 0Rv.A0N;
                    }
                    return Unit.INSTANCE;
                }
                j = 200;
                r7 = 1MK.A05;
                r9 = 4xw.A00(1MO.A03(200L));
                num2 = 0Rv.A0C;
                ml3.A00 = r9.A00(4xw.A03(num2, A01(16), 1MO.A07(r7, j)));
                r6 = 4xw.A04(1MO.A07(r7, j));
                long jA07 = 1MO.A07(r7, j);
                C6608NOf c6608NOfA01 = A01(17);
                xz7A0f = AbstractC1602L6v.A0f(jA07);
                int iIntValue2 = num2.intValue();
                function1 = null;
                nn0 = iIntValue2 != 2 ? new NN0(c6608NOfA01, -1, 1) : new NN0(c6608NOfA01, -1, 0);
                ml3.A01 = r6.A00(new 5jK(new 4pG(function1, new 5XL(xz7A0f, function1, nn0, z))));
                return Unit.INSTANCE;
            case 83:
                AoU aoU = (AoU) obj;
                csz.A0n(aoU);
                if (001.A1V(aoU.A00)) {
                    jA03 = 1MO.A03(100L);
                    C5013MfM c5013MfM = Yh4.A00;
                    yh4 = C5013MfM.A01;
                } else {
                    jA03 = 1MO.A03(150L);
                    C5013MfM c5013MfM2 = Yh4.A00;
                    yh4 = C5013MfM.A02;
                }
                return new Xz7(yh4, jA03, 0L);
            case 84:
                AoU aoU2 = (AoU) obj;
                csz.A0n(aoU2);
                if (001.A1V(aoU2.A00)) {
                    jA04 = 1MO.A03(73L);
                    C5013MfM c5013MfM3 = Yh4.A00;
                    yh5 = C5013MfM.A00;
                    jA05 = 1MO.A03(122L);
                } else {
                    jA04 = 1MO.A03(150L);
                    C5013MfM c5013MfM4 = Yh4.A00;
                    yh5 = C5013MfM.A02;
                    jA05 = 0;
                }
                return new Xz7(yh5, jA04, jA05);
            case 85:
                ml3 = (ML3) obj;
                csz.A0q(ml3, 0);
                boolean zA1V = 001.A1V(ml3.A02);
                boolean zA1V2 = 001.A1V(ml3.A03);
                if (zA1V) {
                    if (zA1V2) {
                        num3 = 0Rv.A0C;
                    } else {
                        num3 = 0Rv.A01;
                    }
                } else if (zA1V2) {
                    num3 = 0Rv.A00;
                } else {
                    num3 = 0Rv.A0C;
                }
                int iIntValue3 = num3.intValue();
                z = true;
                if (iIntValue3 != 0) {
                    if (iIntValue3 == 1) {
                        j2 = 200;
                        r8 = 1MK.A05;
                        r10 = 4xw.A00(1MO.A03(200L));
                        num4 = 0Rv.A0N;
                    }
                    return Unit.INSTANCE;
                }
                j2 = 200;
                r8 = 1MK.A05;
                r10 = 4xw.A00(1MO.A03(200L));
                num4 = 0Rv.A0C;
                ml3.A00 = r10.A00(4xw.A03(num4, A01(16), 1MO.A07(r8, j2)));
                r6 = 4xw.A04(1MO.A07(r8, j2));
                long jA08 = 1MO.A07(r8, j2);
                C6608NOf c6608NOfA02 = A01(17);
                xz7A0f = AbstractC1602L6v.A0f(jA08);
                int iIntValue4 = num4.intValue();
                function1 = null;
                nn0 = iIntValue4 != 2 ? new NN0(c6608NOfA02, -1, 1) : new NN0(c6608NOfA02, -1, 0);
                ml3.A01 = r6.A00(new 5jK(new 4pG(function1, new 5XL(xz7A0f, function1, nn0, z))));
                return Unit.INSTANCE;
            case 86:
                long jA06 = 1MO.A03(200L);
                C5013MfM c5013MfM5 = Yh4.A00;
                return new Xz7(C5013MfM.A01, jA06, 0L);
            case 87:
                AoU aoU3 = (AoU) obj;
                csz.A0q(aoU3, 0);
                1MK r2 = 1MK.A05;
                jA04 = 1MO.A07(r2, 150L);
                C5013MfM c5013MfM6 = Yh4.A00;
                yh5 = C5013MfM.A03;
                jA05 = 001.A1V(aoU3.A00) ? 1MO.A07(r2, 60L) : 1MO.A06(r2, 0);
                return new Xz7(yh5, jA04, jA05);
            case 90:
            case 91:
                return Integer.valueOf((-001.A00(obj)) / 4);
            case 93:
                ML3 ml4 = (ML3) obj;
                csz.A0q(ml4, 0);
                Object obj4 = ml4.A03;
                EnumC4063MAi enumC4063MAi = EnumC4063MAi.PREFERENCES;
                long jA00 = 1MO.A00(250);
                C5013MfM c5013MfM7 = Yh4.A00;
                Yh4 yh6 = C5013MfM.A02;
                Xz7 xz8 = new Xz7(yh6, jA00, 0L);
                if (obj4 == enumC4063MAi) {
                    function2 = null;
                    ml4.A00 = new 60O(new 4pG((6Zw) null, new 5XL(xz8, A01(89), (Function1) null, false)));
                    xz7 = new Xz7(yh6, 1MO.A00(250), 0L);
                    i = 90;
                } else {
                    function2 = null;
                    ml4.A00 = new 60O(new 4pG((6Zw) null, new 5XL(xz8, A01(91), (Function1) null, false)));
                    xz7 = new Xz7(yh6, 1MO.A00(250), 0L);
                    i = 92;
                }
                ml4.A01 = new 5jK(new 4pG(function2, new 5XL(xz7, A01(i), function2, false)));
                return Unit.INSTANCE;
            case 94:
                IoZ ioZ = (IoZ) obj;
                csz.A0n(ioZ);
                return ioZ.A00;
            case 95:
                List list = (List) obj;
                csz.A0n(list);
                return QJb.A0x(list);
            case 96:
                GCq gCq = (GCq) obj;
                csz.A0n(gCq);
                return gCq.A01;
            case 97:
                GCq gCq2 = (GCq) obj;
                csz.A0n(gCq2);
                return gCq2.A01;
            case 98:
                GCq gCq3 = (GCq) obj;
                csz.A0n(gCq3);
                return gCq3.A01;
            case 99:
                GCq gCq4 = (GCq) obj;
                csz.A0n(gCq4);
                return gCq4.A01;
            case 105:
                MK7 mk7 = (MK7) obj;
                csz.A0n(mk7);
                return 0SF.A0b("thumbnail_", mk7.A01.A0K);
            case 106:
                2mN r4 = 1QY.A07("press");
                r4.A04(2ae.A05);
                Fv3.A1F(C3293Lqj.A03, r4, 150);
                return r4;
            case 108:
                02y r14 = (02y) obj;
                csz.A0n(r14);
                return AbstractC1601L6u.A0x((String) r14.first);
            case 109:
                02y r15 = (02y) obj;
                csz.A0n(r15);
                return r15.first;
            case 110:
                1RE r5 = AbstractC1601L6u.A0j(obj);
                Unit unit = Unit.INSTANCE;
                NPT.A02(r5, new Object[]{unit}, 7);
                return unit;
            case 112:
                Dhg.A1I(obj);
                return AbstractC1600L6t.A0v();
            case 115:
                ML3 ml5 = (ML3) obj;
                csz.A0n(ml5);
                long jA09 = 1MO.A03(280L);
                C5013MfM c5013MfM8 = Yh4.A00;
                Yh4 yh7 = C5013MfM.A02;
                ml5.A00 = 4xw.A01(new Xz7(yh7, jA09, 0L));
                ml5.A01 = 4xw.A05(new Xz7(yh7, 1MO.A03(210L), 0L));
                return Unit.INSTANCE;
            case 118:
                return Integer.valueOf(001.A00(obj) / 2);
            case 119:
                return Integer.valueOf((-001.A00(obj)) / 2);
            case 120:
                ML3 ml6 = (ML3) obj;
                csz.A0n(ml6);
                60O r11 = 4xw.A00(1MO.A00(200));
                long jA01 = 1MO.A00(200);
                C6608NOf c6608NOfA03 = A01(118);
                C5013MfM c5013MfM9 = Yh4.A00;
                Yh4 yh8 = C5013MfM.A02;
                ml6.A00 = r11.A00(4xw.A02(new Xz7(yh8, jA01, 0L), c6608NOfA03));
                ml6.A01 = 4xw.A04(1MO.A00(200)).A00(4xw.A06(new Xz7(yh8, 1MO.A00(200), 0L), A01(119)));
                return Unit.INSTANCE;
            case 121:
                C4313MKk c4313MKk = (C4313MKk) obj;
                csz.A0n(c4313MKk);
                return C3540Luj.A03(c4313MKk);
            case 122:
                C4313MKk c4313MKk2 = (C4313MKk) obj;
                csz.A0q(c4313MKk2, 0);
                return new Object[]{C3540Luj.A03(c4313MKk2), c4313MKk2.A01};
            case 123:
                View view6 = (View) obj;
                csz.A0n(view6);
                ViewParent parent3 = view6.getParent();
                if (parent3 instanceof View) {
                    return parent3;
                }
                return null;
            case 125:
                csz.A0n(obj);
                return obj;
            case 126:
                csz.A0n(obj);
                return obj;
            case 133:
                Dhg.A1I(obj);
                return Unit.INSTANCE;
            case 135:
                return "";
            case 138:
                View view7 = (View) obj;
                csz.A0n(view7);
                Rect rect = new Rect();
                C6510NKj c6510NKj = new C6510NKj(rect, view7, Collections.singletonList(rect));
                ViewOnLayoutChangeListenerC5448Mq3 viewOnLayoutChangeListenerC5448Mq3 = new ViewOnLayoutChangeListenerC5448Mq3(c6510NKj, 1);
                view7.addOnLayoutChangeListener(viewOnLayoutChangeListenerC5448Mq3);
                c6510NKj.invoke();
                return viewOnLayoutChangeListenerC5448Mq3;
            case 142:
                return Float.valueOf(Dhg.A00(18k.A02(obj) - 0.15f, 0.5f));
            case 143:
                return Float.valueOf(1.0f - 1Zw.A02((18k.A02(obj) - 0.15f) / 0.5f));
            case 144:
                1xS r16 = (1xS) obj;
                csz.A0n(r16);
                MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) r16.A01;
                return 02y.A00(messengerExternalMediaResource.A05, messengerExternalMediaResource.A07);
            case 145:
            case 148:
                return Integer.valueOf(-001.A00(obj));
            case 149:
                return Integer.valueOf(1 - 001.A00(obj));
            case 151:
                1PB r17 = (1PB) obj;
                csz.A0n(r17);
                Object obj5 = r17.A00;
                if ((obj5 instanceof View) && (view2 = (View) obj5) != null) {
                    WCR wcr = Rrm.A01;
                    if (view2.isAttachedToWindow()) {
                        AbstractC1603L6w.A15(view2);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.09f);
                        Fv7.A15(valueAnimatorOfFloat, 400L);
                        valueAnimatorOfFloat.setRepeatCount(-1);
                        valueAnimatorOfFloat.setRepeatMode(2);
                        valueAnimatorOfFloat.setStartDelay(150L);
                        L7F.A01(valueAnimatorOfFloat, view2, 17);
                        view2.setTag(1307272061, valueAnimatorOfFloat);
                        0Hq.A00(valueAnimatorOfFloat);
                    }
                }
                return Unit.INSTANCE;
            case 153:
                obj = (String) obj;
                csz.A0q((Object) obj, 0);
                if (obj.length() == 0) {
                    return "";
                }
                BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                characterInstance.setText((String) obj);
                int i3 = 0;
                int iCurrent = 0;
                while (characterInstance.next() != -1) {
                    i3++;
                    if (i3 > 30) {
                        return obj.substring(0, iCurrent);
                    }
                    iCurrent = characterInstance.current();
                }
                return obj;
            case 156:
                List list2 = (List) obj;
                csz.A0n(list2);
                ArrayList arrayListA02 = 39B.A02(list2);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    A03(arrayListA02, it);
                }
                return arrayListA02;
            case 157:
                List list3 = (List) obj;
                csz.A0n(list3);
                ArrayList arrayListA03 = 39B.A02(list3);
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    A03(arrayListA03, it2);
                }
                return arrayListA03;
            case 158:
                List list4 = (List) obj;
                csz.A0n(list4);
                ArrayList arrayListA04 = 39B.A02(list4);
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    A03(arrayListA04, it3);
                }
                return arrayListA04;
            case 159:
                List list5 = (List) obj;
                csz.A0n(list5);
                ArrayList arrayListA05 = 39B.A02(list5);
                Iterator it4 = list5.iterator();
                while (it4.hasNext()) {
                    A03(arrayListA05, it4);
                }
                return arrayListA05;
            case 160:
                List list6 = (List) obj;
                csz.A0n(list6);
                ArrayList arrayListA06 = 39B.A02(list6);
                Iterator it5 = list6.iterator();
                while (it5.hasNext()) {
                    A03(arrayListA06, it5);
                }
                return arrayListA06;
            case 161:
                Dhg.A1I(obj);
                return AbstractC1600L6t.A0u();
            case 166:
                3ji r18 = (3ji) obj;
                csz.A0n(r18);
                r18.A00().A0F("android.widget.ImageView");
                return Unit.INSTANCE;
            case 167:
                csz.A0n(obj);
                return Integer.valueOf(obj.hashCode());
        }
    }
}
