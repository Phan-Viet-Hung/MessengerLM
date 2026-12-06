package X;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.widget.DatePicker;
import java.util.Calendar;

/* JADX INFO: renamed from: X.Mn6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5360Mn6 implements DatePickerDialog.OnDateSetListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ M46 A01;
    public final /* synthetic */ Calendar A02;
    public final /* synthetic */ boolean A03;

    public C5360Mn6(Context context, M46 m46, Calendar calendar, boolean z) {
        this.A02 = calendar;
        this.A00 = context;
        this.A03 = z;
        this.A01 = m46;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        Calendar calendar = this.A02;
        calendar.set(i, i2, i3);
        new TimePickerDialog(this.A00, new C5362Mn8(this.A01, calendar, 2), calendar.get(11), calendar.get(12), this.A03).show();
    }
}
