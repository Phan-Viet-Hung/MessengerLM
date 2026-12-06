package X;

import android.content.Context;
import android.text.SpannableStringBuilder;

/* JADX INFO: renamed from: X.M4m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3922M4m extends N1W {
    public InterfaceC6707NSb A00;
    public C4713MaP A01;
    public C5309Mm7 A02;

    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        C3980M7d c3980M7d = (C3980M7d) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0f(c3980M7d);
        if (i < i2) {
            C3919M4j c3919M4j = new C3919M4j(this, c3980M7d);
            int i6 = super.A00;
            spannableStringBuilder.setSpan(c3919M4j, i, i2, i3);
            AbstractC1601L6u.A1G(spannableStringBuilder, i6, i, i2, i3);
        }
    }
}
