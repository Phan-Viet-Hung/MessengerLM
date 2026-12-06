package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3753LyC extends 1Nm {
    public static final Layout.Alignment A09 = Layout.Alignment.ALIGN_NORMAL;
    public static final TextUtils.TruncateAt A0A = TextUtils.TruncateAt.END;

    @Comparable(type = 0)
    @Prop(resType = iHq.A03)
    public float A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Layout.Alignment A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public TextUtils.TruncateAt A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2QF A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 20V A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MigColorScheme A07;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A08;

    public C3753LyC() {
        super("MigXmaText");
        this.A02 = A09;
        this.A03 = A0A;
        this.A01 = Integer.MAX_VALUE;
    }

    public static C2589LfM A04(1PS r3) {
        C3753LyC c3753LyC = new C3753LyC();
        C2589LfM c2589LfM = new C2589LfM(c3753LyC, r3, 0);
        c2589LfM.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA11 = Fv5.A11();
        c2589LfM.A02 = bitSetA11;
        c2589LfM.A01 = c3753LyC;
        c2589LfM.A00 = r3;
        bitSetA11.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2589LfM;
    }

    public 1Jx A0w(1PS r11) {
        CharSequence charSequence = this.A08;
        20V r8 = this.A06;
        2QF r7 = this.A05;
        MigColorScheme migColorScheme = this.A07;
        Layout.Alignment alignment = this.A02;
        int i = this.A01;
        float f = this.A00;
        TextUtils.TruncateAt truncateAt = this.A03;
        csz.A0q(r11, 0);
        csz.A0j(alignment);
        csz.A0d(truncateAt);
        2Qm r1 = 2Qk.A04(r11, 0);
        r1.A2L(alignment);
        r1.A2S(migColorScheme);
        r1.A2Z(false);
        r1.A2T(charSequence);
        r1.A2R(r8);
        r1.A2Q(r7);
        r1.A2J(i);
        r1.A2M(truncateAt);
        r1.A01.A00 = f;
        return ANR.A0V(r1);
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A07, this.A03, Float.valueOf(this.A00), this.A04, Integer.valueOf(this.A01), 001.A0L(), this.A08, this.A05, this.A06};
    }
}
