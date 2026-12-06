package X;

import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import app.hushmessenger.extension.TonePalette;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L88 extends Vuw implements Function1 {
    public final int $t;
    public final int A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public L88(int i) {
        int i2;
        this.$t = i;
        if (11 - i != 0) {
            this.A00 = 2;
            i2 = 1;
        } else {
            i2 = 1;
            this.A00 = 1;
        }
        super(i2);
    }

    @NeverInline
    public static void A00(2Vu r1, int i, int i2) {
        r1.A04(new L88(i, i2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        int iA00;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                iA00 = Math.max(001.A00(obj), this.A00);
                return Integer.valueOf(iA00);
            case 3:
            case 4:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            default:
                Dhg.A1I(obj);
                break;
            case 5:
            case 10:
                break;
            case 6:
                iA00 = 001.A00(obj) + 1;
                int i = this.A00;
                if (iA00 > i) {
                    iA00 = i;
                }
                return Integer.valueOf(iA00);
            case 13:
                JPF jpf = (JPF) obj;
                csz.A0n(jpf);
                return Boolean.valueOf(002.A0q(jpf.A00, this.A00));
            case 14:
            case 15:
                iA00 = (001.A00(obj) + 1) % this.A00;
                return Integer.valueOf(iA00);
            case 16:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b = AbstractC1603L6w.A0b(obj);
                if (metaAiVoiceStateApiA0b != null) {
                    metaAiVoiceStateApiA0b.sendEvent(this.A00);
                }
                return Unit.INSTANCE;
            case 17:
                C5115MhF c5115MhF = (C5115MhF) obj;
                csz.A0q(c5115MhF, 0);
                C5115MhF.A00(c5115MhF);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA03 = c5115MhF.A03();
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfoObtain = AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, this.A00, 1, false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                accessibilityNodeInfoCompatA03.A02.setCollectionItemInfo(collectionItemInfoObtain);
                return Unit.INSTANCE;
            case 22:
                2mN r2 = 1QY.A07("unified_intent_bottom_content");
                Fv6.A1G(r2, 2ae.A00);
                Fv3.A1F(new DecelerateInterpolator(), r2, this.A00);
                return r2;
            case 24:
                Number number = (Number) obj;
                int i2 = this.A00;
                if (number == null || number.intValue() != i2) {
                    return Integer.valueOf(i2);
                }
                return null;
        }
        iA00 = this.A00;
        return Integer.valueOf(iA00);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L88(int i, int i2) {
        super(1);
        this.$t = i2;
        this.A00 = i;
    }
}
