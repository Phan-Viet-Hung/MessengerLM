package X;

import android.R;
import android.content.Context;
import app.hushmessenger.extension.MaterialYouTheme;

/* JADX INFO: renamed from: X.MRq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4490MRq {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    public static int A00(Context context, String str) {
        1js r0;
        int i;
        if (str != null) {
            switch (str) {
                case "YELLOW":
                    i = 2132345278;
                    return MaterialYouTheme.getColor(context, i);
                case "ROBOTEXT_GREY":
                    i = 2132344997;
                    return MaterialYouTheme.getColor(context, i);
                case "RED":
                    i = 2132345248;
                    return MaterialYouTheme.getColor(context, i);
                case "BLUE":
                    r0 = 1js.A01;
                    break;
                case "WASH":
                    i = 2132345181;
                    return MaterialYouTheme.getColor(context, i);
                case "GREEN":
                    i = 2132345221;
                    return MaterialYouTheme.getColor(context, i);
                case "WHITE":
                    i = R.color.white;
                    return MaterialYouTheme.getColor(context, i);
                case "LIGHT_GREY":
                    i = 2132344881;
                    return MaterialYouTheme.getColor(context, i);
                case "DARK_GREY":
                    i = 2132344882;
                    return MaterialYouTheme.getColor(context, i);
                default:
                    if (str.equals("YELLOW")) {
                        i = 2132345278;
                        return MaterialYouTheme.getColor(context, i);
                    }
                    r0 = 1js.A1h;
                    break;
            }
        } else {
            r0 = 1js.A1h;
        }
        return Fv3.A01(context, r0);
    }
}
