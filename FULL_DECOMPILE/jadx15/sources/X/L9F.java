package X;

import android.content.Context;
import android.graphics.Typeface;
import app.hushmessenger.extension.Settings;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class L9F {
    @NeverInline
    public static Typeface A00(Context context, String str, int i) {
        Typeface typefaceCreate;
        csz.A0n(context);
        csz.A0o(str);
        62q r1 = (62q) 195.A02(98727);
        5KG r0 = 5KG.A00(str);
        if (r0 == null || (typefaceCreate = Typeface.create(r1.A03(r0), i)) == null) {
            typefaceCreate = Typeface.create(str, i);
            csz.A0a(typefaceCreate);
        }
        return Settings.customFontByName(typefaceCreate, str);
    }
}
