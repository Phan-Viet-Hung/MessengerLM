package X;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: X.Mjd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5201Mjd {
    public static final 19A A00 = Dhg.A0x("\\{\\{/?[^{}]*\\}\\}");

    public static final String A00(int i) {
        return (i < 0 || i >= 26) ? String.valueOf(i + 1) : String.valueOf((char) (i + 65));
    }

    public static final String A01(C4853Mck c4853Mck) {
        csz.A0n(c4853Mck);
        String strA05 = c4853Mck.A00;
        List list = c4853Mck.A01;
        ArrayList<C3984M7h> arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (obj instanceof C3984M7h) {
                arrayListA0z.add(obj);
            }
        }
        for (C3984M7h c3984M7h : arrayListA0z) {
            String str = c3984M7h.A00.A09;
            if (!QJX.A19(str)) {
                String str2 = c3984M7h.A01;
                csz.A0n(str2);
                String strQuote = Pattern.quote(str2);
                csz.A0a(strQuote);
                strA05 = new 19A(0SF.A15("\\{\\{", strQuote, "\\}\\}.*?\\{\\{/", strQuote, "\\}\\}"), 197.A02).A05(strA05, new NOJ(str, 25));
            }
        }
        String strA03 = A00.A03(strA05, "");
        if (C5285MlC.A02.A09(strA03)) {
            strA03 = C5285MlC.A01.A03(strA03, "$2");
        }
        return 4HW.A12(strA03.toString());
    }
}
