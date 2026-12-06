package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7C extends Vuw implements Function3 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7C(int i) {
        super(3);
        this.$t = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws 0S4 {
        int i;
        QKI qki;
        Function0 function0A03;
        Drawable background;
        String str;
        switch (this.$t) {
            case 0:
                ((Number) obj2).longValue();
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                TextView textView = (TextView) obj2;
                4Ya r12 = (4Ya) obj3;
                int iA00 = HqD.A00(obj, textView, r12);
                1V1 r4 = r12.A01;
                1Px r5 = r4.A03;
                textView.setText(r4.A05, TextView.BufferType.SPANNABLE);
                ColorStateList colorStateList = r5.A0X;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                } else {
                    int i2 = r5.A0B;
                    if (i2 != 0) {
                        textView.setTextColor(i2);
                    }
                }
                Typeface typeface = r5.A0Y;
                if (typeface == null) {
                    typeface = Typeface.DEFAULT;
                }
                textView.setTypeface(typeface, r5.A0W);
                int i3 = r5.A0V;
                if (i3 != -1) {
                    textView.setTextSize(0, i3);
                }
                if (r5.A04 == Float.MAX_VALUE) {
                    float f = r5.A05;
                    if (f != 1.0f || r5.A06 != 0.0f) {
                        textView.setLineSpacing(r5.A06, f);
                    }
                } else {
                    textView.setLineSpacing(0.0f, 1.0f);
                    textView.setLineHeight((int) r5.A04);
                }
                float f2 = r5.A03;
                if (f2 != 0.0f) {
                    textView.setLetterSpacing(f2);
                }
                int i4 = r5.A0M;
                if (i4 != Integer.MAX_VALUE) {
                    textView.setMaxLines(i4);
                }
                int i5 = r5.A0P;
                if (i5 != Integer.MIN_VALUE) {
                    textView.setMinLines(i5);
                }
                textView.setEllipsize(r5.A0Z);
                int iOrdinal = r5.A0b.ordinal();
                int i6 = 1;
                if (iOrdinal != iA00) {
                    i6 = 8388613;
                    if (iOrdinal != 1 && iOrdinal != 4) {
                        i6 = 8388611;
                    }
                }
                textView.setGravity(i6);
                int gravity = textView.getGravity();
                int iOrdinal2 = r5.A0d.ordinal();
                if (iOrdinal2 != 1) {
                    i = 80;
                    if (iOrdinal2 != iA00) {
                        i = 48;
                    }
                } else {
                    i = 16;
                }
                textView.setGravity(gravity | i);
                int i7 = r5.A0C;
                if (i7 != -1) {
                    textView.setBreakStrategy(i7);
                }
                textView.setHyphenationFrequency(r5.A0F);
                float f3 = r5.A0A;
                if (f3 > 0.0f) {
                    textView.setShadowLayer(f3, r5.A08, r5.A09, r5.A0U);
                }
                int i8 = r5.A0D;
                if (i8 != 0) {
                    textView.setHighlightColor(i8);
                }
                textView.setIncludeFontPadding(r5.A0k);
                String str2 = r5.A0h;
                if (str2 != null) {
                    textView.setContentDescription(str2);
                }
                textView.setTranslationX(r4.A00);
                textView.setTranslationY(r4.A01);
                return AbstractC1600L6t.A0a(new Vuq(textView, 4));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                qki = (QKI) obj;
                View view = (View) obj2;
                float fA02 = 18k.A02(obj3);
                csz.A0n(qki);
                csz.A0o(view);
                view.setAlpha(fA02);
                function0A03 = L7G.A03(view, 61);
                return qki.A00(function0A03);
            case 3:
                qki = (QKI) obj;
                View view2 = (View) obj2;
                float fA03 = 18k.A02(obj3);
                csz.A0n(qki);
                csz.A0o(view2);
                background = view2.getBackground();
                str = "null cannot be cast to non-null type com.facebook.xapp.messaging.media.progress.MediaProgressIndicatorDrawable";
                if (background != null) {
                    L7E l7e = (L7E) background;
                    if (l7e.A00() != fA03) {
                        l7e.A01(fA03);
                        l7e.invalidateSelf();
                    }
                    function0A03 = L7B.A06(166);
                    return qki.A00(function0A03);
                }
                csz.A0t(background, str);
                throw 0S4.createAndThrow();
            case 4:
                qki = (QKI) obj;
                View view3 = (View) obj2;
                boolean zA1V = 001.A1V(obj3);
                csz.A0n(qki);
                csz.A0o(view3);
                background = view3.getBackground();
                str = "null cannot be cast to non-null type com.facebook.xapp.messaging.media.progress.MediaProgressIndicatorDrawable";
                if (background != null) {
                    L7E l7e2 = (L7E) background;
                    if (l7e2.A01 != zA1V) {
                        l7e2.A02(zA1V);
                    }
                    function0A03 = L7G.A03(l7e2, 70);
                    return qki.A00(function0A03);
                }
                csz.A0t(background, str);
                throw 0S4.createAndThrow();
            case 5:
            case 6:
            case 8:
                return Unit.INSTANCE;
            case 7:
                Bitmap bitmap = (Bitmap) obj2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return Unit.INSTANCE;
            case 9:
                Context context = (Context) obj;
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) obj2;
                String str3 = (String) obj3;
                18m.A1A(context, interfaceC6707NSb, str3);
                return Boolean.valueOf(FoaLinkLauncher.A00.A00(context, interfaceC6707NSb, 0Rv.A0Y, 0Rv.A00, str3));
            case 10:
                HqD.A1O(obj2, obj3);
                return Unit.INSTANCE;
            case 11:
            case 12:
                return H1F.A00((Long) obj3, (String) obj, (String) obj2);
            case 13:
                View view4 = (View) obj;
                int iA01 = 001.A00(obj2);
                KeyEvent keyEvent = (KeyEvent) obj3;
                csz.A0n(view4);
                csz.A0f(keyEvent);
                boolean z = true;
                if (keyEvent.getAction() == 1 && 18m.A1Y(C3549Lus.A08, iA01)) {
                    view4.performClick();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }
}
