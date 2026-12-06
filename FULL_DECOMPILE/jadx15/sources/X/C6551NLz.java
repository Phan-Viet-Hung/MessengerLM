package X;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6551NLz extends Vuw implements Function0 {
    public final /* synthetic */ Drawable $avatarPlaceholderDrawable;
    public final /* synthetic */ Fqo $imageSource;
    public final /* synthetic */ 2Vu $isLoading;
    public final /* synthetic */ float $postAvatarSize;
    public final /* synthetic */ float $postCardCornerRadius;
    public final /* synthetic */ float $postCardHeight;
    public final /* synthetic */ float $postCardWidth;
    public final /* synthetic */ String $postContentDescription;
    public final /* synthetic */ Drawable $postPlaceholderDrawable;
    public final /* synthetic */ boolean $shouldShowShimmer;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ G2f $topCornersOutlineProvider;
    public final /* synthetic */ Drawable $verifiedBadgeDrawable;
    public final /* synthetic */ MO3 $zeroRatingPlaceholder;
    public final /* synthetic */ C3390LsI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6551NLz(Drawable drawable, Drawable drawable2, Drawable drawable3, Fqo fqo, 2Gk r6, 2Vu r7, G2f g2f, C3390LsI c3390LsI, MO3 mo3, String str, float f, float f2, float f3, float f4, boolean z) {
        super(0);
        this.$postCardWidth = f;
        this.$postCardHeight = f2;
        this.$postContentDescription = str;
        this.this$0 = c3390LsI;
        this.$this_render = r6;
        this.$postCardCornerRadius = f3;
        this.$shouldShowShimmer = z;
        this.$postPlaceholderDrawable = drawable;
        this.$imageSource = fqo;
        this.$isLoading = r7;
        this.$topCornersOutlineProvider = g2f;
        this.$postAvatarSize = f4;
        this.$zeroRatingPlaceholder = mo3;
        this.$avatarPlaceholderDrawable = drawable2;
        this.$verifiedBadgeDrawable = drawable3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        java.util.Map mapA0N;
        5dD r26;
        4Yc r29;
        java.util.Map mapA0N2;
        20X r8 = 1Rt.A02;
        1Rt r65 = Fv7.A0a(C6612NOj.A00(2QR.A07(20Y.A0d(Fv6.A0J(Fv5.A0P(r8, this.$postCardWidth), this.$postCardHeight), true), C6612NOj.A03(this.this$0, 103), 0.0f, 0.0f), this.this$0, 104), this.$postContentDescription);
        2JS r52 = 2JS.A04;
        2Gk r5 = this.$this_render;
        float f = this.$postCardCornerRadius;
        boolean z = this.$shouldShowShimmer;
        Drawable drawable = this.$postPlaceholderDrawable;
        C3390LsI c3390LsI = this.this$0;
        Fqo fqo = this.$imageSource;
        2Vu r0 = this.$isLoading;
        G2f g2f = this.$topCornersOutlineProvider;
        float f2 = this.$postAvatarSize;
        MO3 mo3 = this.$zeroRatingPlaceholder;
        Drawable drawable2 = this.$avatarPlaceholderDrawable;
        Drawable drawable3 = this.$verifiedBadgeDrawable;
        ArrayList arrayListA0z = 001.A0z();
        Float fValueOf = Float.valueOf(100.0f);
        1Rt r32 = 2H1.A08(r8, 100.0f);
        MC9 mc9 = MC9.PHOTO;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        long jA03 = Fv3.A03(f);
        float fA00 = Fv3.A00(r5, jA03);
        float fA01 = Fv3.A00(r5, jA03);
        Float fValueOf2 = Float.valueOf(0.0f);
        8f6 r210 = 8f6.A01(fA00, fA01, 0.0f, 0.0f);
        if (z) {
            drawable = null;
        }
        Integer num = C3390LsI.A0A;
        String str = c3390LsI.A02;
        MGU mgu = MGU.A0X;
        arrayListA0z.add(new GZk((ColorFilter) null, drawable, scaleType, new C5636Mt6(1, r5, r0, mo3, z), r210, fqo, (1Jx) null, r32, mc9, (CharSequence) null, (Object) null, str, (Function1) null, 0, AbstractC5346Mmq.A0P(r5, mgu), false, true, false, false));
        boolean zA1X = 4HX.A1X(r0);
        1Rt r1 = 2QL.A06(r8);
        long jA07 = ANS.A07();
        1Rt r2 = 2QL.A0C(r1, 1S9.A06(jA07));
        if (zA1X) {
            1Rt r25 = Fv5.A0Q(r2, 100.0f);
            ArrayList arrayListA0z2 = 001.A0z();
            float[] fArr = new float[8];
            int i = 0;
            do {
                fArr[i] = f;
                i++;
            } while (i < 8);
            AbstractC1601L6u.A1U(fValueOf, arrayListA0z2, fArr);
            r26 = null;
            r29 = null;
            arrayListA0z.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        } else {
            1Rt r27 = Fv7.A0R(g2f, 2H1.A09(2H1.A08(r2, 100.0f), 2J6.A0L()));
            ArrayList arrayListA0z3 = 001.A0z();
            int[] iArr = {Color.argb(127, 0, 0, 0), 0};
            PointF pointF = new PointF(0.5f, 0.0f);
            PointF pointF2 = new PointF(0.5f, 1.0f);
            C3692LxC c3692LxC = new C3692LxC();
            c3692LxC.A03 = iArr;
            c3692LxC.A02 = null;
            c3692LxC.A01 = pointF;
            c3692LxC.A00 = pointF2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c3692LxC);
            1Rt r6 = AbstractC1601L6u.A0X(r8, new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z);
            long j = C3390LsI.A06;
            long j2 = C3390LsI.A08;
            1Rt r47 = AbstractC1603L6w.A0N(r6, j2, j);
            2JR r53 = 2JR.A06;
            ArrayList arrayListA0z4 = 001.A0z();
            1Rt r33 = 2QL.A0Q(Fv7.A0X(r8, f2), (1S9) null, (Float) null, fValueOf2, (Float) null);
            N6L n6l = c3390LsI.A01;
            String str2 = n6l.A0H;
            C6403NEb c6403NEb = c3390LsI.A00;
            if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
                mapA0N = 4NS.A0N();
            }
            arrayListA0z4.add(new GZk((ColorFilter) null, drawable2, ImageView.ScaleType.FIT_CENTER, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A04(str2, 4NS.A0B(mapA0N, AbstractC4576MVb.A00)), (1Jx) null, r33, MC9.PROFILE_PIC, (CharSequence) null, (Object) null, str, (Function1) null, 0, AbstractC5346Mmq.A0P(r5, mgu), false, true, false, false));
            String str3 = n6l.A0O;
            MGV mgv = MGV.A1H;
            MGY mgy = MGY.A06;
            r26 = null;
            r29 = null;
            arrayListA0z4.add(new C3489Ltt(TextUtils.TruncateAt.END, null, Fv6.A0V(r8, j2), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            if (drawable3 != null) {
                arrayListA0z4.add(new GZk(AbstractC5346Mmq.A0A(r5, mgy), (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawable3), (1Jx) null, Fv6.A0V(Fv4.A0S(r8, C3390LsI.A09), 2J6.A06()), MC9.ICON, (CharSequence) null, (Object) null, str, (Function1) null, 0, AbstractC5346Mmq.A0P(r5, mgu), false, true, false, false));
            }
            arrayListA0z.add(new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z4, false));
        }
        N6L n6l2 = c3390LsI.A01;
        String str4 = n6l2.A0D;
        if (str4 != null && str4.length() != 0) {
            if (n6l2.A0K.length() == 0) {
                1Rt r54 = AbstractC1603L6w.A0N(2QL.A06(r8), C3390LsI.A08, Fv3.A03(f2 + 16.0f));
                ArrayList arrayListA0z5 = 001.A0z();
                arrayListA0z5.add(new C3489Ltt(TextUtils.TruncateAt.END, r26, null, 1QN.A07, r29, 1RT.A03, MGY.A2d, MGV.A0X, GqK.A00, str4, null, null, null, null, null, 3, 0, 0, false, false, false, false));
                arrayListA0z.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            } else {
                1Rt r55 = 2QL.A0Q(2QL.A03(r8), (1S9) null, (Float) null, fValueOf2, (Float) null);
                2JR r60 = 2JR.A06;
                ArrayList arrayListA0z6 = 001.A0z();
                if (4HX.A1X(r0)) {
                    1Rt r28 = Fv5.A0Q(2QL.A0C(2QL.A06(r8), 1S9.A06(jA07)), 100.0f);
                    ArrayList arrayListA0z7 = 001.A0z();
                    float[] fArr2 = new float[8];
                    int i2 = 0;
                    do {
                        fArr2[i2] = f;
                        i2++;
                    } while (i2 < 8);
                    AbstractC1601L6u.A1U(fValueOf, arrayListA0z7, fArr2);
                    arrayListA0z6.add(new 2IP(r28, r26, (1S9) null, (2JS) null, r29, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                } else {
                    MGV mgv2 = MGV.A0X;
                    MGY mgy2 = MGY.A2d;
                    long j3 = C3390LsI.A08;
                    arrayListA0z6.add(new C3489Ltt(TextUtils.TruncateAt.END, r26, 2H1.A0r(r8, 1S9.A06(j3), 1S9.A06(C3390LsI.A06), 1S9.A06(j3)), 1QN.A07, r29, 1RT.A03, mgy2, mgv2, GqK.A00, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                }
                arrayListA0z.add(new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r60, (5tT) null, (String) null, arrayListA0z6, false));
            }
        }
        N6L n6l3 = c3390LsI.A01;
        String strA01 = n6l3.A0J;
        if (strA01 == null) {
            ArrayList arrayListA0z8 = 001.A0z();
            int i3 = n6l3.A01;
            if (i3 > 0) {
                arrayListA0z8.add(Fv4.A0o(r5, i3, 2132029711));
            }
            int i4 = n6l3.A00;
            if (i4 > 0) {
                arrayListA0z8.add(Fv4.A0o(r5, i4, 2132029706));
            }
            strA01 = !arrayListA0z8.isEmpty() ? 39B.A01(" · ", arrayListA0z8) : null;
        }
        MGX mgx = MGX.A14;
        long jA09 = AbstractC5346Mmq.A09(r5, mgx);
        if (strA01 != null) {
            1Rt r48 = Fv6.A0f(2QL.A0Q(2QL.A03(r8), (1S9) null, (Float) null, fValueOf2, (Float) null), 1S9.A06(C3390LsI.A08), jA09);
            2JR r56 = 2JR.A06;
            ArrayList arrayListA0z9 = 001.A0z();
            arrayListA0z9.add(new C3489Ltt(null, r26, null, 1QN.A07, r29, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, strA01, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r56, (5tT) null, (String) null, arrayListA0z9, false));
        }
        long jA010 = AbstractC5346Mmq.A09(r5, mgx);
        N6L n6l4 = c3390LsI.A01;
        if (n6l4.A0J != null || n6l4.A01 > 0 || n6l4.A00 > 0) {
            jA010 = jA07;
        }
        String str5 = n6l4.A0B;
        if (str5 != null) {
            1Rt r49 = 2H1.A0q(2QL.A0Q(2QL.A03(r8), (1S9) null, (Float) null, fValueOf2, (Float) null), 1S9.A06(C3390LsI.A08), 1S9.A06(jA010), 1S9.A06(C3390LsI.A06));
            2JR r57 = 2JR.A06;
            ArrayList arrayListA0z10 = 001.A0z();
            String str6 = n6l4.A0A;
            if (str6 != null) {
                C6403NEb c6403NEb2 = c3390LsI.A00;
                if (c6403NEb2 == null || (mapA0N2 = c6403NEb2.A0V) == null) {
                    mapA0N2 = 4NS.A0N();
                }
                arrayListA0z10.add(new GZk((ColorFilter) null, r26, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, r29, 8f3.A04(str6, 4NS.A0B(mapA0N2, AbstractC4576MVb.A00)), (1Jx) null, Fv5.A0W(2H1.A0M(r8, Fv5.A0r()), C3390LsI.A07), MC9.ICON, (CharSequence) null, (Object) null, "footerIcon", (Function1) null, 0, true, false, true, false, false));
            }
            arrayListA0z10.add(new C3489Ltt(null, r26, null, 1QN.A07, r29, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, str5, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r49, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r57, (5tT) null, (String) null, arrayListA0z10, false));
        }
        return new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, r52, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
