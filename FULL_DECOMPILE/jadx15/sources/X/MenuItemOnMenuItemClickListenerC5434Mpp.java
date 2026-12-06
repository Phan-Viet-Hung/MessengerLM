package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.xma.topicsubscription.TopicSubscriptionDigestBottomSheet;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mpp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MenuItemOnMenuItemClickListenerC5434Mpp implements MenuItem.OnMenuItemClickListener {
    public final int $t;
    public final Object A00;

    public MenuItemOnMenuItemClickListenerC5434Mpp(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        String str;
        String str2;
        String string;
        String str3;
        String string2;
        ThreadKey threadKeyA0S;
        Long lValueOf;
        switch (this.$t) {
            case 0:
                4HW.A1R(this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet = (TopicSubscriptionDigestBottomSheet) this.A00;
                C5227Mk6 c5227Mk6A03 = TopicSubscriptionDigestBottomSheet.A03(topicSubscriptionDigestBottomSheet);
                if (c5227Mk6A03 != null) {
                    C5227Mk6.A00(c5227Mk6A03, null, null, null, TopicSubscriptionDigestBottomSheet.A05(topicSubscriptionDigestBottomSheet), "positive", 130, 0);
                }
                Context context = topicSubscriptionDigestBottomSheet.getContext();
                if (context != null) {
                    ThreadKey threadKeyA0S2 = HqA.A0S(topicSubscriptionDigestBottomSheet.A07);
                    str = "TopicSubscriptionDigestBottomSheet";
                    if (threadKeyA0S2 == null) {
                        str2 = "threadKey missing, cannot submit feedback";
                    } else {
                        Bundle bundle = ((Fragment) topicSubscriptionDigestBottomSheet).mArguments;
                        if (bundle == null || (string2 = bundle.getString("bot_response_id")) == null) {
                            str2 = "botResponseId missing, cannot submit feedback";
                        } else {
                            try {
                                new 5FK(((BaseMigBottomSheetDialogFragment) topicSubscriptionDigestBottomSheet).fbUserSession, context).A01(threadKeyA0S2, new AiBotFeedbackParams(0Rv.A1P, string2, (String) null, (String) null, false), false);
                                ((Hqk) 19I.A0F(topicSubscriptionDigestBottomSheet.A03)).A00(context, 2132039752);
                            } catch (Exception e) {
                                e = e;
                                str3 = "Failed to submit feedback";
                                0sS.A0I(str, str3, e);
                                return true;
                            }
                        }
                    }
                    0sS.A0F(str, str2);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet2 = (TopicSubscriptionDigestBottomSheet) this.A00;
                C5227Mk6 c5227Mk6A04 = TopicSubscriptionDigestBottomSheet.A03(topicSubscriptionDigestBottomSheet2);
                if (c5227Mk6A04 != null) {
                    C5227Mk6.A00(c5227Mk6A04, null, null, null, TopicSubscriptionDigestBottomSheet.A05(topicSubscriptionDigestBottomSheet2), ANQ.A00(323), 130, 0);
                }
                Context context2 = topicSubscriptionDigestBottomSheet2.getContext();
                if (context2 != null) {
                    ThreadKey threadKeyA0S3 = HqA.A0S(topicSubscriptionDigestBottomSheet2.A07);
                    str = "TopicSubscriptionDigestBottomSheet";
                    if (threadKeyA0S3 == null) {
                        str2 = "threadKey missing, cannot launch feedback";
                    } else {
                        Bundle bundle2 = ((Fragment) topicSubscriptionDigestBottomSheet2).mArguments;
                        if (bundle2 == null || (string = bundle2.getString("bot_response_id")) == null) {
                            str2 = "botResponseId missing, cannot launch feedback";
                        } else {
                            try {
                                new 5FK(((BaseMigBottomSheetDialogFragment) topicSubscriptionDigestBottomSheet2).fbUserSession, context2).A00(threadKeyA0S3, new AiBotFeedbackParams(0Rv.A1P, string, (String) null, (String) null, false), false);
                            } catch (Exception e2) {
                                e = e2;
                                str3 = "Failed to launch feedback";
                                0sS.A0I(str, str3, e);
                                return true;
                            }
                        }
                    }
                    0sS.A0F(str, str2);
                }
                break;
            default:
                TopicSubscriptionDigestBottomSheet topicSubscriptionDigestBottomSheet3 = (TopicSubscriptionDigestBottomSheet) this.A00;
                C5227Mk6 c5227Mk6A05 = TopicSubscriptionDigestBottomSheet.A03(topicSubscriptionDigestBottomSheet3);
                if (c5227Mk6A05 != null) {
                    C5227Mk6.A00(c5227Mk6A05, null, null, null, TopicSubscriptionDigestBottomSheet.A05(topicSubscriptionDigestBottomSheet3), "manage", 130, 0);
                }
                Context context3 = topicSubscriptionDigestBottomSheet3.getContext();
                if (context3 != null) {
                    FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) topicSubscriptionDigestBottomSheet3).fbUserSession;
                    if ((fbUserSession instanceof InterfaceC6707NSb) && fbUserSession != null && (threadKeyA0S = HqA.A0S(topicSubscriptionDigestBottomSheet3.A07)) != null) {
                        Bundle bundle3 = ((Fragment) topicSubscriptionDigestBottomSheet3).mArguments;
                        if (bundle3 != null) {
                            lValueOf = Long.valueOf(bundle3.getLong("subscription_id", 0L));
                            if (lValueOf.longValue() == 0) {
                                lValueOf = null;
                            }
                        } else {
                            lValueOf = null;
                        }
                        Bundle bundle4 = ((Fragment) topicSubscriptionDigestBottomSheet3).mArguments;
                        String string3 = bundle4 != null ? bundle4.getString(Fv2.A00(16)) : null;
                        Bundle bundle5 = ((Fragment) topicSubscriptionDigestBottomSheet3).mArguments;
                        String string4 = bundle5 != null ? bundle5.getString("topic_emoji") : null;
                        FragmentActivity activity = topicSubscriptionDigestBottomSheet3.getActivity();
                        String string5 = threadKeyA0S.toString();
                        boolean zA1G = threadKeyA0S.A1G();
                        7HZ r2 = 7HZ.A0w;
                        String strA0p = lValueOf != null ? 18l.A0p(lValueOf) : null;
                        csz.A0o(string5);
                        M9A m9a = new M9A(fbUserSession, 0Rv.A00, 16);
                        m9a.A01 = fbUserSession;
                        m9a.A03 = string5;
                        m9a.A06 = zA1G;
                        m9a.A00 = r2;
                        m9a.A02 = strA0p;
                        m9a.A05 = string3;
                        m9a.A04 = string4;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC4944MeE.A00(context3, 1Y8.A08(m9a, 18j.A00(556), new C6609NOg()), CdsBottomSheetDimmingBehaviour.A00(context3, 1.0f), fbUserSession, new NMQ(context3, activity, m9a));
                        topicSubscriptionDigestBottomSheet3.A1O();
                        break;
                    }
                }
                break;
        }
        return true;
    }
}
