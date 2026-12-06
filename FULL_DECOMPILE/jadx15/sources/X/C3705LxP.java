package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LxP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3705LxP extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A01;

    public C3705LxP() {
        super("DynamicDescriptorCloseButton");
    }

    public 1Jx A0w(1PS r18) {
        boolean zA1Q = 18m.A1Q(r18, this.A01);
        Drawable drawableAt8 = AbstractC1602L6v.A0S().At8(r18.A0B, ady.A76, EnumC4248MHx.SIZE_24, EnumC4250MHz.OUTLINE);
        1Rt r6 = 20Y.A0T(1Rt.A02, new 4bJ(r18.A0A(C3705LxP.class, "DynamicDescriptorCloseButton"), zA1Q));
        ArrayList arrayListA0z = 001.A0z();
        2KG r1 = AbstractC1601L6u.A0I(drawableAt8, r18);
        r1.A23(Fv5.A01(1js.A1e, r18));
        Fv7.A1H(r1, arrayListA0z);
        return new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r4, Object obj) {
        int i = r4.A01;
        if (i == -1351902487) {
            C3705LxP c3705LxP = r4.A00.A01;
            View view = ((1R7) obj).A00;
            View.OnClickListener onClickListener = c3705LxP.A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            7Bs.A1G(r4, obj);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
