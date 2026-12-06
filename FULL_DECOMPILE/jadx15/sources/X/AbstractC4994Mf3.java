package X;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: X.Mf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4994Mf3 {
    public static final Set A00 = 18r.A0O(new String[]{"calendar.google.com", "calendar.app.google", "meet.google.com"});

    public static final boolean A00(String str) {
        String host;
        Uri uriA07 = 09E.A07(str);
        if (uriA07 != null) {
            String scheme = uriA07.getScheme();
            if ("https".equals(scheme != null ? 4HW.A15(scheme) : null) && (host = uriA07.getHost()) != null) {
                Locale locale = Locale.ROOT;
                String lowerCase = host.toLowerCase(locale);
                Set set = A00;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        String strA0n = 001.A0n(it);
                        if (lowerCase.equals(strA0n) || lowerCase.endsWith(0SF.A0b(".", strA0n))) {
                            return true;
                        }
                    }
                }
                if (lowerCase.equals("google.com") || lowerCase.equals("www.google.com")) {
                    String path = uriA07.getPath();
                    String lowerCase2 = path != null ? path.toLowerCase(locale) : null;
                    if ("/calendar".equals(lowerCase2) || (lowerCase2 != null && lowerCase2.startsWith("/calendar/"))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
