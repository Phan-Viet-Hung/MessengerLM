package X;

import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LzM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3824LzM extends HI4 {
    public final /* synthetic */ LFZ A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3824LzM(View view, LFZ lfz) {
        this.A00 = lfz;
        FbUserSession fbUserSessionA0E = Fv3.A0E(lfz.A06);
        MigColorScheme migColorSchemeA0W = ANS.A0W(lfz.A03);
        super(view, lfz.getParentFragmentManager(), (7HZ) lfz.A05.getValue(), fbUserSessionA0E, migColorSchemeA0W, false);
    }

    public C2495Ld6 A00() {
        return ((AiBotImmersivePreviewTabViewModel) this.A00.A07.getValue()).A06();
    }

    public Integer A01() {
        return 0Rv.A00;
    }

    public String A02() {
        return ((AiBotImmersivePreviewTabViewModel) this.A00.A07.getValue()).A07.A05;
    }

    public void A03() {
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.A00.A07.getValue();
        ((C5244MkU) aiBotImmersivePreviewTabViewModel.A09.getValue()).A05(!((C2511LdM) aiBotImmersivePreviewTabViewModel.A0C.getValue()).A05);
    }

    public void A04(String str) {
        Object value;
        i9f i9fVarA05;
        int iA0C;
        NQU nqu;
        boolean z;
        String str2;
        int i;
        boolean z2;
        C2495Ld6 c2495Ld6;
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.A00.A07.getValue();
        Yoq yoq = aiBotImmersivePreviewTabViewModel.A0C;
        do {
            value = yoq.getValue();
            C2511LdM c2511LdM = (C2511LdM) value;
            Yod yod = c2511LdM.A04;
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = yod.iterator();
            while (true) {
                String str3 = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                AbstractC4281MJe abstractC4281MJe = (AbstractC4281MJe) next;
                if ((abstractC4281MJe instanceof C3826LzO) && (c2495Ld6 = ((C3826LzO) abstractC4281MJe).A00) != null) {
                    str3 = c2495Ld6.A0I;
                }
                AbstractC1602L6v.A1T(str3, next, str, arrayListA0z);
            }
            i9fVarA05 = EyS.A05(arrayListA0z);
            iA0C = c2511LdM.A00;
            if (iA0C >= i9fVarA05.size()) {
                iA0C = 18k.A0C(i9fVarA05);
            }
            if (iA0C < 0) {
                iA0C = 0;
            }
            nqu = c2511LdM.A02;
            z = c2511LdM.A05;
            str2 = c2511LdM.A03;
            i = c2511LdM.A01;
            z2 = c2511LdM.A06;
            csz.A0q(nqu, 0);
        } while (!yoq.AYl(value, new C2511LdM(nqu, str2, i9fVarA05, iA0C, i, z, z2)));
        NHX.A00(aiBotImmersivePreviewTabViewModel, str, ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModel), 1);
    }

    public boolean A05() {
        return !((C2511LdM) ((AiBotImmersivePreviewTabViewModel) this.A00.A07.getValue()).A0D.getValue()).A05;
    }
}
