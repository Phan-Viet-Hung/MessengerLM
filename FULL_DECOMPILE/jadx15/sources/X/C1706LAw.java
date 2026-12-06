package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.LAw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1706LAw extends ClickableSpan {
    public final int $t;
    public final Object A00;

    public C1706LAw(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        switch (this.$t) {
            case 0:
                ((Uut) this.A00).A05();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(view);
                ((08t) 19I.A0F(((LFY) this.A00).A0A)).A05().A0A(view.getContext(), 4HW.A0F(09E.A04(18j.A00(6))));
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C3085LnN c3085LnN = (C3085LnN) this.A00;
                c3085LnN.A06.invoke();
                4aA r5 = c3085LnN.A04;
                2bM r4 = 2bM.A0s;
                C2524Lds c2524Lds = c3085LnN.A05;
                4aA.A05(2lG.A0T, c2524Lds.A00, c2524Lds.A01, r4, r5, (Long) null, (Long) null, (Long) null, (Long) null);
                break;
            default:
                ViewModel viewModel = (ViewModel) this.A00;
                NIE.A07(viewModel, ViewModelKt.getViewModelScope(viewModel), 21);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(ANS.A0W(((LFY) this.A00).A08).C4J());
                textPaint.setUnderlineText(false);
                break;
            case 3:
                csz.A0q(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                long j = LDY.A0w;
                break;
        }
    }
}
