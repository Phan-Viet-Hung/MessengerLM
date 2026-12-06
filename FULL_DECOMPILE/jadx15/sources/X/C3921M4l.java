package X;

import android.content.Context;
import android.text.SpannableStringBuilder;

/* JADX INFO: renamed from: X.M4l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3921M4l extends N1W {
    public Context A00;
    public InterfaceC6707NSb A01;
    public C5309Mm7 A02;

    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        C3978M7b c3978M7b = (C3978M7b) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0f(c3978M7b);
        String str = c3978M7b.A00;
        spannableStringBuilder.replace(i, i2, (CharSequence) str);
        int length = i + str.length();
        Object c3918M4i = new C3918M4i(this, c3978M7b);
        int i6 = super.A00;
        spannableStringBuilder.setSpan(c3918M4i, i, length, i3);
        AbstractC1601L6u.A1G(spannableStringBuilder, i6, i, length, i3);
    }
}
