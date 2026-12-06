package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NKX extends ct3 implements Function3 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public NKX(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = C5069MgQ.class;
                str = "getOrCompile(Ljava/lang/String;ILcom/instagram/common/bloks/BloksContext;)Ljava/util/List;";
                i2 = 0;
                i3 = 3;
                str2 = "getOrCompile";
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = M8K.class;
                str = "openBloksScreen(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V";
                i2 = 0;
                i3 = 3;
                str2 = "openBloksScreen";
                break;
            default:
                cls = C5312MmF.class;
                str = "logImageResult(Lcom/meta/metaai/shared/coreux/model/RichResponseModel$RichResponseSectionContent$ProductItemCardSectionContent;Lcom/meta/metaai/shared/coreux/shopping/ShoppingTelemetryContext;Lcom/meta/metaai/shared/coreux/shopping/ShoppingImageOutcome;)V";
                i2 = 0;
                i3 = 3;
                str2 = "logImageResult";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                String str = (String) obj;
                return ((C5069MgQ) AbstractC1600L6t.A0z(str, this)).A00((9Ae) obj3, str, 001.A00(obj2));
            case TonePalette.NEUTRAL /* 1 */:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                java.util.Map map = (java.util.Map) obj3;
                18m.A1A(str2, str3, map);
                M8K.A04((M8K) ((ct1) this).receiver, str2, str3, map);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                java.util.Map map2 = (java.util.Map) obj3;
                18m.A1A(str4, str5, map2);
                M8K.A04((M8K) ((ct1) this).receiver, str4, str5, map2);
                return Unit.INSTANCE;
            default:
                N6G n6g = (N6G) obj;
                MYZ myz = (MYZ) obj2;
                MDK mdk = (MDK) obj3;
                18m.A1A(n6g, myz, mdk);
                try {
                    AoM aoMA03 = AoL.A03(C5312MmF.A01, mdk == MDK.LOADED ? 0Rv.A0C : 0Rv.A0N, (Throwable) null);
                    aoMA03.A05(myz.A00);
                    C5312MmF.A01(aoMA03, n6g, myz, "image_result");
                    aoMA03.A09("shopping_image_outcome", mdk.loggingValue);
                    aoMA03.A09("shopping_image_url_scheme", C5312MmF.A00(n6g.A02));
                    aoMA03.A03();
                    break;
                } catch (Throwable unused) {
                }
                return Unit.INSTANCE;
        }
    }
}
