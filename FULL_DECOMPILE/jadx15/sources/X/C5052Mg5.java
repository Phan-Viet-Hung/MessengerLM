package X;

import android.content.Context;
import android.text.SpannableString;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mg5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5052Mg5 {
    public static final C5052Mg5 A00 = new C5052Mg5();

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    public final CharSequence A00(Context context, AlL alL, String str, String str2, int i) {
        int i2;
        if ("composer_disabled_bot".equals(str)) {
            SpannableString spannableStringA0I = AbstractC1600L6t.A0I(context.getString(2132025596));
            HqE.A0w(spannableStringA0I, i, 0);
            return spannableStringA0I;
        }
        if (alL != null) {
            switch (alL.ordinal()) {
                case TonePalette.NEUTRAL /* 1 */:
                    i2 = 2132025597;
                    if (str2 != null && str2.length() != 0) {
                        return str2;
                    }
                    return context.getString(i2);
                case 3:
                    i2 = 2132025598;
                    if (str2 != null) {
                        return str2;
                    }
                    return context.getString(i2);
                case 4:
                    i2 = 2132025601;
                    if (str2 != null) {
                        return str2;
                    }
                    return context.getString(i2);
                case 6:
                    i2 = 2132025599;
                    return context.getString(i2);
                case 8:
                    i2 = 2132025600;
                    return context.getString(i2);
                case 10:
                    i2 = 2132025602;
                    if (str2 != null) {
                        return str2;
                    }
                    return context.getString(i2);
                case 11:
                    i2 = 2132025603;
                    if (str2 != null) {
                        return str2;
                    }
                    return context.getString(i2);
            }
        }
        return "";
    }
}
