package X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.io.Serializable;

/* JADX INFO: renamed from: X.LFk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1792LFk extends 38y implements 0I3 {
    public static final String __redex_internal_original_name = "UgcAiBotPickerSeeAllFragment";
    public LithoView A00;
    public C3822LzK A01;
    public InterfaceC6723NSr A02;
    public final 19I A03;
    public final 0V3 A04;
    public final 0V3 A05;

    public C1792LFk() {
        Integer num = 0Rv.A0C;
        this.A04 = C6557NMf.A01(num, this, 133);
        C6557NMf c6557NMfA02 = C6557NMf.A02(this, 138);
        0V3 r3 = C6557NMf.A01(num, C6557NMf.A02(this, 134), 135);
        this.A05 = Fv6.A0B(r3, C6557NMf.A02(r3, 136), c6557NMfA02, 18k.A1D(LCg.class), 8);
        this.A03 = Fv4.A0J();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LCg lCg;
        LifecycleOwner viewLifecycleOwner;
        Object value;
        C2506LdH c2506LdH;
        5Bx r8;
        5zU viewModelScope;
        int i;
        Object value2;
        C2506LdH c2506LdH2;
        int iA02 = 05s.A02(-345551389);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        frameLayout.setClickable(true);
        LithoView lithoView = new LithoView(contextRequireContext, (AttributeSet) null);
        this.A00 = lithoView;
        frameLayout.addView(lithoView);
        Bundle bundle2 = ((Fragment) this).mArguments;
        String string = bundle2 != null ? bundle2.getString("UgcAiBotPickerSeeAllFragment.section_id") : null;
        Bundle bundle3 = ((Fragment) this).mArguments;
        String string2 = bundle3 != null ? bundle3.getString("UgcAiBotPickerSeeAllFragment.section_name") : null;
        Bundle bundle4 = ((Fragment) this).mArguments;
        Serializable serializable = bundle4 != null ? bundle4.getSerializable(4HV.A00(1094)) : null;
        if (serializable != gbL.A04) {
            if (serializable == gbL.A02) {
                lCg = (LCg) this.A05.getValue();
                viewLifecycleOwner = getViewLifecycleOwner();
                Yoq yoq = lCg.A04;
                do {
                    value = yoq.getValue();
                    c2506LdH = (C2506LdH) value;
                    r8 = null;
                } while (!yoq.AYl(value, C2506LdH.A00(c2506LdH.A00, true, c2506LdH.A01, c2506LdH.A03)));
                viewModelScope = ViewModelKt.getViewModelScope(lCg);
                i = 5;
            } else if (string != null) {
                ((LCg) this.A05.getValue()).A00(getViewLifecycleOwner(), string);
            }
            if (string2 != null) {
                this.A04.getValue();
                L8B.A00(283786096);
                L8B.A03("page_name", string2, 283786096);
            }
            05s.A08(2018889714, iA02);
            return frameLayout;
        }
        lCg = (LCg) this.A05.getValue();
        viewLifecycleOwner = getViewLifecycleOwner();
        Yoq yoq2 = lCg.A04;
        do {
            value2 = yoq2.getValue();
            c2506LdH2 = (C2506LdH) value2;
            r8 = null;
        } while (!yoq2.AYl(value2, C2506LdH.A00(c2506LdH2.A00, true, c2506LdH2.A01, c2506LdH2.A03)));
        viewModelScope = ViewModelKt.getViewModelScope(lCg);
        i = 6;
        1G9.A07(new NI9(viewLifecycleOwner, lCg, r8, i), viewModelScope);
        if (string2 != null) {
            this.A04.getValue();
            L8B.A00(283786096);
            L8B.A03("page_name", string2, 283786096);
        }
        05s.A08(2018889714, iA02);
        return frameLayout;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-11009542);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A00 = null;
        ((LCg) this.A05.getValue()).A03.A01.A00 = null;
        L8B.A01(283786096, (short) 4);
        05s.A08(38266427, iA02);
    }

    public void onResume() {
        int iA02 = 05s.A02(1004934880);
        super/*androidx.fragment.app.Fragment*/.onResume();
        View view = ((Fragment) this).mView;
        if (view != null) {
            view.requestFocus();
        }
        05s.A08(1240427483, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = ((Fragment) this).mView;
        if (view2 != null) {
            Fv9.A0s(view2);
        }
        Bundle bundle2 = ((Fragment) this).mArguments;
        Serializable serializable = bundle2 != null ? bundle2.getSerializable("UgcAiBotPickerSeeAllFragment.entry_point") : null;
        this.A02 = (serializable instanceof 7HZ ? serializable : null) == 7HZ.A0Y ? new C5752Muy(this) : null;
        5KX r6 = 2C2.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0E = Fv3.A0E(this.A04);
        0YG r3 = ((Fragment) this).mFragmentManager;
        csz.A0a(r3);
        Bundle bundle3 = ((Fragment) this).mArguments;
        Serializable serializable2 = bundle3 != null ? bundle3.getSerializable("UgcAiBotPickerSeeAllFragment.entry_point") : null;
        this.A01 = new C3822LzK(contextRequireContext, r3, serializable2 instanceof 7HZ ? (7HZ) serializable2 : null, fbUserSessionA0E, r6, this.A02, (C5334Mme) null, "UgcAiBotPickerSeeAllFragment.listener_key", __redex_internal_original_name);
        L8I.A0T(this, LifecycleOwnerKt.getLifecycleScope(this), 6);
    }
}
