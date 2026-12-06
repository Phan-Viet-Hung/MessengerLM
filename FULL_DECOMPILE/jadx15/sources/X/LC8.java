package X;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveAudioPlayer$setAudioByUrl$$inlined$CoroutineExceptionHandler$1;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveAudioPlayer$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.aistudio.immersivethread.view.StackedImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LC8 extends FrameLayout {
    public Handler A00;
    public FrameLayout A01;
    public InterfaceC6709NSd A02;
    public C5244MkU A03;
    public C5246MkW A04;
    public ImmersiveVideoPlayerView A05;
    public StackedImageView A06;
    public Runnable A07;
    public Runnable A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public fum A0E;
    public boolean A0F;
    public boolean A0G;

    private final void A00() {
        C5246MkW c5246MkW = this.A04;
        if (c5246MkW != null) {
            try {
                c5246MkW.A04();
                C5246MkW.A00(c5246MkW).release();
            } catch (IllegalStateException e) {
                0sS.A0H("ImmersiveAudioPlayer", "releaseMediaPlayer", e);
            }
        }
        this.A04 = null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0118  */
    public static final void A01(C5158Mhx c5158Mhx, LC8 lc8, boolean z) {
        boolean z2;
        EnumC4099MBt enumC4099MBt;
        C5246MkW c5246MkW = lc8.A04;
        if (c5246MkW == null) {
            if (z) {
                ImmersiveVideoPlayerView immersiveVideoPlayerView = lc8.A05;
                if (immersiveVideoPlayerView != null) {
                    immersiveVideoPlayerView.A06();
                }
                lc8.A01.removeAllViews();
                lc8.A05 = null;
            }
            Context contextA08 = 18l.A08(lc8);
            c5246MkW = new C5246MkW();
            c5246MkW.A00 = contextA08;
            3CK r0 = 1GE.A00;
            c5246MkW.A06 = Dhh.A10(1vc.A00, new 1Eg((5Jf) null));
            0V3 r1 = C6567NMp.A07(0Rv.A0C, 121);
            c5246MkW.A02 = r1;
            c5246MkW.A04 = C6567NMp.A08(123);
            c5246MkW.A05 = L82.A01(110);
            c5246MkW.A03 = C6567NMp.A08(122);
            c5246MkW.A01 = EnumC4099MBt.UNKNOWN;
            ((MediaPlayer) r1.getValue()).setScreenOnWhilePlaying(true);
            C5246MkW.A00(c5246MkW).setLooping(false);
            C5246MkW.A00(c5246MkW).setOnCompletionListener(new C5399Mnj(c5246MkW, 6));
            C5246MkW.A00(c5246MkW).setOnErrorListener(new C5402Mnm(c5246MkW, 6));
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lc8.A04 = c5246MkW;
        }
        if (c5246MkW.A08) {
            return;
        }
        if (c5246MkW.A09) {
            Runnable runnable = lc8.A07;
            if (runnable != null) {
                lc8.A00.removeCallbacks(runnable);
            }
            lc8.A07 = null;
            N9Q n9q = new N9Q(lc8);
            lc8.A00.post(n9q);
            lc8.A07 = n9q;
            return;
        }
        try {
            String str = c5158Mhx.A00;
            if (str != null) {
                C5246MkW.A01(c5246MkW);
                Context context = c5246MkW.A00;
                csz.A0n(context);
                C4292MJp c4292MJpA01 = ImmersiveMediaPrefetcher.A01(context, MB1.AUDIO, str);
                if (c4292MJpA01 != null) {
                    ImmersiveAudioPlayer$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1 immersiveAudioPlayer$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1 = new ImmersiveAudioPlayer$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, c4292MJpA01);
                    5zU r5 = c5246MkW.A06;
                    3CK r2 = 1GE.A00;
                    1G9.A06(1Et.A02(immersiveAudioPlayer$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1, 7Mr.A01), new NIC(c4292MJpA01, c5246MkW, (5Bx) null, 45), r5);
                    enumC4099MBt = EnumC4099MBt.CACHE;
                } else {
                    ImmersiveAudioPlayer$setAudioByUrl$$inlined$CoroutineExceptionHandler$1 immersiveAudioPlayer$setAudioByUrl$$inlined$CoroutineExceptionHandler$1 = new ImmersiveAudioPlayer$setAudioByUrl$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
                    5zU r6 = c5246MkW.A06;
                    3CK r3 = 1GE.A00;
                    1G9.A06(1Et.A02(immersiveAudioPlayer$setAudioByUrl$$inlined$CoroutineExceptionHandler$1, 7Mr.A01), new NHX(c5246MkW, str, null, 20), r6);
                    enumC4099MBt = EnumC4099MBt.NETWORK;
                }
                c5246MkW.A01 = enumC4099MBt;
            }
            if (!c5158Mhx.A08) {
                C5244MkU c5244MkU = lc8.A03;
                InterfaceC6709NSd n19 = lc8.A02;
                if (n19 == null) {
                    n19 = new N19(lc8);
                    lc8.A02 = n19;
                }
                c5244MkU.A03(n19);
                z2 = C5244MkU.A02(lc8.A03);
            }
            c5246MkW.A05(z2);
            c5246MkW.A04 = C1664L9f.A03(c5158Mhx, lc8, 168);
            Function1 function1 = lc8.A0B;
            csz.A0n(function1);
            c5246MkW.A05 = function1;
            c5246MkW.A03 = C1618L7l.A04(lc8, 88);
        } catch (Exception e) {
            String strA0b = 0SF.A0b("Failed to initialize audio player for intro audio with url: ", c5158Mhx.A00);
            0sS.A0H("threadPreviewView", strA0b, e);
            Function1 function2 = lc8.A0D;
            String message = e.getMessage();
            if (message != null) {
                strA0b = message;
            }
            function2.invoke(strA0b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView] */
    public static final void A02(C5158Mhx c5158Mhx, LC8 lc8, boolean z) {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = lc8.A05;
        ImmersiveVideoPlayerView immersiveVideoPlayerView2 = immersiveVideoPlayerView;
        if (immersiveVideoPlayerView == null) {
            if (z) {
                lc8.A00();
            }
            LayoutInflater layoutInflaterA0F = AbstractC1601L6u.A0F(lc8);
            FrameLayout frameLayout = lc8.A01;
            Object objInflate = layoutInflaterA0F.inflate(2132804205, (ViewGroup) frameLayout, false);
            csz.A0t(objInflate, "null cannot be cast to non-null type com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView");
            ?? r1 = (ImmersiveVideoPlayerView) objInflate;
            frameLayout.addView(r1);
            lc8.A05 = r1;
            immersiveVideoPlayerView2 = r1;
        }
        Integer num = immersiveVideoPlayerView2.A09;
        if (num != 0Rv.A0C) {
            if (num == 0Rv.A01) {
                A05(lc8);
                return;
            }
            FrameLayout frameLayout2 = lc8.A01;
            boolean z2 = false;
            frameLayout2.setVisibility(0);
            frameLayout2.setAlpha(0.0f);
            try {
                String str = c5158Mhx.A03;
                if (str != null) {
                    ImmersiveVideoPlayerView.A05(immersiveVideoPlayerView2, str);
                }
                if (!c5158Mhx.A08) {
                    C5244MkU c5244MkU = lc8.A03;
                    InterfaceC6709NSd n19 = lc8.A02;
                    if (n19 == null) {
                        n19 = new N19(lc8);
                        lc8.A02 = n19;
                    }
                    c5244MkU.A03(n19);
                    if (C5244MkU.A02(lc8.A03) && z) {
                        z2 = true;
                    }
                }
                immersiveVideoPlayerView2.A08(z2);
                immersiveVideoPlayerView2.A07 = new N1B(c5158Mhx, lc8);
                AbstractC1601L6u.A0D(immersiveVideoPlayerView2).setLooping(c5158Mhx.A07);
            } catch (Exception e) {
                String strA0b = 0SF.A0b("Failed to initialize video player for intro video with url: ", c5158Mhx.A03);
                0sS.A0H("threadPreviewView", strA0b, e);
                Function1 function1 = lc8.A0D;
                String message = e.getMessage();
                if (message != null) {
                    strA0b = message;
                }
                function1.invoke(strA0b);
            }
        }
    }

    public static final void A03(LC8 lc8) {
        Runnable runnable = lc8.A07;
        if (runnable != null) {
            lc8.A00.removeCallbacks(runnable);
        }
        lc8.A07 = null;
        C5246MkW c5246MkW = lc8.A04;
        if (c5246MkW == null || !c5246MkW.A08) {
            return;
        }
        c5246MkW.A08 = false;
        try {
            C5246MkW.A00(c5246MkW).pause();
        } catch (IllegalStateException e) {
            0sS.A0H("ImmersiveAudioPlayer", "pause error", e);
        }
    }

    public static final void A04(LC8 lc8) {
        Runnable runnable = lc8.A08;
        if (runnable != null) {
            lc8.A00.removeCallbacks(runnable);
        }
        lc8.A08 = null;
        ImmersiveVideoPlayerView immersiveVideoPlayerView = lc8.A05;
        if (immersiveVideoPlayerView == null || immersiveVideoPlayerView.A09 != 0Rv.A0C) {
            return;
        }
        AbstractC1601L6u.A0D(immersiveVideoPlayerView).pause();
        ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, 0Rv.A0N);
    }

    public static final void A05(LC8 lc8) {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = lc8.A05;
        if (immersiveVideoPlayerView != null) {
            AbstractC1601L6u.A0D(immersiveVideoPlayerView).seekTo(1);
        }
        Runnable runnable = lc8.A08;
        if (runnable != null) {
            lc8.A00.removeCallbacks(runnable);
        }
        lc8.A08 = null;
        N9R n9r = new N9R(lc8);
        lc8.A00.postDelayed(n9r, 500L);
        lc8.A08 = n9r;
    }

    public static final void A06(LC8 lc8) {
        Runnable runnable = lc8.A07;
        if (runnable != null) {
            lc8.A00.removeCallbacks(runnable);
        }
        lc8.A07 = null;
        Runnable runnable2 = lc8.A08;
        if (runnable2 != null) {
            lc8.A00.removeCallbacks(runnable2);
        }
        lc8.A08 = null;
        InterfaceC6709NSd interfaceC6709NSd = lc8.A02;
        if (interfaceC6709NSd != null) {
            lc8.A03.A04(interfaceC6709NSd);
            lc8.A02 = null;
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView = lc8.A05;
        if (immersiveVideoPlayerView != null) {
            Integer num = immersiveVideoPlayerView.A09;
            if (num == 0Rv.A0C || num == 0Rv.A0N) {
                AbstractC1601L6u.A0D(immersiveVideoPlayerView).stop();
            }
            ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, 0Rv.A0Y);
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView2 = lc8.A05;
        if (immersiveVideoPlayerView2 != null) {
            immersiveVideoPlayerView2.A0A = false;
            immersiveVideoPlayerView2.A07 = null;
        }
        FrameLayout frameLayout = lc8.A01;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        C5246MkW c5246MkW = lc8.A04;
        if (c5246MkW != null) {
            c5246MkW.A04();
        }
        lc8.A0G = false;
        lc8.A0F = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(1644845054);
        super.onDetachedFromWindow();
        A06(this);
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A05;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A06();
        }
        this.A01.removeAllViews();
        this.A05 = null;
        A00();
        05s.A0C(-932827675, iA06);
    }
}
