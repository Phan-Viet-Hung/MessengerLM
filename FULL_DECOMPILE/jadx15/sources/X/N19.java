package X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N19 implements InterfaceC6709NSd {
    public final /* synthetic */ LC8 A00;

    public N19(LC8 lc8) {
        this.A00 = lc8;
    }

    @Override // X.InterfaceC6709NSd
    public void EOw(boolean z) {
        LC8 lc8 = this.A00;
        ImmersiveVideoPlayerView immersiveVideoPlayerView = lc8.A05;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A08(z);
        }
        C5246MkW c5246MkW = lc8.A04;
        if (c5246MkW != null) {
            c5246MkW.A05(z);
        }
    }
}
