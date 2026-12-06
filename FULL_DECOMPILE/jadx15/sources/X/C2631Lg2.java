package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2631Lg2 extends 1NX {
    public N0P A00;

    public 1Jx render(2Gk r43) {
        Context contextA00;
        csz.A0q(r43, 0);
        r43.A09(-392356180, 0);
        try {
            C6567NMp c6567NMpA08 = C6567NMp.A08(18);
            Object[] objArr = 1OA.A00;
            2Vu r11 = Fv5.A0I(r43, c6567NMpA08, objArr);
            r43.A09(-392356179, 0);
            2Vu r3 = C6567NMp.A05(r43, objArr, 19);
            r43.A09(-392356178, 0);
            2Vu r17 = C6567NMp.A05(r43, objArr, 20);
            r43.A09(-392356177, 0);
            2Vu r10 = C6567NMp.A05(r43, objArr, 17);
            L7G l7gA03 = L7G.A03(r10, 140);
            L7G l7gA04 = L7G.A03(r10, 141);
            r43.A09(-392356176, 0);
            AbstractC4252MIb abstractC4252MIbA01 = AbstractC5188MiY.A01(r43, MAR.CARD);
            r43.A07();
            N0P n0p = this.A00;
            Boolean bool = n0p.A00;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            String str = n0p.A02;
            if (!zBooleanValue || (contextA00 = 1QE.A00(r43.A0D.A0B)) == null) {
                contextA00 = r43.A0D.A0B;
            }
            r43.A09(-392356175, 0);
            C5283MlA c5283MlA = (C5283MlA) L7G.A01(r43, this, new Object[0], 138);
            r43.A07();
            r43.A09(-392356174, 0);
            List listA13 = Fv7.A13(r43, C1664L9f.A03(c5283MlA, this, 123), new Object[0]);
            r43.A09(-392356173, 0);
            boolean zA1X = Fv8.A1X(r43, L7G.A03(listA13, 139), new Object[0]);
            r43.A09(-392356172, 0);
            ML1 ml1 = (ML1) C1664L9f.A01(r43, contextA00, r3, new Object[0], 121);
            r43.A07();
            r43.A09(-392356171, 0);
            Function0 function0A11 = Fv3.A11(r43, L7M.A00(contextA00, this, ml1, r3, 35));
            r43.A09(721860387, 0);
            Function0 function0A12 = Fv3.A11(r43, C1664L9f.A03(r3, ml1, 122));
            r43.A09(721860388, 0);
            Context context = contextA00;
            C5090Mgp c5090Mgp = (C5090Mgp) 2Gp.A00(r43, new C1633L8a(context, r43, r17, r11, r3, this, c5283MlA), new Object[0]);
            r43.A07();
            19I r7 = UoM.A00;
            r43.A09(721860389, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r43, new L7X(r43, 30), new Object[]{2132476026});
            r43.A09(721860390, 0);
            return (Fv8.A1W(r43, r11) || 4HX.A1X(r3)) ? AbstractC1600L6t.A0P() : Fv3.A0Y(new 2tA(2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), new NPL(contextA00, drawableA00, r17, r10, MRA.A00(r43, new NMX(context, r43, this, c5283MlA, c5090Mgp, l7gA04, l7gA03, zBooleanValue, zA1X)), abstractC4252MIbA01, this, c5283MlA, c5090Mgp, str, listA13, l7gA04, l7gA03, function0A11, function0A12, zBooleanValue, zA1X)), 4HW.A1b(C5283MlA.class, c5283MlA, 02y.A00(C5090Mgp.class, c5090Mgp)), (02y[]) null);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
