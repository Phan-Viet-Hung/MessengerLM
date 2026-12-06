package X;

import app.hushmessenger.extension.Settings;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quickpromotion.plugins.threadviewmsys.banner.ThreadViewMsysQpBanner;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd9 implements Callable {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public Kd9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        Collection collectionOf;
        Integer num;
        Kn5 kn5;
        String str;
        94Q r0;
        String str2;
        switch (this.$t) {
            case 0:
                5tF r2 = (5tF) HqA.A0f(this.A00, 65620);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A01((GraphQlCallInput) this.A01, "input");
                return HqD.A0k(graphQlQueryParamSetA0Q, new 1cl(ISc.class, "CTAPostbackMutation", (String) null, "input", "fbandroid", KhQ.A00, -598894573, 384, 1053935945L, 1053935945L, false), r2);
            case TonePalette.NEUTRAL /* 1 */:
                ImmutableCollection immutableCollection = (ImmutableCollection) ((Future) this.A00).get();
                ImmutableCollection immutableCollection2 = (ImmutableCollection) ((Future) this.A01).get();
                if (immutableCollection2 == null || immutableCollection2.isEmpty()) {
                    return immutableCollection;
                }
                if (immutableCollection == null || immutableCollection.isEmpty()) {
                    return immutableCollection2;
                }
                ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableCollection.size() + immutableCollection2.size());
                LinkedHashSet linkedHashSetA18 = 4HW.A18();
                DPY dpyA0V = 18l.A0V(immutableCollection);
                while (dpyA0V.hasNext()) {
                    User userA0a = HqA.A0a(dpyA0V);
                    UserKey userKey = userA0a.A0p;
                    if (!linkedHashSetA18.contains(userKey)) {
                        linkedHashSetA18.add(userKey);
                        builderBuilderWithExpectedSize.add(userA0a);
                    }
                }
                DPY dpyA0V2 = 18l.A0V(immutableCollection2);
                while (dpyA0V2.hasNext()) {
                    User userA0a2 = HqA.A0a(dpyA0V2);
                    UserKey userKey2 = userA0a2.A0p;
                    if (!linkedHashSetA18.contains(userKey2)) {
                        linkedHashSetA18.add(userKey2);
                        builderBuilderWithExpectedSize.add(userA0a2);
                    }
                }
                return builderBuilderWithExpectedSize.build();
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 02y.A00(1JE.A0D((Future) this.A00), 1JE.A0D((Future) this.A01));
            case 3:
                ThreadViewMsysQpBanner threadViewMsysQpBanner = (ThreadViewMsysQpBanner) this.A01;
                return ((7cP) 19I.A0F(threadViewMsysQpBanner.A06)).A03((InterstitialTrigger) this.A00, ThreadKey.A0n(HqC.A0d(threadViewMsysQpBanner.A01)) ? 10206 : 11154);
            case 4:
                ThreadViewMsysQpBanner threadViewMsysQpBanner2 = (ThreadViewMsysQpBanner) this.A01;
                return ((7cP) 19I.A0F(threadViewMsysQpBanner2.A06)).A03((InterstitialTrigger) this.A00, ThreadKey.A0n(HqC.A0d(threadViewMsysQpBanner2.A01)) ? 10206 : 11154).get();
            case 5:
                return 34p.A00((5tF) HqA.A0f(this.A00, 65620), (3D3) this.A01);
            case 6:
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Jjt jjt = (Jjt) 190.A03(115752);
                try {
                    Jwp jwp = jjt.A00;
                    0Jy r9 = jjt.A01;
                    Object objA02 = 195.A02(164361);
                    2Oy r3 = 2Oy.A00;
                    csz.A0n(jwp);
                    csz.A0g(objA02);
                    2TV r4 = 2TV.A04;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ListenableFuture listenableFutureA00 = Jwp.A00(fbUserSession, r4, (Long) null, 262144);
                    if (!r3.equals(r3)) {
                        listenableFutureA00 = UPe.A00(r3, listenableFutureA00);
                    }
                    Object obj = 2Sx.A00(r9, listenableFutureA00, "OpFetchOrcaContactList failed", "OpFetchOrcaContactList failed", new FyN(objA02, 57)).get();
                    csz.A0a(obj);
                    collectionOf = (Collection) obj;
                    break;
                } catch (InterruptedException | ExecutionException e) {
                    0sS.A0I("BlockedPeopleFetcher", "Cannot fetch contacts using msys", e);
                    collectionOf = ImmutableList.of();
                }
                List listA1V = QJb.A1V(001.A11(collectionOf), new Kd2());
                ImmutableList.Builder builderA0q = 7Br.A0q();
                ArrayList arrayListA0z = 001.A0z();
                1zr r5 = HqC.A0v(fbUserSession);
                Iterator it = listA1V.iterator();
                while (it.hasNext()) {
                    User userA0a3 = HqA.A0a(it);
                    String str3 = userA0a3.A18;
                    if (HqD.A0f(r5, str3) == null) {
                        arrayListA0z.add(userA0a3);
                    }
                    String str4 = DateFormat.getDateInstance().format(new Date(userA0a3.A0N));
                    HashSet hashSetA13 = 001.A13();
                    String strA0v = HqA.A0v(userA0a3);
                    2nh.A06(strA0v, "name");
                    boolean zA0C = userA0a3.A0C();
                    int iOrdinal = userA0a3.A01().ordinal();
                    if (iOrdinal != 2) {
                        num = iOrdinal != 1 ? 0Rv.A00 : 0Rv.A0C;
                    } else {
                        num = 0Rv.A01;
                    }
                    HashSet hashSetA0o = 4HX.A0o("blockedType", hashSetA13, hashSetA13);
                    2nh.A06(str4, "blockedDate");
                    builderA0q.add(new K1j(num, str4, str3, strA0v, userA0a3.A1S, userA0a3.A1T, hashSetA0o, zA0C, userA0a3.A2G, userA0a3.A0D(), true));
                }
                r5.A03(arrayListA0z);
                return 393.A00(builderA0q);
            case 7:
                KCM kcm = (KCM) this.A01;
                ImmutableCollection immutableCollection3 = (ImmutableCollection) this.A00;
                ImmutableList.Builder builderA0q2 = 7Br.A0q();
                DPY dpyA0V3 = 18l.A0V(immutableCollection3);
                while (dpyA0V3.hasNext()) {
                    K1j k1j = (K1j) dpyA0V3.next();
                    String str5 = k1j.A01;
                    if (str5 != null && str5.length() != 0) {
                        try {
                            long j = Long.parseLong(str5);
                            98x r7 = Fv3.A0g();
                            User userA0f = HqD.A0f((1zr) kcm.A0E.get(), str5);
                            if (userA0f == null) {
                                kn5 = null;
                            } else {
                                9B2 r6 = new 9B2();
                                r6.A04(((1zk) kcm.A0C.get()).A0f(userA0f));
                                MigColorScheme migColorScheme = (MigColorScheme) kcm.A0D.get();
                                csz.A0q(migColorScheme, 0);
                                r6.A03 = migColorScheme;
                                kn5 = (Kn5) Settings.blockedListPicture(r6.A02());
                            }
                            r7.A04 = kn5;
                            r7.A00 = j;
                            String str6 = k1j.A02;
                            r7.A04(str6);
                            if (!k1j.A06 || (str2 = k1j.A03) == null) {
                                String str7 = k1j.A04;
                                String strA0y = k1j.A00;
                                if (strA0y.length() != 0) {
                                    try {
                                        SimpleDateFormat simpleDateFormat = kcm.A0H;
                                        Date date = kcm.A0G.parse(strA0y);
                                        if (date == null) {
                                            throw 001.A0Q("Required value was null.");
                                        }
                                        strA0y = simpleDateFormat.format(date);
                                    } catch (NullPointerException e2) {
                                        e = e2;
                                        str = "unable to reformat, switching to default";
                                        0sS.A0H("BlockPeopleV2PresenterImpl", str, e);
                                    } catch (ParseException e3) {
                                        e = e3;
                                        str = "unable to reformat internal date, switching to default";
                                        0sS.A0H("BlockPeopleV2PresenterImpl", str, e);
                                    }
                                    strA0y = 4HW.A0y(HqC.A0D(kcm.A04), strA0y, 2132019832);
                                    if (strA0y == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                }
                                if (str7 == null || str7.length() == 0 || str6.equals(str7)) {
                                    r0 = 94Q.A00(strA0y);
                                } else {
                                    94Q r1 = 94Q.A00(0SF.A0b(" · ", strA0y));
                                    94Q r8 = 94Q.A00(str7);
                                    if (r1 == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    if (r8 == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    r0 = 94l.A00(ImmutableList.of(new 9Tk(r8, (93S) null, false), new 9Tk(r1, (93S) null, true)), false);
                                }
                            } else {
                                r0 = 94Q.A00(str2);
                            }
                            r7.A03 = (ACo) r0;
                            19I.A0H(kcm.A04);
                            I0d i0d = kcm.A0A;
                            19I.A0H(kcm.A03);
                            1zr r10 = (1zr) kcm.A0E.get();
                            csz.A0f(i0d);
                            csz.A0i(r10);
                            C0049KPc c0049KPc = new C0049KPc();
                            c0049KPc.A00 = k1j;
                            c0049KPc.A01 = i0d;
                            c0049KPc.A02 = kcm;
                            c0049KPc.A03 = r10;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r7.A05 = c0049KPc;
                            r7.A02((MigColorScheme) kcm.A0D.get());
                            HqB.A1W(r7, builderA0q2);
                        } catch (NumberFormatException e4) {
                            try {
                                0sS.A0P("BlockPeopleV2PresenterImpl", e4, "user id/phone-number is null/empty when trying to parse the id");
                                throw e4;
                            } catch (NumberFormatException unused) {
                                continue;
                            }
                        }
                    }
                }
                return 393.A00(builderA0q2);
            default:
                return null;
        }
    }
}
