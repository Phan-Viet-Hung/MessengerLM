package X;

import android.content.Context;
import android.net.Uri;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import java.util.Iterator;

/* JADX INFO: renamed from: X.Mjx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5219Mjx {
    public static final C5219Mjx A00 = new C5219Mjx();

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    public static final void A00(Context context, InterfaceC6707NSb interfaceC6707NSb, Integer num, String str) {
        boolean z;
        Integer num2;
        String string = str;
        18m.A1A(context, interfaceC6707NSb, str);
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        Integer numA00 = uriA04 != null ? ES6.A00(uriA04) : null;
        boolean z2 = false;
        if (numA00 != 0Rv.A0C || (!Dhi.A1N(uriA04) && !"http".equals(uriA04.getScheme()))) {
            z = false;
            if (numA00 == null) {
                String scheme = uriA04 != null ? uriA04.getScheme() : null;
                if (scheme != null && scheme.equalsIgnoreCase("whatsapp-smb")) {
                }
            }
            6wj r5 = FoaLinkLauncher.A00;
            if (z) {
                string = uriA04.buildUpon().appendQueryParameter("fb_response_card_source", "true").build().toString();
            }
            csz.A0p(string);
            if (z2) {
                num2 = 0Rv.A02;
            } else {
                num2 = 0Rv.A00;
            }
            r5.A00(context, interfaceC6707NSb, num, num2, string);
        }
        z = true;
        z2 = true;
        6wj r6 = FoaLinkLauncher.A00;
        if (z) {
            string = uriA04.buildUpon().appendQueryParameter("fb_response_card_source", "true").build().toString();
        }
        csz.A0p(string);
        if (z2) {
            num2 = 0Rv.A02;
        } else {
            num2 = 0Rv.A00;
        }
        r6.A00(context, interfaceC6707NSb, num, num2, string);
    }

    public final void A01(Context context, InterfaceC6707NSb interfaceC6707NSb, Integer num, String str, C5309Mm7 c5309Mm7) {
        18n.A1B(context, interfaceC6707NSb, str, c5309Mm7);
        Iterator itA0i = Fv9.A0i(InterfaceC7010Nbf.class, c5309Mm7);
        while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7010Nbf.class, itA0i)) {
        }
        A00(context, interfaceC6707NSb, num, str);
    }
}
