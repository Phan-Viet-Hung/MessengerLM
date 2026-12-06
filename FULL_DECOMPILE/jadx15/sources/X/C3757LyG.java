package X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3757LyG extends 1Nm {
    public static final Layout.Alignment A07 = Layout.Alignment.ALIGN_NORMAL;
    public static final 2QN A08 = 2QN.A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A08)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A08)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Layout.Alignment A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2QN A05;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A06;

    public C3757LyG() {
        super("FigTextComponent");
        this.A00 = Integer.MAX_VALUE;
        this.A01 = Integer.MIN_VALUE;
        this.A03 = A07;
        this.A05 = A08;
    }

    public static C2598LfV A04(1PS r4) {
        C3757LyG c3757LyG = new C3757LyG();
        C2598LfV c2598LfV = new C2598LfV(c3757LyG, r4, 0);
        c2598LfV.A03 = new String[]{"fbUserSession", "type"};
        BitSet bitSetA12 = Fv5.A12();
        c2598LfV.A02 = bitSetA12;
        c2598LfV.A00 = c3757LyG;
        c2598LfV.A01 = r4;
        bitSetA12.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2598LfV;
    }

    public 1Jx A0w(1PS r13) {
        int i;
        CharSequence charSequence = this.A06;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A00;
        2QN r7 = this.A05;
        Layout.Alignment alignment = this.A03;
        csz.A0q(r13, 0);
        AbstractC1602L6v.A1O(r7, 14, alignment);
        switch (i2) {
            case 130:
                i = 2132870087;
                break;
            case 136:
                i = 2132870098;
                break;
            case 183:
                i = 2132870056;
                break;
            case 192:
                i = 2132870053;
                break;
            case 200:
                i = 2132870063;
                break;
            case 205:
                i = 2132870069;
                break;
            default:
                throw 001.A0O("Invalid input text style.");
        }
        C3741Ly0 c3741Ly0 = new C3741Ly0();
        C2556Lef c2556Lef = new C2556Lef(c3741Ly0, r13, i);
        c2556Lef.A00 = c3741Ly0;
        c2556Lef.A01 = r13;
        c3741Ly0.A0P = charSequence;
        c3741Ly0.A0M = null;
        c3741Ly0.A0E = i3;
        c3741Ly0.A0B = i4;
        c3741Ly0.A0D = -1;
        c3741Ly0.A0A = -1;
        c3741Ly0.A0Q = false;
        c3741Ly0.A04 = 1.0f;
        c3741Ly0.A0O = r7;
        c3741Ly0.A0L = alignment;
        c2556Lef.A0B();
        C3741Ly0 c3741Ly1 = c2556Lef.A00;
        csz.A0a(c3741Ly1);
        return c3741Ly1;
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        Float fValueOf = Float.valueOf(-1.0f);
        FbUserSession fbUserSession = this.A04;
        Integer numA0u = AbstractC1600L6t.A0u();
        return new Object[]{0, false, null, false, null, fValueOf, fbUserSession, false, false, numA0u, Integer.valueOf(this.A00), numA0u, Integer.valueOf(this.A01), 7Bs.A0d(), this.A06, this.A03, null, 0, Integer.valueOf(this.A02), this.A05};
    }
}
