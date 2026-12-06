package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerNotableEventsProvider;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5513Mr6 implements ViewModelProvider.Factory {
    public LifecycleCoroutineScope A00;
    public C4634MXi A01;
    public MessengerNotableEventsProvider A02;
    public MessengerScheduleMessageSender A03;
    public InterfaceC6707NSb A04;
    public C4755Mb7 A05;
    public C4358MMi A06;
    public boolean A07;
    public boolean A08;

    public ViewModel create(Class cls) {
        InterfaceC6707NSb interfaceC6707NSb = this.A04;
        C4755Mb7 c4755Mb7 = this.A05;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A00;
        MessengerScheduleMessageSender messengerScheduleMessageSender = this.A03;
        MessengerNotableEventsProvider messengerNotableEventsProvider = this.A02;
        C4634MXi c4634MXi = this.A01;
        boolean z = this.A08;
        boolean z2 = this.A07;
        C4358MMi c4358MMi = this.A06;
        Fv7.A1X(interfaceC6707NSb, c4755Mb7, lifecycleCoroutineScope, messengerScheduleMessageSender);
        ScheduleMessageViewModel scheduleMessageViewModel = new ScheduleMessageViewModel();
        scheduleMessageViewModel.A04 = interfaceC6707NSb;
        scheduleMessageViewModel.A05 = c4755Mb7;
        scheduleMessageViewModel.A00 = lifecycleCoroutineScope;
        scheduleMessageViewModel.A03 = messengerScheduleMessageSender;
        scheduleMessageViewModel.A02 = messengerNotableEventsProvider;
        scheduleMessageViewModel.A01 = c4634MXi;
        scheduleMessageViewModel.A06 = c4358MMi;
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        Date time = calendar.getTime();
        csz.A0a(time);
        QJa qJa = QJa.A00;
        C5130MhU c5130MhU = new C5130MhU();
        c5130MhU.A01 = qJa;
        c5130MhU.A03 = false;
        c5130MhU.A02 = false;
        c5130MhU.A00 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        TimeZone timeZone = TimeZone.getDefault();
        csz.A0a(timeZone);
        TimeZone timeZone2 = TimeZone.getDefault();
        csz.A0a(timeZone2);
        String strA00 = iOR.A00(timeZone2);
        csz.A0q(strA00, 15);
        C5331Mmb c5331Mmb = new C5331Mmb();
        c5331Mmb.A06 = "";
        c5331Mmb.A08 = time;
        c5331Mmb.A01 = 9;
        c5331Mmb.A02 = 0;
        c5331Mmb.A0D = false;
        c5331Mmb.A00 = 0;
        c5331Mmb.A04 = c5130MhU;
        c5331Mmb.A0A = true;
        c5331Mmb.A0B = true;
        c5331Mmb.A0I = z;
        c5331Mmb.A0H = z2;
        c5331Mmb.A03 = null;
        c5331Mmb.A0E = false;
        c5331Mmb.A05 = null;
        c5331Mmb.A09 = timeZone;
        c5331Mmb.A07 = strA00;
        c5331Mmb.A0F = false;
        c5331Mmb.A0G = false;
        c5331Mmb.A0C = false;
        3Bf r0 = Dhh.A0y(c5331Mmb);
        scheduleMessageViewModel.A08 = r0;
        scheduleMessageViewModel.A0A = Dhg.A10((5Jf) null, r0);
        3Bf r1 = 3Bd.A00(N4z.A00);
        scheduleMessageViewModel.A07 = r1;
        scheduleMessageViewModel.A09 = Dhg.A10((5Jf) null, r1);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return scheduleMessageViewModel;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
