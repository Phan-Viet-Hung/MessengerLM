package X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZP {
    public final 0V3 A00 = 0Uz.A00(0Rv.A0C, C6566NMo.A07(137));

    public final void A00(Resources resources, Drawable drawable, Uri uri, Function1 function1) {
        csz.A0o(drawable);
        csz.A0f(uri);
        if (drawable instanceof AHY) {
            8fR r6 = 8fL.A03().A05(resources, 8f3.A03(uri, (java.util.Map) null));
            AHY ahy = (AHY) drawable;
            8fR r0 = ahy.Bws();
            if (r0 != null && !r0.equals(r6)) {
                ((Vkt) this.A00.getValue()).FSm(ahy);
            } else if (ahy.Bws() != null) {
                return;
            }
            ((Vkt) this.A00.getValue()).Aoh((Rect) null, (ContextChain) null, (ViZ) null, ahy, r6, new L8A(function1, 4), CallerContext.A0A("javaClass"));
        }
    }
}
