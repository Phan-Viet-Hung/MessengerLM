package X;

import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;

/* JADX INFO: renamed from: X.MvK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5774MvK implements NSH {
    public final /* synthetic */ AiBotThreadNullStateCreator A00;

    public C5774MvK(AiBotThreadNullStateCreator aiBotThreadNullStateCreator) {
        this.A00 = aiBotThreadNullStateCreator;
    }

    @Override // X.NSH
    public void Ey8(Asl asl) {
        AiBotThreadNullStateCreator aiBotThreadNullStateCreator = this.A00;
        62a r3 = aiBotThreadNullStateCreator.A0R;
        AlO alO = new AlO();
        String str = asl.A0A;
        if (str == null) {
            str = asl.A0P;
        }
        alO.A02 = str;
        alO.A01(5wy.A00, new BDw(0Rv.A01, (Long) null, String.valueOf(asl.A01), (String) null, (String) null, (String) null, false));
        r3.AmZ(SendMessageEvent.A01(alO, "unknown"));
        r3.AmZ(new QuickReplyTapLoggingEvent(asl, 001.A1W(aiBotThreadNullStateCreator.A0W, 0Rv.A0j), true));
        aiBotThreadNullStateCreator.A0b(true);
    }
}
