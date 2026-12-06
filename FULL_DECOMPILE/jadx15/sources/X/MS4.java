package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.livelocation.static_map.LocationMapCardDialogFragment;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MS4 {
    public static final void A00(Context context, StatusElementModel.StatusLocationElementModel statusLocationElementModel) {
        csz.A0o(statusLocationElementModel);
        190.A03(247557);
        Double d = statusLocationElementModel.A00;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            Double d2 = statusLocationElementModel.A01;
            if (d2 != null) {
                double dDoubleValue2 = d2.doubleValue();
                while (context instanceof ContextWrapper) {
                    if (context instanceof FragmentActivity) {
                        String str = statusLocationElementModel.A04;
                        String str2 = statusLocationElementModel.A03;
                        Serializable serializable = U85.A04;
                        LocationMapCardDialogFragment locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                        Bundle bundleA03 = LocationMapCardDialogFragment.A03(str, (String) null, str2, dDoubleValue, dDoubleValue2);
                        bundleA03.putParcelable("threadKey", null);
                        bundleA03.putSerializable(css.A00(13), serializable);
                        locationMapCardDialogFragment.setArguments(bundleA03);
                        0YG r1 = 18k.A0N((FragmentActivity) context);
                        if (r1.A1W() || r1.A0B) {
                            return;
                        }
                        locationMapCardDialogFragment.A1L(r1, "status_location_map");
                        return;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                    csz.A0a(context);
                }
            }
        }
    }
}
