package X;

import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYE implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public KYE(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
        this.A03 = str;
    }

    public void Edf(Throwable th) {
        String str;
        Function1 function1;
        f4j f4jVar;
        switch (this.$t) {
            case 0:
                csz.A0q(th, 0);
                HashMap mapA12 = 001.A12();
                001.A1I("result", mapA12, false);
                mapA12.put("message", th.toString());
                ((D1L) ANS.A0j(this.A01)).A05((FbUserSession) this.A00, this.A03, mapA12);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                RBT rbt = (RBT) this.A02;
                if (rbt != null) {
                    Rrg.A05(rbt);
                }
                3Bl r2 = (3Bl) this.A00;
                r2.set((Object) null);
                ((Rm5) this.A01).A03.remove(this.A03, r2);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(th);
                JuP juP = ((K5J) this.A02).A08;
                juP.A04("tag_fetch_failed", th.getMessage());
                String message = th.getMessage();
                Long l = juP.A00;
                if (l == null) {
                    0sS.A0G("FrxReliabilityLogger", "flowid is null");
                } else {
                    7Bs.A0W(juP.A01).flowEndFail(l.longValue(), "tag_fetch_failed", message);
                    juP.A00 = null;
                }
                Fv3.A1V(this.A01);
                break;
            case 3:
                7jD r3 = (7jD) this.A02;
                19I.A0H(r3.A05);
                7ip.A02((FbUserSession) this.A01, 7Bq.A00(1424), this.A03);
                HvU hvUA0V = HqE.A0V(((1PS) this.A00).A0B, r3.A04);
                hvUA0V.A0L(2132027895);
                hvUA0V.A03(2132027894);
                hvUA0V.A08((DialogInterface.OnClickListener) null);
                Fv4.A12(hvUA0V);
                break;
            case 4:
                csz.A0n(th);
                str = "MessengerThreadViewOpenHandler";
                0sS.A0O(str, th, "failed to fetch shouldOpenAdvancedCryptOneToOneThreadAsync");
                break;
            case 5:
                csz.A0n(th);
                FbUserSession fbUserSession = ((GvX) this.A02).A00;
                String str2 = this.A03;
                Fv9.A0z(18l.A0G(fbUserSession), 18l.A0Z(str2), fbUserSession, "biim_private_reply_send_failure");
                ((655) this.A01).Edf(th);
                HAj hAj = (HAj) this.A00;
                hAj.A02.remove(str2);
                HAj.A00(hAj);
                break;
            case 6:
                csz.A0n(th);
                ((JVZ) this.A02).A02.A00((ThreadKey) this.A01, this.A03);
                function1 = (Function1) this.A00;
                if (function1 != null) {
                    f4jVar = ((th instanceof QNy) && ((QNy) th).error.code == 1915001) ? J2U.A00 : J2T.A00;
                    function1.invoke(f4jVar);
                }
                break;
            case 7:
                ((JVZ) this.A02).A02.A00((ThreadKey) this.A01, this.A03);
                function1 = (Function1) this.A00;
                if (function1 == null) {
                }
                function1.invoke(f4jVar);
                break;
            case 8:
                csz.A0n(th);
                Fv3.A1V(this.A02);
                str = "ProfileBottomSheetFragment";
                0sS.A0O(str, th, "failed to fetch shouldOpenAdvancedCryptOneToOneThreadAsync");
                break;
            case 9:
                csz.A0n(th);
                0sS.A0H("SpectraContactsViewModel", "Failed to load user profiles", th);
                Hw3 hw3 = (Hw3) this.A02;
                hw3.A00 = Hw3.A00(this.A03, (Collection) this.A00);
                hw3.A03 = true;
                4HW.A1R(this.A01);
                break;
            default:
                csz.A0n(th);
                ((AGv) 18k.A0n(((JUK) this.A02).A01)).FLQ(this.A03, "graphql_request", th, new cuE(10));
                function1 = (Function1) this.A00;
                f4jVar = new f4j(th);
                function1.invoke(f4jVar);
                break;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        ThreadKey threadKeyA0d;
        User userA00;
        switch (this.$t) {
            case 0:
                HashMap mapA12 = 001.A12();
                001.A1I("result", mapA12, true);
                ((D1L) ANS.A0j(this.A01)).A05((FbUserSession) this.A00, this.A03, mapA12);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                3Bl r2 = (3Bl) this.A00;
                r2.set((Object) null);
                ((Rm5) this.A01).A03.remove(this.A03, r2);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                FeedbackSubmissionResult feedbackSubmissionResult = (FeedbackSubmissionResult) obj;
                if (feedbackSubmissionResult != null) {
                    K5J k5j = (K5J) this.A02;
                    k5j.A08.A03("report_completed");
                    K5J.A03(k5j, feedbackSubmissionResult, (ImmutableList) null, this.A03);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                if (18m.A1V(obj, true)) {
                    ((AdvancedCryptoThreadOpener) HqA.A0f(this.A01, 115304)).A04((Context) this.A00, 7HF.A1S, (User) this.A02, (Long) null);
                    return;
                } else {
                    ((K45) 7Bs.A0l((Context) this.A00, 1, 115305)).A07((FbUserSession) this.A01, (User) this.A02, this.A03);
                    return;
                }
            case 5:
                csz.A0n(obj);
                FbUserSession fbUserSession = ((GvX) this.A02).A00;
                Fv9.A0z(18l.A0G(fbUserSession), 18l.A0Z(this.A03), fbUserSession, "biim_private_reply_send_success");
                ((655) this.A01).onSuccess(obj);
                return;
            case 6:
            case 7:
            default:
                ((JVZ) this.A02).A02.A00((ThreadKey) this.A01, this.A03);
                Function1 function1 = (Function1) this.A00;
                if (function1 != null) {
                    function1.invoke(J2V.A00);
                    return;
                }
                return;
            case 8:
                if (18m.A1V(obj, true)) {
                    ProfileBottomSheetFragment profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A02;
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) Fv3.A0v(profileBottomSheetFragment, 115304);
                    Context contextRequireContext = profileBottomSheetFragment.requireContext();
                    ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = profileBottomSheetFragment.A02;
                    if (profileBottomSheetFragmentParams == null || (userA00 = profileBottomSheetFragmentParams.A00()) == null) {
                        return;
                    }
                    advancedCryptoThreadOpener.A04(contextRequireContext, 7HF.A1S, userA00, (Long) this.A00);
                    profileBottomSheetFragment.A1O();
                    return;
                }
                ProfileBottomSheetFragment profileBottomSheetFragment2 = (ProfileBottomSheetFragment) this.A02;
                ThreadKey threadKey = (ThreadKey) this.A01;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams2 = profileBottomSheetFragment2.A02;
                if (profileBottomSheetFragmentParams2 == null || (str = profileBottomSheetFragmentParams2.A06) == null || !((threadKeyA0d = ThreadKey.A0d(str, true)) == null || threadKeyA0d.A19() || threadKey.equals(threadKeyA0d))) {
                    ((K45) 19I.A0F(profileBottomSheetFragment2.A0A)).A05(((BaseMigBottomSheetDialogFragment) profileBottomSheetFragment2).fbUserSession, threadKey, this.A03);
                    profileBottomSheetFragment2.A1O();
                    return;
                }
                FragmentActivity activity = profileBottomSheetFragment2.getActivity();
                if (activity == null || !001.A0d(activity).equals("ThreadSettingsActivity")) {
                    return;
                }
                activity.finish();
                return;
            case 9:
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                Hw3 hw3 = (Hw3) this.A02;
                hw3.A00 = (abstractCollection == null || abstractCollection.isEmpty()) ? Hw3.A00(this.A03, (Collection) this.A00) : Hw3.A00(this.A03, abstractCollection);
                hw3.A03 = true;
                break;
            case 10:
                ((AGv) 18k.A0n(((JUK) this.A02).A01)).FLS(this.A03, "graphql_request");
                break;
        }
        4HW.A1R(this.A01);
    }
}
