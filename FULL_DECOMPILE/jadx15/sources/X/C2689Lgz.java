package X;

import app.hushmessenger.extension.TonePalette;
import java.util.Locale;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lgz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2689Lgz extends 1NX {
    public Integer A00;
    public String A01;

    public 1Jx render(2Gk r8) {
        int i;
        Locale locale = 18l.A09(Fv3.A0N(r8).A0B).getLocales().get(0);
        if (locale == null) {
            locale = Locale.ROOT;
        }
        r8.A09(-681953102, 0);
        try {
            String str = this.A01;
            String str2 = (String) C1664L9f.A01(r8, locale, this, new Object[]{str, locale}, 103);
            r8.A07();
            r8.A09(-681953101, 0);
            csz.A0q(str, 0);
            int iA00 = AbstractC4939Me9.A00(r8, AbstractC4594MVt.A01[MQV.A00(str.hashCode(), 8)]);
            if (str2.length() == 0) {
                return null;
            }
            Integer num = this.A00;
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    i = 24;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i = 32;
                    break;
                default:
                    i = 16;
                    break;
            }
            long jA04 = Fv3.A04(i);
            1S9 r2 = num == 0Rv.A00 ? Fv5.A0t() : null;
            MGR mgr = MGR.A0A;
            C2952LlE c2952LlE = new C2952LlE();
            c2952LlE.A04 = str2;
            c2952LlE.A00 = iA00;
            c2952LlE.A01 = jA04;
            c2952LlE.A02 = r2;
            c2952LlE.A03 = mgr;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2952LlE;
        } catch (Throwable th) {
            r8.A07();
            throw th;
        }
    }
}
