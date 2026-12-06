package X;

import android.graphics.Typeface;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.MRc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4477MRc {
    public static final 2JV A00(65P r26, 1Rt r27, MEG meg, String str, String str2) {
        ArrayList arrayListA0m = Dhh.A0m(str, 1);
        int iA00 = 2ZT.A00(r26, meg.foreground);
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        csz.A0a(typefaceCreate);
        20X r3 = 1Rt.A02;
        1Rt r20 = 2QL.A0Q(r3, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null);
        long jA0C = 2ZT.A0C(r26, 2132410416);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        5dD r18 = 1VA.A03;
        arrayListA0m.add(8hY.A02(typefaceCreate, truncateAt, r18, r26, r20, str, iA00, 1, -279986224, jA0C));
        int iA01 = 2ZT.A00(r26, meg.secondaryText);
        Typeface typeface = Typeface.DEFAULT;
        csz.A0b(typeface);
        arrayListA0m.add(8hY.A02(typeface, truncateAt, r18, r26, 2QL.A0Q(Fv6.A0V(r3, 2J6.A07()), (1S9) null, (Float) null, ANR.A0i(), (Float) null), str2, iA01, Integer.MAX_VALUE, -279986224, 2ZT.A0C(r26, 2132410416)));
        return new 2JV(r27, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0m, false);
    }
}
