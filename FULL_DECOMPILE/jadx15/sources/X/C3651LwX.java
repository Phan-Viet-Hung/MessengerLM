package X;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3651LwX extends 579 {
    public int A00;
    public SpannableString A01;
    public View.OnClickListener A02;
    public 1Rt A03;

    public 2L5 A08(2Ks r6) {
        Context context = Fv3.A0N(r6).A0B;
        SpannableString spannableString = this.A01;
        int i = this.A00;
        csz.A0q(context, 0);
        csz.A0o(spannableString);
        C5944My5 c5944My5 = new C5944My5();
        c5944My5.A01 = context;
        c5944My5.A02 = spannableString;
        c5944My5.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC1600L6t.A0Q(this.A03, c5944My5, AbstractC1602L6v.A0o(r6, AbstractC1603L6w.A0a(C5869Mws.A00, false), C6614NOl.A03(this, 123)));
    }
}
