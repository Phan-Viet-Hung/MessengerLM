package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQG implements DYq {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 7ka A01;
    public final /* synthetic */ K6H A02;
    public final /* synthetic */ C0280KYe A03;
    public final /* synthetic */ HashMap A04;

    public KQG(FbUserSession fbUserSession, 7ka r2, K6H k6h, C0280KYe c0280KYe, HashMap map) {
        this.A02 = k6h;
        this.A00 = fbUserSession;
        this.A03 = c0280KYe;
        this.A01 = r2;
        this.A04 = map;
    }

    public void Ejq() {
        K6H k6h = this.A02;
        C0280KYe c0280KYe = this.A03;
        K6H.A08(this.A01, k6h, c0280KYe, 0Rv.A01, this.A04);
    }

    public void FGh() {
        K6H k6h = this.A02;
        C0280KYe c0280KYe = this.A03;
        K6H.A08(this.A01, k6h, c0280KYe, 0Rv.A00, this.A04);
    }
}
