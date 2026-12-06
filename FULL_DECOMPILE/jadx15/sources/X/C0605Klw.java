package X;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.professionalmode.adscreation.optinflow.ProModeAdsCreationOptInActivity;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0605Klw extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0605Klw(JHM jhm, FbUserSession fbUserSession, ThreadKey threadKey, K5U k5u, int i) {
        super(1);
        this.$t = i;
        this.A04 = k5u;
        this.A00 = null;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A01 = jhm;
    }

    public static void A00(0dB r6, 0dC r7, ThreadKey threadKey, String str, C0605Klw c0605Klw) {
        r7.A06(str, -1L);
        K5U k5u = (K5U) c0605Klw.A04;
        r6.A0C(K5U.A00((JHM) c0605Klw.A01, (JHI) null, (FbUserSession) c0605Klw.A02, threadKey, k5u, ""), "data");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                1R7 r5 = (1R7) obj;
                csz.A0q(r5, 0);
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                JtH jtH = (JtH) 1DJ.A06(interfaceC6707NSb, 115595);
                K0O k0o = (K0O) 1DJ.A06(interfaceC6707NSb, 115229);
                Community communityA00 = ParcelableSecondaryData.A00((ParcelableSecondaryData) this.A00, Community.class, (String) null);
                if (communityA00 == null) {
                    throw 001.A0P();
                }
                Community community = communityA00;
                5KX r13 = 2C2.A00(r5.A00());
                boolean zA1T = 001.A1T(jtH.A01.A03);
                ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment = new ChangeCommunityProfilePictureBottomMenuFragment();
                changeCommunityProfilePictureBottomMenuFragment.A06 = false;
                changeCommunityProfilePictureBottomMenuFragment.A05 = zA1T;
                User user = (User) this.A04;
                changeCommunityProfilePictureBottomMenuFragment.A00 = new KQ7(5, community, k0o, user, r13);
                changeCommunityProfilePictureBottomMenuFragment.A04 = new Kl1(4, r13, user, community, k0o);
                changeCommunityProfilePictureBottomMenuFragment.A01 = (InterfaceC0805Kpv) this.A03;
                changeCommunityProfilePictureBottomMenuFragment.A1L((0YG) this.A02, "change_profile_picture_fragment");
                K0O.A00(k0o.A00, k0o, (String) null, (String) null, 9, 2, HqC.A09(community), HqC.A0A(community), 7Bs.A07(user));
                break;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1R7 r2 = Fv3.A0L(obj);
                190.A03(100006);
                View viewA00 = r2.A00();
                GQV gqv = (GQV) this.A04;
                T7o t7oA0t = HqC.A0t(viewA00, gqv.A04);
                Xv3 xv3 = ((XOG) t7oA0t).A04;
                5aO r10 = (5aO) this.A03;
                MenuItem menuItemAdd = xv3.add(2ZT.A0I(r10, 2132021213));
                0MK r6 = ((19I) this.A02).A00;
                menuItemAdd.setIcon(Fv5.A08(1i4.A58, (1zx) r6.get(), gqv.A04));
                KAE.A00(menuItemAdd, gqv, 4);
                MenuItem menuItemAdd2 = xv3.add(2ZT.A0I(r10, 2132021214));
                Object obj2 = this.A00;
                Object obj3 = this.A01;
                menuItemAdd2.setIcon(Fv5.A08(1i4.A2r, (1zx) r6.get(), gqv.A04));
                menuItemAdd2.setOnMenuItemClickListener(new HFG(0, obj2, obj3, gqv, r10));
                t7oA0t.A01();
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (!001.A1V(obj)) {
                    Context context = (Context) this.A01;
                    JF2 jf2 = (JF2) this.A02;
                    JDh jDh = (JDh) this.A00;
                    18m.A1A(context, jf2, jDh);
                    Intent intentA0K = 18k.A0K(context, ProModeAdsCreationOptInActivity.class);
                    intentA0K.putExtra("ad_entrypoint", jf2.name());
                    intentA0K.putExtra("ad_action", jDh.name());
                    0e7.A09(context, intentA0K);
                } else {
                    InterfaceC6707NSb interfaceC6707NSb2 = (InterfaceC6707NSb) this.A03;
                    Context context2 = (Context) this.A01;
                    JF2 jf3 = (JF2) this.A02;
                    JDh jDh2 = (JDh) this.A00;
                    QML.A00(context2);
                    K3v.A02(context2, (K3v) 1DJ.A06(interfaceC6707NSb2, 116053), jf3, jDh2, (String) null, true);
                    if (jDh2 == JDh.A02) {
                        190.A03(114877);
                        1WQ.A00();
                    }
                }
                break;
            case 3:
                Iyr iyr = (Iyr) this.A04;
                65P r7 = (65P) this.A01;
                iyr.A06.Enn(new KLT((FbUserSession) this.A00, 1EB.A00(Fv3.A05(r7), 115363), r7, (2Vu) this.A03, (User) this.A02, 0));
                break;
            case 4:
                Iyr iyr2 = (Iyr) this.A04;
                65P r8 = (65P) this.A01;
                iyr2.A06.F0Q(new KLT((FbUserSession) this.A00, 1EB.A00(Fv3.A05(r8), 115363), r8, (2Vu) this.A03, (User) this.A02, 1));
                break;
            case 5:
                65P r4 = (65P) this.A01;
                ((7hd) this.A02).A02(Fv3.A05(r4), (FbUserSession) this.A00, HqA.A0u((User) this.A03));
                break;
            case 6:
                65P r9 = (65P) this.A01;
                ((7hd) this.A02).A01(Fv3.A05(r9), (FbUserSession) this.A00, HqA.A0u((User) this.A03));
                break;
            case 7:
                User user2 = (User) obj;
                csz.A0n(user2);
                Object obj4 = this.A01;
                if (obj4 == null) {
                    JUF juf = (JUF) this.A04;
                    ThreadSummary threadSummary = (ThreadSummary) this.A02;
                    Context context3 = ((OoK) this.A00).A00;
                    C0597Klo c0597KloA00 = C0597Klo.A00(this.A03, user2, 7);
                    190.A03(148239);
                    PBa pBa = new PBa(juf.A00, context3);
                    1JE.A0G(new Hrt(c0597KloA00, juf, 26), threadSummary != null ? pBa.A00(threadSummary) : pBa.A02(user2), context3.getMainExecutor());
                } else {
                    ((fum) this.A03).invoke(user2, obj4);
                }
                break;
            case 8:
                0dB r11 = (0dB) obj;
                Hz0 hz0 = new Hz0();
                Long l = (Long) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A03;
                String strA01 = K5U.A01(hz0, threadKey, l);
                Hyz hyz = new Hyz();
                A00(r11, hyz, threadKey, strA01, this);
                HqD.A1C(r11, hz0, hyz);
                return r11;
            case 9:
                0dB r12 = (0dB) obj;
                Hz2 hz2 = new Hz2();
                Long l2 = (Long) this.A00;
                ThreadKey threadKey2 = (ThreadKey) this.A03;
                String strA02 = K5U.A01(hz2, threadKey2, l2);
                Hz1 hz1 = new Hz1();
                A00(r12, hz1, threadKey2, strA02, this);
                HqD.A1C(r12, hz2, hz1);
                return r12;
            case 10:
                0dB r14 = (0dB) obj;
                Hz6 hz6 = new Hz6();
                Long l3 = (Long) this.A00;
                ThreadKey threadKey3 = (ThreadKey) this.A03;
                String strA03 = K5U.A01(hz6, threadKey3, l3);
                Hz5 hz5 = new Hz5();
                A00(r14, hz5, threadKey3, strA03, this);
                HqD.A1C(r14, hz6, hz5);
                return r14;
            case 11:
                0dB r15 = (0dB) obj;
                Hz4 hz4 = new Hz4();
                Long l4 = (Long) this.A00;
                ThreadKey threadKey4 = (ThreadKey) this.A03;
                String strA04 = K5U.A01(hz4, threadKey4, l4);
                Hz3 hz3 = new Hz3();
                A00(r15, hz3, threadKey4, strA04, this);
                HqD.A1C(r15, hz4, hz3);
                return r15;
            default:
                0dB r16 = (0dB) obj;
                Hz8 hz8 = new Hz8();
                Long l5 = (Long) this.A00;
                ThreadKey threadKey5 = (ThreadKey) this.A03;
                String strA05 = K5U.A01(hz8, threadKey5, l5);
                Hz7 hz7 = new Hz7();
                A00(r16, hz7, threadKey5, strA05, this);
                HqD.A1C(r16, hz8, hz7);
                return r16;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0605Klw(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(1);
        this.$t = i;
        this.A04 = obj5;
        this.A03 = obj2;
        this.A01 = obj;
        this.A02 = obj3;
        this.A00 = obj4;
    }
}
