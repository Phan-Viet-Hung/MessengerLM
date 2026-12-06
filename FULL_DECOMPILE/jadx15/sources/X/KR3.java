package X;

import android.content.DialogInterface;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR3 implements Q9h {
    public final /* synthetic */ 1PS A00;
    public final /* synthetic */ 65P A01;
    public final /* synthetic */ Ioh A02;
    public final /* synthetic */ Ivc A03;
    public final /* synthetic */ 5zU A04;

    public KR3(1PS r1, 65P r2, Ioh ioh, Ivc ivc, 5zU r5) {
        this.A03 = ivc;
        this.A01 = r2;
        this.A00 = r1;
        this.A02 = ioh;
        this.A04 = r5;
    }

    public final void onClick(View view) {
        Ivc ivc = this.A03;
        65P r6 = this.A01;
        1PS r0 = this.A00;
        Ioh ioh = this.A02;
        5zU r4 = this.A04;
        HvU hvUA05 = Fv7.A0p().A05(r0.A0B);
        hvUA05.A0C(2ZT.A0J(r6, ioh.A01, 2132031403));
        hvUA05.A0J(new K89(11, r4, ioh, ivc), 2ZT.A0I(r6, 2132031402));
        hvUA05.A0H((DialogInterface.OnClickListener) null, 2ZT.A0I(r6, 2132031401));
        hvUA05.A0E();
    }
}
