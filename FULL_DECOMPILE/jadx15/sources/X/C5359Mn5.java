package X;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: X.Mn5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5359Mn5 implements DatePickerDialog.OnDateSetListener {
    public final int $t;
    public final Object A00;

    public C5359Mn5(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        ScheduleMessageViewModel scheduleMessageViewModel;
        switch (this.$t) {
            case 0:
                scheduleMessageViewModel = ((C3025LmP) this.A00).A01;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                scheduleMessageViewModel = ((C2893LkH) this.A00).A02;
                break;
            default:
                ((1X3) this.A00).invoke(datePicker, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                return;
        }
        Yoq yoq = scheduleMessageViewModel.A08;
        Calendar calendar = Calendar.getInstance(((C5331Mmb) yoq.getValue()).A09);
        calendar.set(i, i2, i3);
        C5331Mmb c5331Mmb = (C5331Mmb) yoq.getValue();
        Date time = calendar.getTime();
        csz.A0a(time);
        yoq.Fpa(C5331Mmb.A00(null, null, c5331Mmb, null, null, null, time, null, 0, 0, 0, 524253, false, false, false, false, false, false, false));
    }
}
