package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.music.ui.musicshare.ProgressCircle;
import com.facebook.resources.ui.FbImageButton;
import com.facebook.widget.CustomFrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2U extends CustomFrameLayout {
    public int A00;
    public int A01;
    public C4615MWp A02;
    public Integer A03;
    public boolean A04;
    public C1721LBn A05;
    public final 19I A06;
    public final 19I A07;
    public final ProgressCircle A08;
    public final FbImageButton A09;
    public final MigColorScheme A0A;

    /* JADX WARN: Multi-variable type inference failed */
    public M2U(Context context) {
        super(context, (AttributeSet) null, 0);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        this.A0A = migColorSchemeA0H;
        this.A01 = migColorSchemeA0H.ChD();
        this.A06 = ANR.A0R();
        this.A07 = 19H.A00(16479);
        A0a(2132803715);
        this.A09 = 08k.A01(this, 2131431110);
        this.A08 = (ProgressCircle) 08k.A01(this, 2131431200);
        A00(this, migColorSchemeA0H.ChD());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(M2U m2u, int i) {
        ProgressCircle progressCircle = m2u.A08;
        Resources resources = m2u.getResources();
        progressCircle.A01(resources.getDimension(2132410376), resources.getDimension(2132410379), i);
        C1721LBn c1721LBn = new C1721LBn(progressCircle);
        m2u.A05 = c1721LBn;
        c1721LBn.setInterpolator(new LinearInterpolator());
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.M2U) */
    public static final synchronized void A01(M2U m2u, short s) {
        synchronized (m2u) {
            Integer num = m2u.A03;
            if (num != null) {
                m2u.A03 = null;
                19I.A0D(m2u.A07).markerEnd(385615800, num.intValue(), s);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(M2U m2u, boolean z) {
        1i4 r2;
        FbImageButton fbImageButton = m2u.A09;
        if (z) {
            r2 = 1i4.A5O;
        } else {
            r2 = !m2u.A04 ? 1i4.A57 : 1i4.A6m;
        }
        ShapeDrawable shapeDrawableA0B = Fv7.A0B();
        Drawable drawableA0B = 19I.A07(m2u.A06).A0B(r2, m2u.A01);
        shapeDrawableA0B.getPaint().setColor(m2u.A00);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawableA0B, drawableA0B});
        int iA00 = 0AL.A00(18l.A08(m2u), 5.0f);
        layerDrawable.setLayerInset(1, iA00, iA00, iA00, iA00);
        fbImageButton.setImageDrawable(layerDrawable);
    }

    public final void A0b() {
        A02(this, true);
        C1721LBn c1721LBn = this.A05;
        csz.A0p(c1721LBn);
        c1721LBn.A00 = 0.0f;
        ProgressCircle progressCircle = c1721LBn.A01;
        progressCircle.A00 = 0.0f;
        progressCircle.clearAnimation();
        progressCircle.setVisibility(8);
    }

    public final void A0c(int i, int i2) {
        A02(this, true);
        if (i > 0) {
            ProgressCircle progressCircle = this.A08;
            progressCircle.A00 = (((i - i2) * 360) / i) % 360.0f;
            progressCircle.requestLayout();
        }
        C1721LBn c1721LBn = this.A05;
        csz.A0p(c1721LBn);
        ProgressCircle progressCircle2 = c1721LBn.A01;
        c1721LBn.A00 = progressCircle2.A00;
        progressCircle2.clearAnimation();
    }

    public final void A0d(int i, int i2) {
        C1721LBn c1721LBn;
        long j;
        A02(this, false);
        if (i == i2) {
            c1721LBn = this.A05;
            csz.A0p(c1721LBn);
            j = i;
        } else {
            if (i > 0) {
                ProgressCircle progressCircle = this.A08;
                progressCircle.A00 = (((i - i2) * 360) / i) % 360.0f;
                progressCircle.requestLayout();
            }
            c1721LBn = this.A05;
            csz.A0p(c1721LBn);
            c1721LBn.A00 = c1721LBn.A01.A00;
            j = i2;
        }
        c1721LBn.setDuration(j);
        ProgressCircle progressCircle2 = c1721LBn.A01;
        progressCircle2.setVisibility(0);
        progressCircle2.startAnimation(c1721LBn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onVisibilityChanged(View view, int i) {
        csz.A0n(view);
        super/*android.view.View*/.onVisibilityChanged(view, i);
        C4615MWp c4615MWp = this.A02;
        if (c4615MWp != null) {
            if (i == 8 || i == 4) {
                C4694Ma1 c4694Ma1 = c4615MWp.A00;
                C4851Mci c4851Mci = (C4851Mci) 19I.A0F(c4694Ma1.A02);
                MKA mka = c4694Ma1.A00;
                if (mka == null) {
                    throw 001.A0P();
                }
                c4851Mci.A01(mka);
            }
        }
    }
}
