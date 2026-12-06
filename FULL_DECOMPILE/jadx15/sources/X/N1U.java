package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1U implements NT5 {
    public int A00;
    public C5309Mm7 A01;

    @Override // X.NT5
    public /* bridge */ /* synthetic */ Object Diw(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, 5Bx r6, int i, int i2, int i3, int i4, int i5) {
        C3977M7a c3977M7a = (C3977M7a) abstractC4347MLs;
        String str = c3977M7a.A02;
        spannableStringBuilder.replace(i, i2, (CharSequence) str);
        int length = str.length() + i;
        spannableStringBuilder.setSpan(new C1707LAx(this, c3977M7a), i, length, i3);
        AbstractC1601L6u.A1G(spannableStringBuilder, this.A00, i, length, i3);
        return Unit.INSTANCE;
    }

    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        C3977M7a c3977M7a = (C3977M7a) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0f(c3977M7a);
        String str = c3977M7a.A02;
        spannableStringBuilder.replace(i, i2, (CharSequence) str);
        int length = str.length() + i;
        spannableStringBuilder.setSpan(new C1707LAx(this, c3977M7a), i, length, i3);
        AbstractC1601L6u.A1G(spannableStringBuilder, this.A00, i, length, i3);
    }
}
