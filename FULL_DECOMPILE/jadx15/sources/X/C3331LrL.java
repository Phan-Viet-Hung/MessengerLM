package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Locale;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3331LrL extends 1NX {
    public static final 8f6 A04 = 8f6.A06;
    public EnumC4120MCp A00;
    public Integer A01;
    public String A02;
    public String A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r27) throws 0Up {
        20X r4;
        TlG tlG;
        MGR mgr;
        csz.A0q(r27, 0);
        EnumC4120MCp enumC4120MCp = this.A00;
        int i = enumC4120MCp.sizeDp;
        Locale locale = 18l.A09(r27.A0D.A0B).getLocales().get(0);
        if (locale == null) {
            locale = Locale.ROOT;
        }
        r27.A09(-1024372026, 0);
        try {
            String str = this.A03;
            Uri uriA04 = null;
            String str2 = (String) C1664L9f.A01(r27, locale, this, new Object[]{str, null, locale}, 101);
            r27.A07();
            r27.A09(-1024372025, 0);
            int iA00 = AbstractC4939Me9.A00(r27, MGS.A0E);
            if (str != null && !QJX.A19(str)) {
                try {
                    uriA04 = 09E.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    uriA04 = Uri.EMPTY;
                }
                r27.A09(-1024372024, 0);
                int iA01 = AbstractC4939Me9.A00(r27, MGS.A0H);
                r27.A09(-1024372023, 0);
                Drawable drawableA00 = AbstractC5189MiZ.A00(r27, new HiS(r27, i, iA01, 7), new Object[]{enumC4120MCp, Integer.valueOf(iA01)});
                Fqo fqoA03 = 8f3.A03(uriA04, (java.util.Map) null);
                8f6 r16 = A04;
                r4 = 1Rt.A02;
                tlG = new TlG((ColorFilter) null, (Drawable) null, drawableA00, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, r16, fqoA03, (5Tr) null, Fv7.A0X(r4, i), "ArenaAvatar", 0, false, true, false, true);
            } else if (str2.length() > 0) {
                r27.A09(-1024372022, 0);
                int iA02 = AbstractC4939Me9.A00(r27, AbstractC4594MVt.A01[0]);
                r4 = 1Rt.A02;
                1Rt r13 = 2Jv.A01(r4);
                ArrayList arrayListA0z = 001.A0z();
                long jA04 = Fv3.A04(i);
                if (i <= 24) {
                    mgr = MGR.A0A;
                } else if (i <= 36) {
                    mgr = MGR.A05;
                } else {
                    mgr = i <= 48 ? MGR.A03 : MGR.A0D;
                }
                C2952LlE c2952LlE = new C2952LlE();
                c2952LlE.A04 = str2;
                c2952LlE.A00 = iA02;
                c2952LlE.A01 = jA04;
                c2952LlE.A02 = null;
                c2952LlE.A03 = mgr;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2952LlE);
                tlG = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } else {
                int iIntValue = this.A01.intValue();
                if (iIntValue == 0) {
                    r4 = 1Rt.A02;
                    tlG = new 2IP(Fv7.A0X(r4, i), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                } else {
                    if (iIntValue != 1) {
                        throw 18k.A1A();
                    }
                    2JS r17 = 2JS.A04;
                    2JR r18 = 2JR.A03;
                    r4 = 1Rt.A02;
                    1Rt r14 = Fv7.A0X(r4, i);
                    ArrayList arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(new C3534Lud(r4, 1S9.A06(Fv3.A04(Math.min(i, 32))), MWB.A09, Integer.valueOf(iA00), 0Rv.A00, 24));
                    tlG = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r17, r18, (5tT) null, (String) null, arrayListA0z2, false);
                }
            }
            String str3 = this.A02;
            return str3 != null ? new 2IP(2Jv.A07(r4, str3), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(tlG), false) : tlG;
        } catch (Throwable th) {
            r27.A07();
            throw th;
        }
    }
}
