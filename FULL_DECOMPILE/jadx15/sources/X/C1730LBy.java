package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LBy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1730LBy extends FrameLayout {
    public ImmersiveVideoPlayerView A00;
    public Function1 A01;
    public Function1 A02;
    public CallerContext A03;
    public final FrameLayout A04;
    public final NetworkImageView A05;

    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    public C1730LBy(Context context, CallerContext callerContext) {
        super(context, null, 0);
        this.A03 = callerContext;
        this.A03 = callerContext == null ? CallerContext.A0A("EmbodimentMediaView") : callerContext;
        LayoutInflater.from(context).inflate(2132804250, (ViewGroup) this, true);
        ?? r2 = (NetworkImageView) requireViewById(2131427840);
        r2.A00 = r2.A00;
        r2.setVisibility(8);
        r2.A04 = true;
        this.A05 = r2;
        FrameLayout frameLayout = (FrameLayout) requireViewById(2131427841);
        frameLayout.setVisibility(8);
        this.A04 = frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    public final void A00(C4751Mb3 c4751Mb3) {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A06();
        }
        this.A00 = null;
        FrameLayout frameLayout = this.A04;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        if (c4751Mb3.A00.intValue() == 0) {
            ?? r2 = this.A05;
            r2.A02 = C6615NOm.A04(c4751Mb3, this, 43);
            r2.A03 = new NPZ(this, 11);
            r2.A02(c4751Mb3.A01);
            r2.setVisibility(0);
            return;
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView2 = this.A00;
        ImmersiveVideoPlayerView immersiveVideoPlayerView3 = immersiveVideoPlayerView2;
        if (immersiveVideoPlayerView2 == null) {
            Object objInflate = AbstractC1601L6u.A0F(this).inflate(2132804205, (ViewGroup) frameLayout, false);
            csz.A0t(objInflate, "null cannot be cast to non-null type com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView");
            ?? r1 = (ImmersiveVideoPlayerView) objInflate;
            AbstractC1601L6u.A0D(r1).setLooping(true);
            frameLayout.addView(r1);
            frameLayout.setVisibility(0);
            this.A00 = r1;
            immersiveVideoPlayerView3 = r1;
        }
        Integer num = immersiveVideoPlayerView3.A09;
        if (num != 0Rv.A0C) {
            if (num == 0Rv.A01) {
                AbstractC1601L6u.A0D(immersiveVideoPlayerView3).seekTo(1);
                immersiveVideoPlayerView3.A07();
            } else {
                try {
                    ImmersiveVideoPlayerView.A05(immersiveVideoPlayerView3, c4751Mb3.A01);
                    immersiveVideoPlayerView3.A08(false);
                    immersiveVideoPlayerView3.A07 = new N1C(c4751Mb3, this);
                } catch (Exception e) {
                    0sS.A0H("EmbodimentMediaView", 0SF.A0b("Failed to initialize video player for intro video with url: ", c4751Mb3.A01), e);
                    Function1 function1 = this.A01;
                    if (function1 != null) {
                        function1.invoke(e);
                    }
                }
            }
        }
        this.A05.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-110678685);
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A06();
        }
        this.A00 = null;
        FrameLayout frameLayout = this.A04;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        super.onDetachedFromWindow();
        05s.A0C(1648834956, iA06);
    }
}
