package X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.N8j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6256N8j implements Runnable {
    public static final String __redex_internal_original_name = "BankItemViewHolder$2";
    public final /* synthetic */ LEX A00;

    public RunnableC6256N8j(LEX lex) {
        this.A00 = lex;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, com.facebook.payments.p2m.attachreceipt.ui.AttachReceiptCopyButtonView] */
    @Override // java.lang.Runnable
    public final void run() {
        LEX lex = this.A00;
        CallerContext callerContext = LEX.A09;
        LE2 le2 = lex.A02;
        LEX lex2 = le2.A02;
        if (lex2 != null) {
            csz.A0q(le2.A00, 0);
            ?? r1 = lex2.A04;
            r1.A0b(18l.A08((View) r1), false);
            lex2.A00.removeCallbacks(lex2.A08);
        }
        le2.A02 = null;
    }
}
