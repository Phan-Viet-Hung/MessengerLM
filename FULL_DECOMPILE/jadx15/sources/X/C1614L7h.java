package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.L7h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1614L7h extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C1614L7h(Object obj, Object obj2, int i) {
        super(0);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                98C r1 = (98C) this.A01;
                Drawable drawable = r1.A02;
                if (drawable != null) {
                    return drawable;
                }
                int i = r1.A01;
                if (i == 0) {
                    return null;
                }
                Context contextA06 = Fv3.A06(this.A00);
                Drawable drawable2 = null;
                TypedArray typedArrayObtainStyledAttributes = contextA06.obtainStyledAttributes(null, BtR.A01, 0, i);
                csz.A0a(typedArrayObtainStyledAttributes);
                try {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        drawable2 = contextA06.getDrawable(resourceId);
                        break;
                    }
                    return drawable2;
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            case TonePalette.NEUTRAL /* 1 */:
                62i r3 = (62i) this.A00;
                WF7 wf7 = (WF7) this.A01;
                r3.A07(C6610NOh.A03(wf7, 127));
                wf7.A05(r3.A00());
                return Fv3.A0K(new VwM(r3, wf7, 23));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return Boolean.valueOf(((62p) this.A01).F8X((7Gy) this.A00));
            case 3:
            case 4:
            default:
                Ax4 ax4 = (Ax4) this.A01;
                return UOg.A00((FbUserSession) this.A00, (Uk2) 18k.A0n(ax4.A07), ax4.A0C);
            case 5:
                ((09m) this.A01).A1P();
                ((WVw) this.A00).A07.invoke();
                return Unit.INSTANCE;
            case 6:
                8g5 r0 = (8g5) this.A01;
                2Gk r4 = (2Gk) this.A00;
                float f = r0.A00;
                Typeface typeface = r0.A02;
                TextPaint textPaint = new TextPaint(1);
                textPaint.setTypeface(typeface);
                textPaint.setTextSize(Fv3.A00(r4, 2J6.A0b(f)));
                Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
                return Integer.valueOf(fontMetricsInt.descent - fontMetricsInt.ascent);
        }
    }
}
