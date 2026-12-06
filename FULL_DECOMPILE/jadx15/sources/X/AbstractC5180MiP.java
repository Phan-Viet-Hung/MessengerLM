package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.MiP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5180MiP {
    public static final void A00(Context context, int i) {
        Object systemService = context.getSystemService("vibrator");
        if (systemService instanceof Vibrator) {
            Vibrator vibrator = (Vibrator) systemService;
            int i2 = 0;
            if (vibrator == null || !vibrator.hasVibrator()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 29) {
                vibrator.vibrate(10L);
                return;
            }
            if (i != 1 && i != 6 && i != 25 && (i == 3 || i == 4)) {
                i2 = 2;
            }
            vibrator.vibrate(VibrationEffect.createPredefined(i2));
        }
    }

    @NeverInline
    public static final void A01(View view, int i) {
        Context contextA08 = 18l.A08(view);
        AbstractC4463MQo.A00(contextA08, MDZ.NON_FDS, i);
        try {
            view.performHapticFeedback(i);
        } catch (IllegalArgumentException unused) {
            A00(contextA08, i);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public static final void A02(View view, MDZ mdz) throws 0Up {
        int i;
        csz.A0o(mdz);
        int i2 = 4;
        switch (mdz.ordinal()) {
            case 0:
                if (Build.VERSION.SDK_INT >= 34) {
                    i2 = 21;
                } else {
                    i2 = 1;
                }
                Context contextA08 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA08, mdz, i2);
                try {
                    view.performHapticFeedback(i2);
                    return;
                } catch (IllegalArgumentException unused) {
                    A00(contextA08, i2);
                    return;
                }
            case TonePalette.NEUTRAL /* 1 */:
                i2 = 3;
                if (Build.VERSION.SDK_INT >= 34) {
                    i2 = 22;
                }
                Context contextA09 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA09, mdz, i2);
                view.performHapticFeedback(i2);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 7:
            case 8:
                if (Build.VERSION.SDK_INT >= 34) {
                    i2 = 25;
                } else {
                    i2 = 1;
                }
                Context contextA010 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA010, mdz, i2);
                view.performHapticFeedback(i2);
                return;
            case 3:
                i2 = 6;
                Context contextA011 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA011, mdz, i2);
                view.performHapticFeedback(i2);
                return;
            case 4:
            case 10:
                i = Build.VERSION.SDK_INT;
                i2 = 16;
                if (i < 30) {
                    i2 = 1;
                }
                Context contextA012 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA012, mdz, i2);
                view.performHapticFeedback(i2);
                return;
            case 5:
                Context contextA013 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA013, mdz, i2);
                view.performHapticFeedback(i2);
                return;
            case 6:
                i2 = 0;
                Context contextA014 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA014, mdz, i2);
                view.performHapticFeedback(i2);
                return;
            case 9:
            case 11:
                i = Build.VERSION.SDK_INT;
                i2 = 17;
                if (i < 30) {
                    i2 = 1;
                }
                Context contextA015 = 18l.A08(view);
                AbstractC4463MQo.A00(contextA015, mdz, i2);
                view.performHapticFeedback(i2);
                return;
            case 12:
                throw 001.A0O("Unsupported argument for FDSHapticType.NON_FDS. You should not use this directly and use a valid FDSHapticType instead.");
            default:
                throw 18k.A1A();
        }
    }
}
