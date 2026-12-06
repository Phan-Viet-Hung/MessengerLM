package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;

/* JADX INFO: renamed from: X.M3s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3902M3s extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "FeedbackFragment";
    public NTX A00;

    public void onAttach(Context context) {
        NTX ntx;
        csz.A0n(context);
        super.onAttach(context);
        NTX ntx2 = ((Fragment) this).mParentFragment;
        NTX ntx3 = null;
        if (!(ntx2 instanceof NTX) || (ntx = ntx2) == null) {
            FragmentActivity activity = getActivity();
            if (activity instanceof NTX) {
                ntx3 = (NTX) activity;
            }
        } else {
            ntx3 = ntx;
        }
        this.A00 = ntx3;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NR8 c6055N0d;
        int iA02 = 05s.A02(-816192039);
        FeedbackFragmentArgs feedbackFragmentArgs = (FeedbackFragmentArgs) A0D();
        csz.A0n(requireContext());
        6wt r8 = AbstractC1600L6t.A0r();
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        Context contextRequireContext2 = requireContext();
        InterfaceC6707NSb interfaceC6707NSb = feedbackFragmentArgs.A00;
        if (A0E() instanceof C6055N0d) {
            c6055N0d = A0E();
            csz.A0t(c6055N0d, "null cannot be cast to non-null type com.meta.metaai.shared.container.MetaAiContainer");
        } else {
            NR8 nr8A0E = A0E();
            if (nr8A0E == null) {
                throw 001.A0P();
            }
            c6055N0d = new C6055N0d(nr8A0E);
        }
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(contextRequireContext2, mej, c6055N0d, interfaceC6707NSb, new NMJ(7, r8, this, feedbackFragmentArgs)), mej);
        05s.A08(-1055855213, iA02);
        return lithoViewA01;
    }
}
