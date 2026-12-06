package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.modularsync.contacts.darktest.fetcher.MDCoreContactInboxTrayDarkTestFetcher;
import com.facebook.messaging.photobucket.threadsettings.dataprovider.InlineMomentsDataProviderImpl;

/* JADX INFO: renamed from: X.Kdv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0417Kdv extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0417Kdv(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A03 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        Object objA01;
        int i = this.$t;
        this.A02 = obj;
        this.A01 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((MDCoreContactInboxTrayDarkTestFetcher) this.A03).A00(0, this);
            case TonePalette.NEUTRAL /* 1 */:
                objA01 = InlineMomentsDataProviderImpl.A01((InlineMomentsDataProviderImpl) this.A03, (String) null, this, 0);
                break;
            default:
                objA01 = InlineMomentsDataProviderImpl.A02((InlineMomentsDataProviderImpl) this.A03, (String) null, this, 0);
                break;
        }
        return objA01 == 1HI.A02 ? objA01 : new 04J(objA01);
    }
}
