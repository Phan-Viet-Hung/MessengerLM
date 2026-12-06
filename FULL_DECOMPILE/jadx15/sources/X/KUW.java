package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.Settings;
import app.hushmessenger.extension.TonePalette;
import com.facebook.aibots.mca.MailboxAIBotsJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.marketplacemakeoffer.mca.MailboxMarketplaceMakeOfferJNI;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.profilesheet.mca.MailboxProfileSheetJNI;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUW implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KUW(Activity activity, Context context, K3E k3e, int i, long j) {
        this.$t = i;
        this.A03 = k3e;
        switch (i) {
            case 15:
            case 16:
                this.A00 = j;
                this.A01 = activity;
                this.A02 = context;
                break;
            default:
                this.A02 = context;
                this.A01 = activity;
                this.A00 = j;
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x008d  */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws PackageManager.NameNotFoundException, 0Up {
        6Df r5;
        Object objDispatchOJOO;
        K3E k3e;
        Context context;
        Activity activity;
        DialogInterface.OnClickListener onClickListener;
        int i;
        int i2;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i3;
        boolean z;
        Hr6 hr6;
        NotificationScope notificationScopeA0Z;
        String str;
        int i4;
        Jrn jrn;
        InterfaceC6707NSb interfaceC6707NSb;
        2Ec r7;
        MutableLiveData mutableLiveData;
        J0Z j0y;
        switch (this.$t) {
            case 0:
                long j = this.A00;
                r5 = (6Df) this.A03;
                objDispatchOJOO = MailboxAIBotsJNI.dispatchOJOO(0, j, obj, HqT.A01(this, r5, 9));
                Fv4.A1X(r5, (NativeHolder) objDispatchOJOO, this.A02);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                long j2 = this.A00;
                r5 = (6Df) this.A03;
                objDispatchOJOO = MailboxAIBotsJNI.dispatchOJOO(4, j2, obj, HqT.A01(this, r5, 10));
                Fv4.A1X(r5, (NativeHolder) objDispatchOJOO, this.A02);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean zA1W = 18n.A1W(obj, (Function1) this.A01);
                long j3 = this.A00;
                b94 b94Var = (b94) this.A03;
                alj aljVar = (alj) this.A02;
                String strValueOf = String.valueOf(j3);
                if (zA1W) {
                    b94Var.A03(strValueOf);
                } else {
                    b94Var.A02(strValueOf);
                }
                aljVar.A00(zA1W);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                hr6 = new Hr6(2, this.A00, this, this.A02);
                notificationScopeA0Z = null;
                str = "IssueCommunityMemberChatBadgesFetch";
                i4 = 1;
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 4:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new HqX(this, 24, this.A00);
                str = "IssueCommunityRulesFetch";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 5:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new HqX(this, 26, this.A00);
                str = "IssuePendingMemberRequestsCountFetch";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new Hr6(3, this.A00, this, this.A03);
                notificationScopeA0Z = null;
                str = "SendCMLevelInvites";
                i4 = 1;
                Nc9 nc10 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 7:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new HqX(this, 37, this.A00);
                str = "UnpauseChannel";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 8:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new HqX(this, 41, this.A00);
                str = "VerifyCommunityFolderExistsV2";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 9:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6I.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new HqX(this, 60, this.A00);
                str = "CancelCommunityJoinRequest";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 10:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6I.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new HqX(this, 61, this.A00);
                str = "CancelCommunityParticipationControlRequest";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 11:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                hr6 = new Hr6(6, this.A00, this, this.A02);
                notificationScopeA0Z = null;
                str = "InThreadBannerDeleteBannersWithExceededImpressionCount";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 12:
                long j4 = this.A00;
                r5 = (6Df) this.A03;
                objDispatchOJOO = MailboxMarketplaceMakeOfferJNI.dispatchOJOO(0, j4, obj, HqT.A01(this, r5, 27));
                Fv4.A1X(r5, (NativeHolder) objDispatchOJOO, this.A02);
                return;
            case 13:
                6BW r8 = Fv3.A0m(obj);
                if (r8 == null || 18k.A04(r8) == 0) {
                    return;
                }
                JEk jEk = (JEk) 001.A0W(JEk.A00, r8.resultSet.getInteger(0, 1));
                if (jEk == null) {
                    jEk = JEk.A03;
                }
                int iOrdinal = jEk.ordinal();
                if (iOrdinal == 0) {
                    Jrn jrn2 = (Jrn) this.A03;
                    2Ec r6 = Fv6.A0E(jrn2.A03);
                    MutableLiveData mutableLiveData2 = jrn2.A01;
                    long j5 = this.A00;
                    J0X j0x = new J0X();
                    j0x.A00 = j5;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r6.A00(mutableLiveData2, j0x);
                    return;
                }
                if (iOrdinal == 1) {
                    jrn = (Jrn) this.A03;
                    Jt6 jt6 = (Jt6) 19I.A0F(jrn.A02);
                    interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                    jt6.A00((Integer) null, (short) 2);
                    if (r8.resultSet.getNullableLong(0, 0) != null) {
                        r7 = Fv6.A0E(jrn.A03);
                        mutableLiveData = jrn.A01;
                        Long nullableLong = r8.resultSet.getNullableLong(0, 0);
                        String string = r8.resultSet.getString(0, 2);
                        j0y = new J0Y();
                        ((J0Y) j0y).A00 = nullableLong;
                        ((J0Y) j0y).A01 = string;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    if (jrn.A00 != null) {
                        4qS r2 = 7Bs.A0S(interfaceC6707NSb);
                        60H r1 = jrn.A00;
                        csz.A0t(r1, Fv2.A00(6));
                        2Cp.A01(r1, r2);
                        return;
                    }
                    return;
                }
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                jrn = (Jrn) this.A03;
                interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                30y r9 = (30y) this.A02;
                long j6 = this.A00;
                HqT hqTA01 = HqT.A01(interfaceC6707NSb, jrn, 44);
                5He r0 = 18k.A0a(r9, 0);
                MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r0, hqTA01);
                18m.A15(mailboxFutureImplA05, r0, new Hr8(r9, mailboxFutureImplA05, 23, j6), false);
                r7 = Fv6.A0E(jrn.A03);
                mutableLiveData = jrn.A01;
                j0y = J0Z.A00;
                r7.A00(mutableLiveData, j0y);
                if (jrn.A00 != null) {
                    4qS r3 = 7Bs.A0S(interfaceC6707NSb);
                    60H r4 = jrn.A00;
                    csz.A0t(r4, Fv2.A00(6));
                    2Cp.A01(r4, r3);
                    return;
                }
                return;
            case 14:
                6BW r10 = (6BW) ((MailboxNullable) obj).value;
                if (r10 != null) {
                    K5f k5f = (K5f) this.A03;
                    JEb jEb = (JEb) this.A01;
                    long j7 = this.A00;
                    FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A02;
                    int integer = r10.resultSet.getInteger(0, 0);
                    if (integer == 0) {
                        k5f.A0E.A03("report_completed");
                        feedbackReportFragment.A1u(jEb);
                        return;
                    }
                    if (integer == 1) {
                        K5f.A02(k5f, jEb, (Throwable) null);
                        return;
                    }
                    if (integer == 2) {
                        K67 k67 = k5f.A07;
                        FbUserSession fbUserSession = k5f.A01;
                        ThreadKey threadKey = k5f.A0H;
                        String strValueOf2 = String.valueOf(j7);
                        AOx aOx = k5f.A0A;
                        AOv aOv = k5f.A0B.A0A;
                        csz.A0a(aOv);
                        k67.A0C(fbUserSession, aOx, threadKey, aOv, strValueOf2, strValueOf2);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                int i5 = ((990) obj).A00;
                k3e = (K3E) this.A03;
                boolean z2 = k3e.A09;
                if (i5 == 0) {
                    if (z2) {
                        19I.A0H(k3e.A02);
                        FbUserSession fbUserSession2 = k3e.A00;
                        long j8 = this.A00;
                        csz.A0n(fbUserSession2);
                        Bx2.A0B(fbUserSession2, Long.valueOf(j8), 149, 110, 19);
                    }
                    ((Activity) this.A01).finish();
                    return;
                }
                if (z2) {
                    19I.A0H(k3e.A02);
                    B6W.A0E(k3e.A00, this.A00, true);
                }
                context = (Context) this.A02;
                activity = (Activity) this.A01;
                onClickListener = null;
                i = 2132028095;
                i2 = 2132028094;
                if (k3e.A09) {
                    i = 2132034837;
                    i2 = 2132034836;
                }
                K3E.A00(activity, context, onClickListener, k3e, i, i2);
                return;
            case 16:
                int i6 = ((990) obj).A00;
                k3e = (K3E) this.A03;
                19I.A0H(k3e.A02);
                FbUserSession fbUserSession3 = k3e.A00;
                long j9 = this.A00;
                csz.A0n(fbUserSession3);
                Long lValueOf = Long.valueOf(j9);
                if (i6 == 0) {
                    Bx2.A0B(fbUserSession3, lValueOf, 151, 110, 19);
                    ((Activity) this.A01).finish();
                    return;
                }
                Bx2.A0B(fbUserSession3, lValueOf, 152, 110, 19);
                context = (Context) this.A02;
                activity = (Activity) this.A01;
                onClickListener = null;
                i = 2132040018;
                i2 = 2132040017;
                K3E.A00(activity, context, onClickListener, k3e, i, i2);
                return;
            case 17:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                csz.A0n(mailboxNullable);
                int iA01 = 18n.A01((Number) mailboxNullable.value);
                K3E k3e2 = (K3E) this.A03;
                FbUserSession fbUserSession4 = k3e2.A00;
                19I r11 = 2rs.A00;
                int iPinnedChatLimit = Settings.pinnedChatLimit(18k.A09(18k.A0Z(fbUserSession4), 36597845826080627L));
                Context context2 = (Context) this.A02;
                if (iA01 < iPinnedChatLimit) {
                    long j10 = this.A00;
                    Activity activity2 = (Activity) this.A01;
                    ((J6L) 19I.A0F(k3e2.A06)).A01(KUE.A00, new KUW(activity2, context2, k3e2, 15, j10), (String) null, j10, 18k.A0E(19I.A00(k3e2.A03)));
                    return;
                }
                boolean z3 = k3e2.A09;
                int i7 = 2132028095;
                int i8 = 2132028094;
                if (z3) {
                    i7 = 2132034837;
                    i8 = 2132028091;
                }
                K3E.A00((Activity) this.A01, context2, (DialogInterface.OnClickListener) null, k3e2, i7, i8);
                if (z3) {
                    19I.A0H(k3e2.A02);
                    B6W.A0E(fbUserSession4, this.A00, true);
                    return;
                }
                return;
            case 18:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new Hr6(7, this.A00, this, this.A03);
                notificationScopeA0Z = null;
                str = "UpdateTeePublicKeyStore";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 19:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6L.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new HqX(this, 76, this.A00);
                str = "OptimisticUnpinThreadForCommunityUser";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
            case 20:
                long j11 = this.A00;
                r5 = (6Df) this.A03;
                objDispatchOJOO = MailboxProfileSheetJNI.dispatchOJOO(0, j11, obj, HqT.A01(this, r5, 110));
                Fv4.A1X(r5, (NativeHolder) objDispatchOJOO, this.A02);
                return;
            case 21:
                long j12 = this.A00;
                r5 = (6Df) this.A03;
                objDispatchOJOO = MailboxThreadSubscriptionsJNI.dispatchOJOO(0, j12, obj, HqT.A01(this, r5, 121));
                Fv4.A1X(r5, (NativeHolder) objDispatchOJOO, this.A02);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                hr6 = new Hr6(9, this.A00, this, this.A03);
                notificationScopeA0Z = null;
                str = "MsgrThreadSubsDispatchRemoveMulti";
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i3, i4, notificationScopeA0Z, str, hr6);
                return;
        }
    }

    public KUW(30y r1, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, int i, long j) {
        this.$t = i;
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = j;
        this.A01 = r1;
    }

    public KUW(int i, long j, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A00 = j;
        this.A03 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    public KUW(30y r1, MailboxFutureImpl mailboxFutureImpl, List list, int i, long j) {
        this.$t = i;
        if (3 - i != 0) {
            this.A02 = mailboxFutureImpl;
            this.A00 = j;
            this.A03 = list;
        } else {
            this.A03 = mailboxFutureImpl;
            this.A00 = j;
            this.A02 = list;
        }
        this.A01 = r1;
    }
}
