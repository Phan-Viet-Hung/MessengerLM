package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presencelogging.plugins.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0333Kag implements Runnable {
    public static final String __redex_internal_original_name = "MessagingMqttLifeCycleListener$onConnectSent$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ 0x8 A01;

    public RunnableC0333Kag(0x8 r1, long j) {
        this.A00 = j;
        this.A01 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iQ7 iq7 = (iQ7) 1c4.A00(18j.A00(746), "All", new Object[]{4HX.A0F()});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        long j = this.A00;
        0x8 r7 = this.A01;
        iR9 ir9 = iq7.A00;
        AtomicInteger atomicIntegerA18 = 18k.A18();
        1cF r3 = ir9.A03;
        r3.A05("messaging.mqtt.lifecycle.MessagingMqttLifeCycleInterfaceSpec", "onConnect");
        try {
            if (iR9.A00(ir9)) {
                atomicIntegerA18.getAndIncrement();
                r3.A04(000.A00(307), "onConnect");
                try {
                    try {
                        PresenceMqttLifeCycleImplementation presenceMqttLifeCycleImplementation = ir9.A04;
                        2fE r9 = (2fE) 19I.A0F(presenceMqttLifeCycleImplementation.A01);
                        FbUserSession fbUserSession = presenceMqttLifeCycleImplementation.A00;
                        0x7 r6 = r7.A00;
                        Boolean bool = r6.A03;
                        csz.A0Z(bool);
                        boolean zBooleanValue = bool.booleanValue();
                        Boolean bool2 = r6.A02;
                        csz.A0Z(bool2);
                        boolean zBooleanValue2 = bool2.booleanValue();
                        csz.A0q(fbUserSession, 0);
                        2fE.A00(fbUserSession, r9, Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), (Boolean) null, 0Rv.A00, (Integer) null, (Integer) null, Long.valueOf(j), (String) null, false);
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
            r3.A00();
        } catch (Throwable th2) {
            r3.A00();
            throw th2;
        }
    }
}
