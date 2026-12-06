package X;

import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextPaint;
import java.util.List;

/* JADX INFO: renamed from: X.Mho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5149Mho {
    public int A00;
    public int A01;
    public MXI A02;
    public Runnable A03;
    public String A04;
    public String A05 = "";
    public String A06 = "";
    public final List A07 = 001.A0z();

    public static final DynamicLayout A00(TextPaint textPaint, CharSequence charSequence, float f, float f2, int i) {
        boolean zA1U = 18m.A1U(charSequence, textPaint);
        int i2 = Build.VERSION.SDK_INT;
        int i3 = i - (zA1U ? 1 : 0);
        if (i2 < 29) {
            return new DynamicLayout(charSequence, textPaint, i3, Layout.Alignment.ALIGN_CENTER, f2, f, zA1U);
        }
        DynamicLayout dynamicLayoutBuild = DynamicLayout.Builder.obtain(charSequence, textPaint, i3).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(f, f2).setBreakStrategy(zA1U ? 1 : 0).setIncludePad(zA1U).build();
        csz.A0p(dynamicLayoutBuild);
        return dynamicLayoutBuild;
    }

    public final int A01(int i) {
        if (i >= 0) {
            String str = this.A05;
            if (i < str.length()) {
                if (!Character.isWhitespace(str.codePointAt(i))) {
                    while (i != 0 && !Character.isWhitespace(this.A05.codePointAt(i - 1))) {
                        i--;
                        if (-1 < i) {
                        }
                    }
                }
                return i;
            }
        }
        return -1;
    }

    public void A02() {
        this.A05 = "";
        this.A06 = "";
        this.A01 = 0;
        this.A00 = 0;
        this.A04 = null;
        this.A03 = null;
        this.A07.clear();
    }

    public final void A03() {
        MXI mxi = this.A02;
        if (mxi != null) {
            mxi.A00.A02("");
        }
        A02();
    }
}
