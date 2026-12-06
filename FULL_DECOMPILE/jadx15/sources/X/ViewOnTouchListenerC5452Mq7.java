package X;

import android.view.MotionEvent;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mq7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnTouchListenerC5452Mq7 implements View.OnTouchListener {
    public final int $t;
    public final Object A00;

    public ViewOnTouchListenerC5452Mq7(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewOnTouchListenerC5458MqD viewOnTouchListenerC5458MqD;
        switch (this.$t) {
            case 0:
                csz.A0n(view);
                csz.A0o(motionEvent);
                viewOnTouchListenerC5458MqD = (ViewOnTouchListenerC5458MqD) this.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                viewOnTouchListenerC5458MqD = (ViewOnTouchListenerC5458MqD) this.A00;
                csz.A0p(view);
                csz.A0p(motionEvent);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                viewOnTouchListenerC5458MqD = (ViewOnTouchListenerC5458MqD) this.A00;
                if (view == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (motionEvent == null) {
                    throw 001.A0Q("Required value was null.");
                }
                break;
            case 3:
                1PO r1 = new 1PO();
                csz.A0p(view);
                r1.A01 = view;
                csz.A0p(motionEvent);
                r1.A00 = motionEvent;
                return 18n.A1W(r1, (Function1) this.A00);
            case 4:
                C5306Mm3 c5306Mm3 = (C5306Mm3) this.A00;
                csz.A0p(motionEvent);
                return c5306Mm3.A04(motionEvent);
            default:
                if (motionEvent == null) {
                    return false;
                }
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    return false;
                }
                LEZ.A00((LEZ) this.A00);
                return false;
        }
        return viewOnTouchListenerC5458MqD.onTouch(view, motionEvent);
    }
}
