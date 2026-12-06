package X;

import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTask;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerTaskRunner;

/* JADX INFO: renamed from: X.M1v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3885M1v extends AudioStateManagerTaskRunner {
    public final /* synthetic */ C5302Mlx A00;

    public C3885M1v(C5302Mlx c5302Mlx) {
        this.A00 = c5302Mlx;
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerTaskRunner
    public void post(AppDrivenAudioTask appDrivenAudioTask, long j) {
        csz.A0n(appDrivenAudioTask);
        1G9.A07(new NHU(appDrivenAudioTask, null, 6, j), this.A00.A05);
    }
}
