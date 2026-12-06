package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFK extends 38y {
    public static final String __redex_internal_original_name = "PaymentAwarenessNuxFragment";
    public Resources A00;
    public 1PS A01;
    public LithoView A02;
    public FbUserSession A03;
    public final 0Jy A05 = 18w.A00(114706);
    public final 0Jy A07 = 18v.A00(98841);
    public final 0Jy A06 = 18w.A00(99311);
    public final C4619MWt A04 = new C4619MWt(this);

    public void A1e(Bundle bundle) {
        this.A03 = 4HX.A0G().A0K(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-419646802);
        View viewInflate = layoutInflater.inflate(2132804825, viewGroup, false);
        05s.A08(718585245, iA02);
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A02 = 08k.A01(((Fragment) this).mView, 2131429978);
        Context context = getContext();
        context.getClass();
        this.A00 = context.getResources();
        this.A01 = new 1PS(view.getContext());
        String string = this.A00.getString(2132034058);
        0Jy r4 = this.A06;
        boolean zA1Y = 18k.A1Y(18k.A0V(((Bjz) r4.get()).A00), 36311865434312649L);
        if (zA1Y) {
            string = this.A00.getString(2132034059);
            if (MobileConfigUnsafeContext.A02(18k.A0V(((Bjz) r4.get()).A00), "", 36874815387795930L).length() != 0) {
                string = MobileConfigUnsafeContext.A02(18k.A0V(((Bjz) r4.get()).A00), "", 36874815387795930L);
                if (string.length() == 0) {
                    string = null;
                }
                string.getClass();
            }
        }
        1PS r9 = this.A01;
        String string2 = this.A00.getString(2132034054);
        String string3 = this.A00.getString(2132034056);
        String string4 = this.A00.getString(2132034060);
        String string5 = this.A00.getString(2132034055);
        String string6 = this.A00.getString(2132034057);
        String string7 = this.A00.getString(2132034061);
        1i4 r2 = 1i4.A1p;
        0Jy r3 = this.A05;
        int iCSF = ((MigColorScheme) r3.get()).CSF();
        0Jy r5 = this.A07;
        Drawable drawableA0B = ((1zx) r5.get()).A0B(r2, iCSF);
        Drawable drawableA0B2 = ((1zx) r5.get()).A0B(1i4.A3D, ((MigColorScheme) r3.get()).CSF());
        Drawable drawableA0B3 = ((1zx) r5.get()).A0B(1i4.A4O, ((MigColorScheme) r3.get()).CSF());
        String string8 = this.A00.getString(zA1Y ? 2132033416 : 2132033401);
        C4619MWt c4619MWt = this.A04;
        MigColorScheme migColorScheme = (MigColorScheme) r3.get();
        int iA00 = 001.A00(((MigColorScheme) r3.get()).FZH(new 1cg(2132542366, 2132478458)));
        int i = iSf.A00;
        2pS r6 = 2pQ.A00(r9, 0);
        r6.A0v(migColorScheme.DCs());
        r6.A0H();
        2pS r12 = 2pQ.A00(r9, 0);
        2JS r16 = 2JS.A04;
        ((2Ik) r12).A03 = r16;
        1PW r11 = r9.A0E;
        Drawable drawable = r11.A00.getDrawable(zA1Y ? 2132478461 : 2132478457);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        Float fValueOf = Float.valueOf(275.0f);
        Float fValueOf2 = Float.valueOf(180.0f);
        2J8 r1 = 2J8.A09;
        r12.A27(MRB.A00(drawable, scaleType, 1Ry.A02(r1, 24.0f).A00, fValueOf, fValueOf2));
        r12.A27(zA1Y ? new 5T1(r9, (String) null).A22() : MRB.A00(r11.A08(iA00), scaleType, 1Ry.A02(r1, ANR.A01(2QH.A05)).A00, Float.valueOf(360.0f), Float.valueOf(36.0f)));
        2Qm r7 = 2Qk.A04(r9, 0);
        r7.A2Z(false);
        r7.A2T(string);
        r7.A2S(migColorScheme);
        r7.A2A();
        r7.A27();
        r7.A1Y(r1, ANR.A01(2QH.A05));
        2J8 r8 = 2J8.A05;
        r7.A1Y(r8, iSf.A01);
        r7.A23();
        r7.A0B();
        r12.A27(r7.A01);
        2pS r10 = 2pQ.A00(r9, 0);
        r10.A0I();
        r10.A1Y(r1, iSf.A00);
        float f = iSf.A03;
        r10.A1Z(r8, f);
        r10.A27(iSf.A00(drawableA0B, r9, migColorScheme, string2, string5));
        r10.A27(iSf.A00(drawableA0B2, r9, migColorScheme, string3, string6));
        r10.A27(iSf.A00(drawableA0B3, r9, migColorScheme, string4, string7));
        AbstractC1603L6w.A1I(r12, r10);
        2pS r13 = 2pQ.A00(r9, 0);
        1Jx r20 = r12.A22();
        20X r0 = 1Rt.A02;
        r13.A27(new 1Ro(r20, 1Ry.A01(r16).A00, (9B0) null, (XLx) null, (Integer) null, (fum) null, (Function3) null, 1, 9221401712017801216L, 9221401712017801216L, false, false, false, false, true, true));
        ((2Ik) r13).A04 = 2JR.A06;
        r13.A0H();
        AbstractC1603L6w.A1I(r6, r13);
        2pS r14 = 2pQ.A00(r9, 0);
        r14.A0I();
        r14.A1Z(r8, f);
        G0D g0dA04 = G0C.A04(r9);
        g0dA04.A0I();
        g0dA04.A27(string8);
        g0dA04.A25(migColorScheme);
        g0dA04.A01.A01 = new C5792Mvc(c4619MWt, 8);
        r14.A27(g0dA04.A23());
        AbstractC1603L6w.A1I(r6, r14);
        this.A02.A12(r6.A22());
    }
}
