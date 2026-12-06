package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFL extends 38y {
    public static final String __redex_internal_original_name = "MessageReactorsTabFragment";
    public int A00;
    public LithoView A01;

    public void A1e(Bundle bundle) {
        Bundle bundle2 = ((Fragment) this).mArguments;
        this.A00 = bundle2 != null ? bundle2.getInt("ARG_TAB_INDEX", 0) : 0;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1741019138);
        LithoView lithoView = new LithoView(new 1PS(requireContext(), (1uG) null, (1Pk) null), (AttributeSet) null);
        this.A01 = lithoView;
        05s.A08(1536410845, iA02);
        return lithoView;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroyView() throws 0S4 {
        MessageReactorsFragment messageReactorsFragment;
        int iA02 = 05s.A02(48310825);
        MessageReactorsFragment messageReactorsFragment2 = ((Fragment) this).mParentFragment;
        if ((messageReactorsFragment2 instanceof InterfaceC6656NQb) && (messageReactorsFragment = (InterfaceC6656NQb) messageReactorsFragment2) != null) {
            VlK vlK = messageReactorsFragment.A0C;
            if (vlK == null) {
                csz.A0x("dataHandler");
                throw 0S4.createAndThrow();
            }
            vlK.AXG(this);
        }
        this.A01 = null;
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        05s.A08(-1011410497, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        MessageReactorsFragment messageReactorsFragment;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        MessageReactorsFragment messageReactorsFragment2 = ((Fragment) this).mParentFragment;
        if (!(messageReactorsFragment2 instanceof InterfaceC6656NQb) || (messageReactorsFragment = (InterfaceC6656NQb) messageReactorsFragment2) == null) {
            0sS.A0G(__redex_internal_original_name, "MessageReactorsTabFragment requires its parent fragment to implement Host; tab will render blank.");
            return;
        }
        if (this.A01 != null) {
            LEH leh = new LEH(C6569NMr.A03(messageReactorsFragment, this, 127));
            Context contextRequireContext = requireContext();
            Resources resources = contextRequireContext.getResources();
            C6580NNd c6580NNd = new C6580NNd(1ms.A00(contextRequireContext, 0Rv.A0N), messageReactorsFragment, this, leh, resources.getDimensionPixelSize(2132410394), resources.getDimensionPixelSize(2132410388), resources.getDimensionPixelSize(2132410373), resources.getDimensionPixelSize(2132410416));
            MessageReactorsFragment messageReactorsFragment3 = messageReactorsFragment;
            VlK vlK = messageReactorsFragment3.A0C;
            if (vlK == null) {
                csz.A0x("dataHandler");
                throw 0S4.createAndThrow();
            }
            vlK.Fod(this, c6580NNd, this.A00);
            VlK vlK2 = messageReactorsFragment3.A0C;
            if (vlK2 == null) {
                csz.A0x("dataHandler");
                throw 0S4.createAndThrow();
            }
            c6580NNd.invoke(vlK2.CpM(this.A00));
        }
    }
}
