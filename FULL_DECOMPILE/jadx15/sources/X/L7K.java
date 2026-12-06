package X;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7K implements 4Hf {
    public final /* synthetic */ 2Ks A00;
    public final /* synthetic */ L7J A01;

    public L7K(2Ks r1, L7J l7j) {
        this.A00 = r1;
        this.A01 = l7j;
    }

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0n(context);
        L7E l7e = new L7E(((2Gk) this.A00).A0D.A0E, this.A01.A04);
        View view = new View(context);
        view.setBackground(l7e);
        return view;
    }
}
