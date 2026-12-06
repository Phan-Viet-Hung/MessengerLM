package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.memberlistinviteaction.MemberListInviteActionImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.bulkhidemenuitem.CommunitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.navbarmenuitem.CommunitiesChatsDrawerFolderSectionMenuItemImplementation;
import com.facebook.messaging.cuckoo.plugins.folder.navbarmenuitem.NavBarMenuItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkunarchivemenuitem.BulkUnarchiveMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkunreadmenuitem.BulkUnreadMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.multiselectmenuitem.MultiSelectMenuItemImplementation;
import com.facebook.messaging.watchparty.msys.liveupdates.WatchPartyLiveUpdatesBottomSheet;
import com.facebook.messaging.watchparty.plugins.threadsettingsrow.secondarysurface.WatchPartyLiveUpdatesSecondarySurface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP2 implements InterfaceC0687Ko0 {
    public final int $t;
    public final Object A00;

    public KP2(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0687Ko0
    public final boolean EkG(View view) {
        T7o t7oA0t;
        NavBarMenuItemImplementation navBarMenuItemImplementation;
        MenuItem menuItemAdd;
        int i;
        FbUserSession fbUserSession;
        Context context;
        3W3 r0;
        Bundle bundle;
        String string;
        switch (this.$t) {
            case 0:
                csz.A0n(view);
                MemberListInviteActionImplementation memberListInviteActionImplementation = (MemberListInviteActionImplementation) this.A00;
                FbUserSession fbUserSession2 = memberListInviteActionImplementation.A02;
                String strA0f = 18l.A0f();
                19I.A0H(memberListInviteActionImplementation.A03);
                Context context2 = memberListInviteActionImplementation.A00;
                0YG r4 = memberListInviteActionImplementation.A01;
                ThreadKey threadKey = memberListInviteActionImplementation.A04;
                ThreadSummary threadSummary = memberListInviteActionImplementation.A05;
                HqJ.A00(context2, r4, 2zL.A17, fbUserSession2, threadKey, threadSummary, strA0f, "thread_settings", "channel_member_list");
                19I.A0H(memberListInviteActionImplementation.A03);
                HqJ.A03(fbUserSession2, 2C2.A00(view), JF3.A0C, threadKey, threadSummary != null ? HqA.A0l(threadSummary) : null, strA0f);
                return true;
            case TonePalette.NEUTRAL /* 1 */:
                CommunitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation communitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation = (CommunitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation) this.A00;
                fbUserSession = communitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation.A01;
                context = communitiesChatsDrawerFolderBulkHideConfirmMenuItemImplementation.A00;
                r0 = 3W3.A04;
                22Q.A01(context, fbUserSession, r0);
                22Q.A02(context, false);
                return true;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                CommunitiesChatsDrawerFolderSectionMenuItemImplementation communitiesChatsDrawerFolderSectionMenuItemImplementation = (CommunitiesChatsDrawerFolderSectionMenuItemImplementation) this.A00;
                Jpp.A00(communitiesChatsDrawerFolderSectionMenuItemImplementation.A00, communitiesChatsDrawerFolderSectionMenuItemImplementation.A01, communitiesChatsDrawerFolderSectionMenuItemImplementation.A02, (5eF) null).A01("communities_tab", (Function0) null);
                return true;
            case 3:
                csz.A0n(view);
                navBarMenuItemImplementation = (NavBarMenuItemImplementation) this.A00;
                if (!18k.A1Y(1B2.A09(), 36317062340095556L)) {
                    NavBarMenuItemImplementation.A00(navBarMenuItemImplementation);
                    return true;
                }
                190.A03(100006);
                MigColorScheme migColorSchemeA0H = 18m.A0H();
                csz.A0o(migColorSchemeA0H);
                i = 5;
                t7oA0t = UtS.A00(view, migColorSchemeA0H, 5);
                Xv3 xv3 = ((XOG) t7oA0t).A04;
                Context context3 = navBarMenuItemImplementation.A00;
                KAE.A00(xv3.add(context3.getString(2132026741)), navBarMenuItemImplementation, 6);
                menuItemAdd = xv3.add(context3.getString(2132026742));
                menuItemAdd.setOnMenuItemClickListener(new KAE(navBarMenuItemImplementation, i));
                t7oA0t.A01();
                return true;
            case 4:
                I1J.A0B((I1J) this.A00, false);
                return true;
            case 5:
                csz.A0q(view, 0);
                I1F i1f = (I1F) this.A00;
                C5305Mm2 c5305Mm2 = i1f.A02;
                if (c5305Mm2 != null) {
                    c5305Mm2.A03("plus_button", 4NS.A0N());
                }
                if (i1f.A03 == null) {
                    I1F.A01(i1f);
                    return true;
                }
                PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
                popupMenu.getMenu().add(0, 2, 0, 2132029201);
                popupMenu.getMenu().add(0, 3, 1, 2132029202);
                popupMenu.setOnMenuItemClickListener(new eqP(i1f, 2));
                popupMenu.show();
                return true;
            case 6:
                BulkUnarchiveMenuItemImplementation bulkUnarchiveMenuItemImplementation = (BulkUnarchiveMenuItemImplementation) this.A00;
                if (bulkUnarchiveMenuItemImplementation.A02.A00 == 0) {
                    return false;
                }
                22Q.A01(bulkUnarchiveMenuItemImplementation.A00, bulkUnarchiveMenuItemImplementation.A01, 3W3.A07);
                return true;
            case 7:
                BulkUnreadMenuItemImplementation bulkUnreadMenuItemImplementation = (BulkUnreadMenuItemImplementation) this.A00;
                fbUserSession = bulkUnreadMenuItemImplementation.A01;
                context = bulkUnreadMenuItemImplementation.A00;
                r0 = 3W3.A08;
                22Q.A01(context, fbUserSession, r0);
                22Q.A02(context, false);
                return true;
            case 8:
                csz.A0n(view);
                190.A03(100006);
                t7oA0t = HqC.A0t(view, 18m.A0H());
                navBarMenuItemImplementation = (MultiSelectMenuItemImplementation) this.A00;
                FbUserSession fbUserSession3 = ((MultiSelectMenuItemImplementation) navBarMenuItemImplementation).A01;
                1CW r2 = ((MultiSelectMenuItemImplementation) navBarMenuItemImplementation).A02;
                csz.A0n(fbUserSession3);
                csz.A0o(r2);
                AUX aux = new AUX();
                HqA.A19(2lG.A1M, aux);
                Ht3.A02(aux, fbUserSession3, r2);
                menuItemAdd = ((XOG) t7oA0t).A04.add(2132032859);
                i = 8;
                menuItemAdd.setOnMenuItemClickListener(new KAE(navBarMenuItemImplementation, i));
                t7oA0t.A01();
                return true;
            default:
                d79 d79Var = ((WatchPartyLiveUpdatesSecondarySurface) this.A00).A02;
                if (d79Var == null || !d79Var.isAdded() || (bundle = ((Fragment) d79Var).mArguments) == null || (string = bundle.getString("arg_thread_id")) == null) {
                    return true;
                }
                elp elpVarA01 = d79.A01(d79Var);
                if (elpVarA01 != null) {
                    elpVarA01.A08(JHN.A0T, (JHD) null, JHG.A0K, JHG.A0A, string, 4NS.A0N());
                }
                WatchPartyLiveUpdatesBottomSheet.A0A(d79Var.getParentFragmentManager(), string, "thread_details", 0L, true);
                return true;
        }
    }
}
