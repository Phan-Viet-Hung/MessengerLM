package X;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPJ extends Vuw implements fum {
    public final /* synthetic */ Drawable $iconDrawable;
    public final /* synthetic */ int $imageStrokeColor;
    public final /* synthetic */ int $itemGap;
    public final /* synthetic */ int $itemHeight;
    public final /* synthetic */ int $itemImageStrokeWidth;
    public final /* synthetic */ int $itemWidth;
    public final /* synthetic */ 62i $lazyCollectionController;
    public final /* synthetic */ float $ratio;
    public final /* synthetic */ List $ringAlphas;
    public final /* synthetic */ int $ringStrokeGap;
    public final /* synthetic */ int $ringStrokeWidth;
    public final /* synthetic */ List $scaleFactors;
    public final /* synthetic */ C2833LjJ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPJ(Drawable drawable, 62i r3, C2833LjJ c2833LjJ, List list, List list2, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(2);
        this.$ratio = f;
        this.$scaleFactors = list;
        this.$itemGap = i;
        this.$itemWidth = i2;
        this.$ringStrokeWidth = i3;
        this.$ringStrokeGap = i4;
        this.this$0 = c2833LjJ;
        this.$itemHeight = i5;
        this.$imageStrokeColor = i6;
        this.$ringAlphas = list2;
        this.$iconDrawable = drawable;
        this.$itemImageStrokeWidth = i7;
        this.$lazyCollectionController = r3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String str;
        boolean z;
        C4436MPl c4436MPl = (C4436MPl) obj2;
        boolean zA1S = 18m.A1S(obj, c4436MPl);
        float f = this.$ratio;
        float f2 = f / (f - 1.0f);
        List list = this.$scaleFactors;
        int i = c4436MPl.A00;
        float fA05 = AbstractC1602L6v.A05(AbstractC1600L6t.A0O(list, i));
        float f3 = this.$itemGap + (this.$itemWidth * fA05) + (((fA05 * f2) - f2) * (this.$ringStrokeWidth + this.$ringStrokeGap) * 2);
        C6609NOg c6609NOgA01 = C6609NOg.A01(this.$lazyCollectionController, 65);
        1PX r5 = (1PX) this.$scaleFactors.get(i);
        20X r1 = 1Rt.A02;
        1Rt r8 = Fv4.A0R(Fv3.A0W(r1, (int) f3), this.$itemHeight);
        int i2 = this.$itemWidth;
        int i3 = this.$imageStrokeColor;
        1PX r9 = (1PX) this.$ringAlphas.get(i);
        Drawable drawable = this.$iconDrawable;
        int i4 = this.$ringStrokeWidth;
        int i5 = this.$ringStrokeGap;
        int i6 = this.$itemImageStrokeWidth;
        long j = ((long) i2) | 9221401712017801216L;
        1Rt r15 = 2H1.A00(2QL.A05(2H1.A0E(r1, j)));
        2JS r10 = 2JS.A04;
        1Rt r58 = C6615NOm.A01(2QL.A06(2QL.A0R(r8, r10)), c4436MPl, c6609NOgA01, 161);
        2JR r33 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        long j2 = ((long) (i2 + ((i5 + i4) * 2))) | 9221401712017801216L;
        1Rt r47 = Fv4.A0N(r5, Fv5.A0W(r1, j2));
        ArrayList arrayListA0z2 = 001.A0z();
        String str2 = c4436MPl.A04;
        if (str2 == null || str2.length() == 0) {
            ShapeDrawable shapeDrawableA0B = Fv7.A0B();
            Paint paint = shapeDrawableA0B.getPaint();
            Integer num = c4436MPl.A01;
            paint.setColor(num != null ? num.intValue() : (c4436MPl.A05.hashCode() & 16777215) | (-16777216));
            1Rt r27 = 20Y.A02(shapeDrawableA0B, r15);
            ArrayList arrayListA0z3 = 001.A0z();
            str = null;
            z = false;
            AbstractC1601L6u.A1E(drawable, ImageView.ScaleType.CENTER_CROP, Fv4.A0S(r1, 2J6.A0D()), arrayListA0z3);
            arrayListA0z2.add(new 2JV(r27, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, r33, (5tT) null, (String) null, arrayListA0z3, false));
        } else {
            ArrayList arrayListA0z4 = 001.A0z();
            str = null;
            z = false;
            arrayListA0z4.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A04(str2, (java.util.Map) null), (5Tr) null, (1Rt) null, "MetaAIItemSelector", 150, false, zA1S, false, false));
            arrayListA0z2.add(new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, r33, (5tT) null, (String) null, arrayListA0z4, false));
        }
        String str3 = str;
        String str4 = str;
        String str5 = str;
        String str6 = str;
        String str7 = str;
        String str8 = str;
        arrayListA0z2.add(new 2JV(20Y.A02(new C1693LAj(i3, i6), Fv4.A0S(2QL.A06(2QL.A0R(r1, r10)), j)), str3, str4, str5, str6, r10, r33, str7, str8, 001.A0z(), z));
        1Rt r2 = Fv4.A0S(2QL.A06(2QL.A0R(r1, r10)), j2);
        Integer num2 = c4436MPl.A01;
        arrayListA0z2.add(new 2JV(5H5.A00(r9, 20Y.A02(new C1693LAj(num2 != null ? num2.intValue() : (c4436MPl.A05.hashCode() & 16777215) | (-16777216), i4), r2)), str3, str4, str5, str6, r10, r33, str7, str8, 001.A0z(), z));
        arrayListA0z.add(new 2JV(r47, str, str, str, str, r10, r33, str, str, arrayListA0z2, z));
        return new 2JV(r58, str, str, str, str, r10, r33, str, str, arrayListA0z, z);
    }
}
