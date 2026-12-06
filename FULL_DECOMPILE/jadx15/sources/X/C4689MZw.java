package X;

import androidx.fragment.app.Fragment;
import com.facebook.presence.status.creation.location.impl.StatusLocationPickerFragment;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MZw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4689MZw {
    public static final String[] A04 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public Fragment A00;
    public bJi A01;
    public RequestPermissionsConfig A02;
    public Function1 A03;

    public void A00() {
        Fragment fragment = this.A00;
        if (!fragment.isAdded() || fragment.getActivity() == null || AbstractC1601L6u.A1Y(fragment) || fragment.getChildFragmentManager().A0a("LOCATION_SHARE_FRAGMENT_TAG") != null) {
            return;
        }
        StatusLocationPickerFragment statusLocationPickerFragment = new StatusLocationPickerFragment();
        statusLocationPickerFragment.A04 = new C4625MWz(this);
        statusLocationPickerFragment.A05 = new MX0(this);
        statusLocationPickerFragment.A1L(this.A00.getChildFragmentManager(), "LOCATION_SHARE_FRAGMENT_TAG");
    }
}
