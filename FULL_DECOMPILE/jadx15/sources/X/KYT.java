package X;

import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ProfileSellingInvoice;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYT implements 655 {
    public final /* synthetic */ JrO A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ boolean A02;

    public KYT(JrO jrO, SettableFuture settableFuture, boolean z) {
        this.A00 = jrO;
        this.A01 = settableFuture;
        this.A02 = z;
    }

    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void onSuccess(63B r26) {
        InterfaceC1138KvJ interfaceC1138KvJ;
        InterfaceC1137KvI interfaceC1137KvICEO;
        if (r26 == null || (interfaceC1138KvJ = (InterfaceC1138KvJ) r26.Cue()) == null || (interfaceC1137KvICEO = interfaceC1138KvJ.CEO()) == null) {
            Edf(new Throwable("Received null result from graphql fetch"));
            return;
        }
        37K r4 = interfaceC1137KvICEO.AMp();
        ((3ET) this.A00.A02.getValue()).A09();
        SettableFuture settableFuture = this.A01;
        boolean z = this.A02;
        MarketplaceThreadUserData marketplaceThreadUserData = null;
        String strA0V = null;
        String strA0V2 = null;
        MarketplaceThreadUserData marketplaceThreadUserData2 = null;
        37K r3 = r4.A0d();
        if (r3 != null) {
            37K r2 = r3.A0b();
            marketplaceThreadUserData = r2 != null ? new MarketplaceThreadUserData(null, null, null, r2.A0V(), 0.0f, 0, 0, 0, 0L, false, false) : null;
            37K r5 = r3.A0h();
            if (r5 != null) {
                marketplaceThreadUserData2 = new MarketplaceThreadUserData(null, null, null, r5.A0V(), 0.0f, 0, 0, 0, 0L, false, false);
            }
        }
        37K r6 = r4.A0c();
        if (r6 != null) {
            strA0V = r6.A0V();
            3EZ r7 = 7Bu.A0M(r6, 37K.class, 181975684, 1528327258);
            if (r7 != null && z) {
                strA0V2 = r7.A0V();
            }
        }
        settableFuture.set(new MarketplaceThreadData(marketplaceThreadUserData, marketplaceThreadUserData2, (ProfileSellingInvoice) null, (ImmutableList) null, strA0V, strA0V2, false, false, false, false, false, false, false, false, false));
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        ((3ET) this.A00.A02.getValue()).A09();
        this.A01.setException(th);
    }
}
