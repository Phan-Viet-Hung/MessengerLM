package X;

import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lgo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2678Lgo extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;

    public 1Jx render(2Gk r33) {
        csz.A0q(r33, 0);
        18w r17 = 18w.A00(166016);
        C5025Mfc c5025Mfc = (C5025Mfc) 190.A03(131387);
        XLX xlx = (XLX) 195.A02(131381);
        FbUserSession fbUserSession = this.A00;
        xlx.A00(fbUserSession, WtJ.A04, WtI.A02, new McomThreadIds(null, "", "", 0, "", null, ""), (ImmutableMap) null, "bae_open_buyer_value_prop_bottom_sheet");
        1PS r3 = r33.A0D;
        MigColorScheme migColorScheme = this.A01;
        C5809Mvt c5809Mvt = new C5809Mvt(xlx, this, 1);
        C5809Mvt c5809Mvt2 = new C5809Mvt(xlx, this, 2);
        csz.A0q(migColorScheme, 2);
        Resources resourcesA04 = r3.A04();
        String strA0i = 18l.A0i(resourcesA04, 2132025693);
        String strA0z = 4HW.A0z(resourcesA04, strA0i, "02-008-8820", 2132040175);
        csz.A0a(strA0z);
        int iA0V = QJX.A0V(strA0z, strA0i, 0, false);
        int iA0V2 = QJX.A0V(strA0z, "02-008-8820", 0, false);
        int iBUy = migColorScheme.BUy();
        SpannableString spannableStringA0I = AbstractC1600L6t.A0I(strA0z);
        19I.A0H(c5025Mfc.A01);
        Uri uri = C5025Mfc.A02;
        if (uri == null) {
            throw 18l.A0W();
        }
        M0O m0o = new M0O(c5809Mvt, iBUy, false);
        m0o.A01 = fbUserSession;
        m0o.A02 = 19h.A00(166016);
        m0o.A00 = uri;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableStringA0I.setSpan(m0o, iA0V, strA0i.length() + iA0V, 33);
        19I.A0H(c5025Mfc.A00);
        M0N m0n = new M0N(c5809Mvt2, iBUy, false);
        m0n.A00 = "+66-02-008-8820";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableStringA0I.setSpan(m0n, iA0V2, iA0V2 + 11, 33);
        02y[] r7 = Fv9.A1b();
        20X r11 = 1Rt.A02;
        2QH r10 = 2QH.A03;
        1Rt r12 = 2H1.A0N(r11, 1S9.A07(r10));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r19 = Fv9.A0Q(r11, r10);
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new GYB(fbUserSession, 1i4.A4b, migColorScheme, 2ZT.A0I(r33, 2132040172), 2ZT.A0I(r33, 2132040171)));
        arrayListA0z2.add(new GYB(fbUserSession, 1i4.A2S, migColorScheme, 2ZT.A0I(r33, 2132040174), 2ZT.A0I(r33, 2132040173)));
        arrayListA0z2.add(new GYB(fbUserSession, 1i4.A5A, migColorScheme, 2ZT.A0I(r33, 2132040176), spannableStringA0I));
        arrayListA0z.add(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        Object obj = r17.get();
        G0D g0dA04 = G0C.A04(r3);
        g0dA04.A24(2132027002);
        g0dA04.A26("");
        g0dA04.A25(migColorScheme);
        g0dA04.A01.A01 = new KR4(5, xlx, fbUserSession, obj, r33);
        arrayListA0z.add(g0dA04.A23());
        2IP r13 = new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        C3258LqA c3258LqA = new C3258LqA();
        c3258LqA.A01 = migColorScheme;
        c3258LqA.A00 = r13;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return Fv3.A0Y(c3258LqA, (02y[]) null, r7);
    }
}
