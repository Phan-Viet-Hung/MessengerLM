package X;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NM8 extends Vuw implements Function0 {
    public final /* synthetic */ Drawable $appIconDrawable;
    public final /* synthetic */ Drawable $avatarPlaceholderDrawable;
    public final /* synthetic */ float $avatarSize;
    public final /* synthetic */ V6Z $backgroundImageListener;
    public final /* synthetic */ 8f6 $backgroundRoundingOptions;
    public final /* synthetic */ PorterDuffColorFilter $badgeColorFilter;
    public final /* synthetic */ int $captionMaxLines;
    public final /* synthetic */ int[] $captionScrimColors;
    public final /* synthetic */ float $cardCornerRadius;
    public final /* synthetic */ float $cardHeight;
    public final /* synthetic */ float $cardWidth;
    public final /* synthetic */ Fqo $imageSource;
    public final /* synthetic */ 2Vu $isLoading;
    public final /* synthetic */ String $postContentDescription;
    public final /* synthetic */ Drawable $postPlaceholderDrawable;
    public final /* synthetic */ boolean $releaseOnWindowDetached;
    public final /* synthetic */ boolean $shouldLoadBackground;
    public final /* synthetic */ boolean $shouldShowShimmer;
    public final /* synthetic */ MGY $textColor;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ Drawable $verifiedBadgeDrawable;
    public final /* synthetic */ C3368Lrw this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM8(PorterDuffColorFilter porterDuffColorFilter, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, 8f6 r7, Fqo fqo, 2Gk r9, 2Vu r10, V6Z v6z, C3368Lrw c3368Lrw, MGY mgy, String str, int[] iArr, float f, float f2, float f3, float f4, int i, boolean z, boolean z2, boolean z3) {
        super(0);
        this.$cardWidth = f;
        this.$cardHeight = f2;
        this.$postContentDescription = str;
        this.this$0 = c3368Lrw;
        this.$imageSource = fqo;
        this.$shouldShowShimmer = z;
        this.$postPlaceholderDrawable = drawable;
        this.$backgroundRoundingOptions = r7;
        this.$backgroundImageListener = v6z;
        this.$releaseOnWindowDetached = z2;
        this.$isLoading = r10;
        this.$this_render = r9;
        this.$avatarSize = f3;
        this.$avatarPlaceholderDrawable = drawable2;
        this.$verifiedBadgeDrawable = drawable3;
        this.$badgeColorFilter = porterDuffColorFilter;
        this.$captionScrimColors = iArr;
        this.$textColor = mgy;
        this.$shouldLoadBackground = z3;
        this.$appIconDrawable = drawable4;
        this.$captionMaxLines = i;
        this.$cardCornerRadius = f4;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        java.util.Map mapA0N;
        int[] iArr;
        20X r3 = 1Rt.A02;
        float[] fArr = null;
        1Rt r82 = Fv7.A0a(C6612NOj.A00(2QR.A07(Fv6.A0J(Fv5.A0P(r3, this.$cardWidth), this.$cardHeight), C6612NOj.A03(this.this$0, 141), 0.0f, 0.0f), this.this$0, 142), this.$postContentDescription);
        2JS r86 = 2JS.A07;
        Fqo fqo = this.$imageSource;
        boolean z = this.$shouldShowShimmer;
        Drawable drawable = this.$postPlaceholderDrawable;
        C3368Lrw c3368Lrw = this.this$0;
        8f6 r2 = this.$backgroundRoundingOptions;
        V6Z v6z = this.$backgroundImageListener;
        boolean z2 = this.$releaseOnWindowDetached;
        2Vu r14 = this.$isLoading;
        float f = this.$cardHeight;
        2Gk r4 = this.$this_render;
        float f2 = this.$avatarSize;
        Drawable drawable2 = this.$avatarPlaceholderDrawable;
        Drawable drawable3 = this.$verifiedBadgeDrawable;
        PorterDuffColorFilter porterDuffColorFilter = this.$badgeColorFilter;
        int[] iArr2 = this.$captionScrimColors;
        MGY mgy = this.$textColor;
        boolean z3 = this.$shouldLoadBackground;
        Drawable drawable4 = this.$appIconDrawable;
        int i = this.$captionMaxLines;
        float f3 = this.$cardCornerRadius;
        ArrayList arrayListA0z = 001.A0z();
        Float fValueOf = Float.valueOf(100.0f);
        if (fqo != null) {
            1Rt r28 = 2QL.A06(2QL.A05(2H1.A08(r3, 100.0f)));
            MC9 mc9 = MC9.PHOTO;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            if (z) {
                drawable = null;
            }
            long j = C3368Lrw.A05;
            arrayListA0z.add(new GZk((ColorFilter) null, drawable, scaleType, v6z, r2, fqo, (1Jx) null, r28, mc9, (CharSequence) null, (Object) null, c3368Lrw.A02, (Function1) null, 0, z2, false, true, false, false));
        }
        if (4HX.A1X(r14)) {
            int i2 = 0;
            1Rt r21 = Fv6.A0J(2H1.A08(2QL.A0C(2QL.A06(r3), Fv8.A0o()), 100.0f), f);
            ArrayList arrayListA0z2 = 001.A0z();
            float[] fArr2 = new float[8];
            do {
                fArr2[i2] = f3;
                i2++;
            } while (i2 < 8);
            AbstractC1601L6u.A1U(fValueOf, arrayListA0z2, fArr2);
            arrayListA0z.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        long j2 = C3368Lrw.A05;
        1Rt r1 = 2H1.A08(r3, 100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        1Rt r71 = 2QL.A0Q(r1, (1S9) null, (Float) null, fValueOf2, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        if (z3) {
            1Rt r22 = 2H1.A08(AbstractC1605L6y.A03(r3), 100.0f);
            ArrayList arrayListA0z4 = 001.A0z();
            csz.A0q(iArr2, 0);
            int length = iArr2.length;
            if (length != 0) {
                iArr = new int[length];
                int i3 = length - 1;
                if (i3 >= 0) {
                    int i4 = 0;
                    while (true) {
                        iArr[i3 - i4] = iArr2[i4];
                        if (i4 == i3) {
                            break;
                        }
                        i4++;
                    }
                }
            } else {
                iArr = iArr2;
            }
            arrayListA0z4.add(new C3692LxC(fArr, iArr, 14));
            arrayListA0z3.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        }
        1Rt r60 = 2H1.A0W(2H1.A08(r3, 100.0f), Fv5.A0t());
        2JS r65 = 2JS.A04;
        2JR r66 = 2JR.A06;
        ArrayList arrayListA0z5 = 001.A0z();
        1Rt r48 = 2QL.A0Q(Fv7.A0X(r3, f2), (1S9) null, (Float) null, fValueOf2, (Float) null);
        N6L n6l = c3368Lrw.A01;
        String str = n6l.A0H;
        C6403NEb c6403NEb = c3368Lrw.A00;
        if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
            mapA0N = 4NS.A0N();
        }
        Fqo fqoA04 = 8f3.A04(str, 4NS.A0B(mapA0N, AbstractC4576MVb.A00));
        MC9 mc10 = MC9.PROFILE_PIC;
        8f6 r45 = 8f6.A05;
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
        String str2 = c3368Lrw.A02;
        arrayListA0z5.add(new GZk((ColorFilter) null, drawable2, scaleType2, (InterfaceC6733NTb) null, r45, fqoA04, (1Jx) null, r48, mc10, (CharSequence) null, (Object) null, str2, (Function1) null, 0, z2, false, true, false, false));
        String str3 = n6l.A0O;
        MGV mgv = MGV.A0B;
        1Rt r23 = Fv6.A0V(r3, C3368Lrw.A07);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        1QN r24 = 1QN.A07;
        1RT r26 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z5.add(new C3489Ltt(truncateAt, null, r23, r24, null, r26, mgy, mgv, gqK, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (drawable3 != null) {
            arrayListA0z5.add(new GZk(porterDuffColorFilter, (Drawable) null, scaleType2, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawable3), (1Jx) null, 2QL.A0Q(Fv4.A0S(r3, C3368Lrw.A08), (1S9) null, (Float) null, fValueOf2, (Float) null), MC9.ICON, (CharSequence) null, (Object) null, str2, (Function1) null, 0, z2, false, true, false, false));
        }
        arrayListA0z3.add(new 2JV(r60, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r65, r66, (5tT) null, (String) null, arrayListA0z5, false));
        Float fA0a = AbstractC1604L6x.A0a(new 2JV(r71, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z);
        1Rt r5 = 2QL.A0Q(r3, (1S9) null, fA0a, (Float) null, (Float) null);
        long j3 = C3368Lrw.A05;
        1Rt r10 = Fv9.A0N(r5, j3);
        C6403NEb c6403NEb2 = c3368Lrw.A00;
        if (c6403NEb2 != null && c6403NEb2.A18) {
            r10 = 2H1.A08(r10, 100.0f);
        }
        ArrayList arrayListA0z6 = 001.A0z();
        if (z3) {
            arrayListA0z6.add(new 2IP(AbstractC1605L6y.A03(r3), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1603L6w.A0q(iArr2), false));
        }
        N6L n6l2 = c3368Lrw.A01;
        boolean z4 = n6l2.A0K.length() > 0;
        String str4 = n6l2.A0D;
        if (str4 != null && str4.length() != 0) {
            if (z4) {
                r26 = 1RT.A01;
            }
            1Rt r6 = 2QL.A0Q(r3, (1S9) null, fA0a, (Float) null, (Float) null);
            if (z4) {
                r6 = AbstractC5346Mmq.A0J(r4, r6, MGW.A1G);
            }
            arrayListA0z6.add(new C3489Ltt(truncateAt, null, r6, r24, null, r26, mgy, MGV.A0A, gqK, str4, null, null, null, null, null, i, 0, 0, false, true, false, false));
        }
        1Rt r25 = ANS.A0P(Fv4.A0S(r3, C3368Lrw.A06), j3);
        csz.A0n(drawable4);
        arrayListA0z6.add(new GZk(AbstractC5346Mmq.A0A(r4, mgy), (Drawable) null, ImageView.ScaleType.FIT_CENTER, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawable4), (1Jx) null, r25, MC9.ICON, (CharSequence) null, (Object) null, c3368Lrw.A02, (Function1) null, 0, z2, false, true, false, false));
        arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
        return new 2IP(r82, (1S9) null, (1S9) null, (2JS) null, r86, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
