package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.LuG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3511LuG extends 1NX {
    public FbUserSession A00;
    public 5nA A01;
    public Integer A02;
    public String A03;

    public static final void A03(Context context, FbUserSession fbUserSession, String str) {
        9Ml r0 = (9Ml) 1DJ.A06(fbUserSession, 131345);
        csz.A0q(context, 1);
        if (r0.A01.compareAndSet(false, true)) {
            0K2 r2 = 1Nf.A00(fbUserSession).A5Z("navbar_api_event");
            if (r2.isSampled()) {
                if (str == null) {
                    str = "";
                }
                r2.A9w("surface_identifier", str);
                r2.A9w("event_type", "client_impression");
                r2.A9w("surface_type", "tab_nav_bar");
                r2.A9w("button_event_type", "icon_button_impression");
                r2.A9w("action_button_identifier", "leftPanel");
                r2.A9w("badge_value", (String) null);
                r2.EAs();
            }
        }
    }

    public static final void A04(View view, FbUserSession fbUserSession) {
        int i;
        Vibrator vibrator;
        1DJ.A06(fbUserSession, 114946);
        if (18k.A1Y(1B2.A06(), 72339850704982326L)) {
            if (Build.VERSION.SDK_INT < 29) {
                AbstractC5180MiP.A01(view, 1);
                return;
            }
            String strA0k = 18m.A0k(1B2.A06(), 72902800658464945L);
            if ("medium".equals(strA0k)) {
                i = 0;
            } else {
                i = 2;
                if ("heavy".equals(strA0k)) {
                    i = 5;
                }
            }
            Object systemService = view.getContext().getSystemService("vibrator");
            if (!(systemService instanceof Vibrator) || (vibrator = (Vibrator) systemService) == null) {
                return;
            }
            vibrator.vibrate(VibrationEffect.createPredefined(i));
        }
    }

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        r15.A09(-907658718, 0);
        try {
            1Pz r4 = (1Pz) L75.A02(r15, new Object[0], 128);
            r15.A07();
            r15.A09(-907658717, 0);
            2np r3 = L75.A00(r15, 129);
            r15.A09(-907658716, 0);
            2Vw.A00(r15, C6571NMt.A02(r15, r3, this, 53), new Object[]{this.A03, false});
            r15.A07();
            ady adyVar = ady.AEF;
            EnumC4148MDr enumC4148MDr = EnumC4148MDr.A06;
            EnumC4125MCu enumC4125MCu = EnumC4125MCu.A02;
            C4742Mau c4742Mau = new C4742Mau(2ZT.A0I(r15, 2132038006), L8W.A03(this, 109));
            AbstractC4857Mco abstractC4857McoA0J = C1836LHj.A00.A0H("nav_bar_sliding_panel_entrypoint").A0I("nav_bar_sliding_panel_button").A0J(L8U.A00(r4, r3, this, r15, 27));
            L8W l8wA03 = L8W.A03(r3, 110);
            20X r5 = 1Rt.A02;
            LHe lHe = new LHe(adyVar, EnumC4250MHz.FILLED, enumC4148MDr, enumC4125MCu, (C1836LHj) ((AbstractC1610L7d) abstractC4857McoA0J.A0F(null, 2QR.A06(r5, l8wA03, 0.0f, 0.0f)).A0F(null, Fv7.A0b(r5, L8W.A03(r15, 111)))), c4742Mau, 0Rv.A00, false);
            AjZ.A00(lHe, "nav_bar_sliding_panel_button");
            return lHe;
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
