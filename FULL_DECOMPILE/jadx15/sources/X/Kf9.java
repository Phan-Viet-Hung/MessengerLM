package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.publicchats.join.repo.remote.JoinPublicBroadcastChatAndFollowCreatorRemoteDataSource;
import com.facebook.messaging.wellbeing.spectra.contacts.graphql.SpectraContactByFriendCodeFetcher;
import com.facebook.messaging.wellbeing.spectra.contacts.graphql.SpectraFriendRequestSender;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf9 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf9(Context context, AdvancedCryptoThreadOpener advancedCryptoThreadOpener, 7HF r4, ImmutableList immutableList, String str, 5Bx r7, int i) {
        super(2, r7);
        this.$t = i;
        this.A03 = advancedCryptoThreadOpener;
        this.A04 = context;
        if (2 - i != 0) {
            this.A05 = str;
            this.A02 = immutableList;
        } else {
            this.A02 = immutableList;
            this.A05 = str;
        }
        this.A01 = r4;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        int i;
        Kf9 kf9;
        AdvancedCryptoThreadOpener advancedCryptoThreadOpener;
        Context context;
        String str2;
        ImmutableList immutableList;
        7HF r6;
        int i2;
        Object obj5;
        String str3;
        Object obj6;
        Object obj7;
        Object obj8;
        int i3;
        switch (this.$t) {
            case 0:
                obj5 = this.A03;
                str3 = this.A05;
                obj6 = this.A02;
                obj7 = this.A04;
                obj8 = this.A01;
                i3 = 0;
                return new Kf9(obj7, obj5, obj6, obj8, str3, r13, i3);
            case TonePalette.NEUTRAL /* 1 */:
                kf9 = new Kf9((JKe) this.A03, (Iq0) this.A04, this.A05, r13);
                kf9.A01 = obj;
                return kf9;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A03;
                context = (Context) this.A04;
                immutableList = (ImmutableList) this.A02;
                str2 = this.A05;
                r6 = (7HF) this.A01;
                i2 = 2;
                return new Kf9(context, advancedCryptoThreadOpener, r6, immutableList, str2, r13, i2);
            case 3:
                advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A03;
                context = (Context) this.A04;
                str2 = this.A05;
                immutableList = (ImmutableList) this.A02;
                r6 = (7HF) this.A01;
                i2 = 3;
                return new Kf9(context, advancedCryptoThreadOpener, r6, immutableList, str2, r13, i2);
            case 4:
                kf9 = new Kf9((FbUserSession) this.A04, this.A05, r13);
                kf9.A01 = obj;
                return kf9;
            case 5:
                obj4 = this.A01;
                obj2 = this.A03;
                str = this.A05;
                obj3 = this.A04;
                i = 5;
                return new Kf9(obj3, obj4, obj2, str, r13, i);
            case 6:
                obj2 = this.A03;
                obj3 = this.A04;
                obj4 = this.A01;
                str = this.A05;
                i = 6;
                return new Kf9(obj3, obj4, obj2, str, r13, i);
            case 7:
                obj2 = this.A03;
                obj3 = this.A04;
                obj4 = this.A01;
                str = this.A05;
                i = 7;
                return new Kf9(obj3, obj4, obj2, str, r13, i);
            case 8:
                obj2 = this.A03;
                obj3 = this.A04;
                obj4 = this.A01;
                str = this.A05;
                i = 8;
                return new Kf9(obj3, obj4, obj2, str, r13, i);
            default:
                obj5 = this.A03;
                str3 = this.A05;
                obj6 = this.A02;
                obj7 = this.A04;
                obj8 = this.A01;
                i3 = 9;
                return new Kf9(obj7, obj5, obj6, obj8, str3, r13, i3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:109:0x0345  */
    /* JADX WARN: Code duplicated, block: B:153:0x0411 A[Catch: Exception -> 0x0426, TryCatch #3 {Exception -> 0x0426, blocks: (B:114:0x036c, B:115:0x036f, B:117:0x0375, B:118:0x0385, B:120:0x0389, B:122:0x0397, B:129:0x03a7, B:131:0x03bb, B:133:0x03c3, B:135:0x03cb, B:137:0x03d3, B:139:0x03db, B:141:0x03e3, B:143:0x03eb, B:145:0x03f3, B:147:0x03fb, B:149:0x0403, B:151:0x040b, B:155:0x0416, B:152:0x040e, B:153:0x0411, B:154:0x0414, B:157:0x0421, B:158:0x0425, B:111:0x034d), top: B:182:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0414 A[Catch: Exception -> 0x0426, TryCatch #3 {Exception -> 0x0426, blocks: (B:114:0x036c, B:115:0x036f, B:117:0x0375, B:118:0x0385, B:120:0x0389, B:122:0x0397, B:129:0x03a7, B:131:0x03bb, B:133:0x03c3, B:135:0x03cb, B:137:0x03d3, B:139:0x03db, B:141:0x03e3, B:143:0x03eb, B:145:0x03f3, B:147:0x03fb, B:149:0x0403, B:151:0x040b, B:155:0x0416, B:152:0x040e, B:153:0x0411, B:154:0x0414, B:157:0x0421, B:158:0x0425, B:111:0x034d), top: B:182:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x044e A[RETURN] */
    public final Object invokeSuspend(Object obj) throws 0Up {
        1HI r1;
        J4K j4j;
        Object objEmit;
        Integer num;
        J4G j4f;
        J4M j4m;
        Function1 function1;
        AdvancedCryptoThreadOpener advancedCryptoThreadOpener;
        Context context;
        String str;
        ImmutableList immutableList;
        7HF r3;
        int iIntValue;
        1bk r10;
        Object objA02 = obj;
        switch (this.$t) {
            case 0:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA02);
                ((UlA) this.A03).A00(this.A05, ((TaA) this.A02).A04);
                Fv5.A1X((7tO) 18n.A0Q((Context) this.A04, 49334), 2132030075);
                4HW.A1R(this.A01);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                Sen sen = (Sen) this.A01;
                r1 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        04M.A01(objA02);
                    } else {
                        04M.A01(objA02);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA02);
                JKe jKe = (JKe) this.A03;
                Iq0 iq0 = (Iq0) this.A04;
                String str2 = this.A05;
                this.A01 = sen;
                this.A00 = 1;
                if (iq0 != null) {
                    r10 = new 1bk((String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (DefaultConstructorMarker) null, 127, 142);
                    String str3 = iq0.A00;
                    if (str3 != null) {
                        r10.A0F(18j.A00(97), str3);
                    }
                    String str4 = iq0.A01;
                    if (str4 != null) {
                        r10.A0G(18j.A00(647), Collections.singletonList(str4));
                    }
                } else {
                    r10 = null;
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                HqC.A1H(graphQlQueryParamSetA0Q, 30);
                if (str2 != null) {
                    graphQlQueryParamSetA0Q.A06("after", str2);
                }
                if (r10 != null) {
                    graphQlQueryParamSetA0Q.A01(r10, 18j.A00(805));
                }
                1ck r9 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(IY9.class, "FetchCrossAppSaves", (String) null, "fbandroid", Ki9.A00, 1414556616, 0, 3492804613L, 3492804613L, false));
                r9.A06(0L);
                19I r4 = 1DJ.A01(jKe.A00, 65620);
                1HQ r8 = 7Bt.A17(this, 1);
                KGe.A00(new KGh(jKe, r8, 3), (5tF) 19I.A0F(r4), r9, r8, 11);
                objA02 = r8.A0F();
                if (objA02 == r1) {
                    return r1;
                }
                this.A01 = null;
                this.A02 = null;
                this.A00 = 2;
                objEmit = sen.emit(objA02, this);
                if (objEmit == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r1 = 1HI.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA02);
                    return Unit.INSTANCE;
                }
                04M.A01(objA02);
                AdvancedCryptoThreadOpener advancedCryptoThreadOpener2 = (AdvancedCryptoThreadOpener) this.A03;
                Context context2 = (Context) this.A04;
                ImmutableList immutableList2 = (ImmutableList) this.A02;
                String str5 = this.A05;
                7HF r6 = (7HF) this.A01;
                this.A00 = 1;
                objEmit = advancedCryptoThreadOpener2.A03(context2, r6, immutableList2, str5, this);
                if (objEmit == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case 3:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA02);
                try {
                    Number number = (Number) ((1ox) 19I.A0F(((AdvancedCryptoThreadOpener) this.A03).A07)).A06().get();
                    if (number != null) {
                        advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A03;
                        iIntValue = number.intValue();
                        context = (Context) this.A04;
                        str = this.A05;
                        immutableList = (ImmutableList) this.A02;
                        r3 = (7HF) this.A01;
                    } else {
                        advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A03;
                        context = (Context) this.A04;
                        str = this.A05;
                        immutableList = (ImmutableList) this.A02;
                        r3 = (7HF) this.A01;
                        iIntValue = 25;
                    }
                    AdvancedCryptoThreadOpener.A02(context, advancedCryptoThreadOpener, r3, immutableList, str, iIntValue);
                    break;
                } catch (Exception e) {
                    e.getMessage();
                    AdvancedCryptoThreadOpener advancedCryptoThreadOpener3 = (AdvancedCryptoThreadOpener) this.A03;
                    AdvancedCryptoThreadOpener.A02((Context) this.A04, advancedCryptoThreadOpener3, (7HF) this.A01, (ImmutableList) this.A02, this.A05, 25);
                }
                return Unit.INSTANCE;
            case 4:
                5Bi r5 = (5Bi) this.A01;
                r1 = 1HI.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA02);
                    return Unit.INSTANCE;
                }
                04M.A01(objA02);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
                graphQlQueryParamSetA0Q2.A06("navigation_variant", this.A05);
                KGe.A00(new Hqy(r5, 12), (5tF) HqA.A0f(this.A04, 65620), 7Br.A0O(graphQlQueryParamSetA0Q2, new 1cj(IdH.class, "PeopleTabFilterOptions", (String) null, "fbandroid", KjJ.A00, 1494257597, 0, 3911164003L, 3911164003L, false)), r5, 14);
                HqK hqKA06 = HqK.A06(101);
                this.A01 = null;
                this.A02 = null;
                this.A03 = null;
                this.A00 = 1;
                objEmit = 2D9.A00(this, hqKA06, r5);
                if (objEmit == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case 5:
                1HI r2 = 1HI.A02;
                int i4 = this.A00;
                try {
                    if (i4 == 0) {
                        04M.A01(objA02);
                        function1 = (Function1) this.A01;
                        JoinPublicBroadcastChatAndFollowCreatorRemoteDataSource joinPublicBroadcastChatAndFollowCreatorRemoteDataSource = (JoinPublicBroadcastChatAndFollowCreatorRemoteDataSource) 19I.A0F(((JTo) this.A03).A01);
                        String str6 = this.A05;
                        this.A02 = function1;
                        this.A00 = 1;
                        objA02 = joinPublicBroadcastChatAndFollowCreatorRemoteDataSource.A00(str6, this);
                        if (objA02 == r2) {
                            return r2;
                        }
                    } else {
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        function1 = (Function1) this.A02;
                        04M.A01(objA02);
                    }
                    function1.invoke(objA02);
                    break;
                } catch (Exception e2) {
                    0sS.A0H("JoinPublicBroadcastChatAndFollowCreatorRepository", "joinAndFollowCreator: failed", e2);
                    ANR.A1M(this.A04, e2);
                }
                return Unit.INSTANCE;
            case 6:
                r1 = 1HI.A02;
                int i5 = this.A00;
                try {
                    if (i5 != 0) {
                        if (i5 == 1) {
                            04M.A01(objA02);
                        } else {
                            04M.A01(objA02);
                        }
                        return Unit.INSTANCE;
                    }
                    04M.A01(objA02);
                    SpectraFriendRequestSender spectraFriendRequestSender = (SpectraFriendRequestSender) ((Hvx) this.A03).A02.invoke();
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    String str7 = this.A05;
                    this.A02 = null;
                    this.A00 = 1;
                    objA02 = spectraFriendRequestSender.A00(fbUserSession, str7, this);
                    if (objA02 == r1) {
                        return r1;
                    }
                    j4m = 001.A1V(objA02) ? J4M.A00 : J4L.A00;
                } catch (Exception unused) {
                    j4m = J4L.A00;
                }
                Fuj fuj = ((Hvx) this.A03).A04;
                this.A02 = null;
                this.A00 = 2;
                objEmit = fuj.emit(j4m, this);
                if (objEmit == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case 7:
                1HI r7 = 1HI.A02;
                int i6 = this.A00;
                try {
                    if (i6 == 0) {
                        04M.A01(objA02);
                        SpectraContactByFriendCodeFetcher spectraContactByFriendCodeFetcher = (SpectraContactByFriendCodeFetcher) ((Hvx) this.A03).A01.invoke();
                        FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                        String str8 = this.A05;
                        this.A02 = null;
                        this.A00 = 1;
                        objA02 = spectraContactByFriendCodeFetcher.A00(fbUserSession2, str8, this);
                        if (objA02 == r7) {
                            return r7;
                        }
                    } else {
                        if (i6 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA02);
                    }
                    Ip3 ip3 = (Ip3) objA02;
                    Hvx hvx = (Hvx) this.A03;
                    Yoq yoq = hvx.A06;
                    if (ip3 != null) {
                        hvx.A00 = this.A05;
                        j4f = new J4G();
                        j4f.A00 = ip3;
                    } else {
                        j4f = new J4F();
                        ((J4F) j4f).A00 = "No contact found for this friend code";
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Dhh.A1I(yoq, j4f);
                    break;
                } catch (Exception unused2) {
                    Yoq yoq2 = ((Hvx) this.A03).A06;
                    J4F j4f2 = new J4F();
                    j4f2.A00 = "Failed to look up friend code";
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Dhh.A1I(yoq2, j4f2);
                }
                return Unit.INSTANCE;
            case 8:
                r1 = 1HI.A02;
                int i7 = this.A00;
                try {
                    if (i7 != 0) {
                        if (i7 == 1) {
                            04M.A01(objA02);
                        } else {
                            04M.A01(objA02);
                        }
                        return Unit.INSTANCE;
                    }
                    04M.A01(objA02);
                    SpectraFriendRequestSender spectraFriendRequestSender2 = (SpectraFriendRequestSender) ((Hvx) this.A03).A02.invoke();
                    FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                    String str9 = this.A05;
                    this.A02 = null;
                    this.A00 = 1;
                    objA02 = spectraFriendRequestSender2.A02(fbUserSession3, str9, this);
                    if (objA02 == r1) {
                        return r1;
                    }
                    J4D j4d = (JHy) objA02;
                    if (j4d instanceof J4D) {
                        String str10 = j4d.A00;
                        csz.A0n(str10);
                        j4j = new J4K();
                        j4j.A00 = str10;
                    } else {
                        if (!(j4d instanceof J4E)) {
                            throw 18k.A1A();
                        }
                        J4E j4e = (J4E) j4d;
                        String str11 = j4e.A00;
                        String str12 = j4e.A01;
                        if ("4853002".equals(str11)) {
                            num = 0Rv.A0C;
                        } else if ("4853003".equals(str11)) {
                            num = 0Rv.A01;
                        } else {
                            if (str11 == null) {
                                str11 = "";
                            }
                            if (str12 == null) {
                                str12 = "";
                            }
                            String upperCase = 0SF.A0o(str11, " ", str12).toUpperCase(Locale.ROOT);
                            if (QJX.A1F(upperCase, "ALREADY_PENDING") || QJX.A1F(upperCase, "ALREADY PENDING") || QJX.A1F(upperCase, "REQUEST_PENDING") || QJX.A1F(upperCase, "PENDING")) {
                                num = 0Rv.A01;
                            } else if (QJX.A1F(upperCase, "ALREADY_FRIENDS") || QJX.A1F(upperCase, "ALREADY FRIENDS") || QJX.A1F(upperCase, "ALREADY_CONNECTED") || QJX.A1F(upperCase, "ALREADY IN") || QJX.A1F(upperCase, "CONTACT LIST") || QJX.A1F(upperCase, "CONTACT_LIST")) {
                                num = 0Rv.A0C;
                            } else {
                                num = QJX.A1F(upperCase, "SELF") ? 0Rv.A0N : 0Rv.A00;
                            }
                        }
                        j4j = new J4J();
                        ((J4J) j4j).A00 = num;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } catch (Exception unused3) {
                    Integer num2 = 0Rv.A00;
                    j4j = new J4J();
                    ((J4J) j4j).A00 = num2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                ((Hvx) this.A03).A05.Fpa(J4N.A00);
                Fuj fuj2 = ((Hvx) this.A03).A04;
                this.A02 = null;
                this.A00 = 2;
                objEmit = fuj2.emit(j4j, this);
                if (objEmit == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            default:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA02);
                Jz5 jz5 = (Jz5) this.A03;
                FbUserSessionImpl fbUserSessionImpl = jz5.A00;
                if (fbUserSessionImpl.A02.equals(this.A05) && !fbUserSessionImpl.A03) {
                    Jz5.A01(jz5, (Integer) this.A04, (Long) this.A02, (Long) this.A01);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf9(Object obj, Object obj2, Object obj3, Object obj4, String str, 5Bx r7, int i) {
        super(2, r7);
        this.$t = i;
        this.A03 = obj2;
        this.A05 = str;
        this.A02 = obj3;
        this.A04 = obj;
        this.A01 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf9(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A03 = obj3;
        this.A04 = obj;
        this.A01 = obj2;
        this.A05 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf9(JKe jKe, Iq0 iq0, String str, 5Bx r5) {
        super(2, r5);
        this.$t = 1;
        this.A03 = jKe;
        this.A04 = iq0;
        this.A05 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf9(FbUserSession fbUserSession, String str, 5Bx r4) {
        super(2, r4);
        this.$t = 4;
        this.A05 = str;
        this.A04 = fbUserSession;
    }
}
