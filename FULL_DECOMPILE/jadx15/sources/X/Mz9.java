package X;

import android.app.Dialog;
import app.hushmessenger.extension.TonePalette;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Mz9 implements VjX {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public Mz9(C5090Mgp c5090Mgp, Function0 function0, Function0 function1, int i) {
        this.$t = i;
        this.A02 = c5090Mgp;
        this.A01 = function0;
        this.A00 = function1;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                ((Dialog) this.A02).dismiss();
                Wup.A00 = false;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
                C5090Mgp c5090Mgp = (C5090Mgp) this.A02;
                QuickPerformanceLogger quickPerformanceLoggerAsU = 7sI.A00.AsU();
                if (quickPerformanceLoggerAsU.isMarkerOn(2293785)) {
                    if (th != null) {
                        quickPerformanceLoggerAsU.markerAnnotate(2293785, "failure_reason", th.getMessage());
                    }
                    quickPerformanceLoggerAsU.markerEnd(2293785, (short) 3);
                }
                c5090Mgp.A04.invoke();
                4HW.A1R(this.A00);
                break;
            case 3:
                ((C5090Mgp) this.A02).A05.invoke(new L9B(this.A00, 3));
                break;
        }
    }

    public void onSuccess() {
        Function0 function0;
        switch (this.$t) {
            case 0:
                ((Dialog) this.A02).dismiss();
                Wup.A00 = false;
                return;
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
                ((C5090Mgp) this.A02).A04.invoke();
                function0 = (Function0) this.A01;
                if (function0 == null) {
                    return;
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
                ((C5090Mgp) this.A02).A04.invoke();
                function0 = (Function0) this.A01;
                break;
            default:
                return;
        }
        function0.invoke();
    }

    public Mz9(5j7 r2, Function0 function0, Function1 function1) {
        this.$t = 0;
        this.A02 = r2;
        this.A01 = function0;
        this.A00 = function1;
    }
}
