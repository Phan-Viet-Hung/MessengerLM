package X;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: renamed from: X.LCb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1732LCb extends 09m {
    public static final String __redex_internal_original_name = "ActionSheetNativeBaseDialogFragment";

    public static final void A05(Window window) {
        window.setDimAmount(0.5f);
        window.setBackgroundDrawable(Fv3.A08(0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public DialogC1679L9v A1Q(View view, String str, boolean z) {
        ?? r8;
        Context context;
        DialogC1679L9v dialogC1679L9v;
        boolean z2;
        DialogC1679L9v dialogC1679L9v2;
        Window window;
        ViewOnTouchListenerC5458MqD viewOnTouchListenerC5458MqD;
        View view2;
        if (this instanceof C1800LFs) {
            csz.A0n(str);
            context = getContext();
            dialogC1679L9v = null;
            if (context != null) {
                DialogC1679L9v dialogC1679L9v3 = new DialogC1679L9v(new ContextThemeWrapper(context, 2132870301), R.style.Theme.DeviceDefault.Light.Dialog.Alert);
                dialogC1679L9v3.setContentView(2132803644);
                r8 = 1;
                z2 = z;
                dialogC1679L9v2 = dialogC1679L9v3;
                dialogC1679L9v2.A02(context, view, str, z2, r8);
                window = dialogC1679L9v2.getWindow();
                if (window != null) {
                    View decorView = window.getDecorView();
                    csz.A0a(decorView);
                    viewOnTouchListenerC5458MqD = new ViewOnTouchListenerC5458MqD(context, decorView, this);
                    A05(window);
                    view2 = dialogC1679L9v2.A00;
                    if (view2 != null) {
                        view2.setOnTouchListener(new ViewOnTouchListenerC5452Mq7(viewOnTouchListenerC5458MqD, r8));
                    }
                    return dialogC1679L9v2;
                }
            }
        } else {
            r8 = 0;
            csz.A0q(str, 0);
            context = getContext();
            dialogC1679L9v = null;
            if (context != null) {
                DialogC1679L9v dialogC1679L9v4 = new DialogC1679L9v(new ContextThemeWrapper(context, 2132870301), R.style.Theme.DeviceDefault.Light.Dialog.Alert);
                dialogC1679L9v4.setContentView(2132803644);
                z2 = false;
                dialogC1679L9v2 = dialogC1679L9v4;
                dialogC1679L9v2.A02(context, view, str, z2, r8);
                window = dialogC1679L9v2.getWindow();
                if (window != null) {
                    View decorView2 = window.getDecorView();
                    csz.A0a(decorView2);
                    viewOnTouchListenerC5458MqD = new ViewOnTouchListenerC5458MqD(context, decorView2, this);
                    A05(window);
                    view2 = dialogC1679L9v2.A00;
                    if (view2 != null) {
                        view2.setOnTouchListener(new ViewOnTouchListenerC5452Mq7(viewOnTouchListenerC5458MqD, r8));
                    }
                    return dialogC1679L9v2;
                }
            }
        }
        return dialogC1679L9v;
    }

    public void onPause() {
        int iA02 = 05s.A02(-1971061792);
        super/*androidx.fragment.app.Fragment*/.onPause();
        A1O();
        05s.A08(1786805275, iA02);
    }

    public void onResume() {
        int iA02 = 05s.A02(-1355232698);
        super/*androidx.fragment.app.Fragment*/.onResume();
        05s.A08(-1415124921, iA02);
    }

    public void onStart() {
        int i;
        int iA02 = 05s.A02(1455931632);
        super.onStart();
        Dialog dialogA1B = A1B();
        if (dialogA1B == null) {
            i = -678093968;
        } else {
            Window window = dialogA1B.getWindow();
            if (window == null) {
                i = 541786507;
            } else {
                window.setLayout(-1, -2);
                i = -1272991781;
            }
        }
        05s.A08(i, iA02);
    }
}
