package X;

import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCP implements 0V4, Function0 {
    public final int $t;
    public final Object A00;

    public NCP(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final Object invoke() {
        if (this.$t != 0) {
            MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) MSL.A00((InterfaceC6707NSb) this.A00);
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionBS0 = messengerMetaAiRealTimeSessionController.BS0();
            if (metaAiRsysSdkRealTimeSessionBS0 != null) {
                C5197MjZ.A00(messengerMetaAiRealTimeSessionController.A00, metaAiRsysSdkRealTimeSessionBS0);
            }
        } else {
            C5233MkC c5233MkC = ((MessengerMetaAiRealTimeSessionController) ((NTG) this.A00)).A0A;
            if (c5233MkC != null) {
                c5233MkC.A03();
            }
        }
        return Unit.INSTANCE;
    }
}
