package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LC9 extends FrameLayout implements 1PD {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public int A08;
    public int A09;
    public int A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public MPY A0E;
    public Float A0F;
    public List A0G;
    public List A0H;
    public List A0I;
    public java.util.Map A0J;
    public Function1 A0K;
    public fum A0L;
    public boolean A0M;
    public boolean A0N;
    public float A0O;
    public float A0P;
    public float A0Q;
    public float A0R;
    public long A0S;
    public MIY A0T;
    public Float A0U;
    public Float A0V;
    public Integer A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public final Paint A0a;
    public final Paint A0b;
    public final Paint A0c;
    public final Paint A0d;
    public final Runnable A0e;
    public final List A0f;
    public final List A0g;
    public final List A0h;
    public final List A0i;
    public final List A0j;
    public final List A0k;
    public final int A0l;
    public final int A0m;
    public final long A0n;
    public final Paint A0o;
    public final Paint A0p;
    public final Paint A0q;
    public final Paint A0r;
    public final Paint A0s;
    public final Paint A0t;
    public final Path A0u;
    public final Path A0v;
    public final RectF A0w;
    public final Typeface A0x;

    public LC9(Context context) {
        super(context);
        setWillNotDraw(false);
        setClipChildren(false);
        QJa qJa = QJa.A00;
        this.A0G = qJa;
        this.A0J = 4NS.A0N();
        this.A0w = AbstractC1600L6t.A0H();
        this.A0o = AbstractC1600L6t.A0F(1);
        this.A0I = qJa;
        this.A0T = M3D.A00;
        this.A0Q = 2.0f;
        this.A0Z = true;
        this.A0H = qJa;
        this.A06 = Float.NaN;
        this.A07 = Float.NaN;
        this.A04 = Float.NaN;
        this.A05 = Float.NaN;
        this.A0D = 1L;
        this.A01 = 1.0f;
        this.A0k = 001.A0z();
        this.A0h = 001.A0z();
        this.A0f = 001.A0z();
        this.A0j = 001.A0z();
        this.A0i = 001.A0z();
        this.A0g = 001.A0z();
        this.A0m = AbstractC1601L6u.A01(context);
        this.A0n = ViewConfiguration.getTapTimeout();
        this.A0O = AbstractC1602L6v.A02(this) * 12.0f;
        this.A0l = Build.VERSION.SDK_INT >= 34 ? 26 : 4;
        this.A0e = new N9I(this);
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        AbstractC1600L6t.A1J(paintA0F);
        paintA0F.setStrokeCap(Paint.Cap.ROUND);
        paintA0F.setStrokeJoin(Paint.Join.ROUND);
        this.A0r = paintA0F;
        Paint paintA0F2 = AbstractC1600L6t.A0F(1);
        Paint.Style style = Paint.Style.FILL;
        paintA0F2.setStyle(style);
        this.A0b = paintA0F2;
        this.A0q = AbstractC1601L6u.A0B(style, 1);
        Paint paintA0F3 = AbstractC1600L6t.A0F(1);
        paintA0F3.setColor(-7697782);
        paintA0F3.setStrokeWidth(1.0f);
        Paint.Style style2 = Paint.Style.STROKE;
        paintA0F3.setStyle(style2);
        paintA0F3.setPathEffect(new DashPathEffect(new float[]{4.0f, 4.0f}, 0.0f));
        this.A0a = paintA0F3;
        Paint paintA0F4 = AbstractC1600L6t.A0F(1);
        paintA0F4.setColor(-1);
        paintA0F4.setStyle(style2);
        this.A0d = paintA0F4;
        Paint paintA0F5 = AbstractC1600L6t.A0F(1);
        paintA0F5.setColor(-587202560);
        paintA0F5.setStyle(style);
        this.A0s = paintA0F5;
        Paint paintA0F6 = AbstractC1600L6t.A0F(1);
        paintA0F6.setColor(-1);
        paintA0F6.setTextAlign(Paint.Align.CENTER);
        this.A0t = paintA0F6;
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        this.A0x = typefaceCreate;
        Paint paintA0F7 = AbstractC1600L6t.A0F(1);
        paintA0F7.setTypeface(typefaceCreate);
        this.A0c = paintA0F7;
        this.A0v = AbstractC1600L6t.A0G();
        this.A0u = AbstractC1600L6t.A0G();
        this.A0p = AbstractC1601L6u.A0B(style, 1);
    }

    public static final float A00(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            throw new NoSuchElementException(18j.A00(19));
        }
        if (length == 1) {
            return fArr[0];
        }
        throw 001.A0O("Array has more than one element.");
    }

    public static final float A01(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float f) {
        boolean zA1Q = 18m.A1Q(fArr, fArr2);
        csz.A0q(fArr3, 2);
        csz.A0g(fArr4);
        int length = fArr.length;
        if (length == 0) {
            return 0.0f;
        }
        if (f <= fArr[0]) {
            if (fArr2.length != 0) {
                return fArr2[0];
            }
            throw new NoSuchElementException(18j.A00(19));
        }
        if (f >= 18r.A00(fArr)) {
            return 18r.A00(fArr2);
        }
        int i = 0;
        if (length == 2) {
            float f2 = fArr[zA1Q ? 1 : 0];
            float f3 = fArr[0];
            float f4 = f2 - f3;
            if (f4 == 0.0f) {
                return fArr2[0];
            }
            float f5 = (f - f3) / f4;
            float f6 = fArr2[0];
            return f6 + (f5 * (fArr2[zA1Q ? 1 : 0] - f6));
        }
        int i2 = length - (zA1Q ? 1 : 0);
        while (i < i2) {
            float f7 = fArr[i];
            int i3 = i + 1;
            if (f <= fArr[i3] && f7 <= f) {
                float f8 = fArr4[i];
                if (f8 == 0.0f) {
                    return fArr2[i];
                }
                float f9 = (f - f7) / f8;
                float f10 = fArr2[i];
                float f11 = fArr2[i3];
                float f12 = fArr3[i] * f8;
                float f13 = fArr3[i3] * f8;
                float f14 = f9 * f9;
                float f15 = f14 * f9;
                float f16 = 3.0f * f14;
                return ((((2.0f * f15) - f16) + 1.0f) * f10) + (((f15 - (2.0f * f14)) + f9) * f12) + ((((-2.0f) * f15) + f16) * f11) + ((f15 - f14) * f13);
            }
            i = i3;
        }
        return 18r.A00(fArr2);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02d9  */
    private final void A02() {
        ArrayList arrayListA02;
        float fMax;
        float[] fArr;
        if (this.A0I.isEmpty() || this.A08 == 0) {
            this.A0w.setEmpty();
            arrayListA02 = QJa.A00;
        } else {
            Resources resources = getResources();
            float f = resources.getDisplayMetrics().density;
            this.A0r.setStrokeWidth(this.A0Q * f);
            MPY mpy = this.A0E;
            Paint paint = this.A0t;
            if (mpy == null) {
                paint.setTypeface(Typeface.DEFAULT);
                paint.setTextSize(10.0f * f);
                paint.setLetterSpacing(0.0f);
                Paint paint2 = this.A0c;
                paint2.setTypeface(this.A0x);
                paint2.setTextSize(14.0f * f);
                paint2.setLetterSpacing(0.0f);
            } else {
                C4407MOi c4407MOi = mpy.A05;
                paint.setTypeface(c4407MOi.A02);
                paint.setTextSize(TypedValue.applyDimension(2, c4407MOi.A01, resources.getDisplayMetrics()));
                paint.setLetterSpacing(c4407MOi.A00);
                Paint paint3 = this.A0c;
                C4407MOi c4407MOi2 = mpy.A04;
                paint3.setTypeface(c4407MOi2.A02);
                paint3.setTextSize(TypedValue.applyDimension(2, c4407MOi2.A01, resources.getDisplayMetrics()));
                paint3.setLetterSpacing(c4407MOi2.A00);
            }
            if (mpy == null) {
                fMax = paint.getTextSize();
            } else {
                float fDescent = paint.descent() - paint.ascent();
                Float f2 = mpy.A05.A03;
                fMax = Math.max(fDescent, f2 != null ? TypedValue.applyDimension(2, f2.floatValue(), resources.getDisplayMetrics()) : fDescent);
            }
            this.A0R = fMax + (6.0f * f);
            paint.setColor(mpy != null ? mpy.A03 : -1);
            this.A0a.setColor(mpy != null ? mpy.A00 : -7697782);
            Paint paint4 = this.A0d;
            paint4.setColor(mpy != null ? mpy.A01 : -1);
            paint4.setStrokeWidth(1.5f * f);
            float f3 = 11.0f * f;
            float fMax2 = (!this.A0X || this.A0K == null) ? 0.0f : Math.max(20.0f * f, this.A0R + (f * 4.0f));
            Float f4 = this.A0U;
            float fFloatValue = f4 != null ? f4.floatValue() * f : f3;
            float fA02 = AbstractC1600L6t.A02(this);
            Float f5 = this.A0V;
            float fFloatValue2 = (fA02 - (f5 != null ? f5.floatValue() * f : f3)) - 0.0f;
            float f6 = fMax2 + f3;
            float fA03 = AbstractC1600L6t.A03(this) - f3;
            float f7 = fA03 - f6;
            if (fFloatValue2 <= fFloatValue || f7 <= 0.0f) {
                this.A0w.setEmpty();
                arrayListA02 = QJa.A00;
            } else {
                this.A0w.set(fFloatValue, f6, fFloatValue2, fA03);
                if (this.A0H.size() == this.A08 && this.A0A == getWidth() && this.A09 == getHeight() && this.A06 == fFloatValue && this.A07 == fFloatValue2 && this.A04 == fA03 && this.A05 == f7) {
                    return;
                }
                this.A0A = getWidth();
                this.A09 = getHeight();
                this.A06 = fFloatValue;
                this.A07 = fFloatValue2;
                this.A04 = fA03;
                this.A05 = f7;
                float f8 = fFloatValue2 - fFloatValue;
                List list = this.A0I;
                ArrayList<C4446MPv> arrayListA0z = 001.A0z();
                for (Object obj : list) {
                    if (A05((C4446MPv) obj)) {
                        arrayListA0z.add(obj);
                    }
                }
                arrayListA02 = 39B.A02(arrayListA0z);
                for (C4446MPv c4446MPv : arrayListA0z) {
                    List listA00 = NCK.A00(c4446MPv.A05, 15);
                    int size = listA00.size();
                    float[] fArr2 = new float[size];
                    for (int i = 0; i < size; i++) {
                        fArr2[i] = ((listA00.size() == 1 && this.A0C == this.A0B) ? f8 / 2.0f : ((((C4743Mav) listA00.get(i)).A01 - this.A0C) / this.A0D) * f8) + fFloatValue;
                    }
                    int size2 = listA00.size();
                    float[] fArr3 = new float[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        fArr3[i2] = fA03 - (Dhg.A00(((C4743Mav) listA00.get(i2)).A00 - this.A00, this.A01) * f7);
                    }
                    int i3 = size - 1;
                    float[] fArr4 = new float[i3];
                    if (size < 2) {
                        fArr = new float[0];
                    } else {
                        int i4 = 0;
                        while (i4 < i3) {
                            int i5 = i4 + 1;
                            fArr4[i4] = fArr2[i5] - fArr2[i4];
                            i4 = i5;
                        }
                        float[] fArr5 = new float[i3];
                        int i6 = 0;
                        while (i6 < i3) {
                            int i7 = i6 + 1;
                            fArr5[i6] = fArr3[i7] - fArr3[i6];
                            i6 = i7;
                        }
                        float[] fArr6 = new float[i3];
                        int i8 = 0;
                        while (true) {
                            float f9 = 0.0f;
                            if (i8 >= i3) {
                                break;
                            }
                            float f10 = fArr4[i8];
                            if (f10 != 0.0f) {
                                f9 = fArr5[i8] / f10;
                            }
                            fArr6[i8] = f9;
                            i8++;
                        }
                        fArr = new float[size];
                        fArr[0] = fArr6[0];
                        if (size >= 3) {
                            fArr[i3] = fArr6[size - 2];
                            for (int i9 = 1; i9 < i3; i9++) {
                                float f11 = fArr6[i9 - 1];
                                float f12 = fArr6[i9];
                                fArr[i9] = f11 * f12 <= 0.0f ? 0.0f : (f11 + f12) / 2.0f;
                            }
                            for (int i10 = 0; i10 < i3; i10++) {
                                float f13 = fArr6[i10];
                                if (f13 == 0.0f) {
                                    fArr[i10] = 0.0f;
                                    fArr[i10 + 1] = 0.0f;
                                } else {
                                    float f14 = fArr[i10] / f13;
                                    int i11 = i10 + 1;
                                    float f15 = fArr[i11] / f13;
                                    float f16 = (f14 * f14) + (f15 * f15);
                                    if (f16 > 9.0f) {
                                        float fSqrt = 3.0f / ((float) Math.sqrt(f16));
                                        fArr[i10] = f14 * fSqrt * fArr6[i10];
                                        fArr[i11] = fSqrt * f15 * fArr6[i10];
                                    }
                                }
                            }
                        } else {
                            fArr[1] = fArr6[0];
                        }
                    }
                    C4329MLa c4329MLa = new C4329MLa();
                    c4329MLa.A00 = c4446MPv;
                    c4329MLa.A01 = listA00;
                    c4329MLa.A04 = fArr2;
                    c4329MLa.A05 = fArr3;
                    c4329MLa.A03 = fArr;
                    c4329MLa.A02 = fArr4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(c4329MLa);
                }
            }
        }
        this.A0H = arrayListA02;
    }

    private final void A03(Canvas canvas, String str, float f, float f2, float f3, float f4, float f5, float f6, int i) {
        float fDescent;
        float fAscent;
        float f7 = 3.0f * f5;
        Paint paint = this.A0t;
        float fMeasureText = paint.measureText(str) + (6.0f * f5 * 2.0f);
        float f8 = fMeasureText / 2.0f;
        float f9 = f - f8;
        if (f9 < f3) {
            f9 = f3;
        }
        if (f9 + fMeasureText > f4) {
            f9 = f4 - fMeasureText;
        }
        Paint paint2 = this.A0s;
        paint2.setColor(i);
        float f10 = f5 * 4.0f;
        canvas.drawRoundRect(f9, f2, f9 + fMeasureText, f2 + f6, f10, f10, paint2);
        float f11 = f9 + f8;
        if (this.A0E == null) {
            fDescent = f2 + f7 + paint.getTextSize();
            fAscent = f5 * 2.0f;
        } else {
            fDescent = ((f6 - (paint.descent() - paint.ascent())) / 2.0f) + f2;
            fAscent = paint.ascent();
        }
        canvas.drawText(str, f11, fDescent - fAscent, paint);
    }

    public static void A04(LC9 lc9) {
        Handler handler = lc9.getHandler();
        if (handler != null) {
            handler.removeCallbacks(lc9.A0e);
        }
    }

    public static final boolean A05(C4446MPv c4446MPv) {
        List list = c4446MPv.A05;
        return list.size() >= 2 || (c4446MPv.A06 && list.size() == 1);
    }

    public final void A06(MPY mpy, Float f, Float f2, Integer num, float f3) {
        Float fValueOf;
        if (this.A0Q == f3 && csz.A18(this.A0U, f) && csz.A18(this.A0V, f2) && csz.areEqual(this.A0W, num) && csz.areEqual(this.A0E, mpy)) {
            return;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        this.A0Q = f3;
        Float fValueOf2 = null;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        this.A0U = fValueOf;
        if (f2 != null) {
            float fFloatValue2 = f2.floatValue();
            if (fFloatValue2 < 0.0f) {
                fFloatValue2 = 0.0f;
            }
            fValueOf2 = Float.valueOf(fFloatValue2);
        }
        this.A0V = fValueOf2;
        this.A0W = num;
        this.A0E = mpy;
        requestLayout();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0358 A[PHI: r13
      0x0358: PHI (r13v3 com.facebook.litho.LithoView) = (r13v1 com.facebook.litho.LithoView), (r13v4 com.facebook.litho.LithoView) binds: [B:175:0x0356, B:173:0x0347] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void A07(MIY miy, List list, Function1 function1, fum fumVar, boolean z, boolean z2) {
        float fMax;
        int i;
        boolean z3;
        long j;
        long j2;
        ArrayList arrayListA0z;
        LithoView lithoView;
        MPI mpi;
        boolean zA1U = 18m.A1U(list, miy);
        boolean zA1O = 18m.A1O(this.A0I, list);
        boolean zAreEqual = csz.areEqual(this.A0T, miy);
        boolean zA1Q = ANS.A1Q(this.A0X ? 1 : 0, z2 ? 1 : 0);
        boolean zA1Q2 = ANS.A1Q(this.A0Z ? 1 : 0, z ? 1 : 0);
        boolean z4 = 001.A1U(this.A0K) != 001.A1U(function1);
        this.A0L = fumVar;
        this.A0K = function1;
        if (z4 && z2) {
            this.A0H = QJa.A00;
            this.A0A = zA1U ? 1 : 0;
            this.A09 = zA1U ? 1 : 0;
        }
        if (zA1O || !zAreEqual || zA1Q || zA1Q2) {
            this.A0Z = z;
            if (zA1Q) {
                A04(this);
                this.A0X = z2;
                this.A0F = null;
                this.A0M = zA1U;
                this.A0N = zA1U;
                this.A0H = QJa.A00;
                this.A0A = zA1U ? 1 : 0;
                this.A09 = zA1U ? 1 : 0;
            }
            if (zA1O || !zAreEqual) {
                this.A0I = list;
                this.A0T = miy;
                ArrayList arrayList = QJa.A00;
                this.A0H = arrayList;
                this.A0A = zA1U ? 1 : 0;
                this.A09 = zA1U ? 1 : 0;
                ArrayList arrayListA0z2 = 001.A0z();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    QJc.A1p(((C4446MPv) it.next()).A05, arrayListA0z2);
                }
                if (!arrayListA0z2.isEmpty()) {
                    Iterator it2 = arrayListA0z2.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    long j3 = ((C4743Mav) it2.next()).A01;
                    while (it2.hasNext()) {
                        long j4 = ((C4743Mav) it2.next()).A01;
                        if (j3 > j4) {
                            j3 = j4;
                        }
                    }
                    ArrayList arrayListA0z3 = 001.A0z();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Long l = ((C4446MPv) it3.next()).A02;
                        if (l != null) {
                            arrayListA0z3.add(l);
                        }
                    }
                    Number number = (Number) QJb.A0k(arrayListA0z3);
                    this.A0C = Math.min(j3, number != null ? number.longValue() : Long.MAX_VALUE);
                    Iterator it4 = arrayListA0z2.iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    long j5 = ((C4743Mav) it4.next()).A01;
                    while (it4.hasNext()) {
                        long j6 = ((C4743Mav) it4.next()).A01;
                        if (j5 < j6) {
                            j5 = j6;
                        }
                    }
                    ArrayList arrayListA0z4 = 001.A0z();
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        Long l2 = ((C4446MPv) it5.next()).A01;
                        if (l2 != null) {
                            arrayListA0z4.add(l2);
                        }
                    }
                    Number number2 = (Number) QJb.A0i(arrayListA0z4);
                    long jMax = Math.max(j5, number2 != null ? number2.longValue() : Long.MIN_VALUE);
                    this.A0B = jMax;
                    long j7 = jMax - this.A0C;
                    if (j7 < 1) {
                        j7 = 1;
                    }
                    this.A0D = j7;
                }
                if (miy instanceof M3C) {
                    this.A00 = 0.0f;
                    fMax = ((M3C) miy).A00;
                } else {
                    if (!miy.equals(M3D.A00)) {
                        throw 18k.A1A();
                    }
                    if (arrayListA0z2.isEmpty()) {
                        this.A00 = 0.0f;
                        fMax = 1.0f;
                    } else {
                        Iterator it6 = arrayListA0z2.iterator();
                        if (!it6.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        float fMin = ((C4743Mav) it6.next()).A00;
                        while (it6.hasNext()) {
                            fMin = Math.min(fMin, ((C4743Mav) it6.next()).A00);
                        }
                        this.A00 = fMin;
                        Iterator it7 = arrayListA0z2.iterator();
                        if (!it7.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        fMax = ((C4743Mav) it7.next()).A00;
                        while (it7.hasNext()) {
                            fMax = Math.max(fMax, ((C4743Mav) it7.next()).A00);
                        }
                    }
                }
                float f = fMax - this.A00;
                if (f < 1.0E-6f) {
                    f = 1.0E-6f;
                }
                this.A01 = f;
                boolean z5 = list instanceof Collection;
                if (z5 && list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it8 = list.iterator();
                    i = 0;
                    while (it8.hasNext()) {
                        if (A05((C4446MPv) it8.next()) && (i = i + 1) < 0) {
                            3Bc.A0K();
                            throw 0S4.createAndThrow();
                        }
                    }
                }
                this.A08 = i;
                if (!z5 || !list.isEmpty()) {
                    Iterator it9 = list.iterator();
                    while (true) {
                        if (it9.hasNext()) {
                            if (((C4446MPv) it9.next()).A05.size() >= 2) {
                                z3 = true;
                                break;
                            }
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                } else {
                    z3 = false;
                    break;
                }
                this.A0Y = z3;
                if (!z3) {
                    A04(this);
                    this.A0F = null;
                    this.A0M = zA1U;
                    this.A0N = zA1U;
                    AbstractC1602L6v.A1D(this, zA1U);
                }
                if (zA1O) {
                    List list2 = this.A0G;
                    LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(list2));
                    for (Object obj : list2) {
                        linkedHashMapA0m.put(((C4328MKz) obj).A02.A03, obj);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashMapA0m);
                    LinkedHashSet linkedHashSetA18 = 4HW.A18();
                    List list3 = this.A0I;
                    ArrayList arrayListA0z5 = 001.A0z();
                    for (Object obj2 : list3) {
                        if (A05((C4446MPv) obj2)) {
                            arrayListA0z5.add(obj2);
                        }
                    }
                    ArrayList arrayListA0z6 = 001.A0z();
                    int i2 = 0;
                    for (Object obj3 : arrayListA0z5) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C4446MPv c4446MPv = (C4446MPv) obj3;
                        List list4 = c4446MPv.A05;
                        if (list4.size() < 2) {
                            arrayListA0z = arrayList;
                        } else {
                            Iterator it10 = list4.iterator();
                            if (!it10.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            long j8 = ((C4743Mav) it10.next()).A01;
                            while (true) {
                                j = j8;
                                while (true) {
                                    if (!it10.hasNext()) {
                                        break;
                                    }
                                    j8 = ((C4743Mav) it10.next()).A01;
                                    if (j > j8) {
                                    }
                                }
                            }
                            Iterator it11 = list4.iterator();
                            if (!it11.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            long j9 = ((C4743Mav) it11.next()).A01;
                            while (true) {
                                j2 = j9;
                                while (true) {
                                    if (!it11.hasNext()) {
                                        break;
                                    }
                                    j9 = ((C4743Mav) it11.next()).A01;
                                    if (j2 < j9) {
                                    }
                                }
                            }
                            List<MPI> list5 = c4446MPv.A04;
                            arrayListA0z = 001.A0z();
                            for (MPI mpi2 : list5) {
                                String str = mpi2.A03;
                                if (str.length() != 0) {
                                    long j10 = mpi2.A01;
                                    if (j <= j10 && j10 <= j2 && linkedHashSetA18.add(str)) {
                                        C4328MKz c4328MKz = (C4328MKz) linkedHashMap.remove(str);
                                        if (c4328MKz == null || (lithoView = c4328MKz.A01) == null) {
                                            lithoView = new LithoView(18l.A08(this), (AttributeSet) null);
                                            addView(lithoView);
                                            mpi = c4328MKz != null ? c4328MKz.A02 : null;
                                        }
                                        if (!csz.areEqual(mpi, mpi2)) {
                                            String str2 = mpi2.A04;
                                            EnumC4120MCp enumC4120MCp = EnumC4120MCp.DP24;
                                            Integer num = 0Rv.A01;
                                            String str3 = mpi2.A02;
                                            C3331LrL c3331LrL = new C3331LrL();
                                            c3331LrL.A03 = str2;
                                            c3331LrL.A00 = enumC4120MCp;
                                            c3331LrL.A01 = num;
                                            c3331LrL.A02 = str3;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView.A12(c3331LrL);
                                        }
                                        C4328MKz c4328MKz2 = new C4328MKz();
                                        c4328MKz2.A02 = mpi2;
                                        c4328MKz2.A00 = i2;
                                        c4328MKz2.A01 = lithoView;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(c4328MKz2);
                                    }
                                }
                            }
                        }
                        QJc.A1p(arrayListA0z, arrayListA0z6);
                        i2 = i3;
                    }
                    List listA00 = NCK.A00(arrayListA0z6, 16);
                    this.A0G = listA00;
                    LinkedHashMap linkedHashMapA0m2 = Dhg.A0m(7Bt.A07(listA00));
                    for (Object obj4 : listA00) {
                        linkedHashMapA0m2.put(((C4328MKz) obj4).A01, obj4);
                    }
                    this.A0J = linkedHashMapA0m2;
                    Iterator it12 = linkedHashMap.values().iterator();
                    while (it12.hasNext()) {
                        LithoView lithoView2 = ((C4328MKz) it12.next()).A01;
                        removeView(lithoView2);
                        ComponentTree componentTree = lithoView2.A01;
                        if (componentTree != null) {
                            componentTree.A0S();
                        }
                    }
                    Iterator it13 = this.A0G.iterator();
                    while (it13.hasNext()) {
                        bringChildToFront(((C4328MKz) it13.next()).A01);
                    }
                }
            }
        } else if (!z4 || !z2) {
            return;
        }
        requestLayout();
        invalidate();
    }

    public void ELL(List list) {
        Iterator it = this.A0G.iterator();
        while (it.hasNext()) {
            list.add(((C4328MKz) it.next()).A01);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        String str;
        csz.A0q(canvas, 0);
        super.dispatchDraw(canvas);
        Float f = this.A0F;
        if (f != null) {
            RectF rectF = this.A0w;
            if (rectF.isEmpty()) {
                return;
            }
            float f2 = rectF.left;
            float f3 = rectF.right;
            float fFloatValue = f.floatValue();
            if (f2 > fFloatValue || fFloatValue > f3) {
                return;
            }
            float f4 = rectF.top;
            float f5 = rectF.bottom;
            float fHeight = rectF.height();
            float fA02 = AbstractC1602L6v.A02(this);
            float f6 = this.A0R;
            canvas.drawLine(fFloatValue, f4, fFloatValue, f5, this.A0a);
            List list = this.A0k;
            list.clear();
            fum fumVar = this.A0L;
            int i = 0;
            for (C4329MLa c4329MLa : this.A0H) {
                int i2 = i + 1;
                float[] fArr = c4329MLa.A04;
                if (fArr.length >= 2) {
                    C4446MPv c4446MPv = c4329MLa.A00;
                    if (c4446MPv.A02 != null) {
                        float f7 = fArr[0];
                        if (fFloatValue <= 18r.A00(fArr) && f7 <= fFloatValue) {
                            float fA01 = A01(fArr, c4329MLa.A05, c4329MLa.A03, c4329MLa.A02, fFloatValue);
                            float fA00 = (Dhg.A00(f5 - fA01, fHeight) * this.A01) + this.A00;
                            Paint paint = this.A0b;
                            int i3 = c4446MPv.A00;
                            paint.setColor(i3);
                            float f8 = 5.0f * fA02;
                            canvas.drawCircle(fFloatValue, fA01, f8, paint);
                            canvas.drawCircle(fFloatValue, fA01, f8, this.A0d);
                            if (fumVar == null && (str = (String) fumVar.invoke(Integer.valueOf(i), Float.valueOf(fA00))) != null) {
                                MPY mpy = this.A0E;
                                int i4 = mpy != null ? mpy.A02 : (i3 & 16777215) | (-587202560);
                                float f9 = 8.0f * fA02;
                                float f10 = (fA01 - f6) - f9;
                                if (f10 < f4) {
                                    f10 = fA01 + f9;
                                }
                                float f11 = f6 + (fA02 * 2.0f);
                                ct4.A27(list);
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    float fA03 = 18k.A02(it.next());
                                    if (ANR.A00(f10, fA03) < f11) {
                                        f10 = fA03 + f11;
                                    }
                                }
                                list.add(Float.valueOf(f10));
                                A03(canvas, str, fFloatValue, f10, f2, f3, fA02, f6, i4);
                            }
                        }
                    } else {
                        float fA04 = A01(fArr, c4329MLa.A05, c4329MLa.A03, c4329MLa.A02, fFloatValue);
                        float fA05 = (Dhg.A00(f5 - fA04, fHeight) * this.A01) + this.A00;
                        Paint paint2 = this.A0b;
                        int i5 = c4446MPv.A00;
                        paint2.setColor(i5);
                        float f12 = 5.0f * fA02;
                        canvas.drawCircle(fFloatValue, fA04, f12, paint2);
                        canvas.drawCircle(fFloatValue, fA04, f12, this.A0d);
                        if (fumVar == null) {
                        }
                    }
                }
                i = i2;
            }
            Function1 function1 = this.A0K;
            if (function1 != null) {
                String str2 = (String) function1.invoke(Long.valueOf(this.A0C + ((long) (Dhg.A00(fFloatValue - f2, f3 - f2) * this.A0D))));
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                float f13 = fA02 * 2.0f;
                MPY mpy2 = this.A0E;
                A03(canvas, str2, fFloatValue, f13, f2, f3, fA02, f6, mpy2 != null ? mpy2.A02 : -583847117);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        csz.A0n(canvas);
        csz.A0o(view);
        C4328MKz c4328MKz = (C4328MKz) this.A0J.get(view);
        if (c4328MKz != null) {
            Paint paint = this.A0o;
            paint.setColor(c4328MKz.A02.A00);
            canvas.drawCircle((view.getLeft() + view.getRight()) / 2.0f, (view.getTop() + view.getBottom()) / 2.0f, (AbstractC1600L6t.A02(view) / 2.0f) + (AbstractC1602L6v.A02(this) * 2.0f), paint);
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A0O = AbstractC1602L6v.A02(this) * 12.0f;
        this.A0H = QJa.A00;
        this.A0A = 0;
        this.A09 = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-601470772);
        A04(this);
        super.onDetachedFromWindow();
        05s.A0C(1934651513, iA06);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Long l;
        csz.A0n(canvas);
        super.onDraw(canvas);
        A02();
        RectF rectF = this.A0w;
        if (rectF.isEmpty()) {
            return;
        }
        float fA02 = AbstractC1602L6v.A02(this);
        float f = fA02 * 5.0f;
        float f2 = fA02 * 11.0f;
        Iterator it = this.A0H.iterator();
        while (it.hasNext()) {
            it.next();
        }
        for (C4329MLa c4329MLa : this.A0H) {
            Path path = this.A0v;
            float[] fArr = c4329MLa.A04;
            float[] fArr2 = c4329MLa.A05;
            float[] fArr3 = c4329MLa.A03;
            float[] fArr4 = c4329MLa.A02;
            boolean zA1Q = 18m.A1Q(path, fArr);
            4HW.A1H(2, fArr2, fArr3, fArr4);
            path.reset();
            int length = fArr.length;
            if (length >= 2) {
                int i = 0;
                path.moveTo(fArr[0], fArr2[0]);
                if (length == 2) {
                    path.lineTo(fArr[zA1Q ? 1 : 0], fArr2[zA1Q ? 1 : 0]);
                } else {
                    int i2 = length - 1;
                    while (i < i2) {
                        float f3 = fArr4[i] / 3.0f;
                        float f4 = fArr[i] + f3;
                        float f5 = fArr2[i] + (fArr3[i] * f3);
                        i++;
                        float f6 = fArr[i];
                        float f7 = fArr2[i];
                        path.cubicTo(f4, f5, f6 - f3, f7 - (fArr3[i] * f3), f6, f7);
                    }
                }
            }
            Paint paint = this.A0r;
            C4446MPv c4446MPv = c4329MLa.A00;
            int i3 = c4446MPv.A00;
            paint.setColor(i3);
            if (length == zA1Q && this.A0C == this.A0B && (l = c4446MPv.A02) != null) {
                long jLongValue = l.longValue();
                Long l2 = c4446MPv.A01;
                if (l2 == null || jLongValue != l2.longValue()) {
                    canvas.drawPath(path, paint);
                    if (length == zA1Q) {
                        Paint paint2 = this.A0b;
                        paint2.setColor(i3);
                        canvas.drawCircle(A00(fArr), A00(fArr2), f, paint2);
                    }
                } else {
                    canvas.drawLine(rectF.left, A00(fArr2), rectF.right, A00(fArr2), paint);
                }
            } else {
                canvas.drawPath(path, paint);
                if (length == zA1Q && (!this.A0Z || !c4446MPv.A07)) {
                    Paint paint3 = this.A0b;
                    paint3.setColor(i3);
                    canvas.drawCircle(A00(fArr), A00(fArr2), f, paint3);
                }
            }
            if (this.A0Z && c4446MPv.A07) {
                float fA00 = 18r.A00(fArr);
                float fA01 = 18r.A00(fArr2);
                Integer num = this.A0W;
                float f8 = num != null ? 4.0f * fA02 : f;
                Paint paint4 = this.A0q;
                paint4.setColor(num != null ? num.intValue() : (i3 & 16777215) | 436207616);
                canvas.drawCircle(fA00, fA01, num != null ? (2.0f * fA02) + f8 : f2, paint4);
                Paint paint5 = this.A0b;
                paint5.setColor(i3);
                canvas.drawCircle(fA00, fA01, f8, paint5);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        csz.A0q(motionEvent, 0);
        return this.A0X || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        A02();
        for (C4328MKz c4328MKz : this.A0G) {
            C4329MLa c4329MLa = (C4329MLa) QJb.A13(this.A0H, c4328MKz.A00);
            if (c4329MLa != null) {
                RectF rectF = this.A0w;
                if (!rectF.isEmpty()) {
                    LithoView lithoView = c4328MKz.A01;
                    lithoView.setVisibility(0);
                    float fWidth = rectF.left + (((c4328MKz.A02.A01 - this.A0C) / this.A0D) * rectF.width());
                    float fA01 = A01(c4329MLa.A04, c4329MLa.A05, c4329MLa.A03, c4329MLa.A02, fWidth);
                    int measuredWidth = lithoView.getMeasuredWidth();
                    float fA02 = AbstractC1600L6t.A01(measuredWidth);
                    int iA01 = 20T.A01(fWidth - fA02);
                    int iA02 = 20T.A01(fA01 - fA02);
                    lithoView.layout(iA01, iA02, iA01 + measuredWidth, measuredWidth + iA02);
                }
            }
            c4328MKz.A01.setVisibility(4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Dhg.A02(EnumC4120MCp.DP24.sizeDp, AbstractC1602L6v.A02(this)), 1073741824);
        Iterator it = this.A0G.iterator();
        while (it.hasNext()) {
            ((C4328MKz) it.next()).A01.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int i2;
        int iA05 = 05s.A05(-1788698931);
        csz.A0q(motionEvent, 0);
        if (this.A0X && this.A0Y) {
            int actionMasked = motionEvent.getActionMasked();
            zOnTouchEvent = true;
            if (actionMasked == 0) {
                this.A02 = motionEvent.getX();
                this.A0P = motionEvent.getY();
                this.A0M = false;
                this.A0N = false;
                A04(this);
                Handler handler = getHandler();
                if (handler != null) {
                    handler.postDelayed(this.A0e, this.A0n);
                }
                i = 1045424270;
            } else if (actionMasked == 1) {
                A04(this);
                if (this.A0F != null) {
                    this.A0F = null;
                    AbstractC1602L6v.A1D(this, false);
                    invalidate();
                }
                this.A0M = false;
                this.A0N = false;
                i = -933749277;
            } else if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            i2 = -502424892;
                        }
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                        i = 289688899;
                    } else {
                        A04(this);
                        if (this.A0F != null) {
                            this.A0F = null;
                            invalidate();
                        }
                        AbstractC1602L6v.A1D(this, false);
                        this.A0M = false;
                        this.A0N = false;
                        i2 = -1955708269;
                    }
                    05s.A0B(i2, iA05);
                    return false;
                }
                A04(this);
                if (this.A0F != null) {
                    this.A0F = null;
                    AbstractC1602L6v.A1D(this, false);
                    invalidate();
                }
                this.A0M = false;
                this.A0N = false;
                i = 325177358;
            } else if (!this.A0M) {
                float fA00 = ANR.A00(motionEvent.getX(), this.A02);
                float fA01 = ANR.A00(motionEvent.getY(), this.A0P);
                float f = this.A0m;
                if (fA00 > f || fA01 > f) {
                    this.A0M = true;
                    this.A0N = fA00 >= fA01;
                    A04(this);
                    if (!this.A0N) {
                        AbstractC1602L6v.A1D(this, false);
                        i2 = -2117692179;
                        05s.A0B(i2, iA05);
                        return false;
                    }
                    this.A0F = Float.valueOf(motionEvent.getX());
                    this.A03 = motionEvent.getX();
                    AbstractC1602L6v.A1D(this, true);
                    performHapticFeedback(0);
                    invalidate();
                    i = -906570530;
                } else {
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                    i = 289688899;
                }
            } else if (this.A0N) {
                this.A0F = Float.valueOf(motionEvent.getX());
                if (ANR.A00(motionEvent.getX(), this.A03) >= this.A0O) {
                    long jNanoTime = System.nanoTime();
                    if (jNanoTime - this.A0S >= 50000000) {
                        this.A03 = motionEvent.getX();
                        this.A0S = jNanoTime;
                        performHapticFeedback(this.A0l);
                    }
                }
                invalidate();
                i = -743684257;
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
                i = 289688899;
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = -1108173807;
        }
        05s.A0B(i, iA05);
        return zOnTouchEvent;
    }
}
