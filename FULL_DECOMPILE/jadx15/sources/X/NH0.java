package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.user.model.User;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NH0 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NH0(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i, boolean z) {
        super(2, r6);
        this.$t = i;
        this.A05 = str;
        this.A04 = obj3;
        this.A03 = obj2;
        this.A06 = z;
        this.A02 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        String str;
        Object obj2;
        Object obj3;
        boolean z;
        Object obj4;
        int i;
        switch (this.$t) {
            case 0:
                str = this.A05;
                obj2 = this.A04;
                obj4 = this.A02;
                z = this.A06;
                obj3 = this.A03;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = this.A05;
                obj2 = this.A04;
                obj3 = this.A03;
                z = this.A06;
                obj4 = this.A02;
                i = 1;
                break;
            default:
                Object obj5 = this.A04;
                return new NH0(this.A02, this.A03, obj5, this.A05, r10, 2, this.A06);
        }
        NH0 nh0 = new NH0(obj4, obj3, obj2, str, r10, i, z);
        nh0.A01 = obj;
        return nh0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:45:0x024a A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        1HI r5;
        long jA0J;
        Object objCollect;
        long jA0J2;
        990 r3;
        String str;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                Object obj2 = this.A01;
                r5 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                String str2 = this.A05;
                csz.A0q(str2, 0);
                graphQlQueryParamSetA0Q.A06("id", str2);
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = (AiBotImmersivePreviewFetchService) this.A04;
                AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService);
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                graphQlQueryParamSetA0Q.A04("is_voice_enabled", 18m.A0O(18k.A0X(fbUserSession, 0), 72341044699799458L));
                1ck r6 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(LUR.class, "ImmersiveThreadAiGroupActivityInfo", (String) null, "fbandroid", NJR.A00, 591158609, 0, 3806752545L, 3806752545L, false));
                if (this.A06) {
                    AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService);
                    r6.A0E(18k.A0J(18l.A0M(fbUserSession), 72621171061424735L));
                    AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService);
                    jA0J2 = 18k.A0J(18k.A0X(fbUserSession, 0), 72621171061490272L);
                } else {
                    jA0J2 = 0;
                }
                r6.A0D(jA0J2);
                C6351NCa c6351NCaA02 = AiBotImmersivePreviewFetchService.A02(fbUserSession, r6, aiBotImmersivePreviewFetchService);
                C6364NCn c6364NCn = new C6364NCn(0, obj2, fbUserSession, this.A03);
                this.A01 = null;
                this.A00 = 1;
                objCollect = c6351NCaA02.collect(c6364NCn, this);
                if (objCollect == r5) {
                    return r5;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                Object obj3 = this.A01;
                r5 = 1HI.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
                String str3 = this.A05;
                csz.A0q(str3, 0);
                graphQlQueryParamSetA0Q2.A06("id", str3);
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService2 = (AiBotImmersivePreviewFetchService) this.A04;
                AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService2);
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                graphQlQueryParamSetA0Q2.A04("is_voice_enabled", Boolean.valueOf(18k.A1Y(18l.A0M(fbUserSession2), 72339696091074272L)));
                AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService2);
                graphQlQueryParamSetA0Q2.A05(Yor.A00(36), 7Br.A0v(18k.A09(18l.A0N(fbUserSession2, 0), 36601513728022284L)));
                AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService2);
                graphQlQueryParamSetA0Q2.A05(Yor.A00(495), 7Br.A0v(18k.A09(1B2.A09(), 36601513728087821L)));
                1ck r4 = 7Br.A0O(graphQlQueryParamSetA0Q2, new 1cj(ZYx.class, "ImmersiveThreadAiBotInfo", (String) null, "fbandroid", cBp.A00, -5307283, 0, 1449924345L, 1449924345L, false));
                if (this.A06) {
                    AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService2);
                    r4.A0E(18k.A0J(18l.A0M(fbUserSession2), 72621171061424735L));
                    AiBotImmersivePreviewFetchService.A08(aiBotImmersivePreviewFetchService2);
                    jA0J = 18k.A0J(1B2.A06(), 72621171061490272L);
                } else {
                    jA0J = 0;
                }
                r4.A0D(jA0J);
                AiBotImmersivePreviewFetchService.A01(aiBotImmersivePreviewFetchService2).A07("graphql_query_start");
                C6351NCa c6351NCaA03 = AiBotImmersivePreviewFetchService.A02(fbUserSession2, r4, aiBotImmersivePreviewFetchService2);
                FLJ flj = new FLJ(3, this.A02, fbUserSession2, aiBotImmersivePreviewFetchService2, obj3);
                this.A01 = null;
                this.A00 = 1;
                objCollect = c6351NCaA03.collect(flj, this);
                if (objCollect == r5) {
                    return r5;
                }
                return Unit.INSTANCE;
            default:
                1HI r7 = 1HI.A02;
                int i3 = this.A00;
                boolean z = false;
                if (i3 != 0) {
                    if (i3 != 1) {
                        04M.A01(objA01);
                    } else {
                        04M.A01(objA01);
                    }
                    r3 = (990) objA01;
                    if (r3.A00 == 0) {
                        z = true;
                        str = "opt_in_success";
                    } else {
                        str = "opt_in_failure";
                    }
                    CuckooApiManager.A01(str, r3.A01, r3.A02);
                    return Boolean.valueOf(z);
                }
                04M.A01(objA01);
                CuckooApiManager.A01("opt_in", (Integer) null, (String) null);
                CuckooApiManager cuckooApiManager = (CuckooApiManager) this.A04;
                String str4 = ((User) cuckooApiManager.A02.get()).A18;
                csz.A0a(str4);
                MailboxFutureImpl mailboxFutureImplA00 = ((1nq) 19I.A0F(cuckooApiManager.A00)).A00(str4);
                this.A01 = null;
                this.A00 = 1;
                objA01 = 4lh.A01(mailboxFutureImplA00, this);
                if (objA01 == r7) {
                    return r7;
                }
                Number number = (Number) ((MailboxNullable) objA01).value;
                if (number != null) {
                    Integer numA0v = 7Br.A0v(number.intValue());
                    Gjn gjnA00 = CuckooApiManager.A00((CuckooApiManager) this.A04);
                    int iIntValue = numA0v.intValue();
                    List list = (List) this.A02;
                    4qj r1 = gjnA00.A04(this.A05, list, iIntValue, ((dur) this.A03).ordinal(), this.A06).A01;
                    this.A01 = null;
                    this.A00 = 2;
                    objA01 = 4lh.A01(r1, this);
                    if (objA01 == r7) {
                        return r7;
                    }
                    r3 = (990) objA01;
                    if (r3.A00 == 0) {
                        z = true;
                        str = "opt_in_success";
                    } else {
                        str = "opt_in_failure";
                    }
                    CuckooApiManager.A01(str, r3.A01, r3.A02);
                } else {
                    0sS.A0E(Nc0.A00(259), "Failed to fetch wa device id");
                    CuckooApiManager.A01("opt_in_failure", (Integer) null, "Failed to fetch wa device id");
                }
                return Boolean.valueOf(z);
        }
    }
}
