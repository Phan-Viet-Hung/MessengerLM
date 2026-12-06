package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* JADX INFO: renamed from: X.M3w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3906M3w extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "ImaginePresetsIntentsFragment";
    public final String A00 = __redex_internal_original_name;
    public final 0V3 A01 = XcY.A02(this, (04s) null, Fv2.A00(315));
    public final 0V3 A02;

    public C3906M3w() {
        C6558NMg c6558NMgA02 = C6558NMg.A02(this, 95);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6558NMg.A02(C6558NMg.A02(this, 92), 93));
        this.A02 = AbstractC1602L6v.A0R(r3, C6558NMg.A02(r3, 94), c6558NMgA02, 18k.A1D(LDO.class), 5);
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(1791025561);
        super.onCreate(bundle);
        ((WDr) this.A01.getValue()).A07(C6558NMg.A02(this, 91));
        05s.A08(-1082284206, iA02);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-2054045345);
        LithoView lithoViewA06 = ((WDr) this.A01.getValue()).A06();
        05s.A08(-1068499665, iA02);
        return lithoViewA06;
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        NIF.A07(this, Fv4.A09(this), 7);
    }
}
