package X;

import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: X.LmX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3033LmX extends 1NX {
    public 1Rt A00;
    public C4816Mc8 A01;
    public TaskViewModel A02;
    public Integer A03;
    public SimpleDateFormat A04;
    public SimpleDateFormat A05;

    public 1Jx render(2Gk r30) {
        String strA17;
        csz.A0q(r30, 0);
        1Rt r8 = this.A00;
        2JR r21 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        long j = C3531Lua.A07;
        String strA0I = 2ZT.A0I(r30, 2132029828);
        C4816Mc8 c4816Mc8 = this.A01;
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        if (c4816Mc8 != null) {
            calendar.setTime(c4816Mc8.A05);
        }
        String str = DateFormat.getDateInstance(2, Locale.getDefault()).format(calendar.getTime());
        C4802Mbt c4802Mbt = this.A02.A04.A03.A03;
        C6568NMq c6568NMqA01 = C6568NMq.A01(r30, this, 65);
        7HS r23 = 7HS.A0y;
        arrayListA0z.add(new C3531Lua(r23, strA0I, str, c6568NMqA01, false, false));
        if (c4802Mbt.A03) {
            arrayListA0z.add(new 2JV(2H1.A09(2H1.A02(AbstractC5346Mmq.A0H(r30, 1Rt.A02, MGY.A11, null)), Double.doubleToRawLongBits(0.5d)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        }
        20X r10 = 1Rt.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0I2 = 2ZT.A0I(r30, 2132029864);
        if (c4816Mc8 != null) {
            strA17 = AbstractC1602L6v.A17("hh:mm a", new Date(c4816Mc8.A00), Locale.getDefault());
            csz.A0a(strA17);
        } else {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(11, 9);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            strA17 = (android.text.format.DateFormat.is24HourFormat(r30.A0D.A0B) ? this.A05 : this.A04).format(calendar2.getTime());
            csz.A0p(strA17);
        }
        arrayListA0z2.add(new C3531Lua(r23, strA0I2, strA17, C6568NMq.A01(r30, this, 66), false, false));
        arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return AbstractC1600L6t.A0c(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r21, (5tT) null, (String) null, arrayListA0z, false), r10, AbstractC1601L6u.A0m(), C6607NOe.A02(52), null);
    }
}
