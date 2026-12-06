package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmH extends Vuw implements Function3 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmH(Object obj, Object obj2, int i) {
        super(3);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                HqD.A1O(obj2, obj3);
                csz.A0n(obj);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                C4431MPg c4431MPg = (C4431MPg) obj;
                int iA00 = 001.A00(obj2);
                int iA0C = Dhh.A0C(obj3, c4431MPg);
                Fragment fragment = (Fragment) this.A01;
                Context context = fragment.getContext();
                if (context != null) {
                    ((K1u) this.A00).A03(context, 18l.A0E(fragment), c4431MPg, HqA.A0y(fragment, 50), HqA.A0z(fragment, 36), iA00, iA0C);
                }
                break;
            default:
                C4431MPg c4431MPg2 = (C4431MPg) obj;
                int iA01 = 001.A00(obj2);
                int iA0C2 = Dhh.A0C(obj3, c4431MPg2);
                Fragment fragment2 = (Fragment) this.A01;
                Context context2 = fragment2.getContext();
                if (context2 != null) {
                    ((K1u) this.A00).A03(context2, 18l.A0E(fragment2), c4431MPg2, (Function0) null, (Function1) null, iA01, iA0C2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
