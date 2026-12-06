package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNU implements InterfaceC0798Kpn {
    public final /* synthetic */ QrCodeBottomSheetFragment A00;

    public KNU(QrCodeBottomSheetFragment qrCodeBottomSheetFragment) {
        this.A00 = qrCodeBottomSheetFragment;
    }

    @Override // X.InterfaceC0798Kpn
    public void EUD() {
    }

    @Override // X.InterfaceC0798Kpn
    public void F1W() {
        String str;
        7lj r6 = Fv7.A0p();
        Object objA03 = 190.A03(114706);
        QrCodeBottomSheetFragment qrCodeBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        K3q k3qA0W = HqC.A0W(qrCodeBottomSheetFragment.A0A);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) qrCodeBottomSheetFragment).fbUserSession;
        String str2 = qrCodeBottomSheetFragment.A04;
        int iHashCode = str2.hashCode();
        String str3 = null;
        if (iHashCode == -1592068801) {
            str = "direct_invite_sheet";
            if (str2.equals("direct_invite_sheet")) {
                ThreadSummary threadSummary = qrCodeBottomSheetFragment.A01;
                if (!ThreadKey.A0n(threadSummary != null ? threadSummary.A0e : null)) {
                    str = "community_direct_invite_sheet";
                }
                str3 = str;
            }
        } else if (iHashCode == -1583681644 ? str2.equals("channel_invite_link_sheet") : !(iHashCode != 1075836154 || !str2.equals("community_invite_link_sheet"))) {
            str = "invite_link_settings";
            str3 = str;
        }
        k3qA0W.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, (String) null, (String) null, (String) null, (String) null, (String) null, qrCodeBottomSheetFragment.A26(), ThreadKey.A0n(HqC.A0d(qrCodeBottomSheetFragment.A01)) ? "render_chat_reset_qr_code_confirmation" : "render_community_reset_qr_code_confirmation", str3, (String) null, (java.util.Map) null));
        HvU hvUA05 = r6.A05(qrCodeBottomSheetFragment.requireContext());
        HqB.A0q(7Bs.A0A(qrCodeBottomSheetFragment), hvUA05, 2132035862);
        HqB.A0p(7Bs.A0A(qrCodeBottomSheetFragment), hvUA05, 2132035864);
        hvUA05.A02();
        K8A.A02(hvUA05, 7Bs.A0A(qrCodeBottomSheetFragment).getString(2132035865), qrCodeBottomSheetFragment, 75);
        K8A.A01(hvUA05, 7Bs.A0A(qrCodeBottomSheetFragment).getString(2132035863), qrCodeBottomSheetFragment, 76);
        Vw9 vw9A0K = hvUA05.A0K();
        vw9A0K.setOnShowListener(new K8G(3, objA03, vw9A0K, qrCodeBottomSheetFragment));
        vw9A0K.show();
    }

    @Override // X.InterfaceC0798Kpn
    public void F3D() {
        QrCodeBottomSheetFragment qrCodeBottomSheetFragment = this.A00;
        Uri uriA00 = null;
        try {
            0KP r0 = QrCodeBottomSheetFragment.A03(qrCodeBottomSheetFragment);
            if (r0 == null) {
                return;
            } else {
                uriA00 = r0.A00().A00(qrCodeBottomSheetFragment.requireContext());
            }
        } catch (IOException unused) {
        }
        if (uriA00 != null) {
            7rD r12 = (7rD) 195.A02(147918);
            5w3 r14 = ((4yC) 190.A03(32860)).A00(qrCodeBottomSheetFragment.getContext());
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) qrCodeBottomSheetFragment).fbUserSession;
            CallerContext callerContext = qrCodeBottomSheetFragment.A09;
            csz.A0a(callerContext);
            Context contextRequireContext = qrCodeBottomSheetFragment.requireContext();
            String string = qrCodeBottomSheetFragment.requireContext().getString(2132035869);
            String string2 = qrCodeBottomSheetFragment.requireContext().getString(2132035860);
            csz.A0q(fbUserSession, 0);
            if (uriA00.getPath() != null) {
                RequestPermissionsConfig requestPermissionsConfig = 7rD.A06;
                uriA00.getScheme();
            }
            7rD.A04(contextRequireContext, fbUserSession, callerContext, r12, new SaveMediaParams(uriA00, 0Rv.A00, string2, string, false, false), r14);
            QrCodeBottomSheetFragment.A09(qrCodeBottomSheetFragment, "save_qr_code");
        }
    }

    @Override // X.InterfaceC0798Kpn
    public void F3I() {
    }

    @Override // X.InterfaceC0798Kpn
    public void F5Y() {
        QrCodeBottomSheetFragment qrCodeBottomSheetFragment = this.A00;
        0KP r1 = QrCodeBottomSheetFragment.A03(qrCodeBottomSheetFragment);
        if (r1 != null) {
            Context contextRequireContext = qrCodeBottomSheetFragment.requireContext();
            Intent intentA05 = 001.A05("android.intent.action.SEND");
            r1.A00().A01(contextRequireContext, intentA05, false);
            intentA05.setType("image/*");
            Intent intentCreateChooser = Intent.createChooser(intentA05, contextRequireContext.getResources().getString(2132037835));
            intentCreateChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", new ComponentName[]{new ComponentName(contextRequireContext, 7Bq.A00(421)), new ComponentName(contextRequireContext, 7Bq.A00(422))});
            0e7.A0A(contextRequireContext, intentCreateChooser);
            QrCodeBottomSheetFragment.A09(qrCodeBottomSheetFragment, 18j.A00(1025));
        }
    }
}
