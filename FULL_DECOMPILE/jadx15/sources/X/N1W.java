package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class N1W implements NT5 {
    public final int A00;
    public final boolean A01;

    public N1W(int i, int i2) {
        this.A00 = AbstractC1600L6t.A0r().Aqe(MGU.A0D) ? i2 : i;
        this.A01 = AbstractC1600L6t.A0r().Aqe(MGU.A0C);
    }

    @Override // X.NT5
    public /* synthetic */ Object Diw(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, 5Bx r8, int i, int i2, int i3, int i4, int i5) {
        if (this instanceof C3921M4l) {
            C3921M4l c3921M4l = (C3921M4l) this;
            C3978M7b c3978M7b = (C3978M7b) abstractC4347MLs;
            String str = c3978M7b.A00;
            spannableStringBuilder.replace(i, i2, (CharSequence) str);
            int length = i + str.length();
            Object c3918M4i = new C3918M4i(c3921M4l, c3978M7b);
            int i6 = ((N1W) c3921M4l).A00;
            spannableStringBuilder.setSpan(c3918M4i, i, length, i3);
            AbstractC1601L6u.A1G(spannableStringBuilder, i6, i, length, i3);
        }
        return Unit.INSTANCE;
    }
}
