package X;

import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.standalonecommunitiesfolderitem.CommunitiesChatsDrawerFolderItem;

/* JADX INFO: renamed from: X.KYw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0297KYw implements Runnable {
    public static final String __redex_internal_original_name = "CommunityChatsFolderNewBadgeNuxController$subscribe$1";
    public final /* synthetic */ JPo A00;

    public RunnableC0297KYw(JPo jPo) {
        this.A00 = jPo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JPo jPo = this.A00;
        int iA05 = 18k.A05(19I.A0C(jPo.A01), 1FI.A70.A0I("community_chat_folder_new_nux_impression_ct").A0I(jPo.A00.A00));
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
