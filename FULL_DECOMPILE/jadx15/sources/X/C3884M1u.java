package X;

import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTransport;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;

/* JADX INFO: renamed from: X.M1u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3884M1u extends AudioStateManagerProxy {
    public C5302Mlx A00;

    public boolean builtInAecIsAvailable() {
        return this.A00.A03.builtInAecIsAvailable();
    }

    public boolean builtInAgcIsAvailable() {
        return this.A00.A03.builtInAgcIsAvailable();
    }

    public boolean builtInNsIsAvailable() {
        return this.A00.A03.builtInNsIsAvailable();
    }

    public void notifyMicrophoneMute(boolean z) {
        C5302Mlx c5302Mlx = this.A00;
        c5302Mlx.A04.execute(new RunnableC6307NAi(c5302Mlx, z));
    }

    public void setTransport(AppDrivenAudioTransport appDrivenAudioTransport) {
        csz.A0n(appDrivenAudioTransport);
        C5302Mlx c5302Mlx = this.A00;
        c5302Mlx.A04.execute(new RunnableC6306NAh(c5302Mlx, appDrivenAudioTransport));
    }
}
