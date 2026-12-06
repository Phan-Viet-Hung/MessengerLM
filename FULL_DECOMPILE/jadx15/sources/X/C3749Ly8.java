package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.Ly8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3749Ly8 extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Typeface A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Typeface A02;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A04;

    public C3749Ly8() {
        super("FDSTextInputLabel");
    }

    public static final TextView A04(Context context, Typeface typeface, Typeface typeface2, TextView textView, CharSequence charSequence, int i, boolean z) {
        if (textView == null) {
            textView = new TextView(context);
        }
        if (charSequence != null) {
            textView.setText(charSequence);
            if (z) {
                typeface = typeface2;
            }
            textView.setTypeface(typeface);
            textView.setIncludeFontPadding(false);
            textView.setTextColor(i);
            textView.setTextSize((z ? ME6.A02 : ME6.A03).endValue);
            textView.setLineHeight(0AL.A02(context, 6jp.A02(4MF.A02((1PS) null), z ? MEL.META3 : MEL.BODY2)));
        }
        return textView;
    }

    public void A0q(1PS r11, 1OT r12, 1Oh r13, 1Nv r14, int i, int i2) {
        CharSequence charSequence = this.A03;
        int i3 = this.A00;
        Typeface typeface = this.A02;
        Typeface typeface2 = this.A01;
        boolean z = this.A04;
        csz.A0q(r11, 0);
        csz.A0h(r14);
        csz.A0k(typeface);
        csz.A0l(typeface2);
        TextView textViewA04 = A04(r11.A0B, typeface, typeface2, null, charSequence, i3, z);
        textViewA04.setTextSize(2, (z ? MEL.META3 : MEL.BODY2).A00(r11));
        textViewA04.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
        r14.A00 = textViewA04.getMeasuredHeight();
        r14.A01 = textViewA04.getMeasuredWidth();
    }

    public void A0s(1PS r13, 1Oh r14, Object obj) {
        C3775LyY c3775LyY = (C3775LyY) Fv5.A0J(r13);
        TextView textView = (TextView) obj;
        CharSequence charSequence = this.A03;
        int i = this.A00;
        Typeface typeface = this.A02;
        Typeface typeface2 = this.A01;
        boolean z = this.A04;
        Boolean bool = c3775LyY.A00;
        csz.A0o(textView);
        csz.A0h(typeface);
        csz.A0i(typeface2);
        A04(r13.A0B, typeface, typeface2, textView, charSequence, i, bool != null ? bool.booleanValue() : z);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (bool != null) {
            if (boolValueOf.equals(bool)) {
                return;
            }
            ME6 me6 = z ? ME6.A02 : ME6.A03;
            ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(me6.startValue, me6.endValue);
            valueAnimatorA08.setDuration(me6.duration);
            valueAnimatorA08.setInterpolator(me6.interpolator);
            0Hq.A00(valueAnimatorA08);
            if (z) {
                typeface = typeface2;
            }
            textView.setTypeface(typeface);
            L7F.A01(valueAnimatorA08, textView, 6);
        }
        if (r13.A01 != null) {
            r13.A0Q(AbstractC1602L6v.A0Y(boolValueOf), C3749Ly8.class);
        }
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3775LyY();
    }

    public void A14(1PS r2, 2vS r3) {
        ((C3775LyY) r3).A00 = null;
    }

    public boolean A15() {
        return true;
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3749Ly8 c3749Ly8 = (C3749Ly8) r5;
                Typeface typeface = this.A01;
                Typeface typeface2 = c3749Ly8.A01;
                if (typeface != null) {
                    if (typeface.equals(typeface2)) {
                    }
                } else if (typeface2 != null) {
                    return false;
                }
                if (1Ux.A02(this.A03, c3749Ly8.A03) && this.A04 == c3749Ly8.A04 && this.A00 == c3749Ly8.A00) {
                    Typeface typeface3 = this.A02;
                    Typeface typeface4 = c3749Ly8.A02;
                    if (typeface3 != null) {
                        if (!typeface3.equals(typeface4)) {
                            return false;
                        }
                    } else if (typeface4 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        return new TextView(context);
    }
}
