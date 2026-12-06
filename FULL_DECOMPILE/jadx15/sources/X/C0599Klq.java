package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.qpl.message_search.events.SearchInConversationQuerySearchEnd;
import com.facebook.messaging.analytics.search.perf.qpl.message_search.events.SearchInConversationQuerySearchServerRequest;
import com.facebook.messaging.analytics.search.perf.qpl.message_search.events.SearchInConversationQuerySearchServerResponse;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardFragment;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardUserInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0599Klq extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0599Klq(int i, Object obj, Object obj2, Object obj3, boolean z) {
        super(1);
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
        this.A03 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:40:0x0130  */
    /* JADX WARN: Code duplicated, block: B:44:0x014e  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        5mG r3;
        SearchInConversationQuerySearchEnd searchInConversationQuerySearchServerRequest;
        boolean z;
        Integer num;
        switch (this.$t) {
            case 0:
                1R7 r1 = Fv3.A0L(obj);
                IzT izT = (IzT) this.A02;
                ImmutableSet immutableSet = IzT.A0C;
                String str = izT.A0A;
                String str2 = izT.A09;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                new Jo4(r1.A00(), fbUserSession, new KNb(18l.A08(r1.A00()), fbUserSession, izT.A02, izT, str, str2), (MigColorScheme) this.A00, this.A03).A00.A01();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ProfileCardUserInfo profileCardUserInfo = (ProfileCardUserInfo) obj;
                if (profileCardUserInfo != null) {
                    JsE jsE = (JsE) this.A02;
                    19I.A0H(jsE.A01);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    Context context = (Context) this.A00;
                    boolean z2 = this.A03;
                    FragmentActivity fragmentActivity = (FragmentActivity) 02u.A00(context, FragmentActivity.class);
                    if (fragmentActivity != null) {
                        0YG r4 = 18k.A0N(fragmentActivity);
                        09m r0 = r4.A0a("ProfileCardFragment");
                        if (r0 != null) {
                            r0.A1P();
                        }
                        JDr jDr = z2 ? JDr.A03 : JDr.A02;
                        ProfileCardFragment profileCardFragment = new ProfileCardFragment();
                        Fv3.A1H(profileCardFragment, 4HW.A1b("style", jDr, 02y.A00("user_info", profileCardUserInfo)));
                        r4.A1P(new V23(fragmentActivity, fbUserSession2, profileCardFragment, jsE, profileCardUserInfo), fragmentActivity, "profile_card_fragment");
                        HqD.A18(profileCardFragment, r4, "ProfileCardFragment");
                    }
                } else {
                    4df.A04(000.A00(224), "Failed to fetch user info, not showing profile card", new Object[0]);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                5ll r10 = (5ll) obj;
                csz.A0q(r10, 0);
                2Ae r5 = (2Ae) this.A00;
                csz.A0p(r5);
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                boolean z3 = this.A03;
                AtomicInteger atomicInteger = (AtomicInteger) this.A02;
                Integer num2 = r10.A00;
                if (num2 == null) {
                    csz.A0x("loadingState");
                    throw 0S4.createAndThrow();
                }
                int iIntValue = num2.intValue();
                if (iIntValue == 0) {
                    r3 = 1KK.A00(fbUserSession3);
                    searchInConversationQuerySearchServerRequest = new SearchInConversationQuerySearchServerRequest();
                } else if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        r3 = 1KK.A00(fbUserSession3);
                        searchInConversationQuerySearchServerRequest = new SearchInConversationQuerySearchEnd(z3 ? 0Rv.A0N : 0Rv.A0C, atomicInteger.get());
                    }
                    z = r10.A02;
                    num = r10.A00;
                    if (num != null) {
                        csz.A0x("loadingState");
                        throw 0S4.createAndThrow();
                    }
                    61V.A0F(r5, num, r10.A01, z);
                } else {
                    r3 = 1KK.A00(fbUserSession3);
                    searchInConversationQuerySearchServerRequest = new SearchInConversationQuerySearchServerResponse();
                }
                r3.FOQ(searchInConversationQuerySearchServerRequest);
                z = r10.A02;
                num = r10.A00;
                if (num != null) {
                    csz.A0x("loadingState");
                    throw 0S4.createAndThrow();
                }
                61V.A0F(r5, num, r10.A01, z);
                break;
                break;
            case 3:
                try {
                    ((7cR) this.A01).A00.setFuture((ListenableFuture) ((Function1) this.A00).invoke(obj));
                } catch (Throwable th) {
                    ((7cR) this.A02).A00.setException(th);
                    if (this.A03) {
                        throw th;
                    }
                }
                break;
            default:
                EsQ esQ = (EsQ) obj;
                csz.A0n(esQ);
                boolean z4 = this.A03;
                esQ.A01(XYn.A01(new Fli(1, this.A01, this.A02, this.A00, z4), 1615061246));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0599Klq(7cR r2, 7cR r3, Function1 function1) {
        super(1);
        this.$t = 3;
        this.A00 = function1;
        this.A02 = r2;
        this.A03 = false;
        this.A01 = r3;
    }
}
