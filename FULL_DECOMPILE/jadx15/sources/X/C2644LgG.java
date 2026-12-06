package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LgG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2644LgG extends 1NX {
    public boolean A00;

    public 1Jx render(2Gk r38) {
        csz.A0q(r38, 0);
        long jA08 = AbstractC5346Mmq.A08(r38, MGW.A0X);
        20X r6 = 1Rt.A02;
        1Rt r26 = 2QL.A0Q(Fv5.A0W(r6, jA08), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        boolean z = this.A00;
        8vz r12 = AbstractC5346Mmq.A0G(r38, 7HS.A0w, null);
        MC9 mc9 = MC9.ICON;
        arrayListA0z.add(new GZk(AbstractC5346Mmq.A0A(r38, MGY.A2n), (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, r12, (1Jx) null, 20Y.A0D(2QL.A04(Fv4.A0S(r6, jA08)), z ? 180.0f : 0.0f), mc9, (CharSequence) null, (Object) null, "chevron", (Function1) null, 0, true, false, true, false, false));
        return new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
