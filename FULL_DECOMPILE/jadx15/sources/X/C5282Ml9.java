package X;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ml9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5282Ml9 {
    public View A00;
    public View.OnAttachStateChangeListener A01;
    public View A02;
    public View A03;
    public ViewTreeObserver.OnGlobalLayoutListener A04;
    public Runnable A05;
    public final Context A06;
    public final InterfaceC6707NSb A07;
    public final Function0 A08;
    public final Function0 A09;
    public final Function0 A0A;
    public final Function0 A0B;
    public final Function0 A0C;
    public final Function1 A0D;
    public final Function1 A0E;
    public final Handler A0F;
    public final MEI A0G;
    public final Function0 A0H;

    public C5282Ml9(Context context, InterfaceC6707NSb interfaceC6707NSb, AbstractC4296MJt abstractC4296MJt, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function1 function7) {
        MEI mei;
        this.A06 = context;
        this.A07 = interfaceC6707NSb;
        this.A0A = function0;
        this.A0E = function6;
        this.A0D = function7;
        this.A0C = function1;
        this.A0B = function2;
        this.A08 = function3;
        this.A09 = function4;
        this.A0H = function5;
        Function0 function8 = (Function0) AbstractC4580MVf.A00.get(abstractC4296MJt.getClass());
        this.A0G = (function8 == null || (mei = (MEI) function8.invoke()) == null) ? MEI.A02 : mei;
        this.A0F = 001.A07();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:75:0x013d A[Catch: Exception -> 0x01f6, TryCatch #0 {Exception -> 0x01f6, blocks: (B:3:0x0002, B:5:0x0026, B:7:0x003e, B:8:0x0044, B:10:0x0048, B:14:0x0056, B:16:0x005c, B:20:0x0068, B:22:0x006e, B:25:0x0078, B:27:0x007c, B:77:0x0148, B:82:0x0157, B:85:0x0163, B:89:0x01a8, B:97:0x01d6, B:98:0x01de, B:94:0x01c5, B:95:0x01c9, B:96:0x01ca, B:88:0x018b, B:31:0x0088, B:33:0x0091, B:34:0x00a9, B:36:0x00af, B:38:0x00b7, B:39:0x00bb, B:40:0x00c3, B:42:0x00c9, B:44:0x00d6, B:46:0x00dc, B:48:0x00e3, B:50:0x00e9, B:51:0x00ed, B:53:0x00f3, B:55:0x00ff, B:57:0x0105, B:59:0x010b, B:61:0x0111, B:64:0x011a, B:66:0x0122, B:68:0x0128, B:70:0x012e, B:72:0x0134, B:75:0x013d), top: B:103:0x0002 }] */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x01fd: INVOKE (r0v1 ?? I:boolean), (r9 I:kotlin.jvm.functions.Function1) STATIC call: X.18l.A1V(boolean, kotlin.jvm.functions.Function1):void, block:B:101:0x01f7 */
    public static final void A00(Activity activity, C5282Ml9 c5282Ml9, String str, String str2, Function0 function0, Function1 function1) throws 0Up {
        Function1 function1A1V;
        View view;
        View view2;
        ViewGroup viewGroup;
        09m r0;
        Dialog dialogA1B;
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        Dialog dialogA1B2;
        PathInterpolator pathInterpolator;
        try {
            Context context = c5282Ml9.A06;
            MEI mei = c5282Ml9.A0G;
            1Rt r1 = Fv3.A0T();
            C2981Llh c2981Llh = new C2981Llh();
            c2981Llh.A03 = str;
            c2981Llh.A02 = str2;
            c2981Llh.A04 = function0;
            c2981Llh.A01 = mei;
            c2981Llh.A00 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            View viewA00 = 1uA.A00(context, c2981Llh);
            float fA00 = 18m.A00(context);
            int i = (int) (8.0f * fA00);
            int i2 = (int) (16.0f * fA00);
            Function0 function2 = c5282Ml9.A09;
            View view3 = null;
            View view4 = function2 != null ? (View) function2.invoke() : null;
            Function0 function3 = c5282Ml9.A08;
            View view5 = function3 != null ? (View) function3.invoke() : null;
            if (view4 == null || !view4.isAttachedToWindow()) {
                view = null;
            } else {
                view = view4;
                if (view4.getHeight() <= 0) {
                    view = null;
                }
            }
            if (view5 == null || !view5.isAttachedToWindow()) {
                view2 = null;
            } else {
                view2 = view5;
                if (view5.getHeight() <= 0) {
                    view2 = null;
                }
            }
            Function0 function4 = c5282Ml9.A0H;
            if (function4 == null || (viewGroup = (ViewGroup) function4.invoke()) == null) {
                if (view4 == null) {
                    view4 = view5;
                }
                if (activity instanceof FragmentActivity) {
                    SRY sry = new SRY(HqC.A1B(((FragmentActivity) activity).DCY()));
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj : sry) {
                        if (obj instanceof 09m) {
                            arrayListA0z.add(obj);
                        }
                    }
                    ArrayList arrayListA0z2 = 001.A0z();
                    for (Object obj2 : arrayListA0z) {
                        09m r2 = (09m) obj2;
                        if (r2.isVisible() && (dialogA1B2 = r2.A1B()) != null && dialogA1B2.isShowing()) {
                            arrayListA0z2.add(obj2);
                        }
                    }
                    if (view4 != null) {
                        Iterator it = arrayListA0z2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Dialog dialogA1B3 = ((09m) it.next()).A1B();
                                if (dialogA1B3 == null || (window2 = dialogA1B3.getWindow()) == null || (decorView2 = window2.getDecorView()) == null || view4.getRootView() != decorView2 || (viewGroup = (ViewGroup) decorView2.findViewById(R.id.content)) == null) {
                                }
                            } else {
                                r0 = (09m) QJb.A0y(arrayListA0z2);
                                if (r0 != null || (dialogA1B = r0.A1B()) == null || (window = dialogA1B.getWindow()) == null || (decorView = window.getDecorView()) == null || (viewGroup = (ViewGroup) decorView.findViewById(R.id.content)) == null) {
                                    View viewFindViewById = activity.findViewById(R.id.content);
                                    csz.A0a(viewFindViewById);
                                    viewGroup = (ViewGroup) viewFindViewById;
                                }
                            }
                        }
                    } else {
                        r0 = (09m) QJb.A0y(arrayListA0z2);
                        if (r0 != null) {
                            View viewFindViewById2 = activity.findViewById(R.id.content);
                            csz.A0a(viewFindViewById2);
                            viewGroup = (ViewGroup) viewFindViewById2;
                        } else {
                            View viewFindViewById3 = activity.findViewById(R.id.content);
                            csz.A0a(viewFindViewById3);
                            viewGroup = (ViewGroup) viewFindViewById3;
                        }
                    }
                } else {
                    View viewFindViewById4 = activity.findViewById(R.id.content);
                    csz.A0a(viewFindViewById4);
                    viewGroup = (ViewGroup) viewFindViewById4;
                }
            }
            if (view2 == null || view2.getRootView() != viewGroup.getRootView()) {
                view2 = null;
            }
            if (view != null && view.getRootView() == viewGroup.getRootView()) {
                view3 = view;
            }
            FrameLayout.LayoutParams layoutParamsA0Q = AbstractC1602L6v.A0Q();
            A01(view2, view3, viewGroup, layoutParamsA0Q, fA00, i, i2);
            viewA00.setAlpha(0.0f);
            viewGroup.addView(viewA00, layoutParamsA0Q);
            XmF xmF = new XmF(function1, c5282Ml9, 9);
            viewGroup.addOnAttachStateChangeListener(xmF);
            c5282Ml9.A01 = xmF;
            c5282Ml9.A02 = viewGroup;
            if (function3 != null || function2 != null) {
                ViewTreeObserverOnGlobalLayoutListenerC5462MqH viewTreeObserverOnGlobalLayoutListenerC5462MqH = new ViewTreeObserverOnGlobalLayoutListenerC5462MqH(viewGroup, viewA00, c5282Ml9, fA00, i, i2);
                viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC5462MqH);
                c5282Ml9.A04 = viewTreeObserverOnGlobalLayoutListenerC5462MqH;
                c5282Ml9.A03 = viewGroup;
            }
            ViewPropertyAnimator duration = viewA00.animate().alpha(1.0f).setDuration(mei.enterDurationMs);
            MUG mug = MUG.$redex_init_class;
            int iOrdinal = mei.ordinal();
            if (iOrdinal == 0) {
                pathInterpolator = new PathInterpolator(0.14f, 1.0f, 0.34f, 1.0f);
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
            }
            duration.setInterpolator(pathInterpolator).start();
            c5282Ml9.A00 = viewA00;
            RunnableC6319NAu runnableC6319NAu = new RunnableC6319NAu(c5282Ml9, function1);
            c5282Ml9.A05 = runnableC6319NAu;
            c5282Ml9.A0F.postDelayed(runnableC6319NAu, mei.autoDismissMs);
        } catch (Exception e) {
            0sS.A0H("QuotaToastUiController", "Failed to show toast", e);
            18l.A1V(false, function1A1V);
        }
    }

    public static final void A01(View view, View view2, ViewGroup viewGroup, FrameLayout.LayoutParams layoutParams, float f, int i, int i2) {
        Integer numValueOf;
        int iIntValue;
        int iIntValue2;
        int i3;
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        Integer numValueOf2 = null;
        if (view != null) {
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            numValueOf = Integer.valueOf(iArr2[1]);
        } else {
            numValueOf = null;
        }
        if (view2 != null) {
            int[] iArr3 = new int[2];
            view2.getLocationOnScreen(iArr3);
            numValueOf2 = Integer.valueOf(iArr3[1]);
        }
        int height = viewGroup.getHeight();
        int i4 = iArr[1];
        int height2 = view2 != null ? view2.getHeight() : 0;
        if (numValueOf == null) {
            if (numValueOf2 != null) {
                iIntValue2 = (numValueOf2.intValue() + height2) - i4;
                i3 = 49;
                iIntValue = 0;
            } else {
                iIntValue = (int) (12.0f * f);
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            layoutParams.gravity = i3;
            layoutParams.setMargins(i, iIntValue2, i, iIntValue);
        }
        iIntValue = i2 + (height - (numValueOf.intValue() - i4));
        i3 = 81;
        iIntValue2 = 0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        layoutParams.gravity = i3;
        layoutParams.setMargins(i, iIntValue2, i, iIntValue);
    }

    public static final void A02(C5282Ml9 c5282Ml9) {
        PathInterpolator pathInterpolator;
        View view;
        View view2;
        ViewTreeObserver viewTreeObserver;
        Runnable runnable = c5282Ml9.A05;
        if (runnable != null) {
            c5282Ml9.A0F.removeCallbacks(runnable);
        }
        c5282Ml9.A05 = null;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = c5282Ml9.A04;
        if (onGlobalLayoutListener != null && (view2 = c5282Ml9.A03) != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        c5282Ml9.A04 = null;
        c5282Ml9.A03 = null;
        View.OnAttachStateChangeListener onAttachStateChangeListener = c5282Ml9.A01;
        if (onAttachStateChangeListener != null && (view = c5282Ml9.A02) != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        c5282Ml9.A01 = null;
        c5282Ml9.A02 = null;
        View view3 = c5282Ml9.A00;
        if (view3 != null) {
            AbstractC1600L6t.A1O(view3);
            ViewPropertyAnimator viewPropertyAnimatorAlpha = view3.animate().alpha(0.0f);
            MEI mei = c5282Ml9.A0G;
            ViewPropertyAnimator duration = viewPropertyAnimatorAlpha.setDuration(mei.exitDurationMs);
            MUG mug = MUG.$redex_init_class;
            int iOrdinal = mei.ordinal();
            if (iOrdinal == 0) {
                pathInterpolator = new PathInterpolator(0.45f, 0.1f, 0.2f, 1.0f);
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                pathInterpolator = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
            }
            duration.setInterpolator(pathInterpolator).withEndAction(new RunnableC6276N9d(view3)).start();
        }
        c5282Ml9.A00 = null;
    }
}
