package X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.facebook.litho.LithoView;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1801LFt extends AbstractC1732LCb {
    public static final String __redex_internal_original_name = "WebsiteConnectionDialogFragment";
    public List A01 = 001.A10(0);
    public EH7 A00 = EH7.A04;

    public static final C1801LFt A03(EH7 eh7, List list) {
        csz.A0f(eh7);
        Bundle bundleA06 = 001.A06();
        C1801LFt c1801LFt = new C1801LFt();
        c1801LFt.A01 = list;
        c1801LFt.A00 = eh7;
        c1801LFt.setArguments(bundleA06);
        return c1801LFt;
    }

    public Dialog A1N(Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            return super.A1N(bundle);
        }
        LithoView lithoViewA0G = Fv5.A0G(context);
        EH7 eh7 = this.A00;
        csz.A0o(eh7);
        C3227Lpf c3227Lpf = new C3227Lpf();
        c3227Lpf.A00 = context;
        c3227Lpf.A01 = eh7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0G.A11(c3227Lpf);
        DialogC1679L9v dialogC1679L9vA1Q = A1Q(lithoViewA0G, Fv4.A0m(this, 2132017217), false);
        if (dialogC1679L9vA1Q == null) {
            return super.A1N(bundle);
        }
        Window window = dialogC1679L9vA1Q.getWindow();
        if (window != null) {
            0IT.A00(window, false);
        }
        08T.A00(lithoViewA0G, C5474MqT.A00);
        return dialogC1679L9vA1Q;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1310223478);
        Dialog dialogA1B = A1B();
        if (dialogA1B != null) {
            dialogA1B.setOnDismissListener(null);
        }
        Dialog dialogA1B2 = A1B();
        if (dialogA1B2 != null) {
            dialogA1B2.setOnCancelListener(null);
        }
        super.onDestroyView();
        05s.A08(-1895879238, iA02);
    }
}
