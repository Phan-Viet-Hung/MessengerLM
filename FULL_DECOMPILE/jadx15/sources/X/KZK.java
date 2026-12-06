package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presencelogging.plugins.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZK implements Runnable {
    public static final String __redex_internal_original_name = "MessagingMqttLifeCycleListener$onDisconnectSent$1";
    public final /* synthetic */ long A00;

    public KZK(long j) {
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iQ7 iq7 = (iQ7) 1c4.A00(18j.A00(746), "All", new Object[]{4HX.A0F()});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        long j = this.A00;
        iR9 ir9 = iq7.A00;
        AtomicInteger atomicIntegerA18 = 18k.A18();
        1cF r4 = ir9.A03;
        String strA00 = ANQ.A00(938);
        r4.A05("messaging.mqtt.lifecycle.MessagingMqttLifeCycleInterfaceSpec", strA00);
        try {
            if (iR9.A00(ir9)) {
                atomicIntegerA18.getAndIncrement();
                r4.A04(000.A00(307), strA00);
                try {
                    try {
                        PresenceMqttLifeCycleImplementation presenceMqttLifeCycleImplementation = ir9.A04;
                        2fE r8 = (2fE) 19I.A0F(presenceMqttLifeCycleImplementation.A01);
                        FbUserSession fbUserSession = presenceMqttLifeCycleImplementation.A00;
                        csz.A0q(fbUserSession, 0);
                        2fE.A00(fbUserSession, r8, (Boolean) null, (Boolean) null, (Boolean) null, 0Rv.A01, (Integer) null, (Integer) null, Long.valueOf(j), (String) null, false);
                        18n.A0h();
                        0sS.A0U(2);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    18n.A0h();
                    0sS.A0U(2);
                    throw th;
                }
            }
            r4.A00();
        } catch (Throwable th2) {
            r4.A00();
            throw th2;
        }
    }
}
