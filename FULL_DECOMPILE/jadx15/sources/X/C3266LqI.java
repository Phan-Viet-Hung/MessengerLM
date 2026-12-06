package X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3266LqI extends 1NX {
    public int A00;
    public 8f6 A01;
    public static final RectF A03 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public static final Rect A02 = new Rect(0, 0, 0, 0);

    public 1Jx render(2Gk r42) {
        2JS r35 = Fv3.A0r(r42, 0);
        2JR r36 = 2JR.A03;
        20X r6 = 1Rt.A02;
        1Rt r8 = 20Y.A09(2QL.A0C(2QL.A06(Fv7.A0W(r6)), Fv8.A0o()));
        int iA06 = AbstractC5346Mmq.A06(r42, MGY.A29, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(this.A01.A04, A03, null));
        shapeDrawable.setPadding(A02);
        AbstractC1600L6t.A1M(shapeDrawable, iA06);
        1Rt r31 = 20Y.A02(shapeDrawable, r8);
        ArrayList arrayListA0z = 001.A0z();
        Float fA0i = ANR.A0i();
        1Rt r7 = 20Y.A09(2QL.A0Q(r6, (1S9) null, fA0i, fA0i, (Float) null));
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0o = Fv4.A0o(r42, this.A00, 2132029593);
        MGV mgv = MGV.A10;
        arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2f, mgv, GqK.A00, strA0o, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, r35, r36, (5tT) null, (String) null, arrayListA0z, false);
    }
}
