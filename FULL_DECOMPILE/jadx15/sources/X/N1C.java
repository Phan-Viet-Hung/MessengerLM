package X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1C implements NTW {
    public final /* synthetic */ C4751Mb3 A00;
    public final /* synthetic */ C1730LBy A01;

    public N1C(C4751Mb3 c4751Mb3, C1730LBy c1730LBy) {
        this.A01 = c1730LBy;
        this.A00 = c4751Mb3;
    }

    @Override // X.NTW
    public void EfM(EnumC4099MBt enumC4099MBt) {
    }

    @Override // X.NTW
    public void FFY() {
    }

    @Override // X.NTW
    public void FFp() {
        C1730LBy c1730LBy = this.A01;
        Function1 function1 = c1730LBy.A02;
        if (function1 != null) {
            function1.invoke(this.A00);
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView = c1730LBy.A00;
        if (immersiveVideoPlayerView != null) {
            AbstractC1601L6u.A0D(immersiveVideoPlayerView).seekTo(1);
            immersiveVideoPlayerView.A07();
        }
    }

    @Override // X.NTW
    public void FFq(int i, int i2) {
    }

    @Override // X.NTW
    public void FG5() {
    }
}
