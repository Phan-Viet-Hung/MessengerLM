package X;

import android.net.Uri;
import android.text.Editable;
import android.text.style.ClickableSpan;
import android.util.Patterns;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.N0q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6068N0q implements 5uL {
    public final /* synthetic */ 2o3 A00;
    public final /* synthetic */ Set A01;
    public final /* synthetic */ Function3 A02;

    public C6068N0q(2o3 r1, Set set, Function3 function3) {
        this.A00 = r1;
        this.A02 = function3;
        this.A01 = set;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    public final List AeJ(C5038Mfp c5038Mfp) {
        String strGroup;
        String strGroup2;
        Uri uriA04;
        boolean z;
        String host;
        Uri uriA05;
        String host2;
        Object objInvoke;
        csz.A0q(c5038Mfp, 0);
        Pattern pattern = (Pattern) this.A00.A08.getValue();
        Editable editable = c5038Mfp.A02;
        int i = c5038Mfp.A01;
        int i2 = c5038Mfp.A00;
        Matcher matcherA15 = AbstractC1601L6u.A15(editable, pattern, i, i2);
        if (matcherA15.matches() && (strGroup = matcherA15.group(2)) != null && (strGroup2 = matcherA15.group(1)) != null) {
            String strA12 = 4HW.A12(strGroup2);
            if (QJX.A1K(strA12, "://", false)) {
                uriA04 = null;
                try {
                    uriA04 = 09E.A04(strA12);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null && (host = uriA04.getHost()) != null) {
                    uriA05 = null;
                    try {
                        uriA05 = 09E.A04(strGroup);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    if (uriA05 == null && (host2 = uriA05.getHost()) != null && uriA04.getUserInfo() == null && host.equalsIgnoreCase(host2)) {
                        z = true;
                    }
                }
                z = false;
            } else if (18m.A1N(strA12, Patterns.WEB_URL)) {
                strA12 = 0SF.A0b("https://", strA12);
                uriA04 = null;
                uriA04 = 09E.A04(strA12);
                if (uriA04 != null) {
                    uriA05 = null;
                    uriA05 = 09E.A04(strGroup);
                    if (uriA05 == null) {
                    }
                }
                z = false;
            } else {
                z = true;
            }
            if (z && (objInvoke = this.A02.invoke(strGroup, Integer.valueOf(matcherA15.start(2) + i), Integer.valueOf(matcherA15.end(2) + i))) != null) {
                Object[] spans = editable.getSpans(i, i2, ClickableSpan.class);
                csz.A0a(spans);
                for (Object obj : spans) {
                    editable.removeSpan(obj);
                }
                this.A01.add(Integer.valueOf(i));
                return Collections.singletonList(objInvoke);
            }
        }
        return QJa.A00;
    }
}
