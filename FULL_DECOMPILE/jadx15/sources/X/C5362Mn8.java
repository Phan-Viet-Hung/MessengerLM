package X;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TimePicker;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.homebase.HomebaseEventEditorDialogFragment;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.Calendar;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mn8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5362Mn8 implements TimePickerDialog.OnTimeSetListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5362Mn8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker, int i, int i2) throws 0S4 {
        Object value;
        C5290Mle c5290Mle;
        Long lValueOf;
        String str;
        String str2;
        switch (this.$t) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                HomebaseEventEditorDialogFragment homebaseEventEditorDialogFragment = (HomebaseEventEditorDialogFragment) this.A01;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                calendar.setTimeInMillis(homebaseEventEditorDialogFragment.A00);
                AbstractC1602L6v.A1V(calendar, i, i2);
                calendar.set(13, 0);
                calendar.set(14, 0);
                homebaseEventEditorDialogFragment.A00 = calendar.getTimeInMillis();
                ((Function1) this.A00).invoke(Long.valueOf(calendar.getTimeInMillis()));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                C4636MXk c4636MXk = (C4636MXk) this.A00;
                Context contextA08 = 18l.A08(timePicker);
                Calendar calendar2 = (Calendar) this.A01;
                int i3 = calendar2.get(1);
                int i4 = calendar2.get(2);
                int i5 = calendar2.get(5);
                ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog = c4636MXk.A01;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                0MK r7 = activeStatusPauseBottomSheetDialog.A06.A00;
                JrV jrV = (JrV) r7.get();
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTimeInMillis(19I.A00(jrV.A00));
                calendar3.set(i3, i4, i5, i, i2);
                calendar3.set(13, 0);
                calendar3.set(14, 0);
                long timeInMillis = calendar3.getTimeInMillis();
                0MK r1 = activeStatusPauseBottomSheetDialog.A04.A00;
                if (timeInMillis < ((0qG) r1.get()).now()) {
                    timeInMillis = ((0qG) r1.get()).now() + 3600000;
                    0Jy r0 = activeStatusPauseBottomSheetDialog.A01;
                    if (r0 == null) {
                        throw 001.A0P();
                    }
                    r0.get();
                    HvU hvUA03 = 7lj.A03(contextA08, activeStatusPauseBottomSheetDialog.A1r());
                    hvUA03.A0G((DialogInterface.OnClickListener) null, 2132034015);
                    hvUA03.A03(2132034014);
                    Fv4.A12(hvUA03);
                }
                ActiveStatusPauseBottomSheetDialog.A05(activeStatusPauseBottomSheetDialog, timeInMillis);
                View view = c4636MXk.A00;
                if (view != null) {
                    ActiveStatusPauseBottomSheetDialog.A03(view, activeStatusPauseBottomSheetDialog, Long.valueOf(timeInMillis));
                }
                190.A03(115772);
                FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) activeStatusPauseBottomSheetDialog).fbUserSession;
                String str3 = activeStatusPauseBottomSheetDialog.A03;
                if (str3 != null) {
                    JzA.A00(fbUserSession, Long.valueOf(timeInMillis - 19I.A00(((JrV) r7.get()).A00)), str3, activeStatusPauseBottomSheetDialog.A00);
                    return;
                }
                csz.A0x("paramValueForPauseOptions");
                break;
            default:
                Calendar calendar4 = (Calendar) this.A00;
                AbstractC1602L6v.A1V(calendar4, i, i2);
                LDC ldc = ((M46) this.A01).A03;
                if (ldc != null) {
                    long timeInMillis2 = calendar4.getTimeInMillis();
                    Yoq yoq = ldc.A06;
                    do {
                        value = yoq.getValue();
                        c5290Mle = (C5290Mle) value;
                        lValueOf = Long.valueOf(timeInMillis2);
                        str = c5290Mle.A05;
                        str2 = c5290Mle.A04;
                    } while (!yoq.AYl(value, C5290Mle.A00(c5290Mle.A01, c5290Mle.A02, lValueOf, str, str2, c5290Mle.A00, c5290Mle.A06)));
                    return;
                }
                AbstractC1600L6t.A1B();
                break;
                break;
        }
        throw 0S4.createAndThrow();
    }
}
