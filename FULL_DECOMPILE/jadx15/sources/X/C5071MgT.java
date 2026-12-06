package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.util.Comparator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5071MgT {
    public static final Comparator A01 = NCI.A00;
    public final Context A00 = 0ZN.A00();

    public final void A00(Uri uri, CallerContext callerContext, MN6 mn6, 8YA r23, AbstractC1698LAo abstractC1698LAo, int i, int i2) {
        int i3 = i;
        csz.A0j(mn6);
        int i4 = mn6.A01;
        if (i4 < 0 || i4 > abstractC1698LAo.length()) {
            return;
        }
        2Qr r4 = AbstractC1602L6v.A0T();
        r4.A0M = 8vg.A01(r23, false);
        r4.A0K = 8vg.A00(r23);
        abstractC1698LAo.insert(i4, "\u200c ");
        Context context = this.A00;
        Fqo fqoA03 = 8f3.A03(uri, (java.util.Map) null);
        2Qp r14 = Fv3.A0I(r4);
        int i5 = mn6.A01 + mn6.A00;
        if (i3 == -1) {
            i3 = i2;
        }
        int i6 = -1;
        boolean z = false;
        if (i2 != -1) {
            i6 = i2;
            z = true;
        }
        if (i5 < abstractC1698LAo.length()) {
            Drawable drawable = (AHY) 8fL.A01().AcX("textspan");
            Drawable drawable2 = drawable;
            if (drawable2.getBounds().isEmpty()) {
                drawable2.setBounds(0, 0, i3, i6);
            }
            Resources resources = context.getResources();
            BqV bqV = new BqV(drawable2, 1);
            Drawable.Callback callback = abstractC1698LAo.A02;
            csz.A0q(resources, 0);
            csz.A0o(drawable);
            LBE lbe = new LBE();
            lbe.A00 = resources;
            lbe.A03 = drawable;
            lbe.A04 = bqV;
            lbe.A01 = callback;
            if (callback == null) {
                callback = lbe;
            }
            drawable2.setCallback(callback);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC1698LAo.A03.add(lbe);
            MR5.A00(null, new 8ue(new LG2(abstractC1698LAo, lbe, i6, z)), r14, fqoA03, lbe, callerContext, false);
            abstractC1698LAo.setSpan(lbe, i4, i5 + 1, 33);
        }
    }
}
