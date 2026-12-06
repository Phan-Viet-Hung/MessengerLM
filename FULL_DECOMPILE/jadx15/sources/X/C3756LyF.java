package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3756LyF extends 1Nm {
    public static final 1js A05 = 1js.A1R;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A02;
    public 5nA A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Boolean A04;

    public C3756LyF() {
        super("FigCheckBoxComponent");
        this.A01 = -10723742;
    }

    public static C2575Ley A04(1PS r3) {
        C3756LyF c3756LyF = new C3756LyF();
        C2575Ley c2575Ley = new C2575Ley(c3756LyF, r3, 0);
        c2575Ley.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA11 = Fv5.A11();
        c2575Ley.A02 = bitSetA11;
        c2575Ley.A00 = c3756LyF;
        c2575Ley.A01 = r3;
        bitSetA11.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2575Ley;
    }

    public 1Jx A0w(1PS r13) {
        FbUserSession fbUserSession = this.A02;
        Boolean bool = this.A04;
        int iA01 = this.A00;
        int i = this.A01;
        boolean zA1Q = 18m.A1Q(r13, fbUserSession);
        Resources resourcesA04 = r13.A04();
        Drawable drawable = resourcesA04.getDrawable(2132475922);
        Drawable drawable2 = resourcesA04.getDrawable(2132475921);
        int intrinsicHeight = drawable.getIntrinsicHeight();
        C2576Lez c2576LezA04 = C3758LyH.A04(r13);
        C3758LyH c3758LyH = c2576LezA04.A00;
        c3758LyH.A09 = fbUserSession;
        c2576LezA04.A02.set(0);
        c3758LyH.A06 = drawable;
        c3758LyH.A07 = drawable2;
        if (iA01 == 0) {
            iA01 = Fv5.A01(A05, r13);
        }
        C3758LyH c3758LyH2 = c2576LezA04.A00;
        c3758LyH2.A01 = iA01;
        c3758LyH2.A05 = i;
        c3758LyH2.A0B = bool;
        c3758LyH2.A02 = intrinsicHeight;
        C3756LyF c3756LyF = r13.A01;
        c3758LyH2.A0A = c3756LyF == null ? null : c3756LyF.A03;
        3DF.A05(c2576LezA04.A02, c2576LezA04.A03, zA1Q ? 1 : 0);
        c2576LezA04.A0B();
        C3758LyH c3758LyH3 = c2576LezA04.A00;
        csz.A0a(c3758LyH3);
        return c3758LyH3;
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        return new Object[]{this.A04, Integer.valueOf(this.A00), this.A02, 001.A0L(), Integer.valueOf(this.A01)};
    }
}
