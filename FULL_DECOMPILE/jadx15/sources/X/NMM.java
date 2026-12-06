package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMM extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMM(Object obj, int i, Object obj2, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = i;
        this.A00 = i2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.graphics.drawable.GradientDrawable, java.lang.Object] */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        Object objA10;
        String strA0B;
        switch (this.$t) {
            case 0:
                return C3611Lvs.A03((2Gk) this.A02, this.A01, this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                C3191Lp5 c3191Lp5 = (C3191Lp5) this.A03;
                if (!c3191Lp5.A0N || !c3191Lp5.A0M) {
                    return QJa.A00;
                }
                List listA1S = QJb.A1S(QJb.A1R((Iterable) this.A02, this.A00 + this.A01), 2);
                ArrayList arrayListA02 = 39B.A02(listA1S);
                Iterator it = listA1S.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(((Lc3) it.next()).A01.A0A);
                }
                return QJb.A1K(arrayListA02);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (!((Qql) this.A03).A0D) {
                    return null;
                }
                2Gk r4 = (2Gk) this.A02;
                int i = this.A00;
                int i2 = this.A01;
                RWr rWrA05 = Qql.A05(r4, i, i2);
                int i3 = rWrA05.A00;
                int iA02 = Fv5.A02(r4, i2 + ((i3 > 0 ? AbstractC1600L6t.A05(i3 / Fv8.A00(r4)) : 0) * 2));
                RWr.A00(rWrA05, iA02, iA02);
                return rWrA05;
            case 3:
                if (((Qql) this.A03).A0D) {
                    return Qql.A05((2Gk) this.A02, this.A00, this.A01);
                }
                return null;
            case 4:
                return new dR1((f06) this.A03, (int[]) this.A02, this.A00, this.A01);
            case 5:
                int size = ((C3383LsB) this.A03).A02.size();
                2Gk r8 = (2Gk) this.A02;
                int i4 = this.A01;
                int i5 = this.A00;
                objA10 = 001.A10(size);
                for (int i6 = 0; i6 < size; i6++) {
                    9A6 r3 = 9A6.A00();
                    AbstractC1602L6v.A1C(r3, i4);
                    1PW r2 = r8.A0D.A0E;
                    float fA03 = r2.A03(6.0f);
                    r3.setStroke(r2.A03(1.0f), i5, fA03, fA03);
                    objA10.add(r3);
                }
                return objA10;
            case 6:
                C3330LrK c3330LrK = (C3330LrK) this.A03;
                String str = c3330LrK.A03;
                20V r5 = C3330LrK.A04;
                2RF r6 = 2R4.A05(r5);
                Context contextA06 = Fv3.A06(this.A02);
                Typeface typefaceA00 = r6.A00(contextA06);
                int iDYa = c3330LrK.A02.DYa();
                float fA02 = 0AL.A02(contextA06, AbstractC1600L6t.A04(r5));
                int iCh2 = c3330LrK.A02.Ch2();
                int i7 = this.A00;
                int i8 = this.A01;
                csz.A0q(str, 0);
                return new 7Xs(typefaceA00, str, fA02, iDYa, iCh2, i7, i8, 0);
            case 7:
                List list = (List) this.A02;
                int i9 = this.A01;
                int i10 = this.A00;
                2Gk r7 = (2Gk) this.A03;
                objA10 = 39B.A02(list);
                int i11 = 0;
                for (Object obj : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    MN1 mn1 = (MN1) obj;
                    if (i11 != i9 || i10 <= 0) {
                        strA0B = mn1.A00;
                    } else {
                        strA0B = r7.A0D.A0E.A0B(2131886340, i10, 001.A1Y(i10));
                        if (strA0B == null) {
                            strA0B = "";
                        }
                    }
                    objA10.add(strA0B);
                    i11 = i12;
                }
                return objA10;
            case 8:
                C3466LtW c3466LtW = (C3466LtW) this.A03;
                2Gk r9 = (2Gk) this.A02;
                int i13 = this.A00;
                int i14 = this.A01;
                GradientDrawable gradientDrawableA09 = Fv7.A09();
                gradientDrawableA09.setColor(i13);
                gradientDrawableA09.setStroke(r9.Fzs(c3466LtW.A00), i14);
                Fv4.A0w(gradientDrawableA09, r9, 2J6.A0I());
                return gradientDrawableA09;
            case 9:
                return 8f3.A03(((C4834McQ) this.A03).A00, 4NS.A0B((java.util.Map) this.A02, 39C.A04("meta_ai_max_height", Integer.valueOf(this.A00), 02y.A00("meta_ai_max_width", Integer.valueOf(this.A01)))));
            default:
                objA10 = Fv3.A09();
                2Gk r10 = (2Gk) this.A02;
                C3602Lvj c3602Lvj = (C3602Lvj) this.A03;
                int i15 = this.A00;
                int i16 = this.A01;
                objA10.setShape(0);
                objA10.setCornerRadius(AbstractC1600L6t.A08(r10.A0D.A0E, 1, 2J6.A0G()));
                1Rt r0 = C3602Lvj.A0I;
                int iOrdinal = c3602Lvj.A0B.bubbleStyle.ordinal();
                if (iOrdinal == 0) {
                    objA10.setColor(i15);
                    return objA10;
                }
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                objA10.setColor(0);
                objA10.setStroke(r10.Fzs(9221401712017801217L), i16);
                return objA10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMM(C3191Lp5 c3191Lp5, List list, int i) {
        super(0);
        this.$t = 1;
        this.A03 = c3191Lp5;
        this.A02 = list;
        this.A00 = 3;
        this.A01 = i;
    }
}
