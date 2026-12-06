package X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6622NOt extends Vuw implements fum {
    public final /* synthetic */ int $numItems;
    public final /* synthetic */ double $tileHeight;
    public final /* synthetic */ double $tileWidth;
    public final /* synthetic */ C3469LtZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6622NOt(C3469LtZ c3469LtZ, double d, double d2, int i) {
        super(2);
        this.this$0 = c3469LtZ;
        this.$numItems = i;
        this.$tileWidth = d;
        this.$tileHeight = d2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        MontageBucketPreview montageBucketPreview;
        String str;
        1Jx c2767LiF;
        8em r1 = (8em) obj;
        1xS r2 = (1xS) obj2;
        csz.A0q(r1, 0);
        csz.A0q(r2, 1);
        int i = r2.A00;
        Nmk nmk = (Nmk) r2.A01;
        1Rt r3 = 2QR.A04(1Rt.A02, new NNI(nmk, this.$numItems, this.this$0, i, 1));
        C3469LtZ c3469LtZ = this.this$0;
        double d = this.$tileWidth;
        double d2 = this.$tileHeight;
        int i2 = this.$numItems;
        2Ib r4 = 2IW.A00(r1.A00);
        int iOrdinal = nmk.A01.ordinal();
        Long lA0A = null;
        if ((iOrdinal == 2 || iOrdinal == 3) && (montageBucketPreview = nmk.A02) != null && (str = montageBucketPreview.A09.id) != null) {
            lA0A = 39F.A0A(str);
        }
        1Jx l8s = new L8S(c3469LtZ.A00, nmk, c3469LtZ.A01, c3469LtZ.A04, 4NS.A09(new 02y[]{4HX.A0v("position", i), 4HX.A0v(18j.A00(200), i2)}), d, d2);
        Function1 function1 = c3469LtZ.A05;
        if (function1 == null || lA0A == null) {
            c2767LiF = l8s;
        } else {
            long jLongValue = lA0A.longValue();
            c2767LiF = new C2767LiF();
            c2767LiF.A00 = jLongValue;
            c2767LiF.A02 = function1;
            c2767LiF.A01 = l8s;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return Fv7.A0c(c2767LiF, r3, r4);
    }
}
