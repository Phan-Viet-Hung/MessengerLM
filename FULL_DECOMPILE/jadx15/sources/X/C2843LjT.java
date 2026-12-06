package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LjT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2843LjT extends 1NX {
    public FbUserSession A00;
    public Hkb A01;
    public AiBotImmersivePreviewTabViewModel A02;
    public MigColorScheme A03;

    public 1Jx render(2Gk r30) {
        csz.A0q(r30, 0);
        r30.A09(-805823539, 0);
        try {
            1zx r7 = (1zx) Hif.A03(r30, new Object[0], 53);
            r30.A07();
            r30.A09(-805823538, 0);
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = this.A02;
            C2511LdM c2511LdM = (C2511LdM) 4a9.A01(r30, aiBotImmersivePreviewTabViewModel.A0D);
            r30.A07();
            r30.A09(-805823537, 0);
            GBd gBd = (GBd) 2Gp.A00(r30, new Fws(this, 138), new Object[]{Boolean.valueOf(AiBotImmersivePreviewTabViewModel.A04(aiBotImmersivePreviewTabViewModel.A06(), aiBotImmersivePreviewTabViewModel))});
            r30.A07();
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A03;
            boolean z = !c2511LdM.A05;
            Hkb hkb = this.A01;
            7Bs.A17(1, fbUserSession, migColorScheme, r7);
            csz.A0h(gBd);
            csz.A0j(hkb);
            20X r8 = 1Rt.A02;
            1Rt r9 = 2H1.A0U(r8, Fv5.A0l());
            2JS r14 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2VP(fbUserSession, r8, (1qI) null, C5776MvM.A00, migColorScheme, (Integer) null, 2ZT.A0I(r30, 2132026390), (Function0) null, false));
            arrayListA0z.add(HAB.A00(fbUserSession, r7, r30, hkb, gBd, migColorScheme, 0Rv.A00, z));
            return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r30.A07();
            throw th;
        }
    }
}
