package X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Me6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4936Me6 {
    public static final Uri A00(String str) {
        Uri uri = Uri.parse(Dhg.A0x("%(?![0-9A-Fa-f]{1,2})").A03(Dhg.A0x("%5B[^%5D]*%5D").A05(3C9.A0H(str, "+", " "), new Vun(46)), "%25"));
        csz.A0a(uri);
        return uri;
    }

    public static final List A01(Uri uri) {
        if (uri != null) {
            Uri uriA00 = A00(18k.A0w(uri));
            List<String> queryParameters = uriA00.getQueryParameters("source_titles");
            List<String> queryParameters2 = uriA00.getQueryParameters("source_sub_titles");
            List<String> queryParameters3 = uriA00.getQueryParameters("source_urls");
            if (queryParameters.size() == queryParameters2.size() && queryParameters2.size() == queryParameters3.size() && !queryParameters.isEmpty()) {
                ArrayList arrayListA0z = 001.A0z();
                int size = queryParameters.size();
                for (int i = 0; i < size; i++) {
                    String str = queryParameters.get(i);
                    csz.A0a(str);
                    String strA0y = 18k.A0y(queryParameters2, i);
                    String str2 = queryParameters3.get(i);
                    csz.A0a(str2);
                    arrayListA0z.add(new AISearchSource(str, strA0y, str2, (String) null, (String) null));
                }
                return arrayListA0z;
            }
        }
        return QJa.A00;
    }
}
