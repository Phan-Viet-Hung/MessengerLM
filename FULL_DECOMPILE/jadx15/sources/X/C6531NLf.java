package X;

import android.graphics.Typeface;
import android.util.DisplayMetrics;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6531NLf extends Vuw implements Function0 {
    public final /* synthetic */ DisplayMetrics $displayMetrics;
    public final /* synthetic */ int $hintWidth;
    public final /* synthetic */ 2Vu $inViewHintWidthState;
    public final /* synthetic */ 2Vu $inViewTextWidthState;
    public final /* synthetic */ String $inputText;
    public final /* synthetic */ boolean $isTextInputMode;
    public final /* synthetic */ C4319MKq $readOnlyTextMeasurement;
    public final /* synthetic */ Typeface $texInputTypeface;
    public final /* synthetic */ C3617Lvy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6531NLf(Typeface typeface, DisplayMetrics displayMetrics, 2Vu r4, 2Vu r5, C4319MKq c4319MKq, C3617Lvy c3617Lvy, String str, int i, boolean z) {
        super(0);
        this.$displayMetrics = displayMetrics;
        this.$isTextInputMode = z;
        this.$inputText = str;
        this.$inViewHintWidthState = r4;
        this.$hintWidth = i;
        this.$inViewTextWidthState = r5;
        this.this$0 = c3617Lvy;
        this.$texInputTypeface = typeface;
        this.$readOnlyTextMeasurement = c4319MKq;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int iMax;
        int iA04;
        float f = this.$displayMetrics.density;
        int i = (int) (168.0f * f);
        if (this.$isTextInputMode) {
            int i2 = (int) (80.0f * f);
            if (this.$inputText.length() == 0) {
                iA04 = Fv7.A04(this.$inViewHintWidthState) > 0 ? Fv7.A04(this.$inViewHintWidthState) : this.$hintWidth;
            } else if (Fv7.A04(this.$inViewTextWidthState) > 0) {
                DisplayMetrics displayMetrics = this.$displayMetrics;
                int iMax2 = (int) (16.0f * displayMetrics.density);
                int iA05 = AbstractC1600L6t.A05(displayMetrics.scaledDensity * 21.0f);
                if (18m.A1b(this.this$0.A06)) {
                    iMax2 = Math.max(iMax2, iA05);
                }
                iA04 = Fv7.A04(this.$inViewTextWidthState) + iMax2;
            } else {
                String str = this.$inputText;
                Typeface typeface = this.$texInputTypeface;
                csz.A0p(typeface);
                DisplayMetrics displayMetrics2 = this.$displayMetrics;
                float f2 = displayMetrics2.density;
                float f3 = displayMetrics2.scaledDensity;
                csz.A0n(str);
                iMax = Math.max(MS3.A00(typeface, str, f2, f3, 14.0f, 80, 16).A02, i2);
            }
            iMax = 1Zw.A04(iA04, i2, i);
        } else {
            C4319MKq c4319MKq = this.$readOnlyTextMeasurement;
            iMax = c4319MKq != null ? c4319MKq.A02 : 0;
        }
        return Integer.valueOf(iMax);
    }
}
