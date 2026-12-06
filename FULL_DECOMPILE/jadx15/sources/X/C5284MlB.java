package X;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteTypeEnum;

/* JADX INFO: renamed from: X.MlB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5284MlB {
    public static final C5284MlB A00 = new C5284MlB();

    public static final int A00(Context context) {
        csz.A0n(context);
        return 2Q3.A05(context) ? 28 : 16;
    }

    public static final StaticLayout A01(NoteTypeEnum noteTypeEnum, String str, float f) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(16.0f * f);
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, (int) (((NoteTypeEnum.A01(noteTypeEnum) ? 220 : 160) - 28) * f)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(22.0f, 0.0f).setIncludePad(true).build();
        csz.A0p(staticLayoutBuild);
        return staticLayoutBuild;
    }

    public final float A02(FbUserSession fbUserSession, NoteTypeEnum noteTypeEnum, String str, float f) {
        csz.A0n(fbUserSession);
        if (str == null || str.length() == 0 || noteTypeEnum == null || NoteTypeEnum.A01(noteTypeEnum)) {
            return 14.0f;
        }
        StaticLayout staticLayoutA01 = A01(noteTypeEnum, str, f);
        boolean zA00 = 4ar.A00(str);
        if (staticLayoutA01.getLineCount() == 1 && zA00) {
            return 20.0f;
        }
        return staticLayoutA01.getLineCount() == 1 ? 16.0f : 14.0f;
    }
}
