package X;

import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmJ extends Vuw implements 1X4 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmJ(Object obj, int i) {
        super(5);
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws 0S4 {
        if (this.$t != 0) {
            long jA04 = 001.A04(obj3);
            HqD.A1O(obj4, obj5);
            Iyd iyd = (Iyd) this.A00;
            Function1 function1 = iyd.A04;
            if (function1 != null) {
                function1.invoke(iyd.A03);
            }
            fum fumVar = iyd.A06;
            if (fumVar != null) {
                fumVar.invoke(obj2, Long.valueOf(jA04));
            }
            fum fumVar2 = iyd.A05;
            if (fumVar2 != null) {
                fumVar2.invoke(obj2, Long.valueOf(jA04));
            }
        } else {
            ((Number) obj3).longValue();
            HqD.A1O(obj4, obj5);
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A00;
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            JrI jrI = immersiveProfileBottomSheetFragment.A02;
            if (jrI == null) {
                csz.A0x("ttrcLogger");
                throw 0S4.createAndThrow();
            }
            9B9 r2 = jrI.A00;
            if (r2 != null) {
                r2.EJs("immersive_profile", true);
                jrI.A01 = false;
            } else {
                0sS.A0F("ImmersiveProfileTTRCLogger", 7Bq.A00(739));
            }
        }
        return Unit.INSTANCE;
    }
}
