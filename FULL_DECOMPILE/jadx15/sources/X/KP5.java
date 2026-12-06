package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.categorydeletion.DeleteCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationmenu.ChannelCreationFoldersMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.deletecategoryitem.DeleteCategoryItemImplementation;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP5 implements InterfaceC0687Ko0 {
    public final int $t;
    public final Object A00;
    public final String A01;

    public KP5(String str, Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // X.InterfaceC0687Ko0
    public final boolean EkG(View view) {
        String str;
        if (this.$t == 0) {
            csz.A0q(view, 0);
            ChannelCreationFoldersMenuItemImplementation channelCreationFoldersMenuItemImplementation = (ChannelCreationFoldersMenuItemImplementation) this.A00;
            ParcelableSecondaryData parcelableSecondaryData = channelCreationFoldersMenuItemImplementation.A03;
            CommunityExtraData communityExtraDataA00 = ParcelableSecondaryData.A00(parcelableSecondaryData, CommunityExtraData.class, (String) null);
            String str2 = communityExtraDataA00 != null ? communityExtraDataA00.A07 : null;
            if (str2 == null) {
                throw 001.A0Q("groupId shouldn't be null");
            }
            CommunityExtraData communityExtraDataA01 = ParcelableSecondaryData.A00(parcelableSecondaryData, CommunityExtraData.class, (String) null);
            if (communityExtraDataA01 == null) {
                throw 001.A0Q("groupId shouldn't be null");
            }
            long j = communityExtraDataA01.A00;
            Context context = channelCreationFoldersMenuItemImplementation.A00;
            String strValueOf = String.valueOf(j);
            String str3 = this.A01;
            Fv7.A0k().A03(channelCreationFoldersMenuItemImplementation.A01, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf, str2, (String) null, (String) null, "create_chat_button", "community_settings".equals(str3) ? "community_settings" : "channel_list", "render_chat_creation_sheet", "messenger", (String) null, (java.util.Map) null));
            190.A03(115380);
            Jsp.A00(channelCreationFoldersMenuItemImplementation.A01, JwT.A00(context, channelCreationFoldersMenuItemImplementation.A02, (CommunityChannelPrivacyType) null, channelCreationFoldersMenuItemImplementation.A04, str3, (String) null, (String) null, str2, (String) null, j), false);
            return true;
        }
        try {
            DeleteCategoryItemImplementation deleteCategoryItemImplementation = (DeleteCategoryItemImplementation) this.A00;
            Long l = deleteCategoryItemImplementation.A04;
            if (l == null) {
                throw 001.A0Q("Required value was null.");
            }
            long jLongValue = l.longValue();
            Ipf ipf = (Ipf) deleteCategoryItemImplementation.A03.A02(Ipf.class);
            if (ipf == null || (str = ipf.A03) == null) {
                throw 001.A0Q("Required value was null.");
            }
            Parcelable parcelable = deleteCategoryItemImplementation.A01;
            if (parcelable == null) {
                throw 001.A0Q("Required value was null.");
            }
            String str4 = this.A01;
            Bundle bundleA06 = 001.A06();
            bundleA06.putLong("arg_category_id", jLongValue);
            bundleA06.putString("arg_category_name", str);
            bundleA06.putParcelable("folder_thread_key", parcelable);
            bundleA06.putString("group_id", str4);
            DeleteCategoryDialogFragment deleteCategoryDialogFragment = new DeleteCategoryDialogFragment();
            deleteCategoryDialogFragment.setArguments(bundleA06);
            deleteCategoryDialogFragment.A1L(deleteCategoryItemImplementation.A00, "delete_category_fragment");
            return true;
        } catch (IllegalStateException unused) {
            return true;
        }
    }
}
