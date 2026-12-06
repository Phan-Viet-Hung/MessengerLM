package X;

import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;

/* JADX INFO: renamed from: X.M1t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3883M1t extends AudioStateManagerListener {
    public final /* synthetic */ MetaAiRsysSdkRealTimeSession A00;

    public C3883M1t(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession) {
        this.A00 = metaAiRsysSdkRealTimeSession;
    }

    public void onError(String str) {
    }

    public void onFirstFramePlayed() {
        Dhi.A1G(true, this.A00.A0d);
    }

    public void onFirstFrameRecorded() {
        C4675MYx c4675MYx = (C4675MYx) this.A00.A0Q.getValue();
        c4675MYx.A06 = true;
        C4675MYx.A00(c4675MYx, (4IG) c4675MYx.A01.getState());
        ConnectFunnel.CProxy.markPoint(c4675MYx.A03, 24, (Long) null);
    }

    public void onPlayoutPathLive() {
        Dhi.A1G(true, this.A00.A0c);
    }

    public C3883M1t() {
    }
}
