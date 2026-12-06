package X;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.facebook.music.ui.musicshare.ProgressCircle;

/* JADX INFO: renamed from: X.LBn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1721LBn extends Animation {
    public float A00;
    public final ProgressCircle A01;

    public C1721LBn(ProgressCircle progressCircle) {
        this.A01 = progressCircle;
        this.A00 = progressCircle.A00;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        float fA00 = Dhj.A00(360.0f, this.A00, f);
        ProgressCircle progressCircle = this.A01;
        progressCircle.A00 = fA00 % 360.0f;
        progressCircle.requestLayout();
    }
}
