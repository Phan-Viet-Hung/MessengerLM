package X;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.Editable;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.method.KeyListener;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.hosting.screens.MSGAppScreenConfig;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.messaging.business.ui.pill.feedback.CsmBadSuggestionReasonsBottomSheet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.status.viewer.closefriends.CloseFriendsConsumptionBottomSheetFragment;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7M extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7M(Handler handler, 2Vu r3, C3598Lvf c3598Lvf, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.A03 = c3598Lvf;
        if (19 - i != 0) {
            this.A00 = r3;
            this.A01 = handler;
            this.A02 = runnable;
        } else {
            this.A01 = handler;
            this.A02 = runnable;
            this.A00 = r3;
        }
    }

    public static L7M A00(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        return new L7M(i, obj, obj2, obj3, obj4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.063 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:204:0x078f  */
    /* JADX WARN: Code duplicated, block: B:218:0x082d  */
    /* JADX WARN: Code duplicated, block: B:347:0x0e4a  */
    /* JADX WARN: Code duplicated, block: B:409:0x0ffc  */
    /* JADX WARN: Code duplicated, block: B:411:0x0fff A[PHI: r5
      0x0fff: PHI (r5v5 X.5XL) = (r5v3 X.5XL), (r5v6 X.5XL) binds: [B:410:0x0ffd, B:408:0x0ffa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:413:0x1003  */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up, 063 {
        5XL r2;
        Object obj;
        5XL r5;
        Function1 function1;
        Function1 function2;
        boolean z;
        boolean z2;
        boolean z3;
        Function1 function3;
        Object objValueOf;
        Long lValueOf;
        C4373MNa c4373MNa;
        5Jf r0;
        int compoundPaddingLeft;
        DatePicker datePicker;
        long jCurrentTimeMillis;
        Context contextA04;
        Object obj2;
        int i;
        DatePickerDialog datePickerDialog;
        Dialog timePickerDialog;
        Function0 function0A02;
        1js r1;
        int i2;
        C4449MPz c4449MPz;
        MEZ mez;
        switch (this.$t) {
            case 0:
                Number number = (Number) this.A02;
                2Gk r3 = (2Gk) this.A01;
                DvW dvW = (DvW) this.A00;
                return number == null ? 2ZT.A0G(r3, Integer.valueOf(dvW.A01)) : C3611Lvs.A03(r3, dvW.A01, number.intValue());
            case TonePalette.NEUTRAL /* 1 */:
                return AbstractC1830LGw.A02((C4439MPo) this.A00, (1kA) this.A01, (C1829LGv) this.A02, ((LH3) this.A03).A02);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AbstractC1830LGw abstractC1830LGw = (AbstractC1830LGw) this.A03;
                5T1 r4 = AbstractC1830LGw.A05(abstractC1830LGw, (C4439MPo) this.A00, (1kA) this.A01, (C1829LGv) this.A02);
                r4.A1x(abstractC1830LGw.A0F);
                return r4;
            case 3:
                Uri uri = (Uri) this.A02;
                if (uri == null) {
                    ((2Vu) this.A00).A02(EnumC4091MBl.GENERATING);
                    function0A02 = C6566NMo.A07(71);
                } else {
                    2Qp r6 = LHZ.A07;
                    function0A02 = C6557NMf.A02(AbstractC1603L6w.A0E(Fv7.A08((2Gk) this.A03), uri, LHZ.A07, new C6616NOn((2Vu) this.A01, (2Vu) this.A00, 21)), 89);
                }
                return Fv3.A0K(function0A02);
            case 4:
                C2475Lcj c2475Lcj = (C2475Lcj) this.A01;
                return new TGq((Drawable) this.A00, Float.valueOf(c2475Lcj.A03), Float.valueOf(c2475Lcj.A01), this.A02, ((LH3) this.A03).A02.A0E.A03(c2475Lcj.A00), Color.argb((int) (c2475Lcj.A02 * 255.0f), 0, 0, 0));
            case 5:
                String str = (String) ((AtomicReference) Fv3.A0w(this.A00)).getAndSet(null);
                if (str != null) {
                    CharSequence charSequenceA07 = APp.A07(((2Gk) this.A03).A0D, (1Pz) Fv3.A0w(this.A02));
                    String strA0b = 0SF.A0b(" ", str);
                    if (charSequenceA07 != null && QJX.A1G(charSequenceA07, strA0b)) {
                        ((1X3) this.A01).invoke("", Integer.valueOf(charSequenceA07.length() - strA0b.length()), Integer.valueOf(charSequenceA07.length()), false);
                    }
                }
                return Unit.INSTANCE;
            case 6:
                9A6 r7 = Fv3.A0Z();
                int iOrdinal = ((EnumC4092MBm) this.A01).ordinal();
                65P r8 = (65P) this.A03;
                1PS r9 = r8.BMg();
                if (iOrdinal == 0) {
                    r1 = 1js.A1A;
                } else if (iOrdinal == 2) {
                    r1 = 1js.A1B;
                } else if (iOrdinal == 3) {
                    r1 = 1js.A0w;
                } else {
                    r1 = 1js.A1A;
                }
                AbstractC5343Mmn.A0H(r7, r1, r9);
                AbstractC1601L6u.A1F(r7, (4MF) this.A02, 4MH.A0j, r8.BMg());
                StateListDrawable stateListDrawable = new StateListDrawable();
                int[] iArr = {R.attr.state_pressed, R.attr.state_enabled};
                9A6 r10 = (9A6) this.A00;
                stateListDrawable.addState(iArr, new LayerDrawable(new 9A6[]{r10, r7}));
                stateListDrawable.addState(new int[]{R.attr.state_enabled}, r10);
                stateListDrawable.setEnterFadeDuration(0);
                stateListDrawable.setExitFadeDuration(100);
                return stateListDrawable;
            case 7:
                CharSequence charSequence = (CharSequence) this.A01;
                if (charSequence instanceof Spanned) {
                    MZ1 mz1 = ((C1826LGs) this.A03).A04;
                    if (mz1.A0E) {
                        2RU r11 = (2RU) this.A02;
                        1Rq r12 = r11.A01;
                        r12.A0c = true;
                        r12.A00 = mz1.A00;
                        r12.A0A = ((C4439MPo) this.A00).A00(1js.A1A);
                        Spanned spanned = (Spanned) charSequence;
                        if (spanned != null) {
                            AbstractC1603L6w.A14(spanned, r11, charSequence);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 8:
                float fA00 = 6jp.A00((4MF) this.A02, (1kA) this.A00, (MEL) this.A01);
                C1826LGs c1826LGs = (C1826LGs) this.A03;
                return Float.valueOf(AbstractC4867Mcy.A00(c1826LGs.A07, fA00 + ((LH3) c1826LGs).A03.A07(2131492885), ((LH3) c1826LGs).A02.A04().getConfiguration().fontScale));
            case 9:
                View view = (View) this.A00;
                float fA02 = 18k.A02(this.A01);
                float fAbs = Math.abs(fA02);
                if (fAbs < 0.001f) {
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                } else {
                    if (fA02 < 0.0f) {
                        r2 = (5XL) this.A02;
                        obj = this.A03;
                    } else {
                        r2 = (5XL) this.A03;
                        obj = this.A02;
                    }
                    5XL r13 = (5XL) obj;
                    Object parent = view.getParent();
                    View view2 = parent instanceof View ? (View) parent : null;
                    if (r2 != null) {
                        r5 = r2;
                        if (r2.A01 == null) {
                            r5 = r13;
                            if (r2 != null) {
                                if (r2.A02 != null) {
                                    r13 = r2;
                                }
                            }
                        } else if (r2.A02 != null) {
                            r13 = r2;
                        }
                    } else {
                        r5 = r13;
                        if (r2 != null) {
                            if (r2.A02 != null) {
                                r13 = r2;
                            }
                        }
                    }
                    int width = (r5 == null || !r5.A03 || view2 == null) ? view.getWidth() : view2.getWidth();
                    int height = (r13 == null || !r13.A03 || view2 == null) ? view.getHeight() : view2.getHeight();
                    int iA00 = 0;
                    int iA01 = (r5 == null || (function2 = r5.A01) == null) ? 0 : 001.A00(AbstractC1601L6u.A10(function2, width));
                    if (r13 != null && (function1 = r13.A02) != null) {
                        iA00 = 001.A00(AbstractC1601L6u.A10(function1, height));
                    }
                    view.setTranslationX(iA01 * fAbs);
                    view.setTranslationY(iA00 * fAbs);
                }
                return Unit.INSTANCE;
            case 10:
                1pm r14 = (1pm) this.A03;
                if (r14.A03 == this.A00) {
                    C2521Ldm c2521Ldm = (C2521Ldm) ((4xa) this.A01).A00;
                    boolean z4 = false;
                    if (c2521Ldm != null) {
                        z = c2521Ldm.A07;
                        z2 = c2521Ldm.A09;
                        z4 = c2521Ldm.A05;
                        z3 = c2521Ldm.A06;
                    } else {
                        z = false;
                        z2 = false;
                        z3 = true;
                    }
                    if (z != r14.A06 || z2 != r14.A07 || z4 != r14.A04 || z3 != r14.A05) {
                        r14.A06 = z;
                        r14.A07 = z2;
                        r14.A04 = z4;
                        r14.A05 = z3;
                        ((5Sd) this.A02).FCN();
                    }
                }
                return Unit.INSTANCE;
            case 11:
                1G9.A07(new NIC(this.A00, this.A02, this.A03, null, 13), LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.A01));
                return Unit.INSTANCE;
            case 12:
                4HW.A1R(this.A01);
                CsmBadSuggestionReasonsBottomSheet csmBadSuggestionReasonsBottomSheet = new CsmBadSuggestionReasonsBottomSheet();
                csmBadSuggestionReasonsBottomSheet.setArguments(001.A06());
                Object obj3 = this.A02;
                csmBadSuggestionReasonsBottomSheet.A01 = C6616NOn.A02(this.A00, obj3, 42);
                csmBadSuggestionReasonsBottomSheet.A00 = C1629L7w.A03(obj3, 33);
                csmBadSuggestionReasonsBottomSheet.A1L((0YG) this.A03, "CsmBadSuggestionReasonsBottomSheet");
                return Unit.INSTANCE;
            case 13:
                C3461LtR c3461LtR = (C3461LtR) this.A03;
                Number numberA0m = 18k.A0m(c3461LtR.A00, (java.util.Map) c3461LtR.A01.A01.getValue());
                Integer numA01 = numberA0m != null ? AbstractC4920Mdp.A01(c3461LtR.A02, numberA0m.intValue()) : null;
                Number number2 = (Number) Fv4.A0k(this.A02);
                Number number3 = number2 != null ? (Number) QJb.A13(c3461LtR.A02, number2.intValue()) : null;
                if (numA01 == null || numberA0m == null) {
                    numA01 = null;
                } else {
                    int iIntValue = numberA0m.intValue();
                    if (number3 != null && iIntValue == number3.intValue()) {
                        numA01 = null;
                    }
                }
                AbstractC1600L6t.A1X(this.A00, numA01);
                if (numA01 == null) {
                    return null;
                }
                ANR.A1M(this.A01, numA01);
                return null;
            case 14:
                ((2np) this.A00).A03(((C3461LtR) this.A03).A02);
                Object objA0k = Fv4.A0k(this.A01);
                if (objA0k != null) {
                    ANR.A1M(this.A02, objA0k);
                }
                return Unit.INSTANCE;
            case 15:
                C3621Lw2 c3621Lw2 = (C3621Lw2) this.A03;
                C4921Mdq c4921Mdq = C3621Lw2.A0q;
                if (c3621Lw2.A0b && (i2 = c3621Lw2.A01) > 0) {
                    2np r15 = (2np) this.A01;
                    if (i2 != AbstractC1602L6v.A0C(r15)) {
                        AbstractC1600L6t.A1T(r15, i2);
                        Tmk.A05(((2Gk) this.A02).A0D, (1Pz) this.A00);
                    }
                }
                return C6566NMo.A00(146);
            case 16:
                Number number4 = (Number) this.A00;
                Context context = ((2Gk) this.A03).A0D.A0B;
                return number4 != null ? new C5228Mk7(context, (C4681MZi) this.A02, (Function1) this.A01, number4.longValue()) : new C5228Mk7(context, (C4681MZi) this.A02, (Function1) this.A01);
            case 17:
                Number number5 = (Number) this.A01;
                Context context2 = ((2Gk) this.A03).A0D.A0B;
                if (number5 == null) {
                    return new C5306Mm3(context2, (C4681MZi) this.A02, (Function0) this.A00);
                }
                C4681MZi c4681MZi = (C4681MZi) this.A02;
                return new C5306Mm3(context2, c4681MZi, Long.valueOf(number5.longValue()), (Function0) this.A00, 18m.A1U(context2, c4681MZi));
            case 18:
                18l.A1V(true, (Function1) this.A01);
                Function1 function4 = (Function1) this.A03;
                if (function4 != null) {
                    function4.invoke(((Lc5) this.A00).A05);
                }
                function3 = (Function1) this.A02;
                if (function3 != null) {
                    objValueOf = ((Lc5) this.A00).A05;
                    function3.invoke(objValueOf);
                }
                return Unit.INSTANCE;
            case 19:
                C3598Lvf c3598Lvf = (C3598Lvf) this.A03;
                1Rt r16 = C3598Lvf.A0C;
                if (c3598Lvf.A02 != MBI.DEFAULT) {
                    ((Handler) this.A01).removeCallbacks((Runnable) this.A02);
                }
                C6614NOl.A04((2Vu) this.A00, c3598Lvf, 83);
                return null;
            case 20:
                C3598Lvf c3598Lvf2 = (C3598Lvf) this.A03;
                1Rt r17 = C3598Lvf.A0C;
                c3598Lvf2.A08.invoke(MBI.DEFAULT);
                ((2Vu) this.A00).A02(C2498Ld9.A02);
                return Fv3.A0K(new C6569NMr((Handler) this.A01, (Runnable) this.A02, 94));
            case 21:
                C5760Mv6 c5760Mv6 = new C5760Mv6((2Vu) this.A01, (2Vu) this.A03, (2Vu) this.A02);
                19I r18 = (19I) this.A00;
                ((C4806Mby) 19I.A0F(r18)).A05.add(c5760Mv6);
                return C6569NMr.A00(r18, c5760Mv6, 95);
            case 22:
                7HC r19 = (7HC) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (r19.A0V(fbUserSession, (ThreadKey) null, B5K.A0L)) {
                    ThreadKey threadKey = (ThreadKey) this.A03;
                    if (threadKey.A1G()) {
                        lValueOf = (Long) C5271Mkx.A01.get(threadKey);
                        if (lValueOf != null) {
                        }
                    } else {
                        lValueOf = Long.valueOf(threadKey.A12());
                    }
                    if (18k.A1Y(AbstractC1600L6t.A0V(fbUserSession), 72340898673728880L)) {
                        AtomicReference atomicReference = (AtomicReference) this.A02;
                        Object andSet = atomicReference.getAndSet(null);
                        if (andSet != null && (c4373MNa = (C4373MNa) AbstractC5005MfE.A00.remove(andSet)) != null && (r0 = c4373MNa.A00) != null) {
                            r0.AUe((CancellationException) null);
                        }
                        String strA0f = 18l.A0f();
                        atomicReference.set(strA0f);
                        String str2 = threadKey.A1R() ? "ONE_TO_ONE" : "GROUP";
                        Integer num = 0Rv.A01;
                        String strA0p = 18l.A0p(lValueOf);
                        boolean zA1L = threadKey.A1L();
                        String strA0f2 = 18l.A0f();
                        C6159N4m c6159N4m = new C6159N4m(fbUserSession, lValueOf);
                        csz.A0n(fbUserSession);
                        M9B m9b = new M9B(fbUserSession, 0Rv.A00, 16);
                        m9b.A00 = fbUserSession;
                        m9b.A02 = num;
                        m9b.A05 = strA0p;
                        m9b.A06 = str2;
                        m9b.A08 = zA1L;
                        m9b.A04 = strA0f;
                        m9b.A03 = strA0f2;
                        m9b.A01 = c6159N4m;
                        m9b.A07 = null;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC5005MfE.A00(fbUserSession, m9b, strA0f);
                    }
                }
                return Unit.INSTANCE;
            case 23:
                C5981Myi c5981Myi = (C5981Myi) this.A03;
                return Boolean.valueOf(c5981Myi.A03.A00((0YG) this.A01, c5981Myi.A00, (MsgrArenaLoggingContext) this.A02, c5981Myi.A02, String.valueOf(((Bwn) this.A00).A00), null));
            case 24:
                Function1 function5 = (Function1) this.A02;
                EditText editText = (EditText) this.A00;
                Number number6 = (Number) this.A01;
                CharSequence hint = editText.getHint();
                if (hint == null || hint.length() <= 0) {
                    compoundPaddingLeft = 0;
                } else if (number6 != null) {
                    compoundPaddingLeft = C3617Lvy.A03(editText, hint, number6.intValue());
                } else {
                    StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(hint, 0, hint.length(), editText.getPaint(), (int) (168.0f * AbstractC1602L6v.A02(editText))).build();
                    csz.A0a(staticLayoutBuild);
                    int lineCount = staticLayoutBuild.getLineCount();
                    int iMax = 0;
                    for (int i3 = 0; i3 < lineCount; i3++) {
                        iMax = Math.max(iMax, AbstractC1600L6t.A05(staticLayoutBuild.getLineWidth(i3)));
                    }
                    if (iMax > 0) {
                        compoundPaddingLeft = iMax + editText.getCompoundPaddingLeft() + editText.getCompoundPaddingRight();
                    } else {
                        compoundPaddingLeft = 0;
                    }
                }
                Fv3.A1Z(function5, compoundPaddingLeft);
                function3 = (Function1) this.A03;
                Editable text = editText.getText();
                objValueOf = Integer.valueOf((text == null || text.length() <= 0) ? 0 : number6 != null ? C3617Lvy.A03(editText, text, number6.intValue()) : AbstractC1600L6t.A05(Layout.getDesiredWidth(text, editText.getPaint())) + editText.getCompoundPaddingLeft() + editText.getCompoundPaddingRight());
                function3.invoke(objValueOf);
                return Unit.INSTANCE;
            case 25:
                CloseFriendsConsumptionBottomSheetFragment closeFriendsConsumptionBottomSheetFragment = (CloseFriendsConsumptionBottomSheetFragment) this.A03;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                closeFriendsConsumptionBottomSheetFragment.A05 = true;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                MIS mis = (MIS) this.A02;
                EnumC4231MHg enumC4231MHg = EnumC4231MHg.CONSUMPTION_SHEET_MANAGE;
                csz.A0n(fbUserSession2);
                csz.A0q(mis, 1);
                AbstractC4931Me1.A00(enumC4231MHg, EnumC4238MHn.CF_CONSUMPTION_SHEET_CTA_TAP, fbUserSession2, mis);
                4HW.A1R(this.A00);
                closeFriendsConsumptionBottomSheetFragment.A1O();
                return Unit.INSTANCE;
            case 26:
                L9P l9p = (L9P) this.A00;
                EditText editText2 = (EditText) this.A03;
                l9p.A05 = editText2.getText();
                l9p.A02 = null;
                L9Q l9q = (L9Q) this.A02;
                Object obj4 = this.A01;
                csz.A0n(obj4);
                l9q.A00.remove(obj4);
                editText2.setOnFocusChangeListener(null);
                editText2.removeTextChangedListener(l9p.A01);
                L9R l9r = l9p.A03;
                if (l9r == null) {
                    throw 001.A0P();
                }
                csz.A0n(editText2);
                Editable text2 = editText2.getText();
                Editable editable = l9r.A0F;
                if (!csz.areEqual(text2, editable)) {
                    editText2.setText(editable);
                }
                float textSize = editText2.getTextSize();
                float f = l9r.A03;
                if (textSize != f) {
                    editText2.setTextSize(f);
                }
                ColorStateList textColors = editText2.getTextColors();
                ColorStateList colorStateList = l9r.A0A;
                if (textColors != colorStateList) {
                    editText2.setTextColor(colorStateList);
                }
                CharSequence hint2 = editText2.getHint();
                CharSequence charSequence2 = l9r.A0J;
                if (!csz.areEqual(hint2, charSequence2)) {
                    editText2.setHint(charSequence2);
                }
                ColorStateList hintTextColors = editText2.getHintTextColors();
                ColorStateList colorStateList2 = l9r.A09;
                if (hintTextColors != colorStateList2) {
                    editText2.setHintTextColor(colorStateList2);
                }
                int highlightColor = editText2.getHighlightColor();
                int i4 = l9r.A05;
                if (highlightColor != i4) {
                    editText2.setHighlightColor(i4);
                }
                int gravity = editText2.getGravity();
                int i5 = l9r.A04;
                if (gravity != i5) {
                    editText2.setGravity(i5);
                }
                Rect rect = l9r.A0B;
                editText2.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                L9S l9s = l9r.A0I;
                editText2.setShadowLayer(l9s.A02, l9s.A00, l9s.A01, l9s.A03);
                editText2.setLineSpacing(l9r.A01, l9r.A02);
                if (L9H.A01()) {
                    L9U.A00(l9r.A0E, editText2);
                }
                Drawable background = editText2.getBackground();
                Drawable drawable = l9r.A0D;
                if (background != drawable) {
                    editText2.setBackground(drawable);
                }
                int imeOptions = editText2.getImeOptions();
                int i6 = l9r.A06;
                if (imeOptions != i6) {
                    editText2.setImeOptions(i6);
                }
                int inputType = editText2.getInputType();
                int i7 = l9r.A07;
                if (inputType != i7) {
                    editText2.setInputType(i7);
                }
                editText2.setSingleLine(l9r.A0K);
                int maxLines = editText2.getMaxLines();
                int i8 = l9r.A08;
                if (maxLines != i8) {
                    editText2.setMaxLines(i8);
                }
                KeyListener keyListener = editText2.getKeyListener();
                KeyListener keyListener2 = l9r.A0H;
                if (keyListener != keyListener2) {
                    editText2.setKeyListener(keyListener2);
                }
                editText2.setEnabled(true);
                Typeface typeface = editText2.getTypeface();
                Typeface typeface2 = l9r.A0C;
                if (!csz.areEqual(typeface, typeface2)) {
                    editText2.setTypeface(typeface2);
                }
                editText2.setOnEditorActionListener(null);
                TextUtils.TruncateAt ellipsize = editText2.getEllipsize();
                TextUtils.TruncateAt truncateAt = l9r.A0G;
                if (ellipsize != truncateAt) {
                    editText2.setEllipsize(truncateAt);
                }
                editText2.setLetterSpacing(l9r.A00);
                boolean showSoftInputOnFocus = editText2.getShowSoftInputOnFocus();
                boolean z5 = l9r.A0L;
                if (showSoftInputOnFocus != z5) {
                    editText2.setShowSoftInputOnFocus(z5);
                }
                L9W.A01(editText2);
                064.A0G(editText2, (0Vl) null, (String[]) null);
                return Unit.INSTANCE;
            case 27:
                C3047Lml c3047Lml = (C3047Lml) this.A03;
                Function1 function6 = c3047Lml.A06;
                List list = (List) this.A00;
                18l.A1V(ANR.A1Y(list), function6);
                C5019MfS c5019MfS = (C5019MfS) this.A01;
                FbUserSession fbUserSession3 = c3047Lml.A01;
                Context contextA06 = Fv3.A06(this.A02);
                U6d u6d = c3047Lml.A04;
                ArrayList arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(((C2390LbD) it.next()).A01);
                }
                String str3 = c3047Lml.A05;
                HqD.A1P(fbUserSession3, contextA06, u6d, str3);
                0MK r20 = c5019MfS.A00.A00;
                r20.get();
                if (18k.A1Y(1B2.A06(), 72341177844113545L)) {
                    C5019MfS.A00(contextA06, fbUserSession3, u6d, c5019MfS, str3, arrayListA02, 0);
                }
                r20.get();
                if (18k.A1Y(1B2.A06(), 72341177844244618L)) {
                    190.A03(98665);
                    java.util.Map mapA0q = ANT.A0q("referral_source", AbstractC5186MiW.A00(u6d), 02y.A00("is_first_screen", true), 02y.A00("logging_parameters", ANT.A0q("mechanism", "see_all_button", 02y.A00("session_id", 18l.A0f()), 02y.A00("surface", fv3.A00(27)))));
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    linkedHashMapA13.putAll(mapA0q);
                    BitSet bitSetA0y = Fv3.A0y(0);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    long jA0J = 18k.A0J(1B2.A06(), 72622652820882815L);
                    if (bitSetA0y.nextClearBit(0) < 0) {
                        throw 4HW.A0h();
                    }
                    LinkedHashMap linkedHashMapA14 = 18k.A13();
                    Iterator itA17 = 001.A17(linkedHashMapA13);
                    while (itA17.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA17);
                        4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, AbstractC5531MrO.A00);
                    }
                    V2k v2k = new V2k(true, (Integer) null, "com.bloks.www.screen_query.avatar_bridges_viewer_unlockables", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, jA0J, true);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    SsJ ssJA0c = AbstractC1603L6w.A0c(contextA06);
                    UvK uvK = new UvK();
                    uvK.A02 = U9o.A04;
                    uvK.A03 = T1m.A05;
                    v2k.FMT(ssJA0c, null, (ViM[]) Arrays.copyOf(new ViM[]{uvK.A04()}, 1), true, false);
                }
                return L7B.A00(141);
            case 28:
                1PX r21 = (1PX) this.A03;
                1PX r22 = (1PX) this.A02;
                1PX r23 = (1PX) this.A00;
                1PX r24 = (1PX) this.A01;
                18n.A1B(r21, r22, r23, r24);
                MLD mld = new MLD();
                mld.A03 = r21;
                mld.A02 = r22;
                mld.A00 = r23;
                mld.A01 = r24;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mld;
            case 29:
                2np r25 = (2np) this.A00;
                if (Fv7.A1a(r25)) {
                    r25.A02();
                    return null;
                }
                ((6QX) this.A03).A0E.invoke(((2Gk) this.A02).A0D, Fv4.A0k(this.A01));
                return null;
            case 30:
                1PX r26 = (1PX) this.A01;
                L7I l7i = (L7I) this.A03;
                boolean z6 = l7i.A01;
                r26.A00(Boolean.valueOf(z6));
                ValueAnimator valueAnimator = (ValueAnimator) Fv4.A0k(this.A00);
                if (z6) {
                    valueAnimator.cancel();
                    Fv4.A1G((1PX) this.A02, l7i.A00);
                } else {
                    float fA05 = AbstractC1602L6v.A05((1PX) this.A02);
                    float f2 = Float.isNaN(fA05) ? 0.0f : fA05;
                    float f3 = l7i.A00;
                    float[] fArrA1b = AbstractC1600L6t.A1b(f2, 2);
                    fArrA1b[1] = f3;
                    valueAnimator.setFloatValues(fArrA1b);
                    0Hq.A00(valueAnimator);
                }
                return Fv3.A0K(L7G.A03(valueAnimator, 66));
            case 31:
                CharSequence charSequence3 = (CharSequence) this.A01;
                csz.A0n(charSequence3);
                return ((NT4) this.A00).ACC(Fv3.A06(this.A03), C5285MlC.A04.A02(charSequence3), (List) this.A02);
            case 32:
                Number number7 = (Number) this.A00;
                if (number7 == null) {
                    return null;
                }
                2Gk r27 = (2Gk) this.A02;
                AbstractC4255MIe abstractC4255MIe = (AbstractC4255MIe) this.A01;
                int iIntValue2 = number7.intValue();
                boolean zA1Q = 18m.A1Q(r27, abstractC4255MIe);
                if (abstractC4255MIe instanceof M3V) {
                    GradientDrawable gradientDrawableA08 = Fv4.A08(zA1Q ? 1 : 0);
                    gradientDrawableA08.setColor(iIntValue2);
                    gradientDrawableA08.setStroke(zA1Q ? 1 : 0, 0);
                    return gradientDrawableA08;
                }
                if (!(abstractC4255MIe instanceof M3U)) {
                    if (abstractC4255MIe instanceof M3W) {
                        return Fv3.A08(iIntValue2);
                    }
                    throw 18k.A1A();
                }
                int iA02 = Fv5.A02(r27, ((M3U) abstractC4255MIe).A00);
                GradientDrawable gradientDrawableA09 = Fv4.A08(0);
                gradientDrawableA09.setColor(iIntValue2);
                gradientDrawableA09.setCornerRadius(iA02);
                return gradientDrawableA09;
            case 33:
                2Vu r28 = (2Vu) this.A01;
                C3474Lte c3474Lte = (C3474Lte) this.A03;
                L9P l9p2 = c3474Lte.A02;
                l9p2.A04();
                Fv4.A1H(r28, 002.A0o(l9p2.A04().length()));
                2Vu r29 = (2Vu) this.A00;
                L9P l9p3 = c3474Lte.A02;
                l9p3.A04();
                Fv4.A1H(r29, QJX.A19(l9p3.A04()));
                Function0 function0 = c3474Lte.A0C;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 34:
                Object obj5 = this.A00;
                Context context3 = (Context) this.A01;
                List list2 = ((C2631Lg2) this.A03).A00.A03;
                csz.A0n(context3);
                csz.A0f(list2);
                C5283MlA.A02("settings_button_clicked");
                Activity activityA00 = C5090Mgp.A00(context3);
                UvK uvK2 = new UvK();
                uvK2.A03 = T1m.A04;
                T1o t1oA04 = uvK2.A04();
                t1oA04.A01 = T1k.A04;
                19I r30 = UoM.A00;
                QOK qok = new QOK();
                qok.A0A = t1oA04;
                MSGAppScreenConfig mSGAppScreenConfig = new MSGAppScreenConfig(qok);
                MLY mly = new MLY();
                mly.A05 = 001.A12();
                HashMap mapA12 = 001.A12();
                mly.A04 = mapA12;
                mly.A03 = 001.A12();
                mly.A02 = Fv3.A0y(0);
                mly.A01 = activityA00;
                mly.A00 = 719983200;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA12.put("did_select_remove", new T06(new YK6(C6571NMt.A02(activityA00, list2, obj5, 83), mly, 79)));
                19I.A0H(UoM.A00);
                mly.A05.put("waterfall_id", L74.A00.A02());
                HashMap mapA01 = 3oF.A01(mly.A05);
                java.util.Map map = mly.A04;
                ArrayList arrayListA0z = 001.A0z();
                HashMap mapA13 = 001.A12();
                int i9 = mly.A00;
                mapA13.putAll(mly.A03);
                Skk.A00(mly.A01, (SparseArray) null, mSGAppScreenConfig, (Srx) null, (ViJ) null, "com.bloks.www.bloks.caa.login.feta_aymh_removal_bottom_sheet", (String) null, arrayListA0z, mapA13, map, mapA01, i9, 32);
                return Unit.INSTANCE;
            case 35:
                ((2Vu) this.A01).A00();
                Context context4 = (Context) this.A00;
                ML1 ml1 = (ML1) this.A02;
                if (context4 instanceof FragmentActivity) {
                    Activity activity = (Activity) context4;
                    if (!activity.isDestroyed()) {
                        ViewGroup viewGroup = (ViewGroup) HqA.A04(activity);
                        if (viewGroup instanceof FrameLayout) {
                            FrameLayout frameLayout = (FrameLayout) viewGroup;
                            csz.A0n(frameLayout);
                            ml1.A01.post(new RunnableC6322NAx(frameLayout, ml1, true));
                        }
                    }
                }
                return Unit.INSTANCE;
            case 36:
                C2956LlI c2956LlI = (C2956LlI) this.A03;
                65P r31 = (65P) this.A02;
                C5090Mgp c5090Mgp = (C5090Mgp) this.A00;
                Function0 function7 = (Function0) this.A01;
                c5090Mgp.A03(Fv3.A05(r31), c2956LlI.A01, null, function7, A00(c5090Mgp, c2956LlI, r31, function7, 36));
                return Unit.INSTANCE;
            case 37:
                C5283MlA.A01((C5283MlA) this.A01, "forgot_password_button_clicked");
                C3282LqY c3282LqY = (C3282LqY) this.A03;
                C3282LqY.A03((2Gk) this.A02, c3282LqY, (C5090Mgp) this.A00, L9P.A02(c3282LqY.A00), c3282LqY.A01);
                return Unit.INSTANCE;
            case 38:
                ((C3107Lnj) this.A03).A04.invoke();
                L82.A02((2Vu) this.A02, 78);
                C5057MgD.A00.A00((2Gk) this.A01, (C5283MlA) this.A00);
                return Unit.INSTANCE;
            case 39:
                MQ3 mq3 = (MQ3) this.A01;
                Dhj.A14(mq3.A01);
                mq3.A01.A03((Object) null);
                Choreographer.getInstance().removeFrameCallback((ChoreographerFrameCallbackC5431Mpm) this.A02);
                C3639LwL.A0A(mq3);
                ((Handler) this.A00).removeCallbacksAndMessages(null);
                return Unit.INSTANCE;
            case 40:
                return Fv3.A0K(A00(this.A00, this.A03, this.A02, this.A01, 39));
            case 41:
                return Fv3.A0K(C1618L7l.A04(this.A02, 18));
            case 42:
                C3639LwL c3639LwL = (C3639LwL) this.A03;
                if (c3639LwL.A02 != MB0.HOST_OWNED && Fv7.A04((2Vu) this.A00) > c3639LwL.A00) {
                    ((Handler) this.A01).post(new N9K((XLx) this.A02));
                }
                return C6567NMp.A00(56);
            case 43:
                2Gk r32 = (2Gk) this.A02;
                r32.A08(-315536237);
                try {
                    C3184Loy c3184Loy = (C3184Loy) this.A03;
                    int iA03 = Fv8.A03(r32, C1618L7l.A04(c3184Loy, 56), new Object[]{c3184Loy.A0H, c3184Loy.A09});
                    if (iA03 != -1 && AbstractC1602L6v.A1Z(this.A00)) {
                        ((62i) this.A01).A02(iA03, c3184Loy.A02);
                    }
                    return C6567NMp.A00(85);
                } catch (Throwable th) {
                    r32.A07();
                    throw th;
                }
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                Object obj6 = this.A00;
                Function1 function8 = (Function1) this.A03;
                Function1 function9 = (Function1) this.A02;
                Function1 function10 = (Function1) this.A01;
                18n.A19(obj6, function8);
                csz.A0f(function9);
                csz.A0g(function10);
                C4007M8e c4007M8e = new C4007M8e();
                HqE.A0x(c4007M8e, "fragment_props", obj6);
                c4007M8e.A05 = function8;
                c4007M8e.A04 = function9;
                c4007M8e.A03 = function10;
                return c4007M8e;
            case 45:
                Context contextA07 = Fv3.A06(this.A02);
                TextureView textureView = new TextureView(contextA07);
                18l.A11(textureView, -1);
                AbstractC1600L6t.A1X(this.A01, textureView);
                BMU bmu = new BMU("memu_onboarding");
                bmu.A00(BNd.A03, textureView);
                DCb dCbA00 = bDh.A00.A00(contextA07, new BMV(bmu), (Dab) null);
                AbstractC1600L6t.A1X(this.A00, dCbA00);
                C5806Mvq c5806Mvq = new C5806Mvq((C2966LlS) this.A03);
                return Fv3.A0K(C6570NMs.A00(c5806Mvq, AbstractC1603L6w.A0U(dCbA00, c5806Mvq), 97));
            case 46:
                M8E.A02((M8E) this.A03, (Function0) this.A01);
                NTH nth = (NTH) this.A00;
                Fuk fuk = ((ImagineVideoViewModel) this.A02).A0R;
                String str4 = ((C5339Mmj) fuk.getValue()).A0F;
                String strA00 = MTX.A00(((C5339Mmj) fuk.getValue()).A0C);
                csz.A0o(str4);
                LinkedHashMap linkedHashMapA15 = 18k.A13();
                linkedHashMapA15.put("upsell_type", str4);
                linkedHashMapA15.put("upsell_button_action", strA00);
                0K2 r33 = ((C6087N1l) nth).A00.A5Z("nme_gai_waterfall_event");
                if (r33.isSampled()) {
                    r33.A7o(MH6.MOVIE_GEN, "surface");
                    r33.A7o(MHH.CLICK, "event");
                    r33.A7o(MH5.ENTRYPOINT, "stage");
                    r33.A9w("entrypoint", "nme_gai_meta_ai_movie_gen_generation_dialog");
                    r33.A8a("extra_data", linkedHashMapA15);
                    r33.EAs();
                }
                return Unit.INSTANCE;
            case 47:
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A00;
                ImagineVideoParams imagineVideoParams = (ImagineVideoParams) this.A03;
                NRZ nrz = (NRZ) this.A01;
                Function1 function11 = (Function1) this.A02;
                18m.A1B(interfaceC6707NSb, imagineVideoParams, function11);
                C3965M6j c3965M6j = new C3965M6j();
                c3965M6j.setArguments(AbstractC5257Mkj.A00(imagineVideoParams, null, interfaceC6707NSb));
                c3965M6j.A00 = function11;
                ((M8N) c3965M6j).A00 = nrz;
                return c3965M6j;
            case 48:
                C3542Lul c3542Lul = (C3542Lul) this.A03;
                List list3 = (List) this.A02;
                2Vu r34 = (2Vu) this.A00;
                Object obj7 = this.A01;
                1nX r35 = 39B.A05();
                C6174N5e c6174N5e = c3542Lul.A03;
                r35.add(new C3508LuC(c6174N5e.A00, c6174N5e.A02, c3542Lul.A02.A0V));
                if (!list3.isEmpty()) {
                    20X r36 = 1Rt.A02;
                    ArrayList arrayListA0z2 = 001.A0z();
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        Fv7.A1Y(arrayListA0z2, it2);
                    }
                    r35.add(Fv7.A0d(r36, arrayListA0z2));
                }
                List<C5157Mhw> list4 = c6174N5e.A01;
                if (!list4.isEmpty()) {
                    1S9 r110 = Fv5.A0t();
                    20X r111 = 1Rt.A02;
                    ArrayList arrayListA0z3 = 001.A0z();
                    for (C5157Mhw c5157Mhw : list4) {
                        EnumC4102MBw enumC4102MBwA03 = C3542Lul.A03(r34, c5157Mhw);
                        String str5 = c5157Mhw.A03;
                        boolean z7 = true;
                        boolean zA1W = 001.A1W(c5157Mhw.A02, 0Rv.A00);
                        if (enumC4102MBwA03 != EnumC4102MBw.PENDING) {
                            z7 = false;
                        }
                        C6570NMs c6570NMsA00 = C6570NMs.A00(c5157Mhw, obj7, 136);
                        C2896LkK c2896LkK = new C2896LkK();
                        c2896LkK.A00 = str5;
                        c2896LkK.A03 = zA1W;
                        c2896LkK.A02 = z7;
                        c2896LkK.A01 = c6570NMsA00;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z3.add(c2896LkK);
                    }
                    r35.add(new 2IP(r111, r110, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                }
                return 39B.A07(r35);
            case 49:
                ((L9P) this.A01).A06();
                DatePickerDialog datePickerDialogA0B = Fv9.A0B(new C5359Mn5(this.A03, 0), (Context) this.A00, (Calendar) this.A02);
                datePicker = datePickerDialogA0B.getDatePicker();
                jCurrentTimeMillis = System.currentTimeMillis();
                datePickerDialog = datePickerDialogA0B;
                datePicker.setMinDate(jCurrentTimeMillis);
                timePickerDialog = datePickerDialog;
                timePickerDialog.show();
                return Unit.INSTANCE;
            case 50:
                ((L9P) this.A01).A06();
                contextA04 = (Context) this.A00;
                obj2 = this.A03;
                i = 1;
                C5361Mn7 c5361Mn7 = new C5361Mn7(obj2, i);
                C5331Mmb c5331Mmb = (C5331Mmb) this.A02;
                timePickerDialog = new TimePickerDialog(contextA04, c5361Mn7, c5331Mmb.A01, c5331Mmb.A02, DateFormat.is24HourFormat(contextA04));
                timePickerDialog.show();
                return Unit.INSTANCE;
            case 51:
                ((L9P) this.A00).A06();
                Context contextA05 = Fv4.A04(this.A02);
                C5359Mn5 c5359Mn5 = new C5359Mn5(this.A03, 1);
                Calendar calendar = (Calendar) this.A01;
                DatePickerDialog datePickerDialog2 = new DatePickerDialog(contextA05, c5359Mn5, calendar.get(1), calendar.get(2), calendar.get(5));
                datePicker = datePickerDialog2.getDatePicker();
                jCurrentTimeMillis = 4HX.A08();
                datePickerDialog = datePickerDialog2;
                datePicker.setMinDate(jCurrentTimeMillis);
                timePickerDialog = datePickerDialog;
                timePickerDialog.show();
                return Unit.INSTANCE;
            case 52:
                ((L9P) this.A00).A06();
                contextA04 = Fv4.A04(this.A01);
                obj2 = this.A03;
                i = 2;
                C5361Mn7 c5361Mn8 = new C5361Mn7(obj2, i);
                C5331Mmb c5331Mmb2 = (C5331Mmb) this.A02;
                timePickerDialog = new TimePickerDialog(contextA04, c5361Mn8, c5331Mmb2.A01, c5331Mmb2.A02, DateFormat.is24HourFormat(contextA04));
                timePickerDialog.show();
                return Unit.INSTANCE;
            case 53:
                InterfaceC7006Nbb interfaceC7006Nbb = (InterfaceC7006Nbb) this.A03;
                interfaceC7006Nbb.ErM(new FeedbackFragmentArgs((InterfaceC6707NSb) this.A02, ((C4761MbD) interfaceC7006Nbb.Bjn().A07.getValue()).A00, 0Rv.A00, null, (List) this.A01));
                return Unit.INSTANCE;
            case 54:
                return AbstractC5257Mkj.A02((Context) this.A02, (NR8) this.A01, (InterfaceC6707NSb) this.A03, (Function0) this.A00);
            case 55:
                InterfaceC7028Nbx interfaceC7028Nbx = (InterfaceC7028Nbx) this.A02;
                if (interfaceC7028Nbx != null) {
                    C3634LwG c3634LwG = (C3634LwG) this.A03;
                    List list5 = (List) this.A00;
                    69K r37 = (69K) this.A01;
                    5lx r38 = C3634LwG.A05;
                    if (c3634LwG.A01 != null) {
                        C3634LwG.A03(r37, list5);
                        list5.size();
                    }
                    C6406NEe c6406NEe = (C6406NEe) interfaceC7028Nbx;
                    C5280Ml7 c5280Ml7A00 = C6406NEe.A00(c6406NEe);
                    AZ7 az7 = c6406NEe.A01.A01;
                    csz.A0q(az7, 0);
                    String str6 = ((4w8) az7).A08;
                    C5280Ml7.A01(c5280Ml7A00, new LcV(str6, ((4w8) az7).A0A), new NOJ(null, 14), false);
                    Gq7 gq7 = c6406NEe.A02;
                    2QH r39 = Gq7.A0g;
                    gq7.A0H.Ecz(str6);
                }
                return Unit.INSTANCE;
            case 56:
                InterfaceC7005Nba interfaceC7005Nba = (InterfaceC7005Nba) this.A02;
                java.util.Map mapA0q2 = ANT.A0q(MGV.A03, MGV.A17, 02y.A00(MGV.A1l, this.A03), 02y.A00(MGV.A0u, MGV.A16));
                DisplayMetrics displayMetrics = (DisplayMetrics) this.A01;
                float f4 = displayMetrics.scaledDensity / displayMetrics.density;
                csz.A0n(interfaceC7005Nba);
                N7Z n7z = new N7Z();
                n7z.A01 = interfaceC7005Nba;
                n7z.A02 = mapA0q2;
                n7z.A00 = f4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C5583MsF(n7z, ((NS1) this.A00).DwR());
            case 57:
                C4426MPb c4426MPbA00 = new C6046Mzu(MGY.A1x, MGV.A1l, null, ((C2818Lj4) this.A03).A01.A0S, false, false).FZM(Fv3.A06(this.A02), (NS1) this.A00);
                TextPaint textPaint = new TextPaint();
                NTY nty = (NTY) this.A01;
                textPaint.setTypeface(c4426MPbA00.A03);
                textPaint.setLetterSpacing(nty.G1M(MGV.A19).A01);
                textPaint.setAntiAlias(true);
                return textPaint;
            case 58:
                AoM aoMA05 = AoL.A05(0Rv.A03, ((C6403NEb) this.A00).A1R);
                String str7 = ((N6H) this.A01).A05;
                if (str7 != null) {
                    aoMA05.A09("media_id", str7);
                }
                aoMA05.A05(((C4837McT) this.A03).A03);
                aoMA05.A03();
                return Unit.INSTANCE;
            case 59:
                C3128Lo4 c3128Lo4 = (C3128Lo4) this.A03;
                if (c3128Lo4.A07) {
                    return null;
                }
                Fv3.A1X(this.A02);
                Fv3.A1R((2Vu) this.A00, c3128Lo4.A05.length());
                ((Handler) Fv4.A0k(this.A01)).removeCallbacksAndMessages(null);
                return null;
            case 60:
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                C3602Lvj c3602Lvj = (C3602Lvj) this.A03;
                2Gk r40 = (2Gk) this.A02;
                NTY nty2 = (NTY) this.A01;
                NS1 ns1 = (NS1) this.A00;
                1Rt r41 = C3602Lvj.A0I;
                int iOrdinal2 = c3602Lvj.A0B.itemConfig.A03.ordinal();
                int i10 = 1;
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        throw 18k.A1A();
                    }
                    i10 = 0;
                }
                gradientDrawableA010.setShape(i10);
                Fv4.A0w(gradientDrawableA010, r40, 2J6.A09());
                gradientDrawableA010.setColor(nty2.AYS(c3602Lvj.A0B.iconBackgroundColor, ns1.DwR()));
                return gradientDrawableA010;
            default:
                LDN ldn = ((C3224Lpc) this.A03).A00;
                C4766MbJ c4766MbJ = (C4766MbJ) this.A02;
                List list6 = c4766MbJ.A01;
                String str8 = null;
                C4449MPz c4449MPz2 = list6 != null ? (C4449MPz) list6.get(001.A00(((1PX) this.A01).A00)) : null;
                LDN.A00(ldn);
                Dhg.A1K(ldn.A09, (Object) null, c4449MPz2 == null ? EnumC4089MBj.SKIPPED : EnumC4089MBj.SELECTED);
                if (c4449MPz2 != null) {
                    String str9 = ldn.A06;
                    Application application = ldn.A00;
                    InterfaceC6707NSb interfaceC6707NSb2 = ldn.A03;
                    5zU viewModelScope = ViewModelKt.getViewModelScope(ldn);
                    if (!str9.equals("IMPLEMENTATION")) {
                        if (str9.equals("NOOP")) {
                            throw new 063(000.A00(434));
                        }
                        throw AbstractC1603L6w.A0j(str9);
                    }
                    csz.A0n(application);
                    csz.A0o(interfaceC6707NSb2);
                    MMj mMj = (MMj) 1DJ.A06(interfaceC6707NSb2, 131300);
                    Integer num2 = c4449MPz2.A00;
                    if (num2 == null) {
                        mez = null;
                    } else {
                        Enum enumA01 = EnumHelper.A01(MUY.A00(num2), MEZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        csz.A0a(enumA01);
                        mez = (MEZ) enumA01;
                    }
                    String str10 = c4449MPz2.A02;
                    String str11 = c4449MPz2.A03;
                    String str12 = c4449MPz2.A05;
                    String str13 = c4449MPz2.A06;
                    String str14 = c4449MPz2.A07;
                    String str15 = c4449MPz2.A01;
                    String str16 = c4449MPz2.A04;
                    C2438Lbz c2438Lbz = new C2438Lbz();
                    c2438Lbz.A00 = mez;
                    c2438Lbz.A02 = str10;
                    c2438Lbz.A03 = str11;
                    c2438Lbz.A05 = str12;
                    c2438Lbz.A06 = str13;
                    c2438Lbz.A07 = str14;
                    c2438Lbz.A01 = str15;
                    c2438Lbz.A04 = str16;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mMj.A00(application, c2438Lbz, viewModelScope);
                }
                InterfaceC6738NTg interfaceC6738NTg = (InterfaceC6738NTg) this.A00;
                List list7 = c4766MbJ.A01;
                if (list7 != null && (c4449MPz = (C4449MPz) list7.get(001.A00(((1PX) this.A01).A00))) != null) {
                    str8 = c4449MPz.A03;
                }
                4So r42 = 4So.A02;
                C1776LEo c1776LEo = new C1776LEo();
                c1776LEo.A07("selected_voice", str8);
                N50.A00(null, r42, c1776LEo, (N50) interfaceC6738NTg, "select", null, 0, 76, 7);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L7M(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.$t = i;
        this.A01 = obj4;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7M(AbstractC1830LGw abstractC1830LGw, C4439MPo c4439MPo, 1kA r4, C1829LGv c1829LGv, int i) {
        super(0);
        this.$t = i;
        this.A03 = abstractC1830LGw;
        if (1 - i != 0) {
            this.A02 = c1829LGv;
            this.A00 = c4439MPo;
        } else {
            this.A00 = c4439MPo;
            this.A02 = c1829LGv;
        }
        this.A01 = r4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7M(2np r2, 2np r3, C3461LtR c3461LtR, Function1 function1, int i) {
        super(0);
        this.$t = i;
        if (13 - i != 0) {
            this.A00 = r2;
            this.A03 = c3461LtR;
            this.A01 = r3;
            this.A02 = function1;
        } else {
            this.A03 = c3461LtR;
            this.A02 = r2;
            this.A00 = r3;
            this.A01 = function1;
        }
    }
}
