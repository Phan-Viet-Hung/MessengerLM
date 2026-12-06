package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Mm9 {
    public FbUserSession A00;
    public TriState A01;
    public 0MK A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static final QuickPerformanceLogger A00(Mm9 mm9) {
        return AbstractC1602L6v.A0n(mm9.A02);
    }

    public static final void A01(Mm9 mm9) {
        TriState triState = mm9.A01;
        if (triState.isSet() && mm9.A05 && mm9.A06 && mm9.A09) {
            if ((!triState.asBoolean() || (mm9.A07 && mm9.A04)) && !mm9.A08) {
                mm9.A08 = true;
                A02(mm9, 0Rv.A00, 283779575);
            }
        }
    }

    public static final void A02(Mm9 mm9, Integer num, int i) {
        short s;
        QuickPerformanceLogger quickPerformanceLoggerA0n = AbstractC1602L6v.A0n(mm9.A02);
        switch (num.intValue()) {
            case 0:
                s = 2;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                s = 3;
                break;
            default:
                s = 4;
                break;
        }
        quickPerformanceLoggerA0n.markerEnd(i, s);
    }

    public static void A03(Mm9 mm9, String str) {
        csz.A0q(str, 0);
        mm9.A05 = false;
        mm9.A07 = false;
        mm9.A04 = false;
        mm9.A06 = false;
        mm9.A09 = false;
        mm9.A01 = TriState.UNSET;
        mm9.A08 = false;
        A00(mm9).markerStart(283779575, true);
        mm9.A08("single_bot_thread_source", str);
    }

    public static final void A04(Mm9 mm9, String str) {
        if (AbstractC1602L6v.A0n(mm9.A02).isMarkerOn(283782661, false)) {
            return;
        }
        AbstractC1602L6v.A0n(mm9.A02).markerStart(283782661, true);
        AbstractC1602L6v.A0n(mm9.A02).markerAnnotate(283782661, "tab_bar_source", str);
    }

    public final void A05() {
        if (this.A07) {
            return;
        }
        this.A07 = true;
        A07("thread_creation_succeeded");
        A01(this);
    }

    public final void A06(Integer num) {
        if ((num == 0Rv.A01 || num == 0Rv.A0C) && !this.A08) {
            this.A08 = true;
            A02(this, num, 283779575);
        }
    }

    public final void A07(String str) {
        AbstractC1602L6v.A0n(this.A02).markerPoint(283779575, str);
    }

    @NeverInline
    public final void A08(String str, String str2) {
        AbstractC1602L6v.A0n(this.A02).markerAnnotate(283779575, str, str2);
    }

    @NeverInline
    public final void A09(String str, String str2, boolean z, boolean z2) {
        A03(this, str);
        A08(css.A00(466), z2 ? "voice" : "text");
        A08("is_voice_enabled", String.valueOf(z));
        A08("bot_id", str2);
    }

    @NeverInline
    public final void A0A(String str, boolean z, String str2) {
        A03(this, str);
        A08("is_voice_enabled", String.valueOf(z));
        A08("activity_id", str2);
    }

    public final void A0B(boolean z) {
        if (this.A01.isSet()) {
            return;
        }
        TriState triStateA01 = TriState.A01(z);
        this.A01 = triStateA01;
        A08("is_newly_created_thread", String.valueOf(triStateA01.asBoolean()));
    }
}
