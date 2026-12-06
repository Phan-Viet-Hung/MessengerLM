package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M3u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3904M3u extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "MetaAiBottomSheetFragment";

    @Override // X.AbstractC1735LCe
    public boolean A0I() {
        Function0 function0 = ((N0V) A0D()).A02;
        if (function0 != null) {
            return 18m.A1b(function0);
        }
        return false;
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        N0V n0v;
        int iA02 = 05s.A02(-28332577);
        super.onCreate(bundle);
        NR8 nr8A0E = A0E();
        if (nr8A0E != null && (n0v = (N0V) ((NR7) this.A08.getValue())) != null) {
            n0v.A04.invoke(nr8A0E);
        }
        05s.A08(-771631803, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0Up {
        IllegalStateException illegalStateExceptionA0Q;
        int i;
        int iA02 = 05s.A02(1251194180);
        csz.A0q(layoutInflater, 0);
        N0V n0v = (N0V) A0D();
        NR8 nr8A0E = A0E();
        if (nr8A0E != null) {
            String str = (String) this.A07.getValue();
            if (str != null) {
                C4364MMq c4364MMq = new C4364MMq();
                c4364MMq.A00 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2r2 r2 = Fv3.A0Y(Fv3.A0Y((1Jx) n0v.A03.invoke(nr8A0E), 02y.A01(7HR.class, 1Y8.A0A("IMPLEMENTATION")), (02y[]) null), 7Bs.A1b(InterfaceC6707NSb.class, this.A09.getValue(), 02y.A00(NR8.class, nr8A0E), 02y.A00(C4364MMq.class, c4364MMq)), (02y[]) null);
                MEJ mej = n0v.A00;
                requireContext();
                mej.A00();
                1PS r1 = new 1PS(requireContext(), (1uG) null, (1Pk) null);
                LithoView lithoViewA03 = 1uA.A03(r1, AbstractC4987Mew.A00(this, r2, r1));
                05s.A08(-494855052, iA02);
                return lithoViewA03;
            }
            illegalStateExceptionA0Q = 001.A0P();
            i = -1903899540;
        } else {
            illegalStateExceptionA0Q = 001.A0Q("Container should not be null");
            i = 1579738449;
        }
        05s.A08(i, iA02);
        throw illegalStateExceptionA0Q;
    }
}
