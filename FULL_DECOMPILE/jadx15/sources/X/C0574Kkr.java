package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.notificationstab.event.NotificationsTabShimmer;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.adminassist.spammitigation.SpamMustacheTextImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kkr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0574Kkr extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0574Kkr(int i, Object obj, boolean z) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    public /* bridge */ /* synthetic */ Object invoke() {
        Window window;
        View decorView;
        View viewFindViewById;
        1CW r9;
        Long lA0e;
        String strA0j;
        String strValueOf;
        String str;
        ThreadKey threadKey;
        ParticipantInfo participantInfo;
        switch (this.$t) {
            case 0:
                Function1 function1 = ((Iv2) this.A00).A04;
                if (function1 != null) {
                    18l.A1V(!this.A01, function1);
                }
                return new 2ac(HqK.A06(27));
            case TonePalette.NEUTRAL /* 1 */:
                if (!this.A01) {
                    return null;
                }
                1KK.A00(((Ivv) this.A00).A01).FOQ(new NotificationsTabShimmer());
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                JkN jkN = (JkN) this.A00;
                Activity activityA0D = ((1PK) 19I.A0F(jkN.A00)).A0D();
                Boolean boolA0L = 001.A0L();
                if (activityA0D == null || activityA0D.isFinishing() || activityA0D.isDestroyed() || (window = activityA0D.getWindow()) == null || (decorView = window.getDecorView()) == null || (viewFindViewById = decorView.findViewById(R.id.content)) == null || !viewFindViewById.isAttachedToWindow()) {
                    return boolA0L;
                }
                HqC.A0o(jkN.A01).A05(viewFindViewById, 18m.A0H(), 18l.A0i(viewFindViewById.getResources(), this.A01 ? 2132036030 : 2132030869));
                return 001.A0M();
            case 3:
                K5y k5y = ((AdvancedCryptoSharedMediaTabContentImplementation) this.A00).A0E;
                boolean z = this.A01;
                if (!k5y.A0O) {
                    if (z) {
                        k5y.A0F((Function0) null, Km1.A04(k5y, 164));
                    } else {
                        K5y.A05(k5y, -1L);
                    }
                }
                return Unit.INSTANCE;
            default:
                boolean z2 = this.A01;
                SpamMustacheTextImplementation spamMustacheTextImplementation = (SpamMustacheTextImplementation) this.A00;
                if (z2) {
                    Bkg bkg = spamMustacheTextImplementation.A04;
                    ThreadSummary threadSummary = bkg.A05;
                    if (threadSummary != null) {
                        JmN jmN = spamMustacheTextImplementation.A05;
                        FbUserSession fbUserSession = spamMustacheTextImplementation.A02;
                        Context context = spamMustacheTextImplementation.A00;
                        Message message = bkg.A03;
                        long jGenerateNewFlowId = 7Bs.A0W(jmN.A03).generateNewFlowId(57147393);
                        0YG r7 = spamMustacheTextImplementation.A01;
                        Bkg bkg2 = spamMustacheTextImplementation.A04;
                        ThreadSummary threadSummary2 = bkg2.A05;
                        boolean z3 = false;
                        if (threadSummary2 != null && (participantInfo = bkg2.A03.A0U) != null) {
                            FbUserSession fbUserSession2 = spamMustacheTextImplementation.A02;
                            UserKey userKey = participantInfo.A0F;
                            csz.A0q(fbUserSession2, 0);
                            csz.A0f(userKey);
                            1DJ.A06(fbUserSession2, 98947);
                            if (2iq.A04(threadSummary2, userKey) != null) {
                                z3 = true;
                            }
                        }
                        HqD.A1P(fbUserSession, context, message, r7);
                        ((BjN) 19I.A0F(jmN.A02)).A03(r7, message, threadSummary, (Function0) null, jGenerateNewFlowId, z3);
                    }
                } else {
                    JmN jmN2 = spamMustacheTextImplementation.A05;
                    FbUserSession fbUserSession3 = spamMustacheTextImplementation.A02;
                    Context context2 = spamMustacheTextImplementation.A00;
                    MigColorScheme migColorSchemeCHq = spamMustacheTextImplementation.A03.CHq();
                    ThreadSummary threadSummary3 = spamMustacheTextImplementation.A04.A05;
                    String strA0j2 = null;
                    if (threadSummary3 != null) {
                        r9 = threadSummary3.A10;
                        lA0e = HqA.A0e(threadSummary3);
                    } else {
                        r9 = null;
                        lA0e = null;
                    }
                    if (lA0e == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String strA0p = 18l.A0p(lA0e);
                    if (threadSummary3 == null || (threadKey = threadSummary3.A0c) == null) {
                        strA0j = null;
                        if (threadSummary3 != null) {
                        }
                        strValueOf = String.valueOf(strA0j2);
                        str = spamMustacheTextImplementation.A04.A03.A1m;
                        if (str != null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        18m.A1A(fbUserSession3, context2, migColorSchemeCHq);
                        ((Jpu) 19I.A0F(jmN2.A00)).A00(context2, fbUserSession3, migColorSchemeCHq, r9, strA0p, strA0j, strValueOf, str);
                    } else {
                        strA0j = 18m.A0j(threadKey);
                    }
                    ThreadKey threadKey2 = threadSummary3.A0e;
                    if (threadKey2 != null) {
                        strA0j2 = 18m.A0j(threadKey2);
                    }
                    strValueOf = String.valueOf(strA0j2);
                    str = spamMustacheTextImplementation.A04.A03.A1m;
                    if (str != null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    18m.A1A(fbUserSession3, context2, migColorSchemeCHq);
                    ((Jpu) 19I.A0F(jmN2.A00)).A00(context2, fbUserSession3, migColorSchemeCHq, r9, strA0p, strA0j, strValueOf, str);
                }
                return Unit.INSTANCE;
        }
    }
}
