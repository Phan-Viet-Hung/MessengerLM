package X;

import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.ArrayList;
import java.util.TimeZone;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2971LlX extends 1NX {
    public C5305Mm2 A00;
    public ScheduleMessageViewModel A01;
    public C3246Lpy A02;
    public C3246Lpy A03;
    public C3246Lpy A04;

    public 1Jx render(2Gk r24) {
        csz.A0q(r24, 0);
        r24.A09(-1619058579, 0);
        try {
            ScheduleMessageViewModel scheduleMessageViewModel = this.A01;
            C5331Mmb c5331Mmb = (C5331Mmb) 4a9.A01(r24, scheduleMessageViewModel.A0A);
            r24.A07();
            C5165Mi4 c5165Mi4 = c5331Mmb.A03;
            r24.A09(-1619058578, 0);
            85P r15 = new 85P();
            Fv3.A1F(new 1ja(), r15, 280);
            2mH r10 = 2mH.A02;
            2mN r8 = 1QY.A05(r10, "UpcomingMomentsListScreen");
            61W r6 = 2ae.A09;
            r8.A04(r6);
            Integer num = 0Rv.A0C;
            Fv5.A1V(r8, num, -30.0f);
            Fv4.A1K(r8, num, -30.0f);
            Fv3.A1F(new 1ja(), r8, 280);
            2mN r3 = AbstractC1603L6w.A0P(r10, r6, "UpcomingMomentsDetailScreen");
            Fv5.A1V(r3, num, 100.0f);
            Fv4.A1K(r3, num, 100.0f);
            Fv3.A1F(new 1ja(), r3, 280);
            2mN r1 = AbstractC1603L6w.A0P(r10, r6, "UpcomingMomentsDetailScreenBack");
            Fv5.A1V(r1, num, -30.0f);
            Fv4.A1K(r1, num, -30.0f);
            Fv3.A1F(new 1ja(), r1, 280);
            2mN r7 = AbstractC1603L6w.A0P(r10, r6, "UpcomingMomentsTimeZonePicker");
            Fv5.A1V(r7, num, 100.0f);
            Fv4.A1K(r7, num, 100.0f);
            Fv3.A1F(new 1ja(), r7, 280);
            Fv3.A1Q(r24, new 3DM[]{r15, r8, r3, r1, r7});
            r24.A07();
            r24.A09(-1619058577, 0);
            C4377MNe c4377MNe = (C4377MNe) C6563NMl.A00(r24, c5165Mi4, new Object[]{c5165Mi4}, 99);
            r24.A07();
            r24.A09(-1619058576, 0);
            C5305Mm2 c5305Mm2 = this.A00;
            C5305Mm2 c5305Mm3 = (C5305Mm2) 2Gp.A00(r24, C6571NMt.A02(c4377MNe, c5165Mi4, this, 133), new Object[]{c5165Mi4, c5305Mm2});
            r24.A07();
            if (c5331Mmb.A0F) {
                if (c5165Mi4 != null) {
                    1Rt r9 = 4bK.A00(r24.A0D, 2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), r10, "UpcomingMomentsTimeZonePicker");
                    ArrayList arrayListA0z = 001.A0z();
                    TimeZone timeZone = c5331Mmb.A09;
                    NPS nps = new NPS(this, 1);
                    C3246Lpy c3246Lpy = this.A04;
                    csz.A0q(timeZone, 0);
                    C2810Liw c2810Liw = new C2810Liw();
                    c2810Liw.A01 = timeZone;
                    c2810Liw.A02 = nps;
                    c2810Liw.A00 = c3246Lpy;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2810Liw);
                    return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
            } else if (c5165Mi4 != null) {
                1Rt r13 = 4bK.A00(r24.A0D, 2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), r10, c5331Mmb.A0G ? "UpcomingMomentsDetailScreenBack" : "UpcomingMomentsDetailScreen");
                ArrayList arrayListA0z2 = 001.A0z();
                C3246Lpy c3246Lpy2 = this.A02;
                C2893LkH c2893LkH = new C2893LkH();
                c2893LkH.A02 = scheduleMessageViewModel;
                c2893LkH.A01 = c5165Mi4;
                c2893LkH.A00 = c5305Mm3;
                c2893LkH.A03 = c3246Lpy2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c2893LkH);
                return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            1Rt r11 = 4bK.A00(r24.A0D, 2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), r10, "UpcomingMomentsListScreen");
            ArrayList arrayListA0z3 = 001.A0z();
            C3246Lpy c3246Lpy3 = this.A03;
            C2809Liv c2809Liv = new C2809Liv();
            c2809Liv.A01 = scheduleMessageViewModel;
            c2809Liv.A00 = c5305Mm2;
            c2809Liv.A02 = c3246Lpy3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c2809Liv);
            return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
