package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFH extends 38y {
    public static final String __redex_internal_original_name = "MessengerReelsViewerFragment";
    public LithoView A00;
    public MigColorScheme A01;
    public final 19I A02;
    public final Ui3 A03;
    public final 0V3 A04;
    public final 0V3 A05;

    public LFH() {
        C1617L7k c1617L7kA04 = C1617L7k.A04(this, 67);
        0V3 r3 = C1617L7k.A02(0Rv.A0C, C1617L7k.A04(this, 64), 65);
        this.A05 = HqM.A00(r3, C1617L7k.A04(r3, 66), c1617L7kA04, 18k.A1D(LD5.class), 79);
        0UG r1 = C1617L7k.A03(this, 63);
        this.A04 = r1;
        this.A03 = new Ui3(this);
        this.A02 = AbstractC1604L6x.A0D(r1, 180920);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onAttach(Context context) throws 0S4 {
        csz.A0n(context);
        super.onAttach(context);
        this.A01 = (MigColorScheme) 190.A03(114708);
        Activity activityA1b = A1b();
        if (activityA1b != null) {
            8zt r2 = (8zt) 190.A03(131089);
            Window window = activityA1b.getWindow();
            csz.A0a(window);
            MigColorScheme migColorScheme = this.A01;
            if (migColorScheme == null) {
                csz.A0x("darkColorScheme");
                throw 0S4.createAndThrow();
            }
            r2.A03(window, migColorScheme);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(549335446);
        LithoView lithoViewA0K = Fv8.A0K(this);
        20b r1 = ComponentTree.A03(this, lithoViewA0K.A0B);
        r1.A07 = new 4o0(this);
        AbstractC1600L6t.A1S(r1, lithoViewA0K);
        this.A00 = lithoViewA0K;
        19I.A0H(this.A02);
        05s.A08(-2117416708, iA02);
        return lithoViewA0K;
    }

    public void onViewCreated(View view, Bundle bundle) {
        XdE xdE;
        XJR xjr;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundleRequireArguments = requireArguments();
        Context contextRequireContext = requireContext();
        String string = bundleRequireArguments.getString("initial_video_id");
        LD5 ld5 = (LD5) this.A05.getValue();
        if (string != null) {
            String string2 = bundleRequireArguments.getString("initial_video_id");
            if (string2 == null) {
                throw 001.A0P();
            }
            boolean z = bundleRequireArguments.getBoolean("from_e2ee_thread", false);
            xdE = ld5.A01;
            xjr = new XJR(ld5.A00, 0Rv.A0C, string2, z);
        } else {
            xdE = ld5.A01;
            xdE.A04.Fpa(QJa.A00);
            xdE.A03.Fpa((Object) null);
            xjr = new XJR(ld5.A00, 0Rv.A00, (String) null, false);
        }
        xdE.A02(contextRequireContext, xjr);
        L8I.A0T(this, LifecycleOwnerKt.getLifecycleScope(this), 55);
    }
}
