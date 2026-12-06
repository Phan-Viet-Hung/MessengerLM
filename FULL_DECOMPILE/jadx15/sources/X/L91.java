package X;

import android.text.TextUtils;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class L91 extends 1Nm {
    public static final TextUtils.TruncateAt A07 = TextUtils.TruncateAt.END;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public TextUtils.TruncateAt A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 5Dq A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 20V A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MigColorScheme A05;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A06;

    public L91() {
        super("MigConfigurableTitleBarTitle");
        this.A01 = A07;
        this.A00 = Integer.MAX_VALUE;
    }

    public 1Jx A0w(1PS r8) {
        MigColorScheme migColorScheme = this.A05;
        CharSequence charSequence = this.A06;
        20V r5 = this.A04;
        5Dq r2 = this.A03;
        TextUtils.TruncateAt truncateAt = this.A01;
        int i = this.A00;
        boolean zA1T = 18m.A1T(r8, migColorScheme);
        4HX.A1N(r5, r2, truncateAt);
        2Qm r3 = Fv3.A0h(r8, migColorScheme, zA1T ? 1 : 0);
        r3.A2W(zA1T);
        r3.A2J(i);
        r3.A2M(truncateAt);
        r3.A2T(charSequence);
        r3.A2R(r5);
        r3.A2Q(r2);
        r3.A1P(r8.A0B(L91.class, "MigConfigurableTitleBarTitle", 466811311));
        r3.A1m(charSequence);
        r3.A2Y(zA1T);
        r3.A2H(0.0f);
        r3.A2U(true);
        r3.A1z(true);
        if (04s.isZeroAlphaLoggingEnabled) {
            r3.A0B();
        }
        2Qk r0 = r3.A01;
        csz.A0a(r0);
        return r0;
    }

    public Object A11(5nA r6, Object obj) {
        int i = r6.A01;
        if (i == -1048037474) {
            7Bs.A1G(r6, obj);
            return null;
        }
        if (i == 466811311) {
            C5115MhF c5115MhF = (C5115MhF) obj;
            View view = c5115MhF.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c5115MhF.A02;
            0JY r0 = c5115MhF.A01;
            7Bs.A17(1, view, accessibilityNodeInfoCompat, r0);
            r0.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.A02.setFocusable(true);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A05, this.A01, this.A02, Integer.valueOf(this.A00), this.A06, this.A03, this.A04};
    }
}
