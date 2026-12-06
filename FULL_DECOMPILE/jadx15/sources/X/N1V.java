package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1V implements NT5 {
    public int A00;
    public C5309Mm7 A01;

    @Override // X.NT5
    public /* bridge */ /* synthetic */ Object Diw(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, 5Bx r5, int i, int i2, int i3, int i4, int i5) {
        spannableStringBuilder.setSpan(new C1708LAy(this, (C3979M7c) abstractC4347MLs), i, i2, i3);
        AbstractC1601L6u.A1G(spannableStringBuilder, this.A00, i, i2, i3);
        return Unit.INSTANCE;
    }

    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        C3979M7c c3979M7c = (C3979M7c) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0f(c3979M7c);
        spannableStringBuilder.setSpan(new C1708LAy(this, c3979M7c), i, i2, i3);
        AbstractC1601L6u.A1G(spannableStringBuilder, this.A00, i, i2, i3);
    }
}
