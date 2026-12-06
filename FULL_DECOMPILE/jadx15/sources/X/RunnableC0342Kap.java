package X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.publicchats.plugins.channelinvites.publicchannelinvitesitemsupplier.PublicChannelInvitesItemSupplierImplementation;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0342Kap implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastChannelInvitesLoader$observerCallback$1$callback$2";
    public final /* synthetic */ JSv A00;
    public final /* synthetic */ ImmutableList.Builder A01;

    public RunnableC0342Kap(JSv jSv, ImmutableList.Builder builder) {
        this.A01 = builder;
        this.A00 = jSv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList immutableListA00 = 393.A00(this.A01);
        Io2 io2 = new Io2();
        io2.A00 = immutableListA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        JSv jSv = this.A00;
        jSv.A06 = io2;
        Iterator it = jSv.A09.iterator();
        while (it.hasNext()) {
            PublicChannelInvitesItemSupplierImplementation publicChannelInvitesItemSupplierImplementation = ((JiS) it.next()).A00;
            StaticUnitConfig staticUnitConfig = PublicChannelInvitesItemSupplierImplementation.A06;
            publicChannelInvitesItemSupplierImplementation.A03 = io2;
            publicChannelInvitesItemSupplierImplementation.A02.A00("MSYS_THREAD_LIST", "public_channel_invites");
        }
    }
}
