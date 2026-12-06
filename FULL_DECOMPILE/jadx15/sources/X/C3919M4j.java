package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M4j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3919M4j extends AbstractC1702LAs {
    public final C3980M7d A00;
    public final /* synthetic */ C3922M4m A01;

    public C3919M4j(C3922M4m c3922M4m, C3980M7d c3980M7d) {
        this.A01 = c3922M4m;
        super.A00 = ((N1W) c3922M4m).A01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3980M7d;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        csz.A0q(view, 0);
        FragmentActivity fragmentActivityA08 = 18l.A08(view);
        AoM aoMA00 = AoL.A00(0Rv.A0P);
        C3980M7d c3980M7d = this.A00;
        aoMA00.A09("place_id", c3980M7d.A04);
        C3922M4m c3922M4m = this.A01;
        C4713MaP c4713MaP = c3922M4m.A01;
        aoMA00.A05(c4713MaP);
        aoMA00.A03();
        C5309Mm7 c5309Mm7 = c3922M4m.A02;
        if (c5309Mm7 != null) {
            Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
            while (itA0i.hasNext() && !Fv9.A1X(Hq8.class, itA0i)) {
            }
        }
        AbstractC4995Mf4.A00(fragmentActivityA08, fragmentActivityA08 instanceof FragmentActivity ? fragmentActivityA08 : null, c3922M4m.A00, c4713MaP, new C4843Mca(null, null, null, null, null, null, null, c3980M7d.A04, c3980M7d.A03, null, c3980M7d.A02, null, null, null, c3980M7d.A00, null, null, null, 0, false), null, c5309Mm7);
    }
}
