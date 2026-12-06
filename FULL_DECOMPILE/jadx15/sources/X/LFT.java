package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFT extends 38y {
    public static final String __redex_internal_original_name = "FoaNativeMdsFullScreenFragment";
    public C5173MiC A00;
    public View A01;
    public LithoView A02;
    public MigColorScheme A03;
    public MO8 A04;
    public C6023MzX A05;
    public C1647L8o A06;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A01(LFT lft) throws 0S4 {
        C1647L8o c1647L8o = lft.A06;
        if (c1647L8o == null) {
            csz.A0x("insetsAwareView");
            throw 0S4.createAndThrow();
        }
        C5173MiC c5173MiC = lft.A00;
        if (c5173MiC == null) {
            csz.A0x("mdsConfig");
            throw 0S4.createAndThrow();
        }
        Integer num = c5173MiC.A02;
        if (num == null) {
            num = 0Rv.A00;
        }
        c1647L8o.A03(num);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A02(LFT lft) throws 0S4 {
        C5173MiC c5173MiC = lft.A00;
        1Jx r2 = null;
        if (c5173MiC == null) {
            csz.A0x("mdsConfig");
            throw 0S4.createAndThrow();
        }
        HAu hAu = c5173MiC.A01;
        if (hAu != null) {
            HL3 hl3 = new HL3(hAu, 12);
            LithoView lithoView = lft.A02;
            if (lithoView == null) {
                csz.A0x("navbarLithoView");
                throw 0S4.createAndThrow();
            }
            1PS r1 = lithoView.A0B;
            MigColorScheme migColorScheme = lft.A03;
            if (migColorScheme == null) {
                Fv3.A1B();
                throw 0S4.createAndThrow();
            }
            r2 = hl3.Ac0(r1, migColorScheme);
        }
        LithoView lithoView2 = lft.A02;
        if (lithoView2 == null) {
            csz.A0x("navbarLithoView");
            throw 0S4.createAndThrow();
        }
        lithoView2.A11(r2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A1e(Bundle bundle) throws 0S4, 0Up {
        C5173MiC c5173MiC;
        MEJ mejValueOf;
        if (bundle == null) {
            bundle = requireArguments();
        }
        Bundle bundle2 = bundle.getBundle("full_screen_config");
        if (bundle2 != null) {
            HAu hAu = (HAu) T0J.A01(bundle2, HAu.class, "navbar_data");
            String string = bundle2.getString("keyboard_mode");
            Integer numA01 = string != null ? UsJ.A01(string) : null;
            String string2 = bundle2.getString("dark_mode");
            if (string2 == null || (mejValueOf = MEJ.valueOf(string2)) == null) {
                mejValueOf = MEJ.Default;
            }
            Object objA01 = T0J.A01(bundle2, 0V4.class, "dismiss_callback");
            1w2.A06(objA01, 0);
            c5173MiC = new C5173MiC(mejValueOf, hAu, numA01, (Function0) objA01);
        } else {
            c5173MiC = new C5173MiC(MEJ.Default, null, null, null);
        }
        this.A00 = c5173MiC;
        MO8 mo8 = (MO8) T0J.A01(bundle, MO8.class, "container_args");
        this.A04 = mo8;
        if (mo8 == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        C5173MiC c5173MiC2 = this.A00;
        if (c5173MiC2 == null) {
            csz.A0x("mdsConfig");
            throw 0S4.createAndThrow();
        }
        MEJ mej = c5173MiC2.A00;
        requireContext();
        boolean zA00 = mej.A00();
        this.A03 = (MigColorScheme) 190.A03(zA00 ? 114708 : 114707);
        InterfaceC6707NSb interfaceC6707NSb = mo8.A01;
        csz.A0q(interfaceC6707NSb, 0);
        C6023MzX c6023MzX = new C6023MzX();
        c6023MzX.A01 = interfaceC6707NSb;
        c6023MzX.A03 = zA00;
        c6023MzX.A02 = new AtomicInteger(0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c6023MzX;
        c6023MzX.AQT(this);
        c6023MzX.FOa(mo8.A00, mo8.A02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(852597681);
        C1647L8o c1647L8o = new C1647L8o(requireContext());
        c1647L8o.A06(false);
        MigColorScheme migColorScheme = this.A03;
        if (migColorScheme == null) {
            Fv3.A1B();
        } else {
            c1647L8o.setBackgroundColor(migColorScheme.DCs());
            18l.A11(c1647L8o, -1);
            this.A06 = c1647L8o;
            A01(this);
            C1647L8o c1647L8o2 = this.A06;
            if (c1647L8o2 != null) {
                05s.A08(-1450138498, iA02);
                return c1647L8o2;
            }
            csz.A0x("insetsAwareView");
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroy() throws 0S4 {
        int iA02 = 05s.A02(-896685055);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        if (this.A05 != null) {
            C5173MiC c5173MiC = this.A00;
            if (c5173MiC == null) {
                csz.A0x("mdsConfig");
                throw 0S4.createAndThrow();
            }
            Function0 function0 = c5173MiC.A03;
            if (function0 != null) {
                function0.invoke();
            }
            C6023MzX c6023MzX = this.A05;
            if (c6023MzX == null) {
                csz.A0x("container");
                throw 0S4.createAndThrow();
            }
            c6023MzX.A00 = null;
        }
        05s.A08(873957799, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onSaveInstanceState(Bundle bundle) throws 0S4 {
        csz.A0n(bundle);
        super.onSaveInstanceState(bundle);
        C5173MiC c5173MiC = this.A00;
        if (c5173MiC == null) {
            csz.A0x("mdsConfig");
            throw 0S4.createAndThrow();
        }
        bundle.putBundle("full_screen_config", c5173MiC.A00());
        T0J.A00(bundle, this.A04, "container_args");
        this.A04 = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        this.A02 = Fv5.A0G(contextRequireContext);
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        frameLayout.setId(2131429307);
        this.A01 = frameLayout;
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setOrientation(1);
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            csz.A0x("navbarLithoView");
            throw 0S4.createAndThrow();
        }
        linearLayout.addView((View) lithoView, (ViewGroup.LayoutParams) new LinearLayout.LayoutParams(-1, -2));
        C1647L8o c1647L8o = this.A06;
        if (c1647L8o == null) {
            csz.A0x("insetsAwareView");
            throw 0S4.createAndThrow();
        }
        c1647L8o.addView(linearLayout);
        View view2 = this.A01;
        if (view2 == null) {
            csz.A0x("rootView");
            throw 0S4.createAndThrow();
        }
        linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, -1));
        A02(this);
    }
}
