package X;

import android.app.Dialog;
import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N05 implements InterfaceC6746NTp {
    public static final /* synthetic */ N05 A00 = new N05();

    public Dialog A00(Context context, C4746May c4746May, C4746May c4746May2, CharSequence charSequence, CharSequence charSequence2) {
        HvU hvUA05 = N04.A00.A05(context);
        if (charSequence != null) {
            hvUA05.A0O(charSequence);
        }
        if (charSequence2 != null) {
            hvUA05.A0C(charSequence2);
        }
        if (c4746May != null) {
            hvUA05.A0J(c4746May.A00, c4746May.A01);
        }
        if (c4746May2 != null) {
            hvUA05.A0H(c4746May2.A00, c4746May2.A01);
        }
        Vw9 vw9A0K = hvUA05.A0K();
        vw9A0K.setOnShowListener(new K8G(4, vw9A0K, c4746May2, c4746May));
        return vw9A0K;
    }
}
