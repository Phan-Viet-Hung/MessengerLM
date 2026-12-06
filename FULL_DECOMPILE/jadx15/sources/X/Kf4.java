package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.closefriendsfeed.badging.CloseFriendsFeedBadgeDataSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.SingletonImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf4 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, 5Bx r7, int i) {
        super(2, r7);
        this.$t = i;
        this.A05 = obj3;
        this.A04 = obj;
        this.A03 = obj2;
        this.A02 = obj4;
        this.A01 = obj5;
    }

    public final 5Bx create(Object obj, 5Bx r14) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        int i2;
        switch (this.$t) {
            case 0:
                return new Kf4(this.A04, this.A05, r14, 0);
            case TonePalette.NEUTRAL /* 1 */:
                obj8 = this.A04;
                obj6 = this.A05;
                obj9 = this.A01;
                obj7 = this.A03;
                obj10 = this.A02;
                i2 = 1;
                return new Kf4(obj8, obj7, obj6, obj10, obj9, r14, i2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Kf4 kf4 = new Kf4(this.A04, this.A05, r14, 2);
                kf4.A01 = obj;
                return kf4;
            case 3:
                obj6 = this.A05;
                obj8 = this.A04;
                obj7 = this.A03;
                obj10 = this.A02;
                obj9 = this.A01;
                i2 = 3;
                return new Kf4(obj8, obj7, obj6, obj10, obj9, r14, i2);
            case 4:
                obj6 = this.A05;
                obj8 = this.A04;
                obj10 = this.A02;
                obj7 = this.A03;
                obj9 = this.A01;
                i2 = 4;
                return new Kf4(obj8, obj7, obj6, obj10, obj9, r14, i2);
            case 5:
                obj2 = this.A02;
                obj3 = this.A01;
                obj5 = this.A05;
                obj4 = this.A04;
                i = 5;
                return new Kf4(obj4, obj3, obj5, obj2, r14, i);
            case 6:
                obj6 = this.A05;
                obj7 = this.A03;
                obj8 = this.A04;
                obj9 = this.A01;
                obj10 = this.A02;
                i2 = 6;
                return new Kf4(obj8, obj7, obj6, obj10, obj9, r14, i2);
            case 7:
                obj2 = this.A02;
                obj3 = this.A01;
                obj4 = this.A04;
                obj5 = this.A05;
                i = 7;
                return new Kf4(obj4, obj3, obj5, obj2, r14, i);
            default:
                Kf4 kf5 = new Kf4((FbUserSession) this.A04, (5Mf) this.A01, (Jku) this.A05, r14);
                kf5.A02 = obj;
                return kf5;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:123:0x0374 A[Catch: Exception -> 0x0394, CancellationException -> 0x03d1, TryCatch #5 {CancellationException -> 0x03d1, Exception -> 0x0394, blocks: (B:120:0x036b, B:121:0x036e, B:123:0x0374, B:125:0x0384, B:114:0x0355, B:115:0x0358, B:117:0x035e, B:111:0x0342), top: B:181:0x0333 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b1 A[Catch: all -> 0x03ce, TRY_LEAVE, TryCatch #4 {, blocks: (B:136:0x03ad, B:138:0x03b1, B:142:0x03b7, B:145:0x03c0), top: B:180:0x03ad }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0119  */
    /* JADX WARN: Code duplicated, block: B:99:0x0325 A[RETURN] */
    public final Object invokeSuspend(Object obj) throws Exception {
        boolean z;
        HtJ htJ;
        Object obj2;
        JR8 jr8;
        FbUserSession fbUserSession;
        boolean z2;
        1HI r1;
        DRE hqR;
        Object objA00;
        3ET r3;
        8Jm r6;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                1HI r2 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        04M.A01(objA01);
                    } else {
                        if (i != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA01);
                    }
                    r6 = new 8Jm(Unit.INSTANCE);
                    if (!(r6 instanceof 8Jm)) {
                        if (r6 instanceof M4F) {
                            throw 18k.A1A();
                        }
                        0sS.A0E("MemuSettingFragmentViewModel", "Failed to delete extended capture images");
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                JK4 jk4 = (JK4) ((Hvb) this.A05).A05.getValue();
                List list = (List) this.A04;
                this.A00 = 1;
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                1bk r8 = new 1bk(131);
                FbUserSessionImpl fbUserSessionImpl = jk4.A00;
                r8.A0F("user_id", fbUserSessionImpl.A02);
                csz.A0q(list, 0);
                r8.A0G("photo_ids", list);
                graphQlQueryParamSetA0Q.A01(r8, "data");
                1dx r7 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(ITw.class, "DeleteMEmuProfilePhotos", (String) null, (String) null, "fbandroid", C0477Kgy.A00, 128679080, 0, 3711848541L, 3711848541L, false));
                csz.A0q(fbUserSessionImpl, 0);
                5tF r9 = 1dJ.A00(fbUserSessionImpl);
                1HQ r4 = 7Bt.A17(this, 1);
                KGe.A00(new Hqy(r4, 3), r9, r7, r4, 4);
                objA01 = r4.A0F();
                if (objA01 == r2) {
                    return r2;
                }
                r6 = (afs) objA01;
                Object obj3 = this.A05;
                if (r6 instanceof 8Jm) {
                    Set setA1Z = QJb.A1Z((Iterable) r6.A00);
                    3CK r5 = 1EX.A01();
                    HqR hqR2 = new HqR(setA1Z, obj3, (5Bx) null, 13);
                    this.A01 = null;
                    this.A02 = null;
                    this.A03 = null;
                    this.A00 = 2;
                    if (1G9.A00(this, r5, hqR2) == r2) {
                        return r2;
                    }
                    r6 = new 8Jm(Unit.INSTANCE);
                } else if (!(r6 instanceof M4F)) {
                    throw 18k.A1A();
                }
                if (!(r6 instanceof 8Jm)) {
                    if (r6 instanceof M4F) {
                        throw 18k.A1A();
                    }
                    0sS.A0E("MemuSettingFragmentViewModel", "Failed to delete extended capture images");
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r10 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(objA01);
                    OnDemandControllerManager onDemandControllerManager = (OnDemandControllerManager) ANS.A0j(this.A02);
                    2Fj r11 = 2Fj.A05;
                    InterstitialTrigger interstitialTrigger = ThreadViewOnDemandBannerImplementation.A07;
                    if (interstitialTrigger == null) {
                        csz.A0x("interstitialTrigger");
                        throw 0S4.createAndThrow();
                    }
                    C0207KVh c0207KVh = (C0207KVh) this.A04;
                    this.A00 = 1;
                    objA01 = OnDemandControllerManager.A01(interstitialTrigger, c0207KVh, onDemandControllerManager, r11, this);
                    if (objA01 == r10) {
                        return r10;
                    }
                } else {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) objA01;
                ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = (ThreadViewOnDemandBannerImplementation) this.A05;
                if (threadViewOnDemandBannerImplementation.A01 && quickPromotionDefinition != null && 18k.A1Y((5k2) this.A01, 36316362259442078L)) {
                    ((InterfaceC0807Kpx) this.A03).FLs(ThreadViewOnDemandBannerImplementation.A00(threadViewOnDemandBannerImplementation, (InterfaceC0807Kpx) this.A03, quickPromotionDefinition));
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                5Bi r12 = (5Bi) this.A01;
                1HI r13 = 1HI.A02;
                int i3 = this.A00;
                try {
                    if (i3 == 0) {
                        04M.A01(objA01);
                        CloseFriendsFeedBadgeDataSource closeFriendsFeedBadgeDataSource = (CloseFriendsFeedBadgeDataSource) this.A05;
                        r3 = ((34y) 19I.A0F(closeFriendsFeedBadgeDataSource.A01)).A00(0ZN.A00());
                        GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
                        String strA00 = 7Bq.A00(495);
                        String strA01 = ((Rad) 195.A02(166000)).A00();
                        String str = null;
                        if (strA01.length() > 0) {
                            str = strA01;
                        }
                        String strA0a = 001.A0a();
                        072 r14 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "client_badge_count");
                        HqE.A19(r14, strA0a, (Object) null, str, strA00);
                        GraphQlQueryParamSet.A00(r14, graphQlQueryParamSetA0Q2, "query_context");
                        1ck r15 = ANU.A03(graphQlQueryParamSetA0Q2, new 1cj(IWQ.class, "CloseFriendsFeedBadgeLiveQuery", (String) null, "fbandroid", C0491Khm.A00, 859426011, 0, 3992184403L, 3992184403L, false), false);
                        ((3D3) r15).A01 = 2;
                        r3.A07((FbUserSession) this.A04, new KGe(r12, 7), new Hqy(r12, 8), r15, "close_friends_feed_badge_live", 19I.A0G(closeFriendsFeedBadgeDataSource.A00));
                        HqK hqKA06 = HqK.A06(43);
                        this.A01 = null;
                        this.A02 = r3;
                        this.A03 = null;
                        this.A00 = 1;
                        if (2D9.A00(this, hqKA06, r12) == r13) {
                            return r13;
                        }
                    } else {
                        if (i3 != 1) {
                            throw 18k.A0i();
                        }
                        r3 = (3ET) this.A02;
                        04M.A01(objA01);
                    }
                    r3.A0C("close_friends_feed_badge_live");
                    r3.A09();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    r3.A0C("close_friends_feed_badge_live");
                    r3.A09();
                    throw th;
                }
            case 3:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                AdvancedCryptoThreadOpener.A01((Context) this.A04, (ThreadKey) this.A03, (AdvancedCryptoThreadOpener) this.A05, (7HF) this.A02, (Long) this.A01);
                return Unit.INSTANCE;
            case 4:
                r1 = 1HI.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A05;
                Context context = (Context) this.A04;
                SingletonImmutableSet singletonImmutableSet = new SingletonImmutableSet(this.A02);
                7HF r16 = (7HF) this.A03;
                Long l = (Long) this.A01;
                this.A00 = 1;
                objA00 = AdvancedCryptoThreadOpener.A00(context, advancedCryptoThreadOpener, r16, singletonImmutableSet, l, (String) null, this);
                if (objA00 == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case 5:
                r1 = 1HI.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 == 1) {
                        04M.A01(objA01);
                    } else {
                        04M.A01(objA01);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                MessengerScheduleMessageSender messengerScheduleMessageSender = (MessengerScheduleMessageSender) this.A02;
                String str2 = ((C4431MPg) this.A01).A03;
                this.A00 = 1;
                objA01 = messengerScheduleMessageSender.A02(str2, this);
                if (objA01 == r1) {
                    return r1;
                }
                boolean z3 = objA01 instanceof 8Jm;
                3CK r17 = 1EX.A01();
                if (z3) {
                    hqR = new DRE(this.A05, this.A01, (5Bx) null, 4);
                    this.A03 = null;
                    this.A00 = 2;
                } else {
                    hqR = new HqR(this.A04, this.A01, (5Bx) null, 43);
                    this.A03 = null;
                    this.A00 = 3;
                }
                objA00 = 1G9.A00(this, r17, hqR);
                if (objA00 == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case 6:
                1HI r18 = 1HI.A02;
                int i6 = this.A00;
                boolean z4 = false;
                try {
                    if (i6 != 0) {
                        if (i6 == 1) {
                            04M.A01(objA01);
                        } else {
                            if (i6 != 2) {
                                throw 18k.A0i();
                            }
                            04M.A01(objA01);
                        }
                        if (001.A1V(objA01)) {
                            fbUserSession = ((HtJ) this.A05).A04;
                            z2 = false;
                            csz.A0q(fbUserSession, 0);
                            if (4yb.A03(fbUserSession) && 18k.A1Y(1B2.A06(), 72342784165294478L)) {
                                z2 = true;
                            }
                            z = z2;
                        }
                        htJ = (HtJ) this.A05;
                        obj2 = this.A01;
                        jr8 = (JR8) this.A02;
                        synchronized (htJ) {
                            if (htJ.A0t != obj2) {
                                return Unit.INSTANCE;
                            }
                            if (z && 4yb.A02(htJ.A04)) {
                                z4 = true;
                            }
                            jr8.A04 = z4;
                            Unit unit = Unit.INSTANCE;
                            HtJ.A00(htJ.A04, htJ, 0Rv.A0j, (Integer) null);
                            return unit;
                        }
                    }
                    04M.A01(objA01);
                    FbUserSession fbUserSession2 = ((HtJ) this.A05).A04;
                    ThreadKey threadKey = (ThreadKey) this.A03;
                    this.A00 = 1;
                    objA01 = Gzd.A00(fbUserSession2, threadKey, this);
                    if (objA01 == r18) {
                        return r18;
                    }
                    if (001.A1V(objA01)) {
                        InterfaceC0790Kpf interfaceC0790Kpf = (InterfaceC0790Kpf) this.A04;
                        this.A00 = 2;
                        objA01 = interfaceC0790Kpf.AUQ(this);
                        if (objA01 == r18) {
                            return r18;
                        }
                        if (001.A1V(objA01)) {
                            fbUserSession = ((HtJ) this.A05).A04;
                            z2 = false;
                            csz.A0q(fbUserSession, 0);
                            if (4yb.A03(fbUserSession)) {
                                z2 = true;
                            }
                            if (z2) {
                            }
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    0sS.A0I("ThreadSettingsLiveData", "Failed to load Moments New badge eligibility", e2);
                }
                htJ = (HtJ) this.A05;
                obj2 = this.A01;
                jr8 = (JR8) this.A02;
                synchronized (htJ) {
                    if (htJ.A0t != obj2) {
                        return Unit.INSTANCE;
                    }
                    if (z) {
                        z4 = true;
                    }
                    jr8.A04 = z4;
                    Unit unit2 = Unit.INSTANCE;
                    HtJ.A00(htJ.A04, htJ, 0Rv.A0j, (Integer) null);
                    return unit2;
                }
            case 7:
                1HI r19 = 1HI.A02;
                int i7 = this.A00;
                try {
                    if (i7 == 0) {
                        04M.A01(objA01);
                        2Sp r20 = ((2Sn) 190.A03(114909)).A00((Context) this.A04, (FbUserSession) this.A01, (UserKey) this.A02);
                        this.A03 = null;
                        this.A00 = 1;
                        objA01 = 4li.A00(r20.A00(), this);
                        if (objA01 == r19) {
                            return r19;
                        }
                    } else {
                        if (i7 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA01);
                    }
                    return (User) objA01;
                } catch (Exception e3) {
                    if (!(e3 instanceof ExecutionException) && !(e3 instanceof B58) && !(e3 instanceof C0410Kdf)) {
                        throw e3;
                    }
                    DirectReports.A01("MessengerBlockUserFromMenuItem", "opFetchUserByKey failed");
                    return null;
                }
            default:
                5Bi r21 = (5Bi) this.A02;
                r1 = 1HI.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                HqV hqV = new HqV(((5tF) HqA.A0f(this.A04, 65620)).Ank(new KGe(r21, 27), new Hqy(r21, 17), (5Mf) this.A01, 19I.A0G(((Jku) this.A05).A00)), 63);
                this.A02 = null;
                this.A03 = null;
                this.A00 = 1;
                objA00 = 2D9.A00(this, hqV, r21);
                if (objA00 == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf4(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A02 = obj4;
        this.A01 = obj2;
        this.A04 = obj;
        this.A05 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf4(FbUserSession fbUserSession, 5Mf r3, Jku jku, 5Bx r5) {
        super(2, r5);
        this.$t = 8;
        this.A04 = fbUserSession;
        this.A01 = r3;
        this.A05 = jku;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public Kf4(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A05 = obj2;
        this.A04 = obj;
    }
}
