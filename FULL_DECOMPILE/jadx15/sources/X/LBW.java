package X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBW extends View {
    public float A00;
    public int A01;
    public C2352Lab A02;
    public List A03;
    public List A04;
    public static final int A06 = Color.argb(127, 255, 255, 255);
    public static final int A05 = Color.argb(20, 255, 255, 255);

    /* JADX WARN: Code duplicated, block: B:9:0x005e  */
    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        csz.A0q(canvas, 0);
        List list = this.A03;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        for (Object obj : list) {
            MK8 mk8 = (MK8) obj;
            if (ANR.A00(mk8.A00, this.A00) < 5.0f) {
                PointF pointF = mk8.A01;
                C2352Lab c2352Lab = this.A02;
                PointF pointF2 = c2352Lab.A01;
                z = true;
                if (((float) Math.sqrt(((float) Math.pow(pointF.x - pointF2.x, 2.0d)) + ((float) Math.pow((pointF.y / 0.5625f) - (pointF2.y / 0.5625f), 2.0d)))) >= c2352Lab.A00) {
                    z = false;
                }
            } else {
                z = false;
            }
            ((List) 7Bt.A0q(Boolean.valueOf(z), linkedHashMapA13)).add(obj);
        }
        QJa<MK8> qJa = (List) linkedHashMapA13.get(001.A0M());
        if (qJa == null) {
            qJa = QJa.A00;
        }
        QJa qJa2 = (List) linkedHashMapA13.get(false);
        if (qJa2 == null) {
            qJa2 = QJa.A00;
        }
        float fA02 = this.A02.A01.x * AbstractC1600L6t.A02(this);
        float fA03 = this.A02.A01.y * AbstractC1600L6t.A03(this);
        float fA04 = this.A02.A00 * AbstractC1600L6t.A02(this);
        Integer numA0u = AbstractC1600L6t.A0u();
        RadialGradient radialGradient = new RadialGradient(fA02, fA03, fA04, QJb.A1i(Arrays.asList(numA0u, numA0u, Integer.valueOf(A06), Integer.valueOf(A05))), (float[]) null, Shader.TileMode.CLAMP);
        Paint paintA0E = AbstractC1600L6t.A0E();
        paintA0E.setShader(radialGradient);
        paintA0E.setStrokeWidth(4.0f);
        Paint.Cap cap = Paint.Cap.ROUND;
        paintA0E.setStrokeCap(cap);
        paintA0E.setAlpha(178);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = qJa2.iterator();
        while (it.hasNext()) {
            PointF pointF3 = ((MK8) it.next()).A01;
            QJc.A1p(Arrays.asList(AbstractC1600L6t.A0t(pointF3.x, AbstractC1600L6t.A02(this)), AbstractC1600L6t.A0t(pointF3.y, AbstractC1600L6t.A03(this))), arrayListA0z);
        }
        canvas.drawPoints(QJb.A1h(arrayListA0z), paintA0E);
        for (MK8 mk9 : qJa) {
            float f = this.A00 - mk9.A00;
            float fExp = (float) Math.exp(((-1.0f) / 2.5f) * f * f);
            float f2 = (1.0f + (2.0f * fExp)) * 4.0f;
            Paint paintA0E2 = AbstractC1600L6t.A0E();
            paintA0E2.setShader(radialGradient);
            paintA0E2.setStrokeWidth(f2);
            paintA0E2.setStrokeCap(cap);
            paintA0E2.setAlpha((int) (((0.3f * fExp) + 0.7f) * 255.0f));
            PointF pointF4 = mk9.A01;
            canvas.drawPoint(pointF4.x * AbstractC1600L6t.A02(this), pointF4.y * AbstractC1600L6t.A03(this), paintA0E2);
            float f3 = fExp * 1.5f * 4.0f;
            paintA0E2.setStrokeWidth(f2 / 2.0f);
            canvas.drawLines(QJb.A1h(Arrays.asList(Float.valueOf((pointF4.x * AbstractC1600L6t.A02(this)) - f3), AbstractC1600L6t.A0t(pointF4.y, AbstractC1600L6t.A03(this)), Float.valueOf((pointF4.x * AbstractC1600L6t.A02(this)) + f3), AbstractC1600L6t.A0t(pointF4.y, AbstractC1600L6t.A03(this)))), paintA0E2);
            canvas.drawLines(QJb.A1h(Arrays.asList(AbstractC1600L6t.A0t(pointF4.x, AbstractC1600L6t.A02(this)), Float.valueOf((pointF4.y * AbstractC1600L6t.A03(this)) - f3), AbstractC1600L6t.A0t(pointF4.x, AbstractC1600L6t.A02(this)), Float.valueOf((pointF4.y * AbstractC1600L6t.A03(this)) + f3))), paintA0E2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00d2  */
    @Override // android.view.View
    public void onAttachedToWindow() {
        ArrayList arrayListA10;
        int iA06 = 05s.A06(1112218047);
        super.onAttachedToWindow();
        Activity activity = (Activity) 02u.A00(getContext(), Activity.class);
        if (activity != null) {
            18m.A0E().A0I(activity);
            if (18k.A1Y(1B2.A09(), 36322297904383815L)) {
                arrayListA10 = 001.A10(3);
            } else {
                arrayListA10 = null;
            }
        } else {
            arrayListA10 = null;
        }
        this.A04 = arrayListA10;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(20000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        AbstractC1601L6u.A1C(valueAnimatorOfFloat);
        L7F.A01(valueAnimatorOfFloat, this, 14);
        if (arrayListA10 != null) {
            arrayListA10.add(valueAnimatorOfFloat);
        }
        0Hq.A00(valueAnimatorOfFloat);
        1G5 r8 = 7Br.A1D();
        r8.element = AbstractC4924Mdt.A01(this.A02.A01);
        YA5 ya5 = new YA5();
        ya5.element = AbstractC4924Mdt.A00(this.A02.A00);
        long jA09 = 1KD.A01.A09(1200L, 1600L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(jA09);
        valueAnimatorOfFloat2.setRepeatCount(-1);
        valueAnimatorOfFloat2.addUpdateListener(new Xh4(1, ya5, this, r8));
        valueAnimatorOfFloat2.addListener(new Nmj(1, r8, ya5, this));
        if (arrayListA10 != null) {
            arrayListA10.add(valueAnimatorOfFloat2);
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(2.0f, 0.5f);
        valueAnimatorOfFloat3.setDuration(1000L);
        L7F.A01(valueAnimatorOfFloat3, this, 15);
        valueAnimatorOfFloat3.addListener(new L8Z(valueAnimatorOfFloat2, 3));
        if (arrayListA10 != null) {
            arrayListA10.add(valueAnimatorOfFloat3);
        }
        0Hq.A00(valueAnimatorOfFloat3);
        05s.A0C(731979659, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(79169868);
        List<ValueAnimator> list = this.A04;
        if (list != null) {
            for (ValueAnimator valueAnimator : list) {
                valueAnimator.removeAllListeners();
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.cancel();
            }
        }
        this.A04 = null;
        super.onDetachedFromWindow();
        05s.A0C(810688012, iA06);
    }
}
