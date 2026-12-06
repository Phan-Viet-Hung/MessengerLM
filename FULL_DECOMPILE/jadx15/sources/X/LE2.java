package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.ui.AttachReceiptCopyButtonView;
import com.facebook.widget.text.BetterTextView;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE2 extends 3DA {
    public FbUserSession A00;
    public 19I A01;
    public LEX A02;
    public C5248MkY A03;
    public List A04;

    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, com.facebook.payments.p2m.attachreceipt.ui.AttachReceiptCopyButtonView] */
    public /* bridge */ /* synthetic */ void EQM(5p2 r6, int i) {
        LEX lex = (LEX) r6;
        csz.A0q(lex, 0);
        FbUserSession fbUserSession = this.A00;
        BankAccountDetail bankAccountDetail = (BankAccountDetail) this.A04.get(i);
        csz.A0q(fbUserSession, 0);
        csz.A0o(bankAccountDetail);
        lex.A03 = bankAccountDetail;
        BetterTextView betterTextView = lex.A07;
        if (betterTextView != null) {
            betterTextView.setText(bankAccountDetail.A04);
        }
        BetterTextView betterTextView2 = lex.A06;
        if (betterTextView2 != null) {
            betterTextView2.setText(bankAccountDetail.A01);
        }
        BetterTextView betterTextView3 = lex.A05;
        if (betterTextView3 != null) {
            betterTextView3.setText(bankAccountDetail.A00);
        }
        ImageView imageView = lex.A01;
        if (imageView != null) {
            try {
                SqZ.A02(09E.A04(bankAccountDetail.A03), imageView, LEX.A0A, LEX.A09);
            } catch (SecurityException e) {
                0sS.A0H(LEX.__redex_internal_original_name, "Cannot parse image uri", e);
            }
        }
        ?? r1 = lex.A04;
        r1.A0b(18l.A08((View) r1), false);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.facebook.payments.p2m.attachreceipt.ui.AttachReceiptCopyButtonView] */
    public /* bridge */ /* synthetic */ 5p2 EX2(ViewGroup viewGroup, int i) {
        csz.A0q(viewGroup, 0);
        View viewInflate = AbstractC1601L6u.A0F(viewGroup).inflate(2132803696, viewGroup, false);
        CallerContext callerContext = LEX.A09;
        csz.A0p(viewInflate);
        LEX lex = new LEX(viewInflate);
        lex.A00 = 001.A07();
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        BetterTextView betterTextViewRequireViewById = viewInflate.requireViewById(2131427805);
        lex.A07 = betterTextViewRequireViewById;
        BetterTextView betterTextViewRequireViewById2 = viewInflate.requireViewById(2131427804);
        lex.A06 = betterTextViewRequireViewById2;
        BetterTextView betterTextViewRequireViewById3 = viewInflate.requireViewById(2131427803);
        lex.A05 = betterTextViewRequireViewById3;
        lex.A01 = (ImageView) viewInflate.requireViewById(2131427802);
        ?? r1 = (AttachReceiptCopyButtonView) viewInflate.requireViewById(2131428619);
        lex.A04 = r1;
        lex.A02 = this;
        AbstractC1601L6u.A1L(betterTextViewRequireViewById, migColorSchemeA0H);
        betterTextViewRequireViewById2.setTextColor(migColorSchemeA0H.Cyd());
        betterTextViewRequireViewById3.setTextColor(migColorSchemeA0H.Cyd());
        ViewOnClickListenerC5443Mpy.A00(r1, lex, 27);
        lex.A08 = new RunnableC6256N8j(lex);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lex;
    }

    public int getItemCount() {
        return this.A04.size();
    }
}
