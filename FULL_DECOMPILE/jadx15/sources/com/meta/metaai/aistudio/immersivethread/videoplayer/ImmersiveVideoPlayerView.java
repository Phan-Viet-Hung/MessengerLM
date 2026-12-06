package com.meta.metaai.aistudio.immersivethread.videoplayer;

import X.000;
import X.001;
import X.05s;
import X.0Rv;
import X.0SF;
import X.0V3;
import X.0sS;
import X.18k;
import X.18l;
import X.1Eg;
import X.1Et;
import X.1F0;
import X.1G9;
import X.1GE;
import X.1iF;
import X.1vc;
import X.3CK;
import X.5Jf;
import X.5zU;
import X.7Mr;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1605L6y;
import X.C4292MJp;
import X.C5399Mnj;
import X.C5404Mno;
import X.C5405Mnp;
import X.C6445NHa;
import X.C6567NMp;
import X.Dhh;
import X.EnumC4099MBt;
import X.M4R;
import X.MB1;
import X.MXA;
import X.N9V;
import X.N9W;
import X.NI9;
import X.NTW;
import X.bPK;
import X.css;
import X.csz;
import X.d2e;
import X.dsv;
import X.eDU;
import X.eIo;
import X.epZ;
import X.fYQ;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.View;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImmersiveVideoPlayerView extends d2e {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public EnumC4099MBt A06;
    public NTW A07;
    public Integer A08;
    public Integer A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final Runnable A0F;
    public final Runnable A0G;
    public final 0V3 A0H;
    public final 0V3 A0I;
    public final 5zU A0J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImmersiveVideoPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        csz.A0q(context, 0);
        ((d2e) this).A06 = 18k.A10(this);
        Object systemService = context.getSystemService("activity");
        csz.A0t(systemService, 000.A00(4));
        d2e.A08 = ((ActivityManager) systemService).getDeviceConfigurationInfo().reqGlEsVersion;
        setSurfaceTextureListener(new epZ(this));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Integer num = 0Rv.A0C;
        this.A0H = C6567NMp.A07(num, 125);
        Integer num2 = 0Rv.A00;
        this.A09 = num2;
        this.A0A = true;
        this.A01 = 1.7777778f;
        this.A0I = C6567NMp.A07(num, 126);
        this.A00 = -1.0f;
        this.A08 = num2;
        this.A06 = EnumC4099MBt.UNKNOWN;
        3CK r0 = 1GE.A00;
        this.A0J = Dhh.A10(1vc.A00, new 1Eg((5Jf) null));
        this.A0G = new N9W(this);
        this.A0F = new N9V(this);
        if (((d2e) this).A05 != null) {
            throw 001.A0Q(css.A00(36));
        }
        ((d2e) this).A00 = 2;
        dsv dsvVar = new dsv(this, 8);
        if (((d2e) this).A05 != null) {
            throw 001.A0Q(css.A00(36));
        }
        ((d2e) this).A02 = dsvVar;
        AbstractC1601L6u.A0D(this).setScreenOnWhilePlaying(true);
        AbstractC1601L6u.A0D(this).setLooping(false);
        AbstractC1601L6u.A0D(this).setOnCompletionListener(new C5399Mnj(this, 7));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = 18l.A08(this).obtainStyledAttributes(attributeSet, 1iF.A1L, 0, 0);
            this.A00 = typedArrayObtainStyledAttributes.getFloat(0, -1.0f);
            this.A02 = typedArrayObtainStyledAttributes.getColor(1, 0);
            typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.A0D = typedArrayObtainStyledAttributes.getBoolean(6, false);
            this.A05 = typedArrayObtainStyledAttributes.getInteger(5, -1);
            long integer = typedArrayObtainStyledAttributes.getInteger(3, -1);
            this.A04 = integer;
            if (this.A05 >= 0 || integer >= 0) {
                AbstractC1601L6u.A0D(this).setLooping(false);
            }
            this.A03 = typedArrayObtainStyledAttributes.getInteger(4, 2);
            Integer num3 = typedArrayObtainStyledAttributes.getInt(8, 0) == 0 ? num2 : 0Rv.A01;
            this.A08 = num3;
            ((bPK) this.A0I.getValue()).A06 = num3;
            int i = typedArrayObtainStyledAttributes.getInt(7, 0);
            if (i == 1) {
                num = 0Rv.A01;
            } else if (i != 2) {
                num = num2;
            }
            ((bPK) this.A0I.getValue()).A05 = num;
            typedArrayObtainStyledAttributes.recycle();
            A02();
        }
        ((bPK) this.A0I.getValue()).A04 = new MXA(this);
        bPK bpk = (bPK) this.A0I.getValue();
        if (((d2e) this).A05 != null) {
            throw 001.A0Q(css.A00(36));
        }
        if (((d2e) this).A02 == null) {
            ((d2e) this).A02 = new M4R(this);
        }
        if (((d2e) this).A03 == null) {
            ((d2e) this).A03 = new eIo(this);
        }
        if (((d2e) this).A04 == null) {
            ((d2e) this).A04 = new eDU();
        }
        ((d2e) this).A01 = bpk;
        fYQ fyq = new fYQ(((d2e) this).A06);
        fyq.start();
        ((d2e) this).A05 = fyq;
        bringToFront();
        setOpaque(false);
    }

    private final void A00() {
        try {
            Integer num = this.A09;
            if (num == 0Rv.A0C || num == 0Rv.A0N || num == 0Rv.A0Y) {
                this.A06 = EnumC4099MBt.UNKNOWN;
                AbstractC1601L6u.A0D(this).reset();
                A04(this, 0Rv.A00);
            }
        } catch (IllegalStateException e) {
            0sS.A0H("ImmersiveVideoPlayerView", "Reset failed", e);
        }
    }

    private final void A01() {
        this.A0D = false;
        0V3 r1 = this.A0I;
        ((bPK) r1.getValue()).A09 = false;
        A02();
        bPK bpk = (bPK) r1.getValue();
        synchronized (bpk) {
            bpk.A0A = true;
        }
    }

    private final void A02() {
        0V3 r2 = this.A0I;
        ((bPK) r2.getValue()).A09 = this.A0D;
        int i = this.A02;
        if (i != 0) {
            r2.getValue();
            Color.red(i);
            Color.green(i);
            Color.blue(i);
        }
        if (this.A00 != -1.0f) {
            r2.getValue();
        }
    }

    public static final void A03(MediaPlayer.OnPreparedListener onPreparedListener, ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        Integer num = immersiveVideoPlayerView.A09;
        if (num == 0Rv.A00 || num == 0Rv.A0Y) {
            0V3 r3 = immersiveVideoPlayerView.A0H;
            ((MediaPlayer) r3.getValue()).setOnPreparedListener(new C5405Mnp(onPreparedListener, immersiveVideoPlayerView, 3));
            try {
                ((MediaPlayer) r3.getValue()).prepareAsync();
            } catch (IllegalStateException e) {
                0sS.A0H("ImmersiveVideoPlayerView", "prepareAsync error", e);
            }
        }
    }

    public static final void A04(ImmersiveVideoPlayerView immersiveVideoPlayerView, Integer num) {
        immersiveVideoPlayerView.A09 = num;
        Integer num2 = 0Rv.A0C;
        Object value = immersiveVideoPlayerView.A0I.getValue();
        bPK bpk = (bPK) value;
        synchronized (value) {
            try {
                if (num == num2) {
                    bpk.A07 = true;
                } else {
                    bpk.A07 = false;
                    synchronized (value) {
                        if (bpk.A08) {
                            bpk.A08 = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A05(ImmersiveVideoPlayerView immersiveVideoPlayerView, String str) {
        EnumC4099MBt enumC4099MBt;
        immersiveVideoPlayerView.A00();
        if (str == null) {
            enumC4099MBt = EnumC4099MBt.INVALID;
        } else {
            immersiveVideoPlayerView.A01();
            C4292MJp c4292MJpA01 = ImmersiveMediaPrefetcher.A01(18l.A08(immersiveVideoPlayerView), MB1.VIDEO, str);
            if (c4292MJpA01 != null) {
                immersiveVideoPlayerView.A00();
                immersiveVideoPlayerView.A01();
                ImmersiveVideoPlayerView$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1 immersiveVideoPlayerView$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1 = new ImmersiveVideoPlayerView$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, c4292MJpA01);
                5zU r4 = immersiveVideoPlayerView.A0J;
                3CK r0 = 1GE.A00;
                1G9.A06(1Et.A02(immersiveVideoPlayerView$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1, 7Mr.A01), new NI9(c4292MJpA01, immersiveVideoPlayerView, null, 18), r4);
                enumC4099MBt = EnumC4099MBt.CACHE;
            } else {
                ImmersiveVideoPlayerView$setVideoByUrl$$inlined$CoroutineExceptionHandler$1 immersiveVideoPlayerView$setVideoByUrl$$inlined$CoroutineExceptionHandler$1 = new ImmersiveVideoPlayerView$setVideoByUrl$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
                5zU r5 = immersiveVideoPlayerView.A0J;
                3CK r1 = 1GE.A00;
                1G9.A06(1Et.A02(immersiveVideoPlayerView$setVideoByUrl$$inlined$CoroutineExceptionHandler$1, 7Mr.A01), new C6445NHa(immersiveVideoPlayerView, str, null, 6), r5);
                enumC4099MBt = EnumC4099MBt.NETWORK;
            }
        }
        immersiveVideoPlayerView.A06 = enumC4099MBt;
    }

    public final void A06() {
        AbstractC1601L6u.A0D(this).release();
        A04(this, 0Rv.A0j);
    }

    public final void A07() {
        int iIntValue = this.A09.intValue();
        if (iIntValue == 1) {
            AbstractC1605L6y.A0B(this);
            NTW ntw = this.A07;
            if (ntw != null) {
                ntw.FG5();
                return;
            }
            return;
        }
        if (iIntValue == 3) {
            AbstractC1605L6y.A0B(this);
        } else if (iIntValue == 4) {
            A03(new C5404Mno(this, 2), this);
        }
    }

    public final void A08(boolean z) {
        boolean z2;
        if (this.A0C != (!z)) {
            try {
                if (z) {
                    AbstractC1601L6u.A0D(this).setVolume(1.0f, 1.0f);
                    z2 = false;
                } else {
                    AbstractC1601L6u.A0D(this).setVolume(0.0f, 0.0f);
                    z2 = true;
                }
                this.A0C = z2;
            } catch (IllegalStateException e) {
                0sS.A0H("ImmersiveVideoPlayerView", 0SF.A1V("Toggle audio failed for audioEnabled: ", z), e);
            }
        }
    }

    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(2144620140);
        super.onDetachedFromWindow();
        A06();
        1F0.A05(this.A0J);
        05s.A0C(777426353, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        float size = View.MeasureSpec.getSize(i);
        float size2 = View.MeasureSpec.getSize(i2);
        float f = size2 != 0.0f ? size / size2 : 0.0f;
        if (this.A08 == 0Rv.A00) {
            float f2 = this.A01;
            if (f < f2) {
                size2 = size / f2;
            } else {
                float f3 = f2 * size2;
                setTranslationX(AbstractC1600L6t.A00(f3, size) * (-1.0f));
                size = f3;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) size, mode), View.MeasureSpec.makeMeasureSpec((int) size2, mode2));
    }

    public /* synthetic */ ImmersiveVideoPlayerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
