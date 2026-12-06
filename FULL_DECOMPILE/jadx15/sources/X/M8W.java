package X;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8W extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "MetaAIAppInstallFragment";
    public final 0V3 A01;
    public final 0MK A00 = 18w.A00(164712);
    public final YhD A02 = new Y1N(this, 5);

    public M8W() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 13);
        0V3 r3 = C6563NMl.A01(0Rv.A0C, C6563NMl.A03(this, 14), 15);
        this.A01 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 16), c6563NMlA03, 18k.A1D(WDG.class), 8);
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        05s.A02(-870307158);
        super.onCreate(bundle);
        A0D();
        throw 001.A0U("getFoaUserSession");
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        05s.A02(883553);
        A0D();
        throw 001.A0U("getCallback");
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        ((WDG) this.A01.getValue()).A03.observe(this, new C5489Mqi(this, 4));
        AbstractC5296Mlq.A04(this, C3992M7p.class);
        A0D();
        throw 001.A0U("getCallback");
    }
}
