package X;

import android.app.TimePickerDialog;
import android.widget.TimePicker;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.Calendar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Mn7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5361Mn7 implements TimePickerDialog.OnTimeSetListener {
    public final int $t;
    public final Object A00;

    public C5361Mn7(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker, int i, int i2) throws 0S4 {
        ScheduleMessageViewModel scheduleMessageViewModel;
        Object value;
        C5290Mle c5290Mle;
        Long lValueOf;
        String str;
        String str2;
        switch (this.$t) {
            case 0:
                Fv3.A1Z((Function1) this.A00, (i * 60) + i2);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                scheduleMessageViewModel = ((C3025LmP) this.A00).A01;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                scheduleMessageViewModel = ((C2893LkH) this.A00).A02;
                break;
            case 3:
                ((Function3) this.A00).invoke(timePicker, Integer.valueOf(i), Integer.valueOf(i2));
                return;
            default:
                Calendar calendar = Calendar.getInstance();
                AbstractC1602L6v.A1V(calendar, i, i2);
                LDC ldc = ((M46) this.A00).A03;
                if (ldc == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                long timeInMillis = calendar.getTimeInMillis();
                Yoq yoq = ldc.A06;
                do {
                    value = yoq.getValue();
                    c5290Mle = (C5290Mle) value;
                    lValueOf = Long.valueOf(timeInMillis);
                    str = c5290Mle.A05;
                    str2 = c5290Mle.A04;
                } while (!yoq.AYl(value, C5290Mle.A00(c5290Mle.A01, lValueOf, c5290Mle.A03, str, str2, c5290Mle.A00, c5290Mle.A06)));
                return;
        }
        Yoq yoq2 = scheduleMessageViewModel.A08;
        yoq2.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq2.getValue(), null, null, null, null, null, i, i2, 0, 524243, false, false, false, false, false, false, false));
    }
}
