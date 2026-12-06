package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.bannedmemberscountlistitem.BannedMembersCountListItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestlistitem.MemberRequestListItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KQz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0097KQz implements Q9h {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C0097KQz(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:111:0x0304  */
    /* JADX WARN: Code duplicated, block: B:114:0x0344  */
    /* JADX WARN: Code duplicated, block: B:117:0x034c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0382  */
    /* JADX WARN: Code duplicated, block: B:124:0x038a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ed  */
    public void onClick(View view) {
        XOG xogA0t;
        int i;
        19I r0;
        String strA0j;
        Long lA0e;
        String strValueOf;
        C0280KYe c0280KYe;
        Name name;
        ThreadKey threadKey;
        int i2;
        Qum qum;
        String str;
        HvU hvU;
        int i3;
        int i4;
        boolean z;
        Drawable drawableA00;
        switch (this.$t) {
            case 0:
                RZH rzh = (RZH) this.A01;
                MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) this.A00;
                qum = rzh.A00;
                str = messengerAccountInfo.A0B;
                if (str == null) {
                    throw 001.A0Q("User id can not be null");
                }
                26e r2 = (26e) 19I.A0F(qum.A0Z);
                if (qum.A02 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                DblLiteCredentials dblLiteCredentialsA01 = r2.A01(str);
                if (dblLiteCredentialsA01 != null) {
                    z = dblLiteCredentialsA01.isProfileOnly;
                }
                190.A03(82008);
                Context context = qum.getContext();
                if (context == null) {
                    throw 001.A0Q("Required value was null.");
                }
                hvU = new HvU(context, Fv4.A0b(qum));
                hvU.A02();
                hvU.A0L(z ? 2132033874 : 2132033888);
                hvU.A03(z ? 2132033873 : 2132033887);
                hvU.A0G(new PMP(0, messengerAccountInfo, qum, z), z ? 2132033872 : 2132033886);
                hvU.A05(new K6Z(1));
                i3 = 2132038938;
                i4 = 2132038937;
                Qum.A04(hvU.A0K(), qum, str, i3, i4);
                r0 = ((K41) this.A02).A05;
                ((2lj) 19I.A0F(r0)).A00();
                return;
            case TonePalette.NEUTRAL /* 1 */:
                RZH rzh2 = (RZH) this.A01;
                MessengerAccountInfo messengerAccountInfo2 = (MessengerAccountInfo) this.A00;
                qum = rzh2.A00;
                str = messengerAccountInfo2.A0B;
                if (str == null) {
                    throw 001.A0Q("User id can not be null");
                }
                User userA0e = HqD.A0e();
                if (!str.equals(userA0e != null ? userA0e.A18 : null)) {
                    190.A03(82008);
                    Context context2 = qum.getContext();
                    if (context2 == null) {
                        throw 001.A0P();
                    }
                    hvU = new HvU(context2, Fv4.A0b(qum));
                    FbUserSession fbUserSessionA0E = Fv8.A0E(qum);
                    hvU.A0D(true);
                    hvU.A0L(2132033871);
                    hvU.A0C(Fv5.A0x(qum, messengerAccountInfo2.A05, 2132033870));
                    hvU.A0G(new UxI(messengerAccountInfo2, qum, fbUserSessionA0E, str, 0), 2132033868);
                    hvU.A05(new K6Z(0));
                    i3 = 2132038935;
                    i4 = 2132038934;
                    Qum.A04(hvU.A0K(), qum, str, i3, i4);
                }
                r0 = ((K41) this.A02).A05;
                ((2lj) 19I.A0F(r0)).A00();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                IxO ixO = (IxO) this.A02;
                65P r5 = (65P) this.A01;
                MigColorScheme migColorScheme = ixO.A02;
                boolean z2 = ixO.A07;
                190.A03(82008);
                HvU hvUA03 = 7lj.A03(Fv3.A05(r5), migColorScheme);
                hvUA03.A0L(z2 ? 2132027735 : 2132027736);
                if (ixO.A0A) {
                    i2 = 2132027749;
                    if (z2) {
                        i2 = 2132027748;
                    }
                } else if (ixO.A0B) {
                    i2 = 2132027754;
                    if (z2) {
                        i2 = 2132027753;
                    }
                } else {
                    i2 = 2132027731;
                    if (z2) {
                        i2 = 2132027730;
                    }
                }
                hvUA03.A0C(2ZT.A0I(r5, i2));
                hvUA03.A09(K74.A00, 2132027738);
                hvUA03.A0F(K8A.A00(ixO, 4), z2 ? 2132027740 : 2132027741);
                Fv4.A12(hvUA03);
                return;
            case 3:
                csz.A0n(view);
                IxO ixO2 = (IxO) this.A02;
                xogA0t = HqC.A0t(view, ixO2.A02);
                KAE.A00(xogA0t.A04.add(ixO2.A07 ? 2132027763 : 2132027762), ixO2, 1);
                xogA0t.A01();
                return;
            case 4:
                csz.A0q(view, 0);
                K0O k0o = (K0O) HqA.A0f(this.A01, 115229);
                5KX r6 = 2C2.A00(view);
                Parcelable parcelableA00 = ParcelableSecondaryData.A00((ParcelableSecondaryData) this.A00, Community.class, (String) null);
                if (parcelableA00 == null) {
                    throw 001.A0P();
                }
                Parcelable parcelable = (Community) parcelableA00;
                CommunityEditingProfileFragment communityEditingProfileFragment = new CommunityEditingProfileFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putParcelable("community", parcelable);
                communityEditingProfileFragment.setArguments(bundleA06);
                r6.FtV(communityEditingProfileFragment, "CommunityEditingProfileFragment");
                K0O.A00(k0o.A00, k0o, (String) null, (String) null, 2, 0, HqC.A09(parcelable), HqC.A0A(parcelable), 7Bs.A07((User) this.A02));
                return;
            case 5:
                csz.A0q(view, 0);
                BannedMembersCountListItemImplementation bannedMembersCountListItemImplementation = (BannedMembersCountListItemImplementation) this.A02;
                FbUserSession fbUserSession = bannedMembersCountListItemImplementation.A02;
                K21 k21 = (K21) ANS.A0j(this.A00);
                C0280KYe c0280KYe2 = bannedMembersCountListItemImplementation.A05;
                if (c0280KYe2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                long jA07 = 7Bs.A07(c0280KYe2.A03);
                ThreadSummary threadSummary = bannedMembersCountListItemImplementation.A04;
                if (threadSummary == null) {
                    throw 001.A0Q("Required value was null.");
                }
                long j = threadSummary.A0e.A04;
                Fragment fragment = (Fragment) this.A01;
                K3q k3qA0W = HqC.A0W(bannedMembersCountListItemImplementation.A03);
                ThreadSummary threadSummary2 = bannedMembersCountListItemImplementation.A04;
                if (threadSummary2 == null || (threadKey = threadSummary2.A0c) == null) {
                    strA0j = null;
                    if (threadSummary2 == null) {
                        lA0e = null;
                    }
                    strValueOf = String.valueOf(lA0e);
                    if (threadSummary2 != null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String strA0q = HqD.A0q(threadSummary2);
                    C0280KYe c0280KYe3 = bannedMembersCountListItemImplementation.A05;
                    k3qA0W.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf, strA0q, c0280KYe3 != null ? c0280KYe3.A03.A18 : null, "unban_button", "chat_member_list", "unban_chat_member_initiated", (String) null, (String) null, JWs.A00(bannedMembersCountListItemImplementation.A00, fbUserSession, threadSummary2)));
                    190.A03(82008);
                    HvU hvUA04 = 7lj.A03(fragment.requireActivity(), bannedMembersCountListItemImplementation.A06);
                    Context context3 = bannedMembersCountListItemImplementation.A00;
                    Resources resources = context3.getResources();
                    c0280KYe = bannedMembersCountListItemImplementation.A05;
                    if (c0280KYe != null) {
                        name = c0280KYe.A03.A0b;
                    } else {
                        name = null;
                    }
                    ThreadSummary threadSummary3 = bannedMembersCountListItemImplementation.A04;
                    hvUA04.A0O(4HW.A0z(resources, name, threadSummary3 != null ? threadSummary3.A1n : null, 2132019607));
                    HqB.A0p(context3.getResources(), hvUA04, 2132019605);
                    hvUA04.A0G(new K6t(view, fragment, fbUserSession, k21, bannedMembersCountListItemImplementation, jA07, j), 2132019604);
                    hvUA04.A0F(K7W.A00, 2132019606);
                    Fv4.A12(hvUA04);
                    return;
                }
                strA0j = 18m.A0j(threadKey);
                lA0e = HqA.A0e(threadSummary2);
                strValueOf = String.valueOf(lA0e);
                if (threadSummary2 != null) {
                    throw 001.A0Q("Required value was null.");
                }
                String strA0q2 = HqD.A0q(threadSummary2);
                C0280KYe c0280KYe4 = bannedMembersCountListItemImplementation.A05;
                k3qA0W.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf, strA0q2, c0280KYe4 != null ? c0280KYe4.A03.A18 : null, "unban_button", "chat_member_list", "unban_chat_member_initiated", (String) null, (String) null, JWs.A00(bannedMembersCountListItemImplementation.A00, fbUserSession, threadSummary2)));
                190.A03(82008);
                HvU hvUA05 = 7lj.A03(fragment.requireActivity(), bannedMembersCountListItemImplementation.A06);
                Context context4 = bannedMembersCountListItemImplementation.A00;
                Resources resources2 = context4.getResources();
                c0280KYe = bannedMembersCountListItemImplementation.A05;
                if (c0280KYe != null) {
                    name = c0280KYe.A03.A0b;
                } else {
                    name = null;
                }
                ThreadSummary threadSummary4 = bannedMembersCountListItemImplementation.A04;
                hvUA05.A0O(4HW.A0z(resources2, name, threadSummary4 != null ? threadSummary4.A1n : null, 2132019607));
                HqB.A0p(context4.getResources(), hvUA05, 2132019605);
                hvUA05.A0G(new K6t(view, fragment, fbUserSession, k21, bannedMembersCountListItemImplementation, jA07, j), 2132019604);
                hvUA05.A0F(K7W.A00, 2132019606);
                Fv4.A12(hvUA05);
                return;
            case 6:
                MemberRequestListItemImplementation memberRequestListItemImplementation = (MemberRequestListItemImplementation) this.A02;
                FbUserSession fbUserSession2 = memberRequestListItemImplementation.A02;
                MemberRequestListItemImplementation.A00(fbUserSession2, memberRequestListItemImplementation, "decline_button", "decline_member_join_request");
                InterfaceC0803Kpt interfaceC0803Kpt = (InterfaceC0803Kpt) 19I.A0F(memberRequestListItemImplementation.A04);
                CommunityExtraData communityExtraData = (CommunityExtraData) this.A00;
                long j2 = Long.parseLong(communityExtraData.A07);
                long j3 = communityExtraData.A00;
                C0280KYe c0280KYe5 = memberRequestListItemImplementation.A07;
                if (c0280KYe5 == null) {
                    throw 001.A0P();
                }
                interfaceC0803Kpt.FSZ(fbUserSession2, new KJn(this.A01, memberRequestListItemImplementation, 0), null, j2, j3, 7Bs.A07(c0280KYe5.A03));
                return;
            case 7:
                MemberRequestListItemImplementation memberRequestListItemImplementation2 = (MemberRequestListItemImplementation) this.A02;
                FbUserSession fbUserSession3 = memberRequestListItemImplementation2.A02;
                MemberRequestListItemImplementation.A00(fbUserSession3, memberRequestListItemImplementation2, Fv2.A00(234), "approve_member_join_request");
                InterfaceC0803Kpt interfaceC0803Kpt2 = (InterfaceC0803Kpt) 19I.A0F(memberRequestListItemImplementation2.A04);
                CommunityExtraData communityExtraData2 = (CommunityExtraData) this.A00;
                long j4 = Long.parseLong(communityExtraData2.A07);
                long j5 = communityExtraData2.A00;
                C0280KYe c0280KYe6 = memberRequestListItemImplementation2.A07;
                if (c0280KYe6 == null) {
                    throw 001.A0P();
                }
                interfaceC0803Kpt2.A5K(fbUserSession3, new KJn(this.A01, memberRequestListItemImplementation2, 1), null, j4, j5, 7Bs.A07(c0280KYe6.A03));
                return;
            case 8:
                UtJ utJ = (UtJ) this.A02;
                Context context5 = (Context) this.A00;
                long j6 = ((SavedReplyItem) this.A01).A00;
                19I.A0H(utJ.A06);
                HvU hvUA06 = 7lj.A03(context5, utJ.A0C);
                hvUA06.A02();
                hvUA06.A0L(2132039722);
                hvUA06.A03(2132028770);
                hvUA06.A0G(new K6a(utJ, j6), 2132022451);
                hvUA06.A05(K7h.A00);
                hvUA06.A0E();
                r0 = utJ.A04;
                ((2lj) 19I.A0F(r0)).A00();
                return;
            case 9:
                JjK jjK = (JjK) 190.A03(115154);
                Context context6 = (Context) this.A01;
                MigColorScheme migColorScheme2 = (MigColorScheme) this.A00;
                19I.A0H(jjK.A00);
                HvU hvU2 = new HvU(context6, migColorScheme2);
                HqB.A0o(context6, hvU2, 2132028706);
                HqB.A0n(context6, hvU2, 2132028705);
                hvU2.A0J(K86.A00, context6.getString(R.string.ok));
                hvU2.A0E();
                return;
            case 10:
                csz.A0n(view);
                Iw9 iw9 = (Iw9) this.A02;
                Object obj = this.A01;
                190.A03(100006);
                xogA0t = HqC.A0t(view, iw9.A05);
                Xv3 xv3 = xogA0t.A04;
                if (obj == JEU.A06) {
                    i = 2132028180;
                    if (iw9.A04.A06()) {
                        i = 2132028171;
                    }
                } else {
                    i = 2132028181;
                }
                xv3.add(i).setOnMenuItemClickListener(new KAC(obj, iw9, 4));
                xogA0t.A01();
                return;
            default:
                csz.A0n(view);
                J5t j5t = (J5t) this.A02;
                int i5 = 4zs.A00;
                InterfaceC0686Knz interfaceC0686Knz = j5t.A09;
                if (interfaceC0686Knz != null) {
                    interfaceC0686Knz.Eor();
                }
                if (j5t.A04 == null) {
                    ImmutableList immutableListCCh = j5t.A08.CCh();
                    j5t.A0A = immutableListCCh;
                    Object obj2 = this.A01;
                    1PS r8 = (1PS) this.A00;
                    MigColorScheme migColorScheme3 = (MigColorScheme) j5t.A06.DRE();
                    csz.A0a(migColorScheme3);
                    190.A03(100006);
                    T7o t7oA0t = HqC.A0t(view, migColorScheme3);
                    j5t.A04 = t7oA0t;
                    j5t.A02 = view;
                    ((XOG) t7oA0t).A01 = new KBE(view, j5t, 4);
                    ((XOG) t7oA0t).A00 = j5t.A03;
                    Xv3 xv4 = ((XOG) t7oA0t).A04;
                    DPY dpyA0V = 18l.A0V(immutableListCCh);
                    while (dpyA0V.hasNext()) {
                        Jo6 jo6 = (Jo6) dpyA0V.next();
                        int i6 = jo6.A02;
                        int i7 = jo6.A03;
                        MenuItem menuItemAdd = xv4.add(0, i6, 0, i7);
                        Context context7 = r8.A0B;
                        int i8 = j5t.A00;
                        csz.A0q(obj2, 0);
                        csz.A0o(context7);
                        menuItemAdd.setTitle(i7).setEnabled(jo6.A06).setVisible(true);
                        int i9 = jo6.A00;
                        0Vi.A00(menuItemAdd, i9 != 0 ? context7.getString(i9) : menuItemAdd.getTitle());
                        int i10 = jo6.A01;
                        if (i10 != 0) {
                            if (i8 != 0) {
                                drawableA00 = context7.getDrawable(i10);
                                csz.A0p(drawableA00);
                                drawableA00.setTint(i8);
                            } else {
                                ContextThemeWrapper contextThemeWrapperA05 = 0Bf.A05(context7, 2130968602, 2132870212);
                                drawableA00 = AVL.A00(contextThemeWrapperA05.getDrawable(i10), 0Bf.A00(contextThemeWrapperA05), 0Bf.A01(contextThemeWrapperA05, 2130969112, -1));
                            }
                            menuItemAdd.setIcon(drawableA00);
                        }
                    }
                    1B2.A09().EBv(36312363644884128L);
                    View view2 = j5t.A02;
                    if (view2 != null) {
                        064.A0K(view2, view2.getContext().getString(2132034010));
                    }
                    xogA0t = j5t.A04;
                    csz.A0p(xogA0t);
                    xogA0t.A01();
                    return;
                }
                return;
        }
    }
}
