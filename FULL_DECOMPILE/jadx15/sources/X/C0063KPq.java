package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.aiplugins.search.dialog.AISearchSourceBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation;
import com.facebook.messaging.data.communitymessaging.DirectInvitePresetModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import java.util.List;

/* JADX INFO: renamed from: X.KPq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0063KPq implements InterfaceC0805Kpv {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C0063KPq(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        String str;
        String host;
        switch (this.$t) {
            case 0:
                int i = this.A00;
                if (i > 0) {
                    Jjg jjg = (Jjg) 19I.A0F(((K0y) this.A03).A03);
                    FbUserSession fbUserSession = (FbUserSession) this.A02;
                    19I.A0H(jjg.A01);
                    Hqi.A00((2Hs) null, 2Hx.A02, 2Hk.A0A, fbUserSession, i);
                }
                ((Rah) 19I.A0F(((K0y) this.A03).A02)).A00((Context) this.A01, (FbUserSession) this.A02, K0y.A06, i);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((Kn6) this.A02).EkH((IpV) this.A01, (ThreadKey) this.A03, this.A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AISearchSourceBottomSheetDialogFragment aISearchSourceBottomSheetDialogFragment = (AISearchSourceBottomSheetDialogFragment) this.A03;
                AISearchSourceBottomSheetDialogFragment.A03((1PS) this.A01, aISearchSourceBottomSheetDialogFragment, ((AISearchSource) this.A02).A02);
                int i2 = this.A00;
                aISearchSourceBottomSheetDialogFragment.A05.DRE();
                FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) aISearchSourceBottomSheetDialogFragment).fbUserSession;
                String str2 = aISearchSourceBottomSheetDialogFragment.A01;
                String str3 = aISearchSourceBottomSheetDialogFragment.A00;
                String str4 = aISearchSourceBottomSheetDialogFragment.A03;
                String lastPathSegment = null;
                if (str4 != null) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = 09E.A04(str4);
                        break;
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null && (host = uriA04.getHost()) != null && host.endsWith(000.A00(25)) && (lastPathSegment = uriA04.getLastPathSegment()) != null) {
                        Skh.A1Q(lastPathSegment);
                    }
                }
                csz.A0q(fbUserSession2, 0);
                5zE.A04((7HZ) null, (6WW) null, (4So) null, (C1776LEo) null, fbUserSession2, (Boolean) null, 0SF.A0V("source_", i2), str3, lastPathSegment, (String) null, str2, (String) null, (String) null, 0, 13, Integer.MIN_VALUE, Integer.MIN_VALUE);
                break;
            case 3:
                csz.A0q(view, 0);
                SuggestedGroupsOmnipickerComponentImplementation suggestedGroupsOmnipickerComponentImplementation = (SuggestedGroupsOmnipickerComponentImplementation) this.A03;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                DirectInvitePresetModel directInvitePresetModel = (DirectInvitePresetModel) this.A02;
                int i3 = this.A00;
                ThreadSummary threadSummary = suggestedGroupsOmnipickerComponentImplementation.A06;
                if (2mY.A09(threadSummary)) {
                    18w.A00(114718).get();
                    2Sh r4 = 2Sg.A00(suggestedGroupsOmnipickerComponentImplementation.A01, fbUserSession3);
                    195.A02(99359);
                    String strA0m = suggestedGroupsOmnipickerComponentImplementation.A0C;
                    if (strA0m == null) {
                        0Jy r3 = r4.A07;
                        if (HqE.A0m(r3) == null) {
                            r4.A0E(Ofk.A03);
                        }
                        strA0m = HqE.A0m(r3);
                        suggestedGroupsOmnipickerComponentImplementation.A0C = strA0m;
                    }
                    long j = suggestedGroupsOmnipickerComponentImplementation.A05.A04;
                    String str5 = suggestedGroupsOmnipickerComponentImplementation.A04.parentSurface;
                    String str6 = suggestedGroupsOmnipickerComponentImplementation.A0D;
                    str = directInvitePresetModel.A03;
                    4HW.A1H(2, str5, str6, str);
                    Biv.A0A(fbUserSession3, Long.valueOf(j), str6, (List) null, 4NS.A09(4HW.A1b("search_session_id", strA0m, 02y.A00("preset_type", str))), 183, 2, 99, 36, Biv.A00(str5));
                } else if (2mY.A08(threadSummary)) {
                    190.A03(114718);
                    2Sh r5 = 2Sg.A00(suggestedGroupsOmnipickerComponentImplementation.A01, fbUserSession3);
                    195.A02(99261);
                    String strA0m2 = suggestedGroupsOmnipickerComponentImplementation.A0C;
                    if (strA0m2 == null) {
                        0Jy r6 = r5.A07;
                        if (HqE.A0m(r6) == null) {
                            r5.A0E(Ofk.A03);
                        }
                        strA0m2 = HqE.A0m(r6);
                        suggestedGroupsOmnipickerComponentImplementation.A0C = strA0m2;
                    }
                    long j2 = suggestedGroupsOmnipickerComponentImplementation.A05.A04;
                    String str7 = suggestedGroupsOmnipickerComponentImplementation.A04.parentSurface;
                    String str8 = suggestedGroupsOmnipickerComponentImplementation.A0D;
                    str = directInvitePresetModel.A03;
                    4HW.A1H(2, str7, str8, str);
                    Bx2.A05(C9C.A07, fbUserSession3, Long.valueOf(j2), str8, (List) null, 4NS.A09(new 02y[]{02y.A00("preset_type", str), 02y.A00("search_session_id", strA0m2)}), 122, 1, 72, B6W.A02(str7));
                } else {
                    K3q k3qA0k = Fv7.A0k();
                    String str9 = suggestedGroupsOmnipickerComponentImplementation.A00 == 0 ? "direct_invite_sheet" : "community_direct_invite_sheet";
                    String str10 = suggestedGroupsOmnipickerComponentImplementation.A0A;
                    String str11 = suggestedGroupsOmnipickerComponentImplementation.A0B;
                    String strA0j = 18m.A0j(suggestedGroupsOmnipickerComponentImplementation.A05);
                    String strA15 = 4HW.A15(suggestedGroupsOmnipickerComponentImplementation.A04.name());
                    str = directInvitePresetModel.A03;
                    k3qA0k.A03(fbUserSession3, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, str10, str11, strA0j, (String) null, "select_suggested_group_row", str9, "render_suggested_group_members_list", strA15, (String) null, ANT.A0q("search_session_id", suggestedGroupsOmnipickerComponentImplementation.A0D, 02y.A00("preset_type", str), ANS.A0y("position", i3))));
                }
                Jzi jzi = I0l.A0g;
                Context context = suggestedGroupsOmnipickerComponentImplementation.A01;
                String str12 = suggestedGroupsOmnipickerComponentImplementation.A0D;
                jzi.A01(context, fbUserSession3, 2C2.A00(view), suggestedGroupsOmnipickerComponentImplementation.A04, suggestedGroupsOmnipickerComponentImplementation.A05, (Long) null, str12, suggestedGroupsOmnipickerComponentImplementation.A0B, directInvitePresetModel.A05, str, suggestedGroupsOmnipickerComponentImplementation.A0A, suggestedGroupsOmnipickerComponentImplementation.A0C, directInvitePresetModel.A00, 002.A0q(suggestedGroupsOmnipickerComponentImplementation.A00, 2));
                break;
            default:
                InterfaceC0741Kos interfaceC0741Kos = (InterfaceC0741Kos) this.A02;
                int i4 = this.A00;
                if (interfaceC0741Kos != null) {
                    if (i4 != 2132040099) {
                        interfaceC0741Kos.EXw();
                    } else {
                        interfaceC0741Kos.F0y();
                    }
                }
                break;
        }
    }
}
