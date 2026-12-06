package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class L90 extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 20V A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MigColorScheme A02;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A03;

    public L90() {
        super("MigTitleBarTitle");
    }

    public 1Jx A0x(1PS r10, int i, int i2) {
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A03;
        20V r3 = this.A01;
        MigColorScheme migColorScheme = this.A02;
        csz.A0n(r10);
        csz.A0g(fbUserSession);
        4HX.A1N(charSequence, r3, migColorScheme);
        L92 l92 = new L92(r10, new L91());
        l92.A24(fbUserSession);
        l92.A27(migColorScheme);
        L91 l91 = l92.A01;
        l91.A06 = charSequence;
        l92.A26(r3);
        5Dq r5 = 2QF.A0B;
        l92.A25(r5);
        l91.A00 = 1;
        l92.A1q("mig_title_bar_title");
        L91 l91A22 = l92.A22();
        1Nv r2 = new 1Nv();
        l91A22.measure(r10, View.MeasureSpec.makeMeasureSpec(0, 0), i2, r2);
        int i3 = r2.A01;
        34e.A06(r2, i, i2, i3, r2.A00);
        if (i3 <= r2.A01) {
            return l91A22;
        }
        20V r4 = 20V.A0C;
        L92 l93 = new L92(r10, new L91());
        l93.A24(fbUserSession);
        l93.A27(migColorScheme);
        L91 l94 = l93.A01;
        l94.A06 = charSequence;
        l93.A26(r4);
        l93.A25(r5);
        l94.A00 = 2;
        l93.A1q("mig_title_bar_title");
        return l93.A22();
    }

    public boolean canMeasure() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A03};
    }
}
