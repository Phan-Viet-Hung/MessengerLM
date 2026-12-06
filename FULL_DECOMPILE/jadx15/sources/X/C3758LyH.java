package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3758LyH extends 1Nm {
    public static final 1js A0D = 1js.A1R;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A04)
    public int A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ImageView.ScaleType A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A09;
    public 5nA A0A;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Boolean A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0C;

    public C3758LyH() {
        super("FigCompoundButtonComponent");
        this.A00 = 2132541958;
        this.A02 = 2132410389;
        this.A03 = 2132410415;
        this.A04 = 2132541958;
        this.A05 = -10723742;
    }

    public static C2576Lez A04(1PS r3) {
        C3758LyH c3758LyH = new C3758LyH();
        C2576Lez c2576Lez = new C2576Lez(c3758LyH, r3, 0);
        c2576Lez.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA11 = Fv5.A11();
        c2576Lez.A02 = bitSetA11;
        c2576Lez.A00 = c3758LyH;
        c2576Lez.A01 = r3;
        bitSetA11.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2576Lez;
    }

    public 1Jx A0w(1PS r21) {
        FbUserSession fbUserSession = this.A09;
        Drawable drawable = this.A06;
        Drawable drawable2 = this.A07;
        Boolean bool = this.A0B;
        int i = this.A00;
        int i2 = this.A04;
        int iA01 = this.A01;
        int i3 = this.A05;
        ImageView.ScaleType scaleType = this.A08;
        int dimensionPixelSize = this.A02;
        int i4 = this.A03;
        boolean z = this.A0C;
        boolean zA1S = 18m.A1S(r21, fbUserSession);
        if (dimensionPixelSize == 2132410377) {
            dimensionPixelSize = r21.A04().getDimensionPixelSize(dimensionPixelSize);
        }
        if (iA01 == 0) {
            iA01 = Fv5.A01(A0D, r21);
        }
        1js r0 = 1js.A0i;
        int iA02 = Fv5.A01(r0, r21);
        int iA03 = Fv5.A01(r0, r21);
        Drawable drawableA03 = 8sO.A03(r21, Integer.valueOf(i));
        Drawable drawableA04 = 8sO.A03(r21, Integer.valueOf(i2));
        1PW r15 = r21.A0E;
        int iA04 = r15.A03(4.0f);
        int iA00 = 2J6.A00(r15, 8sO.A01(r21, i4));
        C3758LyH c3758LyH = r21.A01;
        5nA r16 = c3758LyH == null ? null : c3758LyH.A0A;
        20X r2 = 1Rt.A02;
        C3182Low c3182Low = new C3182Low();
        c3182Low.A0C = fbUserSession;
        c3182Low.A08 = drawable;
        c3182Low.A0A = drawable2;
        c3182Low.A0F = bool;
        c3182Low.A01 = iA01;
        c3182Low.A00 = iA02;
        c3182Low.A06 = i3;
        c3182Low.A05 = iA03;
        c3182Low.A07 = drawableA03;
        c3182Low.A09 = drawableA04;
        c3182Low.A0B = scaleType;
        c3182Low.A03 = dimensionPixelSize;
        c3182Low.A04 = iA00;
        c3182Low.A02 = iA04;
        c3182Low.A0I = z;
        c3182Low.A0G = zA1S;
        c3182Low.A0H = false;
        c3182Low.A0D = r16;
        c3182Low.A0E = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3182Low;
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        return new Object[]{this.A0B, Integer.valueOf(this.A00), this.A06, Integer.valueOf(this.A01), null, this.A09, Integer.valueOf(this.A02), 001.A0L(), Boolean.valueOf(this.A0C), this.A08, Integer.valueOf(this.A03), Integer.valueOf(this.A04), this.A07, Integer.valueOf(this.A05), null};
    }
}
