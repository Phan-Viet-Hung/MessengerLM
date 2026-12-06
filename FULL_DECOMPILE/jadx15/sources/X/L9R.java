package X;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.KeyListener;
import com.facebook.primitive.textinput.TextInputView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9R {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final ColorStateList A09;
    public final ColorStateList A0A;
    public final Rect A0B;
    public final Typeface A0C;
    public final Drawable A0D;
    public final Drawable A0E;
    public final Editable A0F;
    public final TextUtils.TruncateAt A0G;
    public final KeyListener A0H;
    public final L9S A0I;
    public final CharSequence A0J;
    public final boolean A0K;
    public final boolean A0L;

    public L9R(ColorStateList colorStateList, ColorStateList colorStateList2, Rect rect, Typeface typeface, Drawable drawable, Drawable drawable2, Editable editable, TextUtils.TruncateAt truncateAt, KeyListener keyListener, L9S l9s, CharSequence charSequence, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        this.A0F = editable;
        this.A03 = f;
        this.A0A = colorStateList;
        this.A0J = charSequence;
        this.A09 = colorStateList2;
        this.A05 = i;
        this.A04 = i2;
        this.A0B = rect;
        this.A0I = l9s;
        this.A01 = f2;
        this.A02 = f3;
        this.A0E = drawable;
        this.A0D = drawable2;
        this.A06 = i3;
        this.A07 = i4;
        this.A0H = keyListener;
        this.A0K = z;
        this.A08 = i5;
        this.A0C = typeface;
        this.A0G = truncateAt;
        this.A00 = f4;
        this.A0L = z2;
    }

    public static final L9R A00(TextInputView textInputView) {
        Drawable textCursorDrawable = Build.VERSION.SDK_INT >= 29 ? textInputView.getTextCursorDrawable() : null;
        float letterSpacing = textInputView.getLetterSpacing();
        boolean showSoftInputOnFocus = textInputView.getShowSoftInputOnFocus();
        int highlightColor = textInputView.getHighlightColor();
        Editable text = textInputView.getText();
        float textSize = textInputView.getTextSize();
        ColorStateList textColors = textInputView.getTextColors();
        CharSequence hint = textInputView.getHint();
        ColorStateList hintTextColors = textInputView.getHintTextColors();
        int gravity = textInputView.getGravity();
        Rect rect = new Rect(textInputView.getPaddingLeft(), textInputView.getPaddingTop(), textInputView.getPaddingRight(), textInputView.getPaddingBottom());
        L9S l9s = new L9S(textInputView.getShadowDx(), textInputView.getShadowDy(), textInputView.getShadowRadius(), textInputView.getShadowColor());
        float lineSpacingExtra = textInputView.getLineSpacingExtra();
        float lineSpacingMultiplier = textInputView.getLineSpacingMultiplier();
        Drawable background = textInputView.getBackground();
        int imeOptions = textInputView.getImeOptions();
        int inputType = textInputView.getInputType();
        return new L9R(textColors, hintTextColors, rect, textInputView.getTypeface(), textCursorDrawable, background, text, textInputView.getEllipsize(), textInputView.getKeyListener(), l9s, hint, textSize, lineSpacingExtra, lineSpacingMultiplier, letterSpacing, highlightColor, gravity, imeOptions, inputType, textInputView.getMaxLines(), textInputView.A00(), showSoftInputOnFocus);
    }
}
