package X;

import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerNotableEventsProvider;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9H extends AbstractC6053N0b {
    public final C4634MXi A00;
    public final MessengerNotableEventsProvider A01;
    public final MessengerScheduleMessageSender A02;
    public final InterfaceC6707NSb A03;
    public final C5305Mm2 A04;
    public final C4755Mb7 A05;
    public final Function1 A06;
    public final Function1 A07;
    public final boolean A08;
    public final boolean A09;

    public M9H(C4634MXi c4634MXi, MessengerNotableEventsProvider messengerNotableEventsProvider, MessengerScheduleMessageSender messengerScheduleMessageSender, InterfaceC6707NSb interfaceC6707NSb, C5305Mm2 c5305Mm2, C4755Mb7 c4755Mb7, Function1 function1, Function1 function2, boolean z, boolean z2) {
        super(interfaceC6707NSb, 0Rv.A01, 16);
        this.A03 = interfaceC6707NSb;
        this.A05 = c4755Mb7;
        this.A02 = messengerScheduleMessageSender;
        this.A01 = messengerNotableEventsProvider;
        this.A00 = c4634MXi;
        this.A09 = z;
        this.A08 = z2;
        this.A06 = function1;
        this.A04 = c5305Mm2;
        this.A07 = function2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M9H) {
                M9H m9h = (M9H) obj;
                if (!this.A03.equals(m9h.A03) || !this.A05.equals(m9h.A05) || !this.A02.equals(m9h.A02) || !this.A01.equals(m9h.A01) || !this.A00.equals(m9h.A00) || this.A09 != m9h.A09 || this.A08 != m9h.A08 || !csz.areEqual(this.A06, m9h.A06) || !this.A04.equals(m9h.A04) || !this.A07.equals(m9h.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A07, 002.A05(this.A04, (2n6.A03(this.A08, 2n6.A03(this.A09, 002.A05(this.A00, 002.A05(this.A01, 002.A05(this.A02, 002.A05(this.A05, 18k.A07(this.A03))))))) + 002.A04(this.A06)) * 31));
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A03;
        C4755Mb7 c4755Mb7 = this.A05;
        MessengerScheduleMessageSender messengerScheduleMessageSender = this.A02;
        MessengerNotableEventsProvider messengerNotableEventsProvider = this.A01;
        C4634MXi c4634MXi = this.A00;
        boolean z = this.A09;
        boolean z2 = this.A08;
        Function1 function1 = this.A06;
        C5305Mm2 c5305Mm2 = this.A04;
        Function1 function2 = this.A07;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "ScheduleMessageArgs(foaUserSession=");
        sbA0t.append(", params=");
        sbA0t.append(c4755Mb7);
        sbA0t.append(", sender=");
        sbA0t.append(messengerScheduleMessageSender);
        sbA0t.append(", notableEventsDataProvider=");
        sbA0t.append(messengerNotableEventsProvider);
        sbA0t.append(", contextualSuggestionsProvider=");
        sbA0t.append(c4634MXi);
        sbA0t.append(", isEventSuggestionEnabled=");
        sbA0t.append(z);
        sbA0t.append(", isContextualSuggestionsEnabled=");
        sbA0t.append(z2);
        sbA0t.append(", onTitleChanged=");
        sbA0t.append(function1);
        sbA0t.append(", scheduledSendLogger=");
        sbA0t.append(c5305Mm2);
        return 18n.A0U(function2, ", onViewRelatedMessages=", sbA0t);
    }
}
