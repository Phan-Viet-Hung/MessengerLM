package X;

import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M8w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated(message = "Use MetaAIIntentFragment instead and FoaFragment")
public abstract class AbstractC4025M8w extends MmD {
    public static boolean A00;
    public static final MZH A01 = new MZH();

    public C5168Mi7 A0R() {
        if (this instanceof C4024M8v) {
            VNK vnk = new VNK(1.0f, false);
            T1k t1k = T1k.A03;
            Integer num = 0Rv.A0N;
            CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
            fixedAlpha.A00 = 0.5f;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C5168Mi7(t1k, null, null, null, fixedAlpha, vnk, MEJ.Default, null, null, num, C6563NMl.A03(this, 117), 48, true, false, false, false, false, true, false);
        }
        C4023M8u c4023M8u = (C4023M8u) this;
        T0C vnk2 = c4023M8u.A01.A03 ? T0C.A00 : new VNK(1.0f, false);
        T1k t1k2 = T1k.A03;
        Integer num2 = 0Rv.A0N;
        CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha2 = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
        fixedAlpha2.A00 = 0.5f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C5168Mi7(t1k2, null, null, null, fixedAlpha2, vnk2, c4023M8u.A00, null, null, num2, null, 48, true, false, false, false, false, true, 18k.A1Y(1B2.A09(), 36319677976034331L));
    }

    public String A0S() {
        return this instanceof C4024M8v ? "WriteWithAIFeedbackBottomSheet" : "WidgetFullViewScreen";
    }

    public Function1 A0T() {
        return this instanceof C4024M8v ? C6612NOj.A03(this, 81) : C1612L7f.A03(this, 121);
    }

    public void A0U() {
    }

    public void A0V() {
    }

    public void A0W() {
    }

    public void A0X() {
    }
}
