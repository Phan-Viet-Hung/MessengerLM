package X;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lzd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3839Lzd extends I0p implements InterfaceC0681Knu {
    public static final String __redex_internal_original_name = "AiVoiceOptionsFragment";
    public MediaPlayer A00;
    public InterfaceC0802Kps A01;
    public InterfaceC0751Kp2 A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public final 19I A06;
    public final 19I A07;
    public final 19I A08;
    public final 0V3 A09;
    public final Yoq A0A;

    public C3839Lzd() {
        0V3 r1 = C1629L7w.A02(0Rv.A0C, this, 23);
        this.A09 = r1;
        this.A08 = AbstractC1604L6x.A0D(r1, 131300);
        this.A06 = 19h.A00(131078);
        this.A07 = AbstractC1604L6x.A0D(this.A09, 81947);
        this.A0A = 3Bd.A00((Object) null);
    }

    public static final void A01(LithoView lithoView, C2438Lbz c2438Lbz, C3839Lzd c3839Lzd, AbstractC4520MSx abstractC4520MSx, String str, List list) {
        FbUserSession fbUserSessionA0E = Fv3.A0E(c3839Lzd.A09);
        MigColorScheme migColorScheme = ((I0p) c3839Lzd).A02;
        csz.A0a(migColorScheme);
        NIU niuA14 = AbstractC1600L6t.A14(c3839Lzd, 17);
        L7H l7hA02 = L7H.A02(c3839Lzd, 11);
        18m.A1B(fbUserSessionA0E, migColorScheme, list);
        csz.A0h(abstractC4520MSx);
        C3071Ln9 c3071Ln9 = new C3071Ln9();
        c3071Ln9.A00 = fbUserSessionA0E;
        c3071Ln9.A02 = migColorScheme;
        c3071Ln9.A01 = c2438Lbz;
        c3071Ln9.A05 = list;
        c3071Ln9.A03 = abstractC4520MSx;
        c3071Ln9.A04 = str;
        c3071Ln9.A06 = niuA14;
        c3071Ln9.A07 = l7hA02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c3071Ln9);
    }

    public int A1j() {
        return super.A1j();
    }

    public MigColorScheme A1n() {
        MigColorScheme migColorScheme = ((I0p) this).A02;
        csz.A0a(migColorScheme);
        return migColorScheme;
    }

    public void A1q() {
        LithoView lithoView = ((I0p) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1p();
        A01(lithoView, (C2438Lbz) ((MMj) 19I.A0F(this.A08)).A08.getValue(), this, (AbstractC4520MSx) ((MMj) 19I.A0F(this.A08)).A07.getValue(), (String) this.A0A.getValue(), (List) ((MMj) 19I.A0F(this.A08)).A09.getValue());
    }

    @Override // X.InterfaceC0681Knu
    public void FeB(InterfaceC0802Kps interfaceC0802Kps) {
        this.A01 = interfaceC0802Kps;
    }

    public void onAttach(Context context) {
        csz.A0n(context);
        super/*X.38y*/.onAttach(context);
        A1q();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1811593283);
        csz.A0n(layoutInflater);
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA1l = A1l(layoutInflater, viewGroup);
        csz.A0a(lithoViewA1l);
        05s.A08(-439526581, iA02);
        return lithoViewA1l;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroyView() throws 0S4 {
        int iA02 = 05s.A02(965768041);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer == null) {
            csz.A0x("audioPlayer");
            throw 0S4.createAndThrow();
        }
        mediaPlayer.release();
        05s.A08(-2059139675, iA02);
    }

    public void onStart() {
        int iA02 = 05s.A02(-546965027);
        super/*androidx.fragment.app.Fragment*/.onStart();
        InterfaceC0802Kps interfaceC0802Kps = this.A01;
        if (interfaceC0802Kps != null) {
            interfaceC0802Kps.FXa(2132039620);
        }
        05s.A08(1627521461, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onStop() throws 0S4 {
        int iA02 = 05s.A02(1474553090);
        super/*androidx.fragment.app.Fragment*/.onStop();
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer == null) {
            csz.A0x("audioPlayer");
            throw 0S4.createAndThrow();
        }
        if (mediaPlayer.isPlaying()) {
            MediaPlayer mediaPlayer2 = this.A00;
            if (mediaPlayer2 == null) {
                csz.A0x("audioPlayer");
                throw 0S4.createAndThrow();
            }
            mediaPlayer2.stop();
        }
        this.A05 = false;
        this.A03 = null;
        this.A0A.Fpa((Object) null);
        05s.A08(-1740985458, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super/*X.38y*/.onViewCreated(view, bundle);
        this.A00 = new MediaPlayer();
        if (((3Da) 19I.A0F(this.A07)).A06()) {
            L8I.A0T(this, LifecycleOwnerKt.getLifecycleScope(this), 39);
        }
        ((MMj) 19I.A0F(this.A08)).A01(requireContext(), LifecycleOwnerKt.getLifecycleScope(this));
        L8I.A0T(this, LifecycleOwnerKt.getLifecycleScope(this), 38);
    }
}
