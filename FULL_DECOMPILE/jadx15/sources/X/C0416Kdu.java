package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import com.facebook.messaging.wellbeing.spectra.viewercontacts.graphql.SpectraViewerContactsFetcher;
import com.meta.metaai.shared.consentnux.data.MetaAIConsentRemoteDataSource;

/* JADX INFO: renamed from: X.Kdu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0416Kdu extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0416Kdu(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A03 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        Object objA01;
        int i = this.$t;
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return MessengerMsysDbNetworkFetcher.A05((MessengerMsysDbNetworkFetcher) this.A03, (9op) null, (Long) null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((SpectraViewerContactsFetcher) this.A03).A01((FbUserSession) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                objA01 = ((MetaAIConsentRemoteDataSource) this.A03).A01(this);
                break;
            default:
                objA01 = ((MetaAIConsentRemoteDataSource) this.A03).A02(this);
                break;
        }
        return objA01 == 1HI.A02 ? objA01 : new 04J(objA01);
    }
}
