package X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6623NOu extends Vuw implements fum {
    public final /* synthetic */ float $reelThumbnailHeight;
    public final /* synthetic */ float $reelThumbnailWidth;
    public final /* synthetic */ Drawable $zeroRatingThumbnailPlaceholder;
    public final /* synthetic */ C2794Lig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6623NOu(Drawable drawable, C2794Lig c2794Lig, float f, float f2) {
        super(2);
        this.$zeroRatingThumbnailPlaceholder = drawable;
        this.this$0 = c2794Lig;
        this.$reelThumbnailHeight = f;
        this.$reelThumbnailWidth = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        N1M n1m = (N1M) obj2;
        csz.A0o(n1m);
        String str = n1m.A02;
        String str2 = n1m.A03;
        String str3 = n1m.A00;
        String str4 = n1m.A01;
        if (QJX.A19(str) || QJX.A19(str2) || str3 == null || QJX.A19(str3) || str4 == null || QJX.A19(str4)) {
            return null;
        }
        float[] fArr = C3450LtG.A0M;
        Drawable drawable = this.$zeroRatingThumbnailPlaceholder;
        C2794Lig c2794Lig = this.this$0;
        Function1 function1 = c2794Lig.A02;
        int size = c2794Lig.A01.size();
        int iIndexOf = this.this$0.A01.indexOf(n1m);
        float f = this.$reelThumbnailHeight;
        float f2 = this.$reelThumbnailWidth;
        csz.A0i(function1);
        C3450LtG c3450LtG = new C3450LtG();
        c3450LtG.A07 = str;
        c3450LtG.A08 = str2;
        c3450LtG.A04 = drawable;
        c3450LtG.A05 = str3;
        c3450LtG.A06 = str4;
        c3450LtG.A09 = function1;
        c3450LtG.A02 = size;
        c3450LtG.A03 = iIndexOf;
        c3450LtG.A00 = f;
        c3450LtG.A01 = f2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3450LtG;
    }
}
