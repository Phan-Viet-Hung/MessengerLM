package X;

import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8K extends 1NX {
    public final MigColorScheme A00;
    public final int A01;
    public final FbUserSession A02;
    public final MontageAttributionData A03;

    @NeverInline
    public L8K(FbUserSession fbUserSession, MontageAttributionData montageAttributionData, MigColorScheme migColorScheme, int i) {
        csz.A0g(migColorScheme);
        this.A01 = i;
        this.A03 = montageAttributionData;
        this.A02 = fbUserSession;
        this.A00 = migColorScheme;
    }

    public static final 2IP A03(int i) {
        1G5 r4 = 7Br.A1D();
        C2349LaY c2349LaY = new C2349LaY(r4, 1);
        1Rt r5 = 2QR.A01(20Y.A0C(Fv4.A0S(1Rt.A02, 2J6.A0G()), i / 255.0f), C6614NOl.A03(r4, 158));
        ArrayList arrayListA0z = 001.A0z();
        C2623Lfu c2623Lfu = new C2623Lfu();
        c2623Lfu.A00 = c2349LaY;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2623Lfu);
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r20) {
        1Rt r9;
        ArrayList arrayListA0z;
        1S9 r10;
        csz.A0q(r20, 0);
        190.A03(148050);
        int iAlpha = Color.alpha(this.A01);
        5yS r5 = 1B2.A06();
        MontageAttributionData montageAttributionData = this.A03;
        csz.A0q(montageAttributionData, 0);
        if ("assets_DO_NOT_HARDCODE/facebook_icons/reshare_filled_12_fds-white".equals(Nkj.A00(montageAttributionData))) {
            long jA0G = 2J6.A0G();
            20X r7 = 1Rt.A02;
            r9 = 20Y.A0C(Fv4.A0S(r7, jA0G), iAlpha / 255.0f);
            arrayListA0z = 001.A0z();
            r10 = null;
            arrayListA0z.add(Fv5.A0g(1i4.A5q, 1zw.A07, 2H1.A0N(r7, Fv5.A0q()), 2HT.A04, this.A00));
        } else {
            if ("assets_DO_NOT_HARDCODE/facebook_icons/smart-glasses_filled_12_fds-white".equals(Nkj.A00(montageAttributionData)) && 18k.A1Y(r5, 72341474196333375L)) {
                return A03(iAlpha);
            }
            r9 = 1Rt.A02;
            arrayListA0z = 001.A0z();
            r10 = null;
        }
        return new 2IP(r9, r10, r10, r10, r10, r10, r10, r10, arrayListA0z, false);
    }
}
