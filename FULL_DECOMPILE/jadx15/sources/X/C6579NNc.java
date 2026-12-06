package X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6579NNc extends Vuw implements Function1 {
    public final /* synthetic */ GradientDrawable $backgroundDrawable;
    public final /* synthetic */ Uri $backgroundImageUri;
    public final /* synthetic */ int $lineHeightPx;
    public final /* synthetic */ int $maxTextLines;
    public final /* synthetic */ CharSequence $styledMessageText;
    public final /* synthetic */ int $textColor;
    public final /* synthetic */ 4Yc $touchableSpanListener;
    public final /* synthetic */ C3556Luz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6579NNc(GradientDrawable gradientDrawable, Uri uri, C3556Luz c3556Luz, 4Yc r5, CharSequence charSequence, int i, int i2, int i3) {
        super(1);
        this.$backgroundImageUri = uri;
        this.this$0 = c3556Luz;
        this.$backgroundDrawable = gradientDrawable;
        this.$styledMessageText = charSequence;
        this.$textColor = i;
        this.$lineHeightPx = i2;
        this.$maxTextLines = i3;
        this.$touchableSpanListener = r5;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0093  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        List list;
        boolean z;
        2J3 r0 = (2J3) obj;
        csz.A0q(r0, 0);
        if (this.$backgroundImageUri != null) {
            8f2 r4 = 8f0.A05(r0.A00);
            r4.A24(this.$backgroundImageUri);
            2Qr r3 = HqC.A0K();
            r3.A0c = true;
            ANS.A1A(r4, r3);
            r4.A28(C3556Luz.A09);
            r4.A0L();
            r4.A0K();
            8f0 r5 = Fv5.A0C(r4);
            str = null;
            list = r0.A01;
            Fv4.A1E(r5, r0, (String) null, list);
        } else {
            2IP r7 = new 2IP(20Y.A02(this.$backgroundDrawable, AbstractC1605L6y.A03(1Rt.A02)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            str = null;
            list = r0.A01;
            Fv4.A1E(r7, r0, (String) null, list);
        }
        2JS r47 = 2JS.A04;
        2JR r48 = 2JR.A03;
        1Rt r43 = 2H1.A0z(AbstractC1605L6y.A03(1Rt.A02), 1S9.A06(2J6.A0Z()), str, str, str, str, str, str, str, str);
        CharSequence charSequence = this.$styledMessageText;
        int i = this.$textColor;
        C3556Luz c3556Luz = this.this$0;
        int i2 = this.$lineHeightPx;
        int i3 = this.$maxTextLines;
        4Yc r11 = this.$touchableSpanListener;
        ArrayList arrayListA0z = 001.A0z();
        if (charSequence != null && !QJX.A19(charSequence)) {
            20V r23 = C3556Luz.A0A;
            C2530LeE c2530LeE = new C2530LeE();
            c2530LeE.A00 = i;
            c2530LeE.A02 = i;
            c2530LeE.A01 = i;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            MigColorScheme migColorScheme = c3556Luz.A04;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            float f = i2;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            if (!c3556Luz.A06.isEmpty()) {
                z = c3556Luz.A07 != null;
            }
            arrayListA0z.add(new 2QO(alignment, truncateAt, 1VA.A03, str, str, str, 2QN.A04, c2530LeE, str, r23, migColorScheme, str, r11, charSequence, str, str, 1.0f, 0.0f, f, i3, 0, -1, true, z, false, false, false, false, false));
        }
        Fv4.A1E(new 2IP(r43, str, str, str, r47, r48, str, str, arrayListA0z, false), r0, str, list);
        return Unit.INSTANCE;
    }
}
