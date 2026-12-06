package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.spectra.plugins.settings.mesettings.friendcode.impl.FriendCodeSetting;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* JADX INFO: renamed from: X.KPk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0057KPk implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final String A01;

    public C0057KPk(String str, Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        09m r2;
        0YG parentFragmentManager;
        Bundle bundleA06;
        String str;
        JhQ jhQ;
        String str2;
        FbUserSession fbUserSession;
        ThreadSummary threadSummary;
        Context context;
        0YG r4;
        switch (this.$t) {
            case 0:
                r2 = (09m) this.A00;
                parentFragmentManager = r2.getParentFragmentManager();
                bundleA06 = 001.A06();
                String str3 = this.A01;
                bundleA06.putString("folder_id", r2.requireArguments().getString("arg_folder_id"));
                bundleA06.putString("folder_name", r2.requireArguments().getString("arg_folder_name"));
                bundleA06.putString("folder_icon", r2.requireArguments().getString("arg_folder_icon"));
                bundleA06.putString("action", str3);
                str = "FolderActionMenuDialogFragment.folder_action";
                parentFragmentManager.A1T(str, bundleA06);
                r2.A1O();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                r2 = (09m) this.A00;
                parentFragmentManager = r2.getParentFragmentManager();
                bundleA06 = 001.A06();
                String str4 = this.A01;
                bundleA06.putString("thread_id", r2.requireArguments().getString("arg_thread_id"));
                bundleA06.putString("action", str4);
                str = "FolderThreadActionMenuDialogFragment.thread_action";
                parentFragmentManager.A1T(str, bundleA06);
                r2.A1O();
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r2 = (BaseMigBottomSheetDialogFragment) this.A00;
                String str5 = this.A01;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKeyA00 = 8DA.A00((8DA) Fv6.A13(r2, 65633), 4HW.A0U(str5));
                if (threadKeyA00 != null) {
                    2hk r1 = new 2hk();
                    r1.A0e = threadKeyA00;
                    r1.A10 = 1CW.A0K;
                    ThreadSummary threadSummary2 = new ThreadSummary(r1);
                    7gt r6 = Fv7.A0m().A00(r2.requireContext());
                    FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) r2).fbUserSession;
                    0YG parentFragmentManager2 = r2.getParentFragmentManager();
                    csz.A0n(fbUserSession2);
                    r6.FtL(parentFragmentManager2, fbUserSession2, threadKeyA00, threadSummary2, AOv.A0L);
                    K4G.A00(2lG.A1f, ((BaseMigBottomSheetDialogFragment) r2).fbUserSession, 18l.A0Z(str5), (String) null);
                }
                r2.A1O();
                break;
            case 3:
                jhQ = (JhQ) this.A00;
                str2 = this.A01;
                csz.A0p(str2);
                csz.A0n(str2);
                I1J i1j = jhQ.A00;
                fbUserSession = i1j.A02;
                if (fbUserSession == null && (threadSummary = i1j.A0D) != null && (context = i1j.getContext()) != null && (r4 = ((Fragment) i1j).mFragmentManager) != null) {
                    ((Hry) 190.A04(context, 115064)).A04(new KKD(context, r4, fbUserSession, 19H.A00(98873), (JmB) 19I.A0F(i1j.A0V), threadSummary), 4HW.A0U(str2));
                    break;
                }
                break;
            case 4:
                jhQ = (JhQ) this.A00;
                str2 = this.A01;
                csz.A0n(str2);
                I1J i1j2 = jhQ.A00;
                fbUserSession = i1j2.A02;
                if (fbUserSession == null) {
                }
                break;
            case 5:
                ((VkT) this.A00).F0W(this.A01);
                break;
            default:
                GXl.A03(((FriendCodeSetting) this.A00).A00, H0B.A00(this.A01));
                break;
        }
    }
}
