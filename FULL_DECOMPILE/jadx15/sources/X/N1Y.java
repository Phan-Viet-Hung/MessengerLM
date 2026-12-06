package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1Y implements NT5 {
    public int A00;
    public Context A01;
    public InterfaceC6707NSb A02;

    private final void A00(SpannableStringBuilder spannableStringBuilder, M7W m7w, int i, int i2, int i3) {
        Context context = this.A01;
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        int i4 = this.A00;
        csz.A0o(m7w);
        MAF maf = new MAF(null, null);
        maf.A01 = context;
        maf.A03 = m7w;
        maf.A02 = interfaceC6707NSb;
        maf.A00 = i4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableStringBuilder.setSpan(maf, i, i2, i3);
        AbstractC1601L6u.A1G(spannableStringBuilder, i4, i, i2, i3);
        spannableStringBuilder.setSpan(AbstractC1600L6t.A0J(1), i, i2, i3);
    }

    @Override // X.NT5
    public /* bridge */ /* synthetic */ Object Diw(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, 5Bx r10, int i, int i2, int i3, int i4, int i5) {
        A00(spannableStringBuilder, (M7W) abstractC4347MLs, i, i2, i3);
        return Unit.INSTANCE;
    }

    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        M7W m7w = (M7W) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0f(m7w);
        A00(spannableStringBuilder, m7w, i, i2, i3);
    }
}
