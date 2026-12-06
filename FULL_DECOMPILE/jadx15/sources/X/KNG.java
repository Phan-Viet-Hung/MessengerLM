package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNG implements InterfaceC0797Kpm {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public KNG(ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment, int i) {
        this.$t = i;
        this.A02 = immersiveProfileBottomSheetFragment;
        View view = ((Fragment) immersiveProfileBottomSheetFragment).mView;
        this.A01 = view != null ? view.getRootView() : null;
        this.A00 = immersiveProfileBottomSheetFragment.getContext();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0797Kpm
    public /* synthetic */ void ELf() throws 0S4 {
        View view;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Context context = (Context) this.A00;
                if (context == null || (view = (View) this.A01) == null || view.getParent() == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
                if (immersiveProfileBottomSheetFragment.A1g() != null) {
                    7lk r2 = HqC.A0n(context);
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A05;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                        throw 0S4.createAndThrow();
                    }
                    HqB.A0m(context, view, migColorScheme, r2, 2132021643);
                    return;
                }
                return;
            case 3:
                K0w.A00((View.OnClickListener) null, (View) this.A01, (K0w) this.A02, ((Context) this.A00).getString(2132017882), (String) null);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0797Kpm
    public /* synthetic */ void ERl() throws 0S4 {
        View view;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                Context context = (Context) this.A00;
                if (context == null || (view = (View) this.A01) == null || view.getParent() == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
                if (immersiveProfileBottomSheetFragment.A1g() != null) {
                    7lk r3 = HqC.A0n(context);
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A05;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                        throw 0S4.createAndThrow();
                    }
                    HqB.A0m(immersiveProfileBottomSheetFragment.requireContext(), view, migColorScheme, r3, 2132021635);
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            default:
                return;
            case 4:
                K0w.A00((View.OnClickListener) null, (View) this.A01, (K0w) this.A02, ((Context) this.A00).getString(2132020294), (String) null);
                return;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0797Kpm
    public /* synthetic */ void ERt() throws 0S4 {
        View view;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                Context context = (Context) this.A00;
                if (context == null || (view = (View) this.A01) == null || view.getParent() == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
                if (immersiveProfileBottomSheetFragment.A1g() != null) {
                    7lk r3 = HqC.A0n(context);
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A05;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                        throw 0S4.createAndThrow();
                    }
                    HqB.A0m(immersiveProfileBottomSheetFragment.requireContext(), view, migColorScheme, r3, 2132021636);
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            default:
                return;
            case 4:
                K0w.A00((View.OnClickListener) null, (View) this.A01, (K0w) this.A02, ((Context) this.A00).getString(2132020293), (String) null);
                return;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0797Kpm
    public void EgL() throws 0S4 {
        Context context;
        View view;
        if (this.$t != 0 || (context = (Context) this.A00) == null || (view = (View) this.A01) == null || view.getParent() == null) {
            return;
        }
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
        if (immersiveProfileBottomSheetFragment.A1g() != null) {
            7lk r2 = HqC.A0n(context);
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A05;
            if (migColorScheme == null) {
                Fv3.A1B();
                throw 0S4.createAndThrow();
            }
            HqB.A0m(context, view, migColorScheme, r2, 2132021644);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0797Kpm
    public void F50() throws 0S4 {
        Context context;
        View view;
        if (this.$t != 0 || (context = (Context) this.A00) == null || (view = (View) this.A01) == null || view.getParent() == null) {
            return;
        }
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
        if (immersiveProfileBottomSheetFragment.A1g() != null) {
            7lk r2 = HqC.A0n(context);
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A05;
            if (migColorScheme == null) {
                Fv3.A1B();
                throw 0S4.createAndThrow();
            }
            HqB.A0m(context, view, migColorScheme, r2, 2132021655);
        }
    }

    public KNG(Context context, View view, K0w k0w, int i) {
        this.$t = i;
        this.A02 = k0w;
        this.A01 = view;
        this.A00 = context;
    }
}
