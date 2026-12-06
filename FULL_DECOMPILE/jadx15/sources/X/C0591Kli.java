package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.messaging.photobucket.data.SavedMoment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kli, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0591Kli extends Vuw implements Function1 {
    public final /* synthetic */ 35K $facepile;
    public final /* synthetic */ 1Rt $facepileStyle;
    public final /* synthetic */ GradientDrawable $gradient;
    public final /* synthetic */ boolean $hasLink;
    public final /* synthetic */ Fqo $imageSource;
    public final /* synthetic */ String $name;
    public final /* synthetic */ List $participants;
    public final /* synthetic */ SavedMoment $saved;
    public final /* synthetic */ long $smallSpacing;
    public final /* synthetic */ Iw1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0591Kli(GradientDrawable gradientDrawable, Fqo fqo, 1Rt r4, SavedMoment savedMoment, Iw1 iw1, 35K r7, String str, List list, long j, boolean z) {
        super(1);
        this.$imageSource = fqo;
        this.$gradient = gradientDrawable;
        this.$saved = savedMoment;
        this.this$0 = iw1;
        this.$smallSpacing = j;
        this.$name = str;
        this.$hasLink = z;
        this.$participants = list;
        this.$facepile = r7;
        this.$facepileStyle = r4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        2J3 r5 = (2J3) obj;
        csz.A0q(r5, 0);
        Fqo fqo = this.$imageSource;
        20X r6 = 1Rt.A02;
        long jA0d = 2J6.A0d(135);
        TlG tlG = new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, fqo, (5Tr) null, Fv5.A0U(2H1.A0E(r6, jA0d), 185), "GroupMomentCardComponent", 0, false, true, false, false);
        List list = r5.A01;
        Fv4.A1E(tlG, r5, (String) null, list);
        Fv4.A1E(new 2IP(20Y.A02(this.$gradient, 2QL.A08(Fv5.A0U(2H1.A0E(r6, jA0d), 90), Fv8.A0o())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r5, (String) null, list);
        if (this.$saved != null) {
            MigColorScheme migColorScheme = this.this$0.A03;
            1i4 r14 = 1i4.A1E;
            1zw r15 = 1zw.A07;
            Integer num = 0Rv.A01;
            2HT r17 = 2HT.A04;
            Fv4.A1E(new 8zP(ImageView.ScaleType.CENTER_INSIDE, r14, r15, Fv8.A0V(Fv4.A0S(r6, 2J6.A0J()), this.$smallSpacing), r17, migColorScheme, num), r5, (String) null, list);
        }
        1Rt r44 = Fv6.A0O(2QL.A08(2H1.A0E(r6, jA0d), 1S9.A06(this.$smallSpacing)), this.$smallSpacing);
        String str = this.$name;
        Iw1 iw1 = this.this$0;
        boolean z = this.$hasLink;
        SavedMoment savedMoment = this.$saved;
        List list2 = this.$participants;
        35K r13 = this.$facepile;
        1Rt r9 = this.$facepileStyle;
        ArrayList arrayListA0z = 001.A0z();
        20V r24 = 20V.A05;
        2QF r22 = 2QF.A0I;
        MigColorScheme migColorScheme2 = iw1.A03;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r22, (5Dq) null, r24, migColorScheme2, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false));
        if (z) {
            2JS r18 = 2JS.A04;
            1Rt r16 = 2H1.A0S(r6, Fv6.A0u(3));
            ArrayList arrayListA0z2 = 001.A0z();
            MigColorScheme migColorScheme3 = iw1.A03;
            arrayListA0z2.add(Fv6.A0k(1i4.A4K, 1zw.A07, Fv4.A0S(r6, 2J6.A0G()), 2HT.A04, migColorScheme3));
            arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        } else if (savedMoment != null && !list2.isEmpty()) {
            2JS r33 = 2JS.A04;
            1Rt r28 = 2H1.A0S(r6, Fv6.A0u(3));
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new 35L(iw1.A00, 2Jv.A07(r9, Fv4.A0o(r5, list2.size(), 2132034760)), iw1.A03, r13, Float.valueOf(16.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), (List) null, 3, -1, 0, true, false));
            arrayListA0z.add(new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        Fv4.A1E(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r5, (String) null, list);
        return Unit.INSTANCE;
    }
}
