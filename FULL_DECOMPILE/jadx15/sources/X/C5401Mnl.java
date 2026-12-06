package X;

import android.app.Application;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: X.Mnl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5401Mnl implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, AudioManager.OnAudioFocusChangeListener, MediaPlayer.OnErrorListener {
    public Uri A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;
    public float A04;
    public final Context A05 = Dhg.A08(0ZN.A00());
    public final Handler A06;
    public final 19I A07;
    public final Runnable A08;
    public final Set A09;
    public final Set A0A;
    public final 0V3 A0B;
    public final Context A0C;

    public C5401Mnl() {
        Application applicationA00 = 0ZN.A00();
        this.A0C = applicationA00;
        this.A07 = 1EB.A00(applicationA00, 164828);
        WeakHashMap weakHashMap = new WeakHashMap();
        if (!weakHashMap.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.A09 = new SRL(weakHashMap);
        this.A0B = C1617L7k.A02(0Rv.A00, this, 106);
        WeakHashMap weakHashMap2 = new WeakHashMap();
        if (!weakHashMap2.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.A0A = new SRL(weakHashMap2);
        this.A01 = 0Rv.A0C;
        this.A06 = 001.A07();
        this.A08 = new RunnableC6253N8g(this);
    }

    public static MediaPlayer A00(C5401Mnl c5401Mnl) {
        return (MediaPlayer) c5401Mnl.A0B.getValue();
    }

    public static final void A01(C5401Mnl c5401Mnl) {
        if (((AudioManager) 19I.A0F(c5401Mnl.A07)).requestAudioFocus(c5401Mnl, 3, 1) == 1) {
            A04(c5401Mnl, 0Rv.A00);
            MediaPlayer mediaPlayerA00 = A00(c5401Mnl);
            mediaPlayerA00.start();
            A03(c5401Mnl, mediaPlayerA00.getDuration(), mediaPlayerA00.getCurrentPosition());
            Runnable runnable = c5401Mnl.A08;
            runnable.run();
            c5401Mnl.A06.postDelayed(runnable, 200L);
        }
    }

    public static final void A02(C5401Mnl c5401Mnl) {
        if (c5401Mnl.A02) {
            0V3 r2 = c5401Mnl.A0B;
            ((MediaPlayer) r2.getValue()).setOnPreparedListener(null);
            if (((MediaPlayer) r2.getValue()).isPlaying()) {
                ((MediaPlayer) r2.getValue()).stop();
            }
        }
        c5401Mnl.A06.removeCallbacks(c5401Mnl.A08);
        A04(c5401Mnl, 0Rv.A0C);
        c5401Mnl.A09.clear();
        ((AudioManager) 19I.A0F(c5401Mnl.A07)).abandonAudioFocus(c5401Mnl);
        c5401Mnl.A00 = null;
    }

    public static final void A03(C5401Mnl c5401Mnl, int i, int i2) {
        float f;
        float fLog = 0.0f;
        if (i > 0 && i2 >= 0 && i2 <= i) {
            if (i2 < 1200) {
                f = i2 * 0.083333336f;
            } else if (i - i2 < 1200) {
                f = 100.0f - ((i2 - (i - 1200)) * 0.083333336f);
            } else {
                fLog = 1.0f;
                if (c5401Mnl.A04 == 1.0f) {
                    return;
                }
            }
            fLog = 1.0f - ((float) (Math.log(100.0f - f) / Math.log(100.0d)));
        }
        c5401Mnl.A04 = fLog;
        MediaPlayer mediaPlayerA00 = A00(c5401Mnl);
        float f2 = c5401Mnl.A04;
        mediaPlayerA00.setVolume(f2, f2);
    }

    public static final void A04(C5401Mnl c5401Mnl, Integer num) {
        c5401Mnl.A01 = num;
        for (C4851Mci c4851Mci : c5401Mnl.A09) {
            Uri uri = c5401Mnl.A00;
            if (uri != null) {
                Collection<C4614MWo> collectionAsu = c4851Mci.A01.Asu(uri);
                csz.A0a(collectionAsu);
                if (!collectionAsu.isEmpty()) {
                    C5401Mnl c5401Mnl2 = c4851Mci.A00;
                    int duration = 0;
                    int iA05 = c5401Mnl2 != null ? c5401Mnl2.A05() : 0;
                    C5401Mnl c5401Mnl3 = c4851Mci.A00;
                    if (c5401Mnl3 != null && c5401Mnl3.A03) {
                        duration = A00(c5401Mnl3).getDuration();
                    }
                    for (C4614MWo c4614MWo : collectionAsu) {
                        int iIntValue = num.intValue();
                        if (iIntValue != 0) {
                            M2U m2u = c4614MWo.A00.A03;
                            if (iIntValue != 1) {
                                m2u.A0b();
                            } else {
                                m2u.A0c(duration, iA05);
                            }
                        } else {
                            M2U m2u2 = c4614MWo.A00.A03;
                            m2u2.A0d(duration, iA05);
                            M2U.A01(m2u2, (short) 2);
                        }
                    }
                } else if (num == 0Rv.A00 || num == 0Rv.A0N) {
                    C5401Mnl c5401Mnl4 = c4851Mci.A00;
                    if (c5401Mnl4 != null) {
                        A02(c5401Mnl4);
                    }
                }
            }
        }
    }

    public final int A05() {
        if (!this.A03) {
            return 0;
        }
        0V3 r2 = this.A0B;
        return Math.max(((MediaPlayer) r2.getValue()).getDuration() - ((MediaPlayer) r2.getValue()).getCurrentPosition(), 0);
    }

    public final void A06() {
        A04(this, 0Rv.A01);
        A00(this).pause();
        this.A06.removeCallbacks(this.A08);
        ((AudioManager) 19I.A0F(this.A07)).abandonAudioFocus(this);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        if (i == -3 || i == -2) {
            Integer num = this.A01;
            if (num == 0Rv.A00) {
                A06();
                return;
            } else if (num != 0Rv.A0N) {
                return;
            }
        } else if (i != -1) {
            if (i == 1 && this.A01 == 0Rv.A01) {
                A01(this);
                return;
            }
            return;
        }
        A02(this);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        csz.A0n(mediaPlayer);
        A02(this);
        Set set = this.A0A;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((MediaPlayer.OnCompletionListener) it.next()).onCompletion(mediaPlayer);
        }
        set.clear();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            it.next();
        }
        A02(this);
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.A03 = true;
        A01(this);
    }
}
