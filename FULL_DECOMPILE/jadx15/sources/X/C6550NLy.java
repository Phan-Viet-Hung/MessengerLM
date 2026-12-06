package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NLy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6550NLy extends Vuw implements Function0 {
    public final /* synthetic */ Drawable $avatarPlaceholderDrawable;
    public final /* synthetic */ Fqo $imageSource;
    public final /* synthetic */ float $reelsAvatarSize;
    public final /* synthetic */ float $reelsCardCornerRadius;
    public final /* synthetic */ Drawable $reelsPlaceholderDrawable;
    public final /* synthetic */ float $reelsTagIconPadding;
    public final /* synthetic */ float $reelsTagIconSize;
    public final /* synthetic */ 1G5 $rowStyle;
    public final /* synthetic */ boolean $showSourceAppLabel;
    public final /* synthetic */ String $sourceAppLabel;
    public final /* synthetic */ Drawable $tagIconDrawable;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ Drawable $verifiedBadgeDrawable;
    public final /* synthetic */ C3409Lsb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6550NLy(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Fqo fqo, 2Gk r7, C3409Lsb c3409Lsb, String str, 1G5 r10, float f, float f2, float f3, float f4, boolean z) {
        super(0);
        this.$rowStyle = r10;
        this.$this_render = r7;
        this.$reelsCardCornerRadius = f;
        this.this$0 = c3409Lsb;
        this.$imageSource = fqo;
        this.$reelsPlaceholderDrawable = drawable;
        this.$reelsTagIconPadding = f2;
        this.$reelsAvatarSize = f3;
        this.$avatarPlaceholderDrawable = drawable2;
        this.$verifiedBadgeDrawable = drawable3;
        this.$reelsTagIconSize = f4;
        this.$tagIconDrawable = drawable4;
        this.$showSourceAppLabel = z;
        this.$sourceAppLabel = str;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        java.util.Map mapA0N;
        1Rt r15 = (1Rt) this.$rowStyle.element;
        2JS r68 = 2JS.A04;
        2Gk r0 = this.$this_render;
        float f = this.$reelsCardCornerRadius;
        C3409Lsb c3409Lsb = this.this$0;
        Fqo fqo = this.$imageSource;
        Drawable drawable = this.$reelsPlaceholderDrawable;
        float f2 = this.$reelsTagIconPadding;
        float f3 = this.$reelsAvatarSize;
        Drawable drawable2 = this.$avatarPlaceholderDrawable;
        Drawable drawable3 = this.$verifiedBadgeDrawable;
        float f4 = this.$reelsTagIconSize;
        Drawable drawable4 = this.$tagIconDrawable;
        boolean z = this.$showSourceAppLabel;
        String str = this.$sourceAppLabel;
        ArrayList arrayListA0z = 001.A0z();
        20X r8 = 1Rt.A02;
        1Rt r47 = Fv7.A0W(2QL.A06(r8));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        8f6 r44 = 8f6.A00(AbstractC1602L6v.A03(r0, f));
        Integer num = C3409Lsb.A09;
        String str2 = c3409Lsb.A04;
        MGU mgu = MGU.A0X;
        arrayListA0z.add(new GZk((ColorFilter) null, drawable, scaleType, new C5632Mt2(r0, 2), r44, fqo, (1Jx) null, r47, MC9.REELS_PREVIEW, (CharSequence) null, (Object) null, str2, C6612NOj.A03(c3409Lsb, 105), 0, AbstractC5346Mmq.A0P(r0, mgu), false, true, false, false));
        1Rt r74 = 2QL.A03(r8);
        2JR r69 = 2JR.A06;
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r19 = 2QL.A03(r8);
        1S9 r24 = AbstractC5346Mmq.A0K(r0, MGX.A1h);
        long j = C3409Lsb.A07;
        1Rt r63 = 2H1.A0x(r19, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r24, 1S9.A06(j), (1S9) null);
        ArrayList arrayListA0z3 = 001.A0z();
        1Rt r2 = Fv6.A0V(Fv7.A0X(r8, f3), j);
        Float fA0i = ANR.A0i();
        1Rt r51 = 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, (Float) null);
        N6H n6h = c3409Lsb.A03;
        String str3 = n6h.A01;
        C6403NEb c6403NEb = c3409Lsb.A02;
        if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
            mapA0N = 4NS.A0N();
        }
        Float fValueOf = Float.valueOf(f3);
        arrayListA0z3.add(new GZk((ColorFilter) null, drawable2, ImageView.ScaleType.FIT_CENTER, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A04(str3, 4NS.A0B(mapA0N, 39C.A04("meta_ai_max_width", fValueOf, 02y.A00("meta_ai_max_height", fValueOf)))), (1Jx) null, r51, MC9.PROFILE_PIC, (CharSequence) null, (Object) null, str2, (Function1) null, 0, AbstractC5346Mmq.A0P(r0, mgu), false, false, false, false));
        String str4 = n6h.A04;
        MGV mgv = MGV.A1H;
        MGY mgy = MGY.A2f;
        1Rt r22 = 2H1.A0I(r8, AbstractC5346Mmq.A0K(r0, MGX.A1W));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        1QN r23 = 1QN.A07;
        1RT r25 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(truncateAt, null, r22, r23, null, r25, mgy, mgv, gqK, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (drawable3 != null) {
            arrayListA0z3.add(new GZk(AbstractC5346Mmq.A0A(r0, MGY.A06), (Drawable) null, scaleType, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawable3), (1Jx) null, 2QL.A0Q(2H1.A0I(Fv4.A0S(r8, 2J6.A0E()), AbstractC5346Mmq.A0K(r0, MGX.A1j)), (1S9) null, (Float) null, fA0i, (Float) null), MC9.ICON, (CharSequence) null, (Object) null, str2, (Function1) null, 0, AbstractC5346Mmq.A0P(r0, mgu), false, false, false, false));
        }
        arrayListA0z2.add(new 2JV(r63, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r68, r69, (5tT) null, (String) null, arrayListA0z3, false));
        1Rt r57 = AbstractC1603L6w.A0L(AbstractC1601L6u.A0X(r8, new 2JV(r74, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r68, r69, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), Fv3.A03(f2));
        ArrayList arrayListA0z4 = 001.A0z();
        1Rt r45 = Fv7.A0X(2QL.A02(r8), f4);
        csz.A0n(drawable4);
        arrayListA0z4.add(new GZk((ColorFilter) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawable4), (1Jx) null, r45, MC9.ICON, (CharSequence) null, (Object) null, str2, (Function1) null, 0, AbstractC5346Mmq.A0P(r0, mgu), false, true, false, false));
        if (z && str != null) {
            arrayListA0z4.add(new C3489Ltt(truncateAt, null, Fv6.A0V(r8, C3409Lsb.A08), r23, null, r25, mgy, mgv, gqK, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        arrayListA0z.add(new 2JV(r57, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r68, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        return new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r68, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
