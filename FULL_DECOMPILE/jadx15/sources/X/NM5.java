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
public final class NM5 extends Vuw implements Function0 {
    public final /* synthetic */ PorterDuffColorFilter $appIconColorFilter;
    public final /* synthetic */ Drawable $appIconDrawable;
    public final /* synthetic */ String $appLabel;
    public final /* synthetic */ Drawable $avatarPlaceholderDrawable;
    public final /* synthetic */ float $avatarSize;
    public final /* synthetic */ PorterDuffColorFilter $blueBadgeColorFilter;
    public final /* synthetic */ boolean $hasImage;
    public final /* synthetic */ int[] $headerScrimColors;
    public final /* synthetic */ float[] $headerScrimPositions;
    public final /* synthetic */ 8f6 $imageRoundingOptions;
    public final /* synthetic */ Fqo $imageSource;
    public final /* synthetic */ long $postHeight;
    public final /* synthetic */ Drawable $postPlaceholderDrawable;
    public final /* synthetic */ long $postWidth;
    public final /* synthetic */ boolean $releaseOnWindowDetached;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ Drawable $verifiedBadgeDrawable;
    public final /* synthetic */ PorterDuffColorFilter $whiteBadgeColorFilter;
    public final /* synthetic */ C3609Lvq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM5(PorterDuffColorFilter porterDuffColorFilter, PorterDuffColorFilter porterDuffColorFilter2, PorterDuffColorFilter porterDuffColorFilter3, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, 8f6 r10, Fqo fqo, 2Gk r12, C3609Lvq c3609Lvq, String str, float[] fArr, int[] iArr, float f, long j, long j2, boolean z, boolean z2) {
        super(0);
        this.$postWidth = j;
        this.$postHeight = j2;
        this.this$0 = c3609Lvq;
        this.$hasImage = z;
        this.$imageSource = fqo;
        this.$this_render = r12;
        this.$imageRoundingOptions = r10;
        this.$postPlaceholderDrawable = drawable;
        this.$avatarSize = f;
        this.$avatarPlaceholderDrawable = drawable2;
        this.$verifiedBadgeDrawable = drawable3;
        this.$headerScrimColors = iArr;
        this.$headerScrimPositions = fArr;
        this.$whiteBadgeColorFilter = porterDuffColorFilter;
        this.$releaseOnWindowDetached = z2;
        this.$appIconDrawable = drawable4;
        this.$appLabel = str;
        this.$appIconColorFilter = porterDuffColorFilter2;
        this.$blueBadgeColorFilter = porterDuffColorFilter3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        2IP r3;
        20X r6 = 1Rt.A02;
        1Rt r4 = C6612NOj.A00(2QR.A07(2H1.A09(2H1.A0E(r6, this.$postWidth), this.$postHeight), C6612NOj.A03(this.this$0, 143), 0.0f, 0.0f), this.this$0, 144);
        C3609Lvq c3609Lvq = this.this$0;
        long j = C3609Lvq.A0B;
        1Rt r81 = Fv7.A0a(r4, c3609Lvq.A01.A0O);
        2JS r65 = 2JS.A07;
        boolean z2 = this.$hasImage;
        Fqo fqo = this.$imageSource;
        C3609Lvq c3609Lvq2 = this.this$0;
        2Gk r13 = this.$this_render;
        8f6 r8 = this.$imageRoundingOptions;
        Drawable drawable = this.$postPlaceholderDrawable;
        float f = this.$avatarSize;
        Drawable drawable2 = this.$avatarPlaceholderDrawable;
        Drawable drawable3 = this.$verifiedBadgeDrawable;
        int[] iArr = this.$headerScrimColors;
        float[] fArr = this.$headerScrimPositions;
        PorterDuffColorFilter porterDuffColorFilter = this.$whiteBadgeColorFilter;
        boolean z3 = this.$releaseOnWindowDetached;
        Drawable drawable4 = this.$appIconDrawable;
        String str = this.$appLabel;
        PorterDuffColorFilter porterDuffColorFilter2 = this.$appIconColorFilter;
        PorterDuffColorFilter porterDuffColorFilter3 = this.$blueBadgeColorFilter;
        ArrayList arrayListA0z = 001.A0z();
        if (!z2 || fqo == null) {
            1Rt r40 = 2H1.A0W(AbstractC5346Mmq.A0J(r13, 2H1.A02(r6), MGW.A1c), 1S9.A06(C3609Lvq.A05));
            ArrayList arrayListA0z2 = 001.A0z();
            MGY mgy = MGY.A2d;
            arrayListA0z2.add(C3609Lvq.A03(porterDuffColorFilter3, drawable2, drawable3, 2H1.A02(r6), c3609Lvq2, mgy, f, z3));
            String str2 = c3609Lvq2.A01.A0D;
            Float fA0d = 7Bs.A0d();
            if (str2 == null || str2.length() == 0) {
                arrayListA0z2.add(new 2IP(2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            } else {
                arrayListA0z2.add(new C3489Ltt(TextUtils.TruncateAt.END, null, 2QL.A0Q(ANS.A0P(r6, C3609Lvq.A06), (1S9) null, fA0d, (Float) null, (Float) null), 1QN.A07, null, 1RT.A03, mgy, MGV.A02, GqK.A00, str2, null, null, null, null, null, 6, 0, 0, false, false, false, false));
            }
            arrayListA0z2.add(C3609Lvq.A05(r13, c3609Lvq2));
            if (str.length() > 0) {
                arrayListA0z2.add(C3609Lvq.A04(porterDuffColorFilter2, drawable4, c3609Lvq2, str, z3));
            }
            z = false;
            r3 = new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, r65, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } else {
            1Rt r71 = 2H1.A02(r6);
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r55 = 2H1.A02(r6);
            ArrayList arrayListA0z4 = 001.A0z();
            z = false;
            1Rt r5 = AbstractC1601L6u.A0X(r6, new GZk((ColorFilter) null, drawable, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, r8, fqo, (1Jx) null, 2QL.A0Q(2H1.A02(r6), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), MC9.PHOTO, (CharSequence) null, (Object) null, c3609Lvq2.A02, (Function1) null, 0, z3, false, true, false, false), arrayListA0z4);
            long jA07 = ANS.A07();
            1Rt r18 = 2H1.A09(AbstractC1603L6w.A0K(r5, jA07), C3609Lvq.A08);
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(new C3692LxC(fArr, iArr, 12));
            arrayListA0z4.add(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            MGY mgy2 = MGY.A06;
            1Rt r9 = AbstractC1603L6w.A0K(2QL.A06(r6), jA07);
            long j2 = C3609Lvq.A07;
            arrayListA0z4.add(C3609Lvq.A03(porterDuffColorFilter, drawable2, drawable3, 2H1.A0w(r9, 1S9.A06(j2), 1S9.A06(j2), 1S9.A06(j2), 1S9.A06(C3609Lvq.A09)), c3609Lvq2, mgy2, f, z3));
            arrayListA0z3.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            1Rt r61 = 2QL.A0Q(Fv6.A0X(2H1.A02(r6), C3609Lvq.A05), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
            ArrayList arrayListA0z6 = 001.A0z();
            String str3 = c3609Lvq2.A01.A0D;
            if (str3 != null && str3.length() != 0) {
                MGV mgv = MGV.A02;
                arrayListA0z6.add(new C3489Ltt(TextUtils.TruncateAt.END, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            }
            arrayListA0z6.add(C3609Lvq.A05(r13, c3609Lvq2));
            if (str.length() > 0) {
                arrayListA0z6.add(C3609Lvq.A04(porterDuffColorFilter2, drawable4, c3609Lvq2, str, z3));
            }
            arrayListA0z3.add(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, r65, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            r3 = new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        }
        arrayListA0z.add(r3);
        return new 2IP(r81, (1S9) null, (1S9) null, (2JS) null, r65, (2JR) null, (5tT) null, (String) null, arrayListA0z, z);
    }
}
