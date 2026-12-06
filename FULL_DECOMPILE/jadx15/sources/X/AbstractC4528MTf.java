package X;

import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerNotableEventsProvider;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MTf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4528MTf {
    public static N0W A00(AbstractC6053N0b abstractC6053N0b, Function1 function1) {
        M9H m9h = (M9H) abstractC6053N0b;
        1w2.A05(function1);
        MessengerNotableEventsProvider messengerNotableEventsProvider = m9h.A01;
        C4634MXi c4634MXi = m9h.A00;
        boolean z = m9h.A09;
        boolean z2 = m9h.A08;
        Function1 function2 = m9h.A07;
        N0W n0w = new N0W();
        n0w.A03 = function1;
        n0w.A02 = m9h;
        n0w.A01 = messengerNotableEventsProvider;
        n0w.A00 = c4634MXi;
        n0w.A06 = z;
        n0w.A05 = z2;
        n0w.A04 = function2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n0w;
    }
}
