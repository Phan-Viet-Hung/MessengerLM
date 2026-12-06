package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.renamecategoryitem.RenameCategoryItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkdeletemenuitem.BulkDeleteMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkreadmenuitem.BulkReadMenuItemImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP4 implements InterfaceC0687Ko0 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KP4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0687Ko0
    public final boolean EkG(View view) {
        switch (this.$t) {
            case 0:
                RenameCategoryItemImplementation renameCategoryItemImplementation = (RenameCategoryItemImplementation) this.A01;
                CommunityExtraData communityExtraData = (CommunityExtraData) this.A00;
                if (communityExtraData == null) {
                    7Bt.A0T().Fuu("RenameCategoryItemImplementation", "community was not initialized");
                    return false;
                }
                0YG r5 = renameCategoryItemImplementation.A00;
                ThreadKey threadKey = renameCategoryItemImplementation.A02;
                if (threadKey == null) {
                    throw 001.A0P();
                }
                String str = communityExtraData.A07;
                Long l = renameCategoryItemImplementation.A04;
                Ipf ipf = (Ipf) renameCategoryItemImplementation.A03.A02(Ipf.class);
                CreateOrRenameCategoryDialogFragment.A03(r5, threadKey, l, str, ipf != null ? ipf.A03 : null);
                return true;
            case TonePalette.NEUTRAL /* 1 */:
                if (((MultiSelectBroadcastReceiver.BulkActionsConfig) this.A00).A00 == 0) {
                    return false;
                }
                BulkDeleteMenuItemImplementation bulkDeleteMenuItemImplementation = (BulkDeleteMenuItemImplementation) this.A01;
                22Q.A01(bulkDeleteMenuItemImplementation.A00, bulkDeleteMenuItemImplementation.A01, 3W3.A03);
                return true;
            default:
                if (((MultiSelectBroadcastReceiver.BulkActionsConfig) this.A00).A00 == 0) {
                    return false;
                }
                BulkReadMenuItemImplementation bulkReadMenuItemImplementation = (BulkReadMenuItemImplementation) this.A01;
                FbUserSession fbUserSession = bulkReadMenuItemImplementation.A01;
                Context context = bulkReadMenuItemImplementation.A00;
                22Q.A01(context, fbUserSession, 3W3.A06);
                22Q.A02(context, false);
                return true;
        }
    }
}
