package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FRXReportConfirmationPrompt;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* JADX INFO: renamed from: X.KSy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0148KSy implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public C0148KSy(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i) {
        this.$t = i;
        this.A02 = obj4;
        this.A03 = obj2;
        this.A01 = obj;
        this.A05 = str;
        this.A00 = obj3;
        this.A04 = str2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        6BW r1;
        FeedbackSubmissionResult feedbackSubmissionResult;
        if (this.$t != 0) {
            AccountSession accountSession = (AccountSession) obj;
            MailboxPaymentsJNI.dispatchVOOOOOOOOO(0, accountSession, this.A02, (Object) null, this.A04, this.A03, (Object) null, this.A05, (Object) null, Hqh.A00((MailboxFutureImpl) this.A01, accountSession.getSessionedNotificationCenterCallbackManager(), this, 18k.A0v(J6K.A00, 30), 30));
            return;
        }
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (mailboxNullable == null || (r1 = (6BW) mailboxNullable.value) == null) {
            return;
        }
        int integer = r1.resultSet.getInteger(0, 0);
        if (integer == 1) {
            K3m k3m = (K3m) this.A03;
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            K3m.A01(k3m, (JEw) this.A00, this.A05, (Throwable) null);
            K67 k67 = k3m.A01;
            ThreadKey threadKey = k3m.A09;
            FRXParams fRXParams = k3m.A03;
            AOx aOx = fRXParams.A01;
            csz.A0a(aOx);
            String str = this.A04;
            AOv aOv = fRXParams.A0A;
            csz.A0a(aOv);
            k67.A0B(fbUserSession, aOx, threadKey, aOv, "Submit Impersonation Report failure", str);
            return;
        }
        if (integer != 2 || (feedbackSubmissionResult = ((FeedbackReportFragment) this.A02).A0H) == null) {
            return;
        }
        ImmutableList immutableList = feedbackSubmissionResult.A03;
        FRXEvidencePrompt fRXEvidencePrompt = feedbackSubmissionResult.A00;
        FRXReportConfirmationPrompt fRXReportConfirmationPrompt = feedbackSubmissionResult.A01;
        String str2 = feedbackSubmissionResult.A05;
        ImmutableList immutableList2 = feedbackSubmissionResult.A04;
        String str3 = feedbackSubmissionResult.A06;
        String str4 = feedbackSubmissionResult.A07;
        String str5 = feedbackSubmissionResult.A08;
        String str6 = feedbackSubmissionResult.A09;
        String str7 = feedbackSubmissionResult.A0A;
        K3m k3m2 = (K3m) this.A03;
        ImmutableList immutableList3 = feedbackSubmissionResult.A02;
        csz.A0a(immutableList3);
        ImmutableList immutableListA00 = Jyo.A00(immutableList3, (JEb[]) Arrays.copyOf(new JEb[]{JEb.A07}, 1), false);
        2nh.A06(immutableListA00, "additionalActions");
        K3m.A02(k3m2, new FeedbackSubmissionResult(fRXEvidencePrompt, fRXReportConfirmationPrompt, immutableListA00, immutableList, immutableList2, str2, str3, str4, str5, str6, str7));
    }
}
