package X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.resources.compat.RedexResourcesCompat;

/* JADX INFO: renamed from: X.MqD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnTouchListenerC5458MqD implements View.OnTouchListener {
    public Integer A00 = 0Rv.A0N;
    public final View A01;
    public final 09m A02;
    public final Context A03;
    public final GestureDetector A04;
    public final BPS A05;

    public ViewOnTouchListenerC5458MqD(Context context, View view, 09m r7) {
        this.A03 = context;
        this.A02 = r7;
        this.A01 = view;
        BPS bpsA00 = new BPR(new BPQ(Choreographer.getInstance())).A00();
        bpsA00.A06 = true;
        this.A05 = bpsA00;
        bpsA00.A0D.add(new M1Z(this, 0));
        this.A04 = new GestureDetector(context, (GestureDetector.OnGestureListener) new iA3(this, ((EnO) 190.A03(82057)).A00(context)));
    }

    private final int A00() {
        FragmentActivity activity = this.A02.getActivity();
        if (activity == null) {
            return 0;
        }
        Resources resources = activity.getResources();
        int identifier = RedexResourcesCompat.getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        return (identifier > 0 ? resources.getDimensionPixelSize(identifier) : 150) + this.A01.getHeight();
    }

    public static final void A01(ViewOnTouchListenerC5458MqD viewOnTouchListenerC5458MqD, double d) {
        double dA00;
        float translationY = viewOnTouchListenerC5458MqD.A01.getTranslationY();
        BPS bps = viewOnTouchListenerC5458MqD.A05;
        bps.A01(translationY);
        if (viewOnTouchListenerC5458MqD.A00 == 0Rv.A00) {
            bps.A0D.add(new M1Z(viewOnTouchListenerC5458MqD, 1));
            bps.A03(d);
            dA00 = viewOnTouchListenerC5458MqD.A00();
        } else {
            bps.A03(d);
            dA00 = 0.0d;
        }
        bps.A02(dA00);
    }

    public static final void A02(ViewOnTouchListenerC5458MqD viewOnTouchListenerC5458MqD, float f) {
        Window window;
        Dialog dialogA1B = viewOnTouchListenerC5458MqD.A02.A1B();
        if (dialogA1B == null || (window = dialogA1B.getWindow()) == null) {
            return;
        }
        float fA00 = viewOnTouchListenerC5458MqD.A00();
        window.setDimAmount(((fA00 - f) / fA00) * 0.5f);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        csz.A0q(motionEvent, 1);
        if (!this.A04.onTouchEvent(motionEvent)) {
            if (motionEvent.getAction() != 1 || this.A00 == 0Rv.A0N) {
                return false;
            }
            ((EnO) 190.A03(82057)).A00(this.A03);
            A01(this, this.A00 == 0Rv.A0C ? -2000.0d : 2000.0d);
        }
        return true;
    }
}
