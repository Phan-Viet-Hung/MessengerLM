package X;

import android.view.View;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M4h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3917M4h extends AbstractC1702LAs {
    public final C3981M7e A00;
    public final /* synthetic */ C3924M4o A01;

    public C3917M4h(C3924M4o c3924M4o, C3981M7e c3981M7e) {
        this.A01 = c3924M4o;
        super.A00 = ((N1W) c3924M4o).A01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3981M7e;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        csz.A0n(view);
        C3924M4o c3924M4o = this.A01;
        fum fumVar = c3924M4o.A02;
        C3981M7e c3981M7e = this.A00;
        fumVar.invoke(c3981M7e, c3924M4o.A01);
        C5309Mm7 c5309Mm7 = c3924M4o.A04;
        if (c5309Mm7 != null) {
            Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
            while (itA0i.hasNext() && !Fv9.A1X(Hq8.class, itA0i)) {
            }
        }
        String str = c3981M7e.A02;
        if (str != null) {
            c3924M4o.A03.invoke(18l.A08(view), c3924M4o.A00, str);
        }
    }
}
