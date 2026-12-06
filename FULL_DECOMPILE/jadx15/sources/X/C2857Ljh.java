package X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.feature.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ljh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2857Ljh extends 1NX {
    public int A00;
    public MYV A01;
    public MessengerExternalMediaResource A02;
    public InterfaceC6707NSb A03;

    public 1Jx render(2Gk r13) {
        csz.A0q(r13, 0);
        r13.A09(1974265808, 0);
        try {
            Function1 function1A02 = L8W.A02(r13, this, 51);
            r13.A09(1974265809, 0);
            ColorDrawable colorDrawable = (ColorDrawable) C1617L7k.A01(r13, this, new Object[]{Integer.valueOf(this.A00)}, 49);
            r13.A07();
            FbUserSession fbUserSession = this.A03;
            csz.A0q(fbUserSession, 0);
            return new GZJ((Drawable) null, (Drawable) null, colorDrawable, fbUserSession, (2Qt) null, (8f6) null, 20Y.A0T(1Rt.A02, function1A02), this.A02, 2ZT.A01(r13, 2132410627), -1, false);
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }
}
