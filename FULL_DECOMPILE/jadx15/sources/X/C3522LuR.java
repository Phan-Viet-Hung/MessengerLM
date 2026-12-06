package X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3522LuR extends 1NX {
    public final 1S9 A00;
    public final 1S9 A01;
    public final Float A02;
    public final Float A03;
    public final float[] A04;
    public static final RectF A06 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public static final Rect A05 = new Rect(0, 0, 0, 0);

    public C3522LuR(1S9 r1, 1S9 r2, Float f, Float f2, float[] fArr) {
        csz.A0h(fArr);
        this.A01 = r1;
        this.A00 = r2;
        this.A03 = f;
        this.A02 = f2;
        this.A04 = fArr;
    }

    public 1Jx render(2Gk r30) {
        1Rt r8;
        1Rt r6;
        csz.A0q(r30, 0);
        r30.A09(2100905961, 0);
        try {
            7eu r4 = (7eu) 2Gp.A00(r30, C6562NMk.A04(r30, 30), new Object[0]);
            r30.A07();
            1S9 r0 = this.A01;
            if (r0 != null) {
                long j = r0.A00;
                r6 = 1Rt.A02;
                r8 = 2H1.A0E(r6, j);
            } else {
                r8 = 1Rt.A02;
                r6 = r8;
            }
            Float f = this.A03;
            1Rt r5 = f != null ? 2H1.A08(r6, f.floatValue()) : r6;
            1S9 r1 = this.A00;
            1Rt r2 = r1 != null ? 2H1.A09(r6, r1.A00) : r6;
            Float f2 = this.A02;
            1Rt r19 = AbstractC1601L6u.A0V(AbstractC1601L6u.A0V(r6, r8, r5), r2, f2 != null ? 2H1.A03(r6, f2.floatValue()) : r6);
            2JS r23 = 2JS.A04;
            2JR r24 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r9 = Fv5.A0Q(2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), ANR.A0i(), (Float) null), 100.0f);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(this.A04, A06, null));
            shapeDrawable.setPadding(A05);
            shapeDrawable.getPaint().setColor(AbstractC5346Mmq.A06(r30, MGY.A2v, null));
            2IP r10 = new 2IP(20Y.A09(20Y.A02(shapeDrawable, r9)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            csz.A0p(r4);
            1Rt r3 = Fv5.A0Q(r6, 100.0f);
            C3647LwT c3647LwT = new C3647LwT();
            c3647LwT.A00 = r10;
            c3647LwT.A02 = r4;
            c3647LwT.A01 = r3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3647LwT);
            return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, r23, r24, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r30.A07();
            throw th;
        }
    }
}
