package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LB1 extends ClickableSpan {
    public final int $t;
    public final Object A00;
    public final String A01;

    public LB1(String str, Object obj, int i) {
        this.$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        switch (this.$t) {
            case 0:
                String str = this.A01;
                if (!"browser-settings://".equals(str)) {
                    boolean zEquals = "accounts-center://".equals(str);
                    emx emxVar = (emx) this.A00;
                    C4359MMl c4359MMl = emxVar.A0N;
                    if (!zEquals) {
                        c4359MMl.A02(emxVar, str);
                    } else {
                        c4359MMl.A00(emxVar);
                    }
                } else {
                    emx emxVar2 = (emx) this.A00;
                    emxVar2.A0N.A01(emxVar2);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                ((Function1) this.A00).invoke(this.A01);
                break;
            case 3:
                Dhg.A1N(this.A01, ((C3335LrP) this.A00).A03, 0);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.$t) {
            case 0:
                csz.A0q(textPaint, 0);
                textPaint.setUnderlineText(false);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                super.updateDrawState(textPaint);
                break;
            case 3:
                csz.A0q(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
        }
    }
}
