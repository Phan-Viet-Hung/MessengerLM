package X;

import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.standalonecommunitiesfolderitem.CommunitiesChatsDrawerFolderItem;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaD implements Runnable {
    public static final String __redex_internal_original_name = "CommunityChatsFolderNewBadgeNuxController$incrementNuxImpressions$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ JPo A01;

    public KaD(JPo jPo, int i) {
        this.A01 = jPo;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JPo jPo = this.A01;
        FbSharedPreferences fbSharedPreferencesA0C = 19I.A0C(jPo.A01);
        1Dn r5 = 1FI.A70;
        int iA05 = 18k.A05(fbSharedPreferencesA0C, r5.A0I("community_chat_folder_new_nux_impression_ct").A0I(jPo.A00.A00)) + this.A00;
        5jn r2 = 19I.A0B(jPo.A01);
        r2.FOt(r5.A0I("community_chat_folder_new_nux_impression_ct").A0I(jPo.A00.A00), iA05);
        r2.commit();
        Jgz jgz = (Jgz) jPo.A03.get();
        if (jgz != null) {
            boolean z = iA05 < 3;
            CommunitiesChatsDrawerFolderItem communitiesChatsDrawerFolderItem = jgz.A00;
            if (communitiesChatsDrawerFolderItem.A0D.getAndSet(z) != z) {
                communitiesChatsDrawerFolderItem.A0C.EKg();
            }
        }
    }
}
