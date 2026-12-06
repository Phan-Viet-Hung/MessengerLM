package X;

import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.android.maps.model.LatLng;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEF extends 9S6 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public LEF(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public void A05(RecyclerView recyclerView, int i) {
        View viewA07;
        switch (this.$t) {
            case 0:
                csz.A0q(recyclerView, 0);
                if (i == 1) {
                    1PS r1 = (1PS) this.A00;
                    APp.A08(r1, (1Pz) this.A01);
                    Object systemService = r1.A0B.getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    IBinder windowToken = recyclerView.getWindowToken();
                    if (windowToken != null && inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                        break;
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(recyclerView);
                if (i == 0 && (viewA07 = ((Vxs) this.A00).A07(recyclerView.A0J)) != null) {
                    LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment = (LocationMultiLocationMapCardDialogFragment) this.A01;
                    int iA04 = RecyclerView.A04(viewA07);
                    if (iA04 != -1) {
                        MultiLocationDirectionViewModel multiLocationDirectionViewModel = (MultiLocationDirectionViewModel) locationMultiLocationMapCardDialogFragment.A04.get(iA04);
                        LocationMultiLocationMapCardDialogFragment.A03(new LatLng(multiLocationDirectionViewModel.A00, multiLocationDirectionViewModel.A01), locationMultiLocationMapCardDialogFragment);
                    }
                    break;
                }
                break;
            default:
                if (i == 0) {
                    C3507LuB c3507LuB = (C3507LuB) this.A01;
                    1Rt r0 = C3507LuB.A03;
                    InspirationViewModel inspirationViewModel = c3507LuB.A02;
                    String str = ((M58) ((MKX) this.A00)).A00.A06;
                    N29 n29 = new N29();
                    n29.A00 = str;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    inspirationViewModel.A06(n29);
                }
                break;
        }
    }
}
