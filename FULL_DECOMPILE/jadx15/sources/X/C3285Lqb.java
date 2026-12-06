package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lqb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3285Lqb extends 1NX {
    public final Fqo A00;
    public final 1Rt A01;
    public final InterfaceC6692NRm A02;

    public C3285Lqb(Fqo fqo, 1Rt r2, InterfaceC6692NRm interfaceC6692NRm) {
        this.A00 = fqo;
        this.A01 = r2;
        this.A02 = interfaceC6692NRm;
    }

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        20X r15 = this.A01;
        20X r22 = r15;
        if (r15 == null) {
            r22 = 1Rt.A02;
        }
        ArrayList arrayListA0z = 001.A0z();
        Fqo fqo = this.A00;
        if (fqo != null) {
            arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, fqo, new C2346LaV(5, 4.0f, 335544320), r15, "ImagineEditLoadingComponent", 0, false, true, false, false));
        }
        arrayListA0z.add(new C3291Lqh(2QL.A0E(AbstractC1600L6t.A0S(), Fv8.A0o()), this.A02, false));
        return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
