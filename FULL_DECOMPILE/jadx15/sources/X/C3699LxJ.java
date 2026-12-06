package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

/* JADX INFO: renamed from: X.LxJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3699LxJ extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A01;
    public 5nA A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A03;

    public C3699LxJ() {
        super("FigRadioButtonComponent");
        this.A00 = -10723742;
    }

    public 1Jx A0w(1PS r12) {
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A03;
        int i = this.A00;
        boolean zA1Q = 18m.A1Q(r12, fbUserSession);
        Resources resourcesA04 = r12.A04();
        Drawable drawable = resourcesA04.getDrawable(2132475924);
        Drawable drawable2 = resourcesA04.getDrawable(2132475923);
        int intrinsicHeight = drawable.getIntrinsicHeight();
        C2576Lez c2576LezA04 = C3758LyH.A04(r12);
        C3758LyH c3758LyH = c2576LezA04.A00;
        c3758LyH.A09 = fbUserSession;
        BitSet bitSet = c2576LezA04.A02;
        bitSet.set(0);
        c3758LyH.A06 = drawable;
        c3758LyH.A07 = drawable2;
        c3758LyH.A0B = Boolean.valueOf(z);
        c3758LyH.A05 = i;
        C3699LxJ c3699LxJ = r12.A01;
        c3758LyH.A0A = c3699LxJ == null ? null : c3699LxJ.A02;
        c3758LyH.A0C = zA1Q;
        c3758LyH.A02 = intrinsicHeight;
        c3758LyH.A08 = ImageView.ScaleType.CENTER;
        3DF.A05(bitSet, c2576LezA04.A03, zA1Q ? 1 : 0);
        c2576LezA04.A0B();
        C3758LyH c3758LyH2 = c2576LezA04.A00;
        csz.A0a(c3758LyH2);
        return c3758LyH2;
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A03), this.A01, 001.A0L(), Integer.valueOf(this.A00)};
    }
}
