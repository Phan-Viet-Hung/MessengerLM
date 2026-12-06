package X;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.ComponentHost;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6557NMf extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6557NMf(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public static 2bA A00(Object obj, int i) {
        return new 2bA(new C6557NMf(obj, i));
    }

    public static 0V3 A01(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new C6557NMf(obj, i));
    }

    public static C6557NMf A02(Object obj, int i) {
        return new C6557NMf(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:142:0x04df  */
    /* JADX WARN: Code duplicated, block: B:273:0x079f  */
    /* JADX WARN: Code duplicated, block: B:276:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:372:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:374:0x0aef  */
    /* JADX WARN: Code duplicated, block: B:40:0x010a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v104, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r1v176 */
    /* JADX WARN: Type inference failed for: r1v177 */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        Function0 function0;
        MutableLiveData mutableLiveData;
        2Vu r1;
        int i;
        Boolean bool;
        Boolean boolA0t;
        Function1 function1;
        Object objA0X;
        C1733LCc c1733LCc;
        String str;
        S8C c3427Lst;
        2Vu r2;
        EnumC4091MBl enumC4091MBl;
        List listA1S;
        Object obj;
        1Pz r0;
        boolean z;
        View view;
        ComponentHost componentHost;
        ?? r3;
        Application applicationA00;
        String string;
        Application applicationA01;
        boolean z2;
        LFZ lfz;
        Integer num;
        Application applicationA02;
        String strValueOf;
        int i2;
        String str2;
        try {
            switch (this.$t) {
                case 0:
                    C3514LuJ c3514LuJ = (C3514LuJ) this.A00;
                    String str3 = c3514LuJ.A01;
                    if (str3 == null || str3.length() == 0) {
                        return null;
                    }
                    1DJ.A06(c3514LuJ.A00, 229700);
                    return null;
                case TonePalette.NEUTRAL /* 1 */:
                    function0 = ((C2910LkY) this.A00).A02;
                    function0.invoke();
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    function0 = ((C2910LkY) this.A00).A03;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 3:
                    function0 = ((C3186Lp0) this.A00).A0E;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 4:
                    function0 = ((C3186Lp0) this.A00).A0D;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 5:
                    mutableLiveData = ((C3186Lp0) this.A00).A04;
                    bool = (Boolean) mutableLiveData.getValue();
                    if (bool != null) {
                        boolA0t = Fv3.A0t(bool.booleanValue());
                    } else {
                        boolA0t = null;
                    }
                    mutableLiveData.postValue(boolA0t);
                    return Unit.INSTANCE;
                case 6:
                    d7p d7pVar = (d7p) this.A00;
                    return new C3268LqK(d7pVar.A00, d7pVar.A01, d7pVar.A03, false);
                case 7:
                    function0 = ((C3141LoH) this.A00).A06;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 8:
                    function0 = ((C3141LoH) this.A00).A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 9:
                    function0 = ((C3187Lp1) this.A00).A0D;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 10:
                    function0 = ((C3187Lp1) this.A00).A0C;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 11:
                    function0 = ((C3187Lp1) this.A00).A0B;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 12:
                    return Fv3.A0t(csz.A1A(((C3187Lp1) this.A00).A03.getValue()));
                case 13:
                    function0 = ((C3130Lo6) this.A00).A06;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 14:
                    function0 = ((C3130Lo6) this.A00).A07;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 15:
                    C3130Lo6 c3130Lo6 = (C3130Lo6) this.A00;
                    return new C3268LqK(c3130Lo6.A02, c3130Lo6.A03, c3130Lo6.A05, false);
                case 16:
                    mutableLiveData = ((C3130Lo6) this.A00).A00;
                    bool = (Boolean) mutableLiveData.getValue();
                    if (bool != null) {
                        boolA0t = Fv3.A0t(bool.booleanValue());
                    } else {
                        boolA0t = null;
                    }
                    mutableLiveData.postValue(boolA0t);
                    return Unit.INSTANCE;
                case 17:
                    function0 = ((C3131Lo7) this.A00).A09;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 18:
                    function0 = ((C3131Lo7) this.A00).A0A;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 19:
                    function0 = ((C2985Lll) this.A00).A04;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 20:
                    function0 = ((C2985Lll) this.A00).A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 21:
                    function0 = ((C2736Lhk) this.A00).A01;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 22:
                    r1 = (2Vu) this.A00;
                    i = 2;
                    C6608NOf.A02(r1, i);
                    return Unit.INSTANCE;
                case 23:
                    function0 = ((C3065Ln3) this.A00).A04;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 24:
                    function0 = ((C3065Ln3) this.A00).A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 25:
                    mutableLiveData = ((C3065Ln3) this.A00).A00;
                    bool = (Boolean) mutableLiveData.getValue();
                    if (bool != null) {
                        boolA0t = Fv3.A0t(bool.booleanValue());
                    } else {
                        boolA0t = null;
                    }
                    mutableLiveData.postValue(boolA0t);
                    return Unit.INSTANCE;
                case 26:
                    function0 = ((C2911LkZ) this.A00).A04;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 27:
                    function0 = ((C3132Lo8) this.A00).A07;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 28:
                    function0 = ((C3132Lo8) this.A00).A08;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 29:
                    function0 = ((C2837LjN) this.A00).A03;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 30:
                    function0 = ((C3113Lnp) this.A00).A09;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 31:
                    function0 = ((C3113Lnp) this.A00).A08;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 32:
                    ((C3113Lnp) this.A00).A01.setValue(001.A0L());
                    return Unit.INSTANCE;
                case 33:
                    function0 = ((C2912Lka) this.A00).A04;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 34:
                case 36:
                case 38:
                    function0 = ((C3114Lnq) this.A00).A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 35:
                case 37:
                    function0 = ((C3114Lnq) this.A00).A06;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 39:
                    function0 = ((C3066Ln4) this.A00).A06;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 40:
                    function0 = ((C3066Ln4) this.A00).A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 41:
                    function0 = ((C2913Lkb) this.A00).A04;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 42:
                    1S9 r5 = Fv5.A0l();
                    C2656LgS c2656LgS = (C2656LgS) this.A00;
                    20X r4 = 1Rt.A02;
                    ArrayList arrayListA0z = 001.A0z();
                    emx emxVar = c2656LgS.A00;
                    CardDetails cardDetails = (CardDetails) c2656LgS.A01.get(0);
                    csz.A0n(emxVar);
                    csz.A0o(cardDetails);
                    C2986Llm c2986Llm = new C2986Llm();
                    c2986Llm.A00 = emxVar;
                    c2986Llm.A01 = cardDetails;
                    c2986Llm.A02 = false;
                    c2986Llm.A03 = false;
                    c2986Llm.A04 = false;
                    c2986Llm.A05 = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2986Llm);
                    return new 2IP(r4, r5, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                case 43:
                    return this.A00;
                case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                    C3339LrT c3339LrT = (C3339LrT) this.A00;
                    long j = C3339LrT.A07;
                    function1 = c3339LrT.A03;
                    objA0X = 18l.A0X();
                    function1.invoke(objA0X);
                    return Unit.INSTANCE;
                case 45:
                    1S9 r6 = Fv5.A0l();
                    C3067Ln5 c3067Ln5 = (C3067Ln5) this.A00;
                    20X r7 = 1Rt.A02;
                    ArrayList arrayListA0z2 = 001.A0z();
                    Object objInvoke = c3067Ln5.A04.invoke(c3067Ln5.A02.get(0));
                    if (objInvoke != null) {
                        arrayListA0z2.add(objInvoke);
                    }
                    return new 2IP(r7, r6, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                case 46:
                    r1 = (2Vu) this.A00;
                    i = 3;
                    C6608NOf.A02(r1, i);
                    return Unit.INSTANCE;
                case 47:
                    return new L8A(this.A00, 0);
                case 48:
                    return new AYV(((C2740Lho) this.A00).A02.A07.A02() ? 0 : 4);
                case 49:
                    c1733LCc = (C1733LCc) this.A00;
                    str = "back";
                    c1733LCc.A00.A06(false);
                    0YG parentFragmentManager = c1733LCc.getParentFragmentManager();
                    Bundle bundleA06 = 001.A06();
                    bundleA06.putString("action", str);
                    parentFragmentManager.A1T("fb_link_friction_warning_result", bundleA06);
                    return Unit.INSTANCE;
                case 50:
                    c1733LCc = (C1733LCc) this.A00;
                    str = "continue";
                    c1733LCc.A00.A06(false);
                    0YG parentFragmentManager2 = c1733LCc.getParentFragmentManager();
                    Bundle bundleA07 = 001.A06();
                    bundleA07.putString("action", str);
                    parentFragmentManager2.A1T("fb_link_friction_warning_result", bundleA07);
                    return Unit.INSTANCE;
                case 51:
                    long j2 = C3427Lst.A08;
                    Fragment fragment = (Fragment) this.A00;
                    String strA0m = Fv4.A0m(fragment, 2132017359);
                    String strA0m2 = Fv4.A0m(fragment, 2132017357);
                    String strA0m3 = Fv4.A0m(fragment, 2132017358);
                    String string2 = fragment.requireArguments().getString(18j.A00(1041));
                    if (string2 == null) {
                        throw 001.A0P();
                    }
                    String strA0m4 = Fv4.A0m(fragment, 2132017361);
                    String strA0m5 = Fv4.A0m(fragment, 2132017360);
                    C6557NMf c6557NMfA02 = A02(fragment, 49);
                    C6557NMf c6557NMfA03 = A02(fragment, 50);
                    c3427Lst = new C3427Lst();
                    c3427Lst.A05 = strA0m;
                    c3427Lst.A00 = strA0m2;
                    c3427Lst.A01 = strA0m3;
                    c3427Lst.A04 = string2;
                    c3427Lst.A03 = strA0m4;
                    c3427Lst.A02 = strA0m5;
                    c3427Lst.A07 = c6557NMfA02;
                    c3427Lst.A06 = c6557NMfA03;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 52:
                    return ((Fragment) this.A00).requireParentFragment();
                case 53:
                    2Ec r8 = (2Ec) 18k.A0n(((LFF) this.A00).A01);
                    c3427Lst = new C5490Mqj();
                    c3427Lst.A00 = r8;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 54:
                case 129:
                case 135:
                case 147:
                case 150:
                case 165:
                    return ((Function0) this.A00).invoke();
                case 55:
                case 130:
                case 136:
                case 148:
                case 151:
                case 166:
                default:
                    return Fv8.A0C(this.A00);
                case 56:
                    C3519LuO c3519LuO = (C3519LuO) this.A00;
                    RectF rectF = C3519LuO.A09;
                    return AbstractC1601L6u.A0x(c3519LuO.A03);
                case 57:
                    r2 = (2Vu) this.A00;
                    enumC4091MBl = null;
                    r2.A02(enumC4091MBl);
                    return Unit.INSTANCE;
                case 58:
                    ((C3341LrV) this.A00).A00.cancel();
                    return Unit.INSTANCE;
                case 59:
                    return AbstractC1602L6v.A0S().At8(Fv3.A06(this.A00), ady.A76, EnumC4248MHx.SIZE_16, EnumC4250MHz.OUTLINE);
                case 60:
                    String strA0s = 7Bs.A0s(((C5032Mfj) this.A00).A00, 3fl.A00);
                    ArrayList arrayListA10 = 001.A10(3);
                    List listA06 = Dhg.A0x(",").A06(strA0s, 0);
                    if (listA06.isEmpty()) {
                        listA1S = QJa.A00;
                    } else {
                        ListIterator listIteratorA0x = 18l.A0x(listA06);
                        while (listIteratorA0x.hasPrevious()) {
                            if (((String) listIteratorA0x.previous()).length() != 0) {
                                listA1S = QJb.A1S(listA06, listIteratorA0x.nextIndex() + 1);
                            }
                        }
                        listA1S = QJa.A00;
                    }
                    String[] strArrA1b = 001.A1b(listA1S, 0);
                    arrayListA10.addAll(3Bc.A0G(Arrays.copyOf(strArrA1b, strArrA1b.length)));
                    return arrayListA10;
                case 61:
                    2Ae r9 = (2Ae) this.A00;
                    if (r9.A0V() != null) {
                        r9.A0T(new 2of(new Object[0], 1), "updateState:DogfoodingAssistantBottomSheetSection.incrementOverrideVersion");
                    }
                    return Unit.INSTANCE;
                case 62:
                    obj = ((1G5) this.A00).element;
                    if (obj != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                case 63:
                    return ((34y) 190.A03(114798)).A01(((C3069Ln7) this.A00).A00, 34z.A03);
                case 64:
                    return Integer.valueOf(((C2749Lhx) this.A00).A00);
                case 65:
                    return Boolean.valueOf(((MWH) this.A00).A00);
                case 66:
                    MWH mwh = new MWH();
                    mwh.A00 = ((C3182Low) this.A00).A0H;
                    return mwh;
                case 67:
                    return ((34y) 190.A03(114798)).A01(((bN7) this.A00).A02, 34z.A03);
                case 68:
                    return new V5s((C2841LjR) this.A00, 0);
                case 69:
                    return new V5s((C2841LjR) this.A00, 1);
                case 70:
                    ((Dialog) this.A00).dismiss();
                    return Unit.INSTANCE;
                case 71:
                    AbstractC1833LGz abstractC1833LGz = (AbstractC1833LGz) this.A00;
                    return AbstractC1833LGz.A01(abstractC1833LGz.A00, abstractC1833LGz.A04.ordinal() == 0 ? EnumC4248MHx.SIZE_12 : EnumC4248MHx.SIZE_16, abstractC1833LGz.A01, abstractC1833LGz, ((LH3) abstractC1833LGz).A02);
                case 72:
                    return AbstractC4471MQw.A00(((LH3) this.A00).A02);
                case 73:
                case 78:
                case 92:
                    return Boolean.valueOf(7YC.A00(Fv3.A06(this.A00)));
                case 74:
                case 75:
                    MY5 my5 = (MY5) this.A00;
                    C4839McW c4839McW = my5.A02;
                    if (c4839McW != null) {
                        my5.A02 = null;
                        c4839McW.A00();
                    }
                    return Unit.INSTANCE;
                case 76:
                    List list = ((LH7) this.A00).A00;
                    r0 = 001.A0z();
                    for (Object obj2 : list) {
                        if (obj2 instanceof C2463LcX) {
                            r0.add(obj2);
                        }
                    }
                    return r0;
                case 77:
                case 79:
                case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                    return 001.A0L();
                case 80:
                    function1 = (Function1) this.A00;
                    z = false;
                    objA0X = Boolean.valueOf(z);
                    function1.invoke(objA0X);
                    return Unit.INSTANCE;
                case 81:
                    function1 = (Function1) this.A00;
                    z = true;
                    objA0X = Boolean.valueOf(z);
                    function1.invoke(objA0X);
                    return Unit.INSTANCE;
                case 82:
                    SwitchCompat switchCompat = (SwitchCompat) this.A00;
                    switchCompat.A0C = null;
                    switchCompat.A0M = true;
                    SwitchCompat.A04(switchCompat);
                    switchCompat.A0B = null;
                    switchCompat.A0L = true;
                    SwitchCompat.A03(switchCompat);
                    return Unit.INSTANCE;
                case 83:
                    ((LCT) this.A00).A00 = null;
                    return Unit.INSTANCE;
                case 84:
                    CompoundButton compoundButton = (CompoundButton) this.A00;
                    compoundButton.setEnabled(true);
                    compoundButton.setOnCheckedChangeListener(null);
                    view = compoundButton;
                    view.setAlpha(1.0f);
                    return Unit.INSTANCE;
                case 85:
                    return 4MF.A01(((MM5) this.A00).A01);
                case 86:
                    AbstractC1600L6t.A1W(this.A00);
                    return Unit.INSTANCE;
                case 87:
                    return Float.valueOf(Fv8.A00((2Gk) this.A00));
                case 88:
                    LHU lhu = (LHU) this.A00;
                    AtomicInteger atomicInteger = LHU.A09;
                    if (lhu.A06 != 0Rv.A00) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                case 89:
                case 90:
                    ((5EM) this.A00).AXk();
                    return Unit.INSTANCE;
                case 91:
                    r2 = (2Vu) this.A00;
                    enumC4091MBl = EnumC4091MBl.COMPLETED;
                    r2.A02(enumC4091MBl);
                    return Unit.INSTANCE;
                case 93:
                    return new MXU(001.A07(), (Function0) this.A00);
                case 94:
                    MY8 my8 = (MY8) this.A00;
                    if (my8 != null) {
                        0K2 r10 = 1Nf.A00(my8.A01).A5Z("large_content_viewer_show");
                        if (r10.isSampled()) {
                            MY8.A00(r10, my8);
                        }
                    }
                    return Unit.INSTANCE;
                case 95:
                    C5718MuQ c5718MuQ = (C5718MuQ) this.A00;
                    if (!(c5718MuQ.A05 == null && c5718MuQ.A06 == null) && 18k.A1Y(AbstractC1603L6w.A0S(), 72339837814247674L)) {
                        return new C5719MuR(c5718MuQ.A04, c5718MuQ.A07, 001.A1T(c5718MuQ.A05), c5718MuQ.A06 != null);
                    }
                    return null;
                case 96:
                    return 8f3.A01(((AbstractC1831LGx) this.A00).A04);
                case 97:
                    C3809Lz6 c3809Lz6 = ((T63) this.A00).A00;
                    c3809Lz6.A00 = 1Zw.A02(0.0f);
                    c3809Lz6.A01 = true;
                    r3 = c3809Lz6;
                    r3.invalidateSelf();
                    return Unit.INSTANCE;
                case 98:
                    return new AtomicReference(null);
                case 99:
                    r0 = ((LHW) this.A00).A00;
                    if (r0 == null) {
                        return new 1Pz();
                    }
                    return r0;
                case 101:
                    int iOrdinal = ((C3622Lw3) this.A00).A01.ordinal();
                    if (iOrdinal == 0 || iOrdinal == 3 || iOrdinal == 4) {
                        return MCA.ON_SURFACE;
                    }
                    if (iOrdinal == 1) {
                        return MCA.ON_MEDIA;
                    }
                    if (iOrdinal == 2) {
                        return MCA.ON_COLOR;
                    }
                    throw 18k.A1A();
                case 102:
                    return ((C1826LGs) this.A00).A0V();
                case 103:
                    Context context = ((LHp) this.A00).A02;
                    if (context != null) {
                        return Integer.valueOf(context.getResources().getDimensionPixelSize(2132410394));
                    }
                    AbstractC1600L6t.A1A();
                    throw 0S4.createAndThrow();
                case 104:
                    LHp lHp = (LHp) this.A00;
                    FbUserSession fbUserSession = lHp.A05;
                    if (fbUserSession == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    C6557NMf c6557NMfA04 = A02(lHp, 103);
                    c3427Lst = new MYR();
                    c3427Lst.A00 = fbUserSession;
                    c3427Lst.A02 = c6557NMfA04;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 105:
                    return new 1PX(((Fuk) this.A00).getValue());
                case 106:
                    return ((Fuk) this.A00).getValue();
                case 107:
                    Function0 function2 = (Function0) this.A00;
                    csz.A0n(function2);
                    c3427Lst = new S8C();
                    c3427Lst.A00 = function2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 108:
                    view = (View) this.A00;
                    view.setAlpha(1.0f);
                    return Unit.INSTANCE;
                case 109:
                    ((View) this.A00).setClipToOutline(false);
                    return Unit.INSTANCE;
                case 110:
                    ComponentHost componentHost2 = (View) this.A00;
                    if (componentHost2 instanceof ComponentHost) {
                        componentHost = componentHost2;
                        if (componentHost != null) {
                            componentHost.A0I = true;
                        }
                    } else {
                        componentHost = null;
                    }
                    componentHost2.setOnFocusChangeListener(null);
                    if (componentHost != null) {
                        componentHost.A0I = false;
                    }
                    return Unit.INSTANCE;
                case 111:
                    ComponentHost componentHost3 = (View) this.A00;
                    if (componentHost3 instanceof ComponentHost) {
                        componentHost3.A0A = null;
                    }
                    return Unit.INSTANCE;
                case 112:
                    ComponentHost componentHost4 = (View) this.A00;
                    if (componentHost4 instanceof ComponentHost) {
                        1QT r11 = componentHost4.A09;
                        if (r11 != null) {
                            r11.A00 = null;
                        }
                    } else {
                        componentHost4.setOnTouchListener(null);
                    }
                    return Unit.INSTANCE;
                case 113:
                    20Y.A0h((View) this.A00, Float.NaN);
                    return Unit.INSTANCE;
                case 114:
                    ((View) this.A00).setRotation(0.0f);
                    return Unit.INSTANCE;
                case 115:
                    View view2 = (View) this.A00;
                    view2.setScaleX(1.0f);
                    view2.setScaleY(1.0f);
                    return Unit.INSTANCE;
                case 116:
                    ((View) this.A00).setId(-1);
                    return Unit.INSTANCE;
                case 117:
                    View view3 = (View) this.A00;
                    if (view3 instanceof ComponentHost) {
                        componentHost = (ComponentHost) view3;
                        if (componentHost != null) {
                            componentHost.A0I = true;
                        }
                    } else {
                        componentHost = null;
                    }
                    view3.setTag(null);
                    if (componentHost != null) {
                        componentHost.A0I = false;
                    }
                    return Unit.INSTANCE;
                case 118:
                    LAA laa = (LAA) this.A00;
                    laa.A01 = 0;
                    laa.A02 = true;
                    r3 = laa;
                    r3.invalidateSelf();
                    return Unit.INSTANCE;
                case 119:
                    return AbstractC1646L8n.A00(Fv3.A06(this.A00));
                case 120:
                    return A01(0Rv.A0C, this.A00, 119);
                case 121:
                    ColorStateList colorStateListValueOf = ColorStateList.valueOf(((C2989Llp) this.A00).A01.Cfx());
                    9A6 r12 = Fv3.A0Z();
                    r12.setColor(-1);
                    return new RippleDrawable(colorStateListValueOf, null, r12);
                case 122:
                    r1 = (2Vu) this.A00;
                    i = 19;
                    C6608NOf.A02(r1, i);
                    return Unit.INSTANCE;
                case 123:
                    FbUserSession fbUserSession2 = ((C3822LzK) this.A00).A02;
                    csz.A0q(fbUserSession2, 1);
                    return 1DJ.A06(fbUserSession2, 131297);
                case 124:
                    return Integer.valueOf(((C3603Lvk) this.A00).A0A.B7c());
                case 125:
                    C3451LtH c3451LtH = (C3451LtH) this.A00;
                    C2442Lc9 c2442Lc9 = c3451LtH.A05;
                    if (c2442Lc9.A04 && !c2442Lc9.A05) {
                        function0 = c3451LtH.A08;
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                case 126:
                    C3070Ln8 c3070Ln8 = (C3070Ln8) this.A00;
                    C2506LdH c2506LdH = c3070Ln8.A03;
                    if (c2506LdH.A01 && !c2506LdH.A02) {
                        function0 = c3070Ln8.A07;
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                case 127:
                    return 18m.A0E().A0K((Fragment) this.A00);
                case 128:
                case 134:
                case 149:
                case 164:
                    return this.A00;
                case 131:
                    190.A03(82242);
                    C1793LFl c1793LFl = (C1793LFl) this.A00;
                    FragmentActivity activity = c1793LFl.getActivity();
                    if (activity == null || (applicationA00 = activity.getApplication()) == null) {
                        applicationA00 = 0ZN.A00();
                    }
                    FbUserSession fbUserSessionA0E = Fv3.A0E(c1793LFl.A06);
                    csz.A0o(fbUserSessionA0E);
                    c3427Lst = new C1748LDc(applicationA00);
                    c3427Lst.A00 = applicationA00;
                    c3427Lst.A01 = fbUserSessionA0E;
                    c3427Lst.A02 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 132:
                    4xl r13 = (4xl) this.A00;
                    ((C1740LCl) r13.A07.getValue()).A02(r13.getViewLifecycleOwner());
                    return Unit.INSTANCE;
                case 133:
                    return 18m.A0E().A0K((Fragment) this.A00);
                case 137:
                    C1792LFk c1792LFk = (C1792LFk) this.A00;
                    Bundle bundle = ((Fragment) c1792LFk).mArguments;
                    if (bundle != null && (string = bundle.getString("UgcAiBotPickerSeeAllFragment.section_id")) != null) {
                        ((LCg) c1792LFk.A05.getValue()).A00(c1792LFk.getViewLifecycleOwner(), string);
                    }
                    return Unit.INSTANCE;
                case 138:
                    190.A03(82242);
                    C1792LFk c1792LFk2 = (C1792LFk) this.A00;
                    FragmentActivity activity2 = c1792LFk2.getActivity();
                    if (activity2 == null || (applicationA01 = activity2.getApplication()) == null) {
                        applicationA01 = 0ZN.A00();
                    }
                    FbUserSession fbUserSessionA0E2 = Fv3.A0E(c1792LFk2.A04);
                    csz.A0o(fbUserSessionA0E2);
                    c3427Lst = new C1748LDc(applicationA01);
                    c3427Lst.A00 = applicationA01;
                    c3427Lst.A01 = fbUserSessionA0E2;
                    c3427Lst.A02 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 139:
                case 143:
                case 144:
                    ((RecyclerView) this.A00).A1A((3DA) null);
                    return Unit.INSTANCE;
                case 140:
                case 141:
                case 142:
                    ((ImageView) this.A00).setImageDrawable(null);
                    return Unit.INSTANCE;
                case 145:
                    return 18m.A0E().A0K((Fragment) this.A00);
                case 146:
                    return ((Fragment) this.A00).requireParentFragment();
                case 152:
                    r0 = 081.A00(((Fragment) this.A00).requireArguments(), 7HF.class, Fv2.A00(99));
                    if (r0 == null) {
                        throw 001.A0P();
                    }
                    return r0;
                case 153:
                    LFO lfo = (LFO) this.A00;
                    LDY ldy = (LDY) lfo.A0H.getValue();
                    FbUserSession fbUserSessionA0E3 = Fv3.A0E(lfo.A0G);
                    AiThreadIdentifier aiThreadIdentifier = (AiThreadIdentifier) lfo.A0D.getValue();
                    1y8 r14 = HqC.A0P(lfo.A08);
                    7HZ r15 = (7HZ) lfo.A0F.getValue();
                    7HF r16 = (7HF) lfo.A0I.getValue();
                    csz.A0n(ldy);
                    Fv8.A1R(fbUserSessionA0E3, aiThreadIdentifier, r14, r15, r16);
                    c3427Lst = new C5508Mr1();
                    c3427Lst.A05 = ldy;
                    c3427Lst.A01 = fbUserSessionA0E3;
                    c3427Lst.A02 = aiThreadIdentifier;
                    c3427Lst.A03 = r14;
                    c3427Lst.A00 = r15;
                    c3427Lst.A04 = r16;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 154:
                    Application applicationA03 = 0ZN.A00();
                    G5Z g5z = (G5Z) this.A00;
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) g5z.fbUserSession$delegate.getValue();
                    NTG ntgA00 = MSL.A00((InterfaceC6707NSb) g5z.fbUserSession$delegate.getValue());
                    csz.A0a(ntgA00);
                    3CK r17 = 1EX.A00();
                    C6566NMo c6566NMoA07 = C6566NMo.A07(107);
                    C6566NMo c6566NMoA08 = C6566NMo.A07(108);
                    19I.A0H(g5z.aiBotGating$delegate);
                    boolean zA1Y = 18k.A1Y(Fv7.A0u(g5z.fbUserSession$delegate), 2378182705305030371L);
                    AbstractC4520MSx c3914M4e = 18m.A1a(g5z.shouldOpenInActiveVoiceMode$delegate) ? C3910M4a.A00 : new C3914M4e(null, false, false, false, false);
                    QJa qJa = QJa.A00;
                    Integer num2 = 0Rv.A01;
                    6VF r18 = 6VF.A04;
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    LinkedHashMap linkedHashMapA14 = 18k.A13();
                    C5112MhC c5112MhC = new C5112MhC(C4038M9j.A00, qJa);
                    C5338Mmi c5338Mmi = new C5338Mmi();
                    C5338Mmi.A08(c3914M4e, c5338Mmi, qJa);
                    c5338Mmi.A0a = true;
                    c5338Mmi.A01 = null;
                    c5338Mmi.A0F = num2;
                    c5338Mmi.A0A = null;
                    c5338Mmi.A0X = false;
                    c5338Mmi.A0L = null;
                    C5338Mmi.A09(c5338Mmi, r18, linkedHashMapA13, linkedHashMapA14);
                    c5338Mmi.A07 = null;
                    c5338Mmi.A0D = c5112MhC;
                    c5338Mmi.A05 = null;
                    c5338Mmi.A06 = null;
                    c5338Mmi.A09 = null;
                    c5338Mmi.A0c = false;
                    c5338Mmi.A0C = null;
                    c5338Mmi.A03 = null;
                    c5338Mmi.A04 = null;
                    c5338Mmi.A0T = false;
                    c5338Mmi.A0e = false;
                    c5338Mmi.A0W = false;
                    c5338Mmi.A02 = null;
                    c5338Mmi.A0N = qJa;
                    c5338Mmi.A0Q = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C6567NMp c6567NMpA08 = C6567NMp.A08(129);
                    C6567NMp c6567NMpA09 = C6567NMp.A08(130);
                    C6567NMp c6567NMpA010 = C6567NMp.A08(131);
                    C6567NMp c6567NMpA011 = C6567NMp.A08(132);
                    L7C l7c = new L7C(8);
                    C6567NMp c6567NMpA012 = C6567NMp.A08(133);
                    csz.A0q(interfaceC6707NSb, 1);
                    csz.A0g(r17);
                    C5514Mr7 c5514Mr7 = new C5514Mr7();
                    c5514Mr7.A00 = applicationA03;
                    c5514Mr7.A02 = interfaceC6707NSb;
                    c5514Mr7.A01 = ntgA00;
                    c5514Mr7.A06 = r17;
                    c5514Mr7.A08 = c6566NMoA07;
                    c5514Mr7.A07 = c6566NMoA08;
                    c5514Mr7.A0A = c6567NMpA08;
                    c5514Mr7.A0C = c6567NMpA09;
                    c5514Mr7.A0B = c6567NMpA010;
                    c5514Mr7.A0D = c6567NMpA011;
                    c5514Mr7.A0E = l7c;
                    c5514Mr7.A09 = c6567NMpA012;
                    c5514Mr7.A05 = null;
                    c5514Mr7.A0K = false;
                    c5514Mr7.A0H = false;
                    c5514Mr7.A0J = false;
                    c5514Mr7.A0L = false;
                    c5514Mr7.A0G = false;
                    c5514Mr7.A04 = null;
                    c5514Mr7.A0M = false;
                    c5514Mr7.A0I = zA1Y;
                    c5514Mr7.A0F = false;
                    c5514Mr7.A03 = c5338Mmi;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c5514Mr7;
                case 155:
                    return ((C3142LoI) this.A00).A07;
                case 156:
                    obj = ((C3142LoI) this.A00).A05;
                    if (obj != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                case 157:
                    5zU r19 = ((C3142LoI) this.A00).A0A;
                    csz.A0q(r19, 0);
                    MLQ mlq = new MLQ();
                    mlq.A01 = r19;
                    3Bf r20 = Dhg.A11(new C5118MhI(null, null, false));
                    mlq.A03 = r20;
                    mlq.A04 = r20;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mlq;
                case 158:
                    return MobileConfigUnsafeContext.A01(1B2.A09(), 36882735303230857L);
                case 159:
                    String string3 = ((Fragment) this.A00).requireArguments().getString("arg_entry_point");
                    if (string3 == null || (r0 = 7HZ.valueOf(string3)) == null) {
                        throw 001.A0O("entry_point not provided");
                    }
                    return r0;
                case 160:
                    return 18m.A0E().A0K((Fragment) this.A00);
                case 161:
                    lfz = (LFZ) this.A00;
                    num = 0Rv.A00;
                    if (num.intValue() == 2) {
                        AbstractC1602L6v.A0n(((Mm9) 19I.A0F(lfz.A04)).A02).markerPoint(283774581, Fv2.A00(427));
                    }
                    Mm9.A02((Mm9) 19I.A0F(lfz.A04), num, 283774581);
                    return Unit.INSTANCE;
                case 162:
                    lfz = (LFZ) this.A00;
                    num = 0Rv.A01;
                    if (num.intValue() == 2) {
                        AbstractC1602L6v.A0n(((Mm9) 19I.A0F(lfz.A04)).A02).markerPoint(283774581, Fv2.A00(427));
                    }
                    Mm9.A02((Mm9) 19I.A0F(lfz.A04), num, 283774581);
                    return Unit.INSTANCE;
                case 163:
                    lfz = (LFZ) this.A00;
                    num = 0Rv.A0C;
                    if (num.intValue() == 2) {
                        AbstractC1602L6v.A0n(((Mm9) 19I.A0F(lfz.A04)).A02).markerPoint(283774581, Fv2.A00(427));
                    }
                    Mm9.A02((Mm9) 19I.A0F(lfz.A04), num, 283774581);
                    return Unit.INSTANCE;
                case 167:
                    LFZ lfz2 = (LFZ) this.A00;
                    FragmentActivity activity3 = lfz2.getActivity();
                    if (activity3 == null || (applicationA02 = activity3.getApplication()) == null) {
                        applicationA02 = 0ZN.A00();
                    }
                    FbUserSession fbUserSessionA0E4 = Fv3.A0E(lfz2.A06);
                    7HZ r21 = (7HZ) lfz2.A05.getValue();
                    csz.A0o(fbUserSessionA0E4);
                    csz.A0f(r21);
                    c3427Lst = new C1749LDd(applicationA02);
                    c3427Lst.A00 = applicationA02;
                    c3427Lst.A02 = fbUserSessionA0E4;
                    c3427Lst.A01 = r21;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3427Lst;
                case 168:
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = ((C2991Llr) this.A00).A01;
                    C2495Ld6 c2495Ld6A06 = aiBotImmersivePreviewTabViewModel.A06();
                    if (c2495Ld6A06 != null) {
                        ThreadKey threadKey = c2495Ld6A06.A0B;
                        boolean zA1C = threadKey.A1C();
                        Mm9 mm9 = (Mm9) 19I.A0F(aiBotImmersivePreviewTabViewModel.A05);
                        String string4 = 7oQ.A00(aiBotImmersivePreviewTabViewModel.A01).toString();
                        if (zA1C) {
                            strValueOf = c2495Ld6A06.A0D;
                            csz.A0q(string4, 0);
                            i2 = 283782661;
                            if (!AbstractC1602L6v.A0n(mm9.A02).isMarkerOn(283782661, false)) {
                                Mm9.A04(mm9, string4);
                                str2 = "start_scroll_ai_activity_id";
                                AbstractC1602L6v.A0n(mm9.A02).markerAnnotate(i2, str2, strValueOf);
                                mm9.A03 = strValueOf;
                            }
                        } else {
                            strValueOf = String.valueOf(threadKey.A02);
                            csz.A0q(string4, 0);
                            i2 = 283782661;
                            if (!AbstractC1602L6v.A0n(mm9.A02).isMarkerOn(283782661, false)) {
                                Mm9.A04(mm9, string4);
                                str2 = "start_scroll_ai_bot_id";
                                AbstractC1602L6v.A0n(mm9.A02).markerAnnotate(i2, str2, strValueOf);
                                mm9.A03 = strValueOf;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                case 169:
                    GradientDrawable gradientDrawableA09 = Fv3.A09();
                    FvK fvK = (FvK) this.A00;
                    float[] fArr = new float[8];
                    int i3 = 0;
                    do {
                        fArr[i3] = 100.0f;
                        i3++;
                    } while (i3 < 8);
                    gradientDrawableA09.setCornerRadii(fArr);
                    gradientDrawableA09.setColor(ColorStateList.valueOf(fvK.FZA(0Rv.A0j)));
                    return gradientDrawableA09;
            }
        } catch (Throwable th) {
            if (componentHost != null) {
                componentHost.A0I = false;
            }
            throw th;
        }
    }
}
