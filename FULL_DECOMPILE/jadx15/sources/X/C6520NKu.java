package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6520NKu extends Vuw implements Function0 {
    public final /* synthetic */ float $postCardHeight;
    public final /* synthetic */ float $postCardWidth;
    public final /* synthetic */ MO3 $zeroRatingPlaceholder;
    public final /* synthetic */ C3390LsI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6520NKu(C3390LsI c3390LsI, MO3 mo3, float f, float f2) {
        super(0);
        this.$zeroRatingPlaceholder = mo3;
        this.this$0 = c3390LsI;
        this.$postCardHeight = f;
        this.$postCardWidth = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        java.util.Map mapA0N;
        Drawable drawable;
        MO3 mo3 = this.$zeroRatingPlaceholder;
        if (mo3 != null && (drawable = mo3.A00) != null) {
            8f4 r0 = 8f3.A04;
            return new 8vz(drawable);
        }
        C3390LsI c3390LsI = this.this$0;
        Integer num = C3390LsI.A0A;
        Uri uriA04 = 09E.A04(c3390LsI.A01.A0K);
        C6403NEb c6403NEb = this.this$0.A00;
        if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
            mapA0N = 4NS.A0N();
        }
        return 8f3.A03(uriA04, 4NS.A0B(4NS.A0B(mapA0N, AbstractC4576MVb.A00), 39C.A04("meta_ai_max_width", Float.valueOf(this.$postCardWidth), 02y.A00("meta_ai_max_height", Float.valueOf(this.$postCardHeight)))));
    }
}
