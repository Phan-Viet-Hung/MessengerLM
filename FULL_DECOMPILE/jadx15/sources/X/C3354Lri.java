package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3354Lri extends 1NX {
    public final Function0 A00;
    public final Function0 A01;
    public final Fqo A02;
    public final 1Rt A03;
    public final CharSequence A04;

    public C3354Lri(Fqo fqo, 1Rt r2, CharSequence charSequence, Function0 function0, Function0 function1) {
        csz.A0o(r2);
        this.A02 = fqo;
        this.A03 = r2;
        this.A00 = function0;
        this.A01 = function1;
        this.A04 = charSequence;
    }

    public 1Jx render(2Gk r27) {
        csz.A0q(r27, 0);
        int iA06 = AbstractC5346Mmq.A06(r27, MGY.A3K, null);
        r27.A09(-347589334, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r27, new Fzc(iA06, 12), new Object[]{Integer.valueOf(iA06)});
            boolean z = this.A00 != null;
            GZk gZk = new GZk((ColorFilter) null, drawableA00, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, this.A02, (1Jx) null, this.A03, MC9.PROFILE_PIC, (CharSequence) null, (Object) null, "MetaAiRoundImageComponent", (Function1) null, 0, true, false, true, false, false);
            if (z) {
                return AbstractC1600L6t.A0c(gZk, Fv7.A0a(1Rt.A02, this.A04), new Y8J(0Rv.A01, 0Rv.A00, 0Rv.A0C), new Fvp(this, 129), new Fvp(this, 130));
            }
            return gZk;
        } catch (Throwable th) {
            r27.A07();
            throw th;
        }
    }
}
