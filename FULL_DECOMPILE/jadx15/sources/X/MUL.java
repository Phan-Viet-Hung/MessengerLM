package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUL {
    public static final boolean A00(String str, String str2) {
        if (str != null) {
            Locale locale = Locale.ROOT;
            String upperCase = str.toUpperCase(locale);
            List listA0D = 39F.A0D(str2, ",", 0);
            if (!(listA0D instanceof Collection) || !listA0D.isEmpty()) {
                Iterator it = listA0D.iterator();
                while (it.hasNext()) {
                    if (39F.A0B(it).toUpperCase(locale).equals(upperCase)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
