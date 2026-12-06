package X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lpb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3223Lpb extends 1NX {
    public 8f6 A00;
    public static final RectF A02 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public static final Rect A01 = new Rect(0, 0, 0, 0);

    public 1Jx render(2Gk r47) {
        2JS r40 = Fv3.A0r(r47, 0);
        2JR r41 = 2JR.A03;
        20X r6 = 1Rt.A02;
        1Rt r7 = 20Y.A09(2QL.A0C(2QL.A06(Fv7.A0W(r6)), Fv8.A0o()));
        int iA06 = AbstractC5346Mmq.A06(r47, MGY.A1r, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(this.A00.A04, A02, null));
        shapeDrawable.setPadding(A01);
        AbstractC1600L6t.A1M(shapeDrawable, iA06);
        1Rt r36 = 20Y.A02(shapeDrawable, r7);
        ArrayList arrayListA0z = 001.A0z();
        Float fA0i = ANR.A0i();
        1Rt r26 = 20Y.A09(2QL.A0Q(r6, (1S9) null, fA0i, fA0i, (Float) null));
        ArrayList arrayListA0z2 = 001.A0z();
        8vz r12 = AbstractC5346Mmq.A0G(r47, 7HS.A0e, null);
        MC9 mc9 = MC9.ICON;
        arrayListA0z2.add(new GZk(AbstractC5346Mmq.A0A(r47, MGY.A1s), (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, r12, (1Jx) null, Fv4.A0S(r6, 2J6.A0K()), mc9, (CharSequence) null, (Object) null, "MetaAIMediaGridFailedStateComponent", (Function1) null, 0, true, false, true, false, false));
        arrayListA0z.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, r40, r41, (5tT) null, (String) null, arrayListA0z, false);
    }
}
