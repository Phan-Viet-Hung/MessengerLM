package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFa extends 38y implements 5hY, 21X, 54U, 2Sd {
    public static final String __redex_internal_original_name = "SplitScreenSheetContainerFragment";
    public Fragment A00;
    public final 0MK A01 = 18w.A00(131347);

    public 3br DDV() {
        1js r1 = 1js.A1F;
        Boolean boolA0M = 001.A0M();
        MMX mmx = new MMX();
        mmx.A02 = null;
        mmx.A00 = r1;
        mmx.A01 = boolA0M;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        3br r2 = new 3br();
        r2.A00 = mmx;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r2;
    }

    public /* synthetic */ boolean E1x() {
        return true;
    }

    public boolean EPP() {
        5hY r1 = this.A00;
        5hY r2 = r1 instanceof 5hY ? r1 : null;
        return r2 != null && r2.EPP();
    }

    public boolean G5k() {
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1405759756);
        FrameLayout frameLayoutA0A = Fv6.A0A(this);
        frameLayoutA0A.setId(2131431888);
        18l.A11(frameLayoutA0A, -1);
        05s.A08(2023597134, iA02);
        return frameLayoutA0A;
    }

    public void onViewCreated(View view, Bundle bundle) {
        08j r1;
        0I6 r3;
        String strA0v;
        double dDoubleValue;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            MXT mxt = (MXT) 18k.A0n(this.A01);
            FragmentActivity activity = getActivity();
            java.util.Map mapA03 = 39C.A03("activity", activity != null ? 001.A0e(activity) : null);
            csz.A0f(mapA03);
            if (18m.A1a(mxt.A01) && (r3 = ((0KC) 19I.A0F(mxt.A00)).AT6(0SF.A0y("[", "SplitScreenBottomSheet", "] ", "panel_restored_without_sheet"), 239143189)) != null) {
                Iterator itA17 = 001.A17(mapA03);
                while (itA17.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA17);
                    String strA0p = 001.A0p(entryA1A);
                    Object value = entryA1A.getValue();
                    if (value instanceof String) {
                        strA0v = (String) value;
                    } else if (value instanceof Integer) {
                        r3.ABL(strA0p, 001.A00(value));
                    } else if (value instanceof Long) {
                        r3.ABM(strA0p, 001.A04(value));
                    } else {
                        if (value instanceof Double) {
                            dDoubleValue = ((Number) value).doubleValue();
                        } else if (value instanceof Float) {
                            dDoubleValue = 18k.A02(value);
                        } else if (value instanceof Boolean) {
                            r3.ABO(strA0p, 001.A1V(value));
                        } else {
                            strA0v = 7Bt.A0v(value);
                        }
                        r3.ABK(strA0p, dDoubleValue);
                    }
                    r3.ABN(strA0p, strA0v);
                }
                r3.report();
            }
        }
        Fragment fragmentA0a = getChildFragmentManager().A0a("fds_split_screen_content_fragment");
        if (fragmentA0a != null) {
            this.A00 = fragmentA0a;
            return;
        }
        Fragment fragment = this.A00;
        if (fragment == null) {
            r1 = new 08j(getParentFragmentManager());
            r1.A0K(this);
        } else {
            r1 = HqC.A0E(this);
            r1.A0R(fragment, "fds_split_screen_content_fragment", view.getId());
        }
        r1.A07();
    }
}
