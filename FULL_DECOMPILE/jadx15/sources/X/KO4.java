package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO4 implements NTE {
    public final int $t;
    public final Object A00;

    public KO4(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.NTE
    public void Eyh(CharSequence charSequence) {
        String strA12;
        switch (this.$t) {
            case 0:
                C1793LFl c1793LFl = (C1793LFl) this.A00;
                ((C1741LCm) c1793LFl.A07.getValue()).A02(c1793LFl.getViewLifecycleOwner(), charSequence.toString());
                19I.A0H(c1793LFl.A04);
                C5334Mme.A04(C1793LFl.A01(c1793LFl), Fv3.A0E(c1793LFl.A06));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                I0H i0h = (I0H) this.A00;
                ViewModel viewModelA06 = HqA.A06(i0h.A08);
                String string = charSequence.toString();
                if (string == null || (strA12 = 4HW.A12(string)) == null) {
                    strA12 = "";
                }
                1G9.A07(new FbD(viewModelA06, strA12, (5Bx) null, 3), ViewModelKt.getViewModelScope(viewModelA06));
                I0H.A01(i0h);
                break;
            default:
                if (!QJX.A19(charSequence)) {
                    I0y i0y = (I0y) this.A00;
                    if (i0y.getContext() != null) {
                        I0y.A04(i0y, charSequence.toString());
                    }
                }
                break;
        }
    }

    @Override // X.NTE
    public void F3w(CharSequence charSequence) {
        String strA12;
        switch (this.$t) {
            case 0:
                csz.A0n(charSequence);
                if (charSequence.length() == 0) {
                    C1793LFl c1793LFl = (C1793LFl) this.A00;
                    19I.A0H(c1793LFl.A02);
                    if (18k.A1Y(18l.A0M(c1793LFl.A06.getValue()), 72339696082292409L)) {
                        ((C1741LCm) c1793LFl.A07.getValue()).A01(c1793LFl.getViewLifecycleOwner());
                    }
                }
                C1793LFl c1793LFl2 = (C1793LFl) this.A00;
                ((C1741LCm) c1793LFl2.A07.getValue()).A02(c1793LFl2.getViewLifecycleOwner(), charSequence.toString());
                19I.A0H(c1793LFl2.A04);
                C5334Mme.A04(C1793LFl.A01(c1793LFl2), Fv3.A0E(c1793LFl2.A06));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(charSequence);
                ViewModel viewModelA06 = HqA.A06(((I0H) this.A00).A08);
                String string = charSequence.toString();
                if (string == null || (strA12 = 4HW.A12(string)) == null) {
                    strA12 = "";
                }
                1G9.A07(new FbD(viewModelA06, strA12, (5Bx) null, 2), ViewModelKt.getViewModelScope(viewModelA06));
                break;
            default:
                csz.A0n(charSequence);
                ((I0y) this.A00).A07 = QJX.A19(charSequence) ? null : charSequence.toString();
                break;
        }
    }

    @Override // X.NTE
    public void onBackPressed() {
        switch (this.$t) {
            case 0:
                C1793LFl c1793LFl = (C1793LFl) this.A00;
                C1793LFl.A02(c1793LFl);
                5KX r1 = 2C2.A00(((Fragment) c1793LFl).mView);
                if (r1.E4M()) {
                    r1.FUk(AbstractC1599L6s.A00(173));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                5KX r2 = Fv5.A0B((Fragment) this.A00);
                if (!r2.E4M()) {
                    0sS.A0G("MetaAiMessageSearchFragment", "dismissFragment: not safe to remove fragment");
                } else {
                    r2.FUk("MetaAiMessageSearchFragment");
                }
                break;
            default:
                I0y i0y = (I0y) this.A00;
                View view = ((Fragment) i0y).mView;
                if (view != null) {
                    i0y.A09 = true;
                    i0y.A08 = null;
                    I0y.A03(i0y);
                    18l.A1N(i0y.A0F);
                    5KX r3 = 2C2.A00(view);
                    if (r3.E4M()) {
                        r3.FUk("message_search_scrim_screen_fragment_content_tag");
                    }
                    View view2 = ((Fragment) i0y).mView;
                    if (view2 != null) {
                        Fv7.A19(view2, HqF.A05(i0y));
                        view2.requestFocus();
                    }
                }
                break;
        }
    }
}
