package X;

import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.messaging.gadget.data.model.PetAction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lkl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2923Lkl extends 1NX {
    public 1Rt A00;
    public C2452LcJ A01;
    public MigColorScheme A02;
    public String A03;
    public Function0 A04;

    /* JADX WARN: Code duplicated, block: B:43:0x025e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0262  */
    public 1Jx render(2Gk r65) {
        Integer num;
        2HT r4;
        csz.A0q(r65, 0);
        20X r2 = this.A00;
        if (r2 == null) {
            r2 = 1Rt.A02;
        }
        C2452LcJ c2452LcJ = this.A01;
        boolean z = c2452LcJ.A03;
        1Rt r5 = Fv3.A0U(20Y.A0C(r2, z ? 1.0f : 0.4f));
        C2452LcJ c2452LcJ2 = this.A01;
        String strA0J = 2ZT.A0J(r65, this.A03, RqO.A01(c2452LcJ2.A01));
        Integer num2 = c2452LcJ2.A02;
        if (num2 != null) {
            strA0J = Fv5.A0y(r65, strA0J, 2ZT.A0I(r65, num2.intValue()), 2132024106);
        }
        1Rt r15 = 2Jv.A07(r5, strA0J);
        if (z) {
            r15 = C6614NOl.A00(r15, this, 103);
        }
        2JS r58 = 2JS.A0C;
        ArrayList arrayListA0z = 001.A0z();
        C2452LcJ c2452LcJ3 = this.A01;
        int i = c2452LcJ3.A00;
        if (i < 0) {
            num = 0Rv.A00;
        } else if (i > 100) {
            num = 0Rv.A0C;
        } else if (i < 25) {
            num = 0Rv.A00;
        } else if (i <= 60) {
            num = 0Rv.A01;
        } else {
            num = 0Rv.A0C;
        }
        MigColorScheme migColorScheme = this.A02;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            r4 = iIntValue != 1 ? 2HT.A09 : 2HT.A0E;
        } else {
            r4 = 2HT.A0C;
        }
        int iFZ9 = migColorScheme.FZ9(r4);
        2JS r14 = 2JS.A04;
        2JR r46 = 2JR.A03;
        20X r6 = 1Rt.A02;
        1Rt r11 = 2QL.A0R(Fv8.A0S(r6, 72), r14);
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        float f = i / 100.0f;
        int iFZ10 = migColorScheme.FZ9(1gz.A0A);
        float fA00 = Fv3.A00(r65, 2J6.A0T());
        C1695LAl c1695LAl = new C1695LAl();
        c1695LAl.A00 = f;
        c1695LAl.A03 = iFZ10;
        c1695LAl.A02 = iFZ9;
        c1695LAl.A01 = fA00;
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        AbstractC1600L6t.A1J(paintA0F);
        paintA0F.setStrokeCap(Paint.Cap.ROUND);
        paintA0F.setStrokeWidth(fA00);
        c1695LAl.A04 = paintA0F;
        c1695LAl.A05 = AbstractC1600L6t.A0H();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1Rt r17 = 20Y.A02(new ShapeDrawable(c1695LAl), r11);
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r9 = Fv4.A0S(r6, 2J6.A0C());
        1gz r10 = 1gz.A0I;
        int iFZ11 = migColorScheme.FZ9(r10);
        GradientDrawable gradientDrawableA08 = Fv4.A08(1);
        gradientDrawableA08.setColor(iFZ11);
        1Rt r41 = 20Y.A02(gradientDrawableA08, r9);
        ArrayList arrayListA0z3 = 001.A0z();
        PetAction petAction = c2452LcJ3.A01;
        1i4 r28 = RqO.A03(petAction);
        1zw r29 = 1zw.A07;
        2HT r31 = 2HT.A0J;
        1Rt r30 = Fv4.A0S(r6, 2J6.A0K());
        Integer num3 = RqO.A03(petAction) == 1i4.A2t ? 0Rv.A01 : 0Rv.A00;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        arrayListA0z3.add(new 8zP(scaleType, r28, r29, r30, r31, migColorScheme, num3));
        arrayListA0z2.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, r14, r46, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r14, r46, (5tT) null, (String) null, arrayListA0z2, false));
        if (c2452LcJ.A04) {
            1Rt r7 = 2H1.A0N(2QL.A0R(AbstractC1602L6v.A0b(r6), r14), Fv6.A0u(-20));
            MigColorScheme migColorScheme2 = this.A02;
            int iFZ12 = migColorScheme2.FZ9(1gz.A02);
            GradientDrawable gradientDrawableA09 = Fv4.A08(1);
            gradientDrawableA09.setColor(iFZ12);
            1Rt r42 = 20Y.A02(gradientDrawableA09, r7);
            ArrayList arrayListA0z4 = 001.A0z();
            arrayListA0z4.add(new 8zP(scaleType, 1i4.A1o, 1zw.A05, Fv4.A0S(r6, 2J6.A0E()), 2HT.A04, migColorScheme2, 0Rv.A01));
            arrayListA0z.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r14, r46, (5tT) null, (String) null, arrayListA0z4, false));
        }
        1Rt r8 = Fv9.A0Q(2H1.A0N(2H1.A09(r6, 2J6.A0B()), Fv8.A0l()), 2QH.A04);
        MigColorScheme migColorScheme3 = this.A02;
        1Rt r48 = 20Y.A02(GyL.A00(r65, 20.0f, migColorScheme3.FZ9(r10)), r8);
        ArrayList arrayListA0z5 = 001.A0z();
        arrayListA0z5.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A05, migColorScheme3, (4Yd) null, (4Yc) null, 2ZT.A0I(r65, RqO.A02(this.A01.A01)), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        arrayListA0z.add(new 2IP(r48, (1S9) null, (1S9) null, (2JS) null, r14, r46, (5tT) null, (String) null, arrayListA0z5, false));
        return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r58, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
