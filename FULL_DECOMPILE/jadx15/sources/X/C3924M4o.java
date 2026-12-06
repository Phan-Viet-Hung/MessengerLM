package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.M4o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3924M4o extends N1W {
    public InterfaceC6707NSb A00;
    public C4713MaP A01;
    public fum A02;
    public Function3 A03;
    public C5309Mm7 A04;

    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        C3981M7e c3981M7e = (C3981M7e) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0f(c3981M7e);
        if (i < i2) {
            C3917M4h c3917M4h = new C3917M4h(this, c3981M7e);
            int i6 = super.A00;
            spannableStringBuilder.setSpan(c3917M4h, i, i2, i3);
            AbstractC1601L6u.A1G(spannableStringBuilder, i6, i, i2, i3);
        }
    }
}
