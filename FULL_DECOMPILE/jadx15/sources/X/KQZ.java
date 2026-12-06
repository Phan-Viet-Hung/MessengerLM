package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQZ implements InterfaceC0760KpB {
    public final FbUserSession A00;
    public final Iqj A01;
    public final InterfaceC0760KpB A02;
    public final /* synthetic */ K1m A03;

    public KQZ(FbUserSession fbUserSession, Iqj iqj, InterfaceC0760KpB interfaceC0760KpB, K1m k1m) {
        this.A03 = k1m;
        this.A01 = iqj;
        this.A00 = fbUserSession;
        this.A02 = interfaceC0760KpB;
    }

    @Override // X.InterfaceC0760KpB
    public void Edf(Throwable th) {
        int i;
        csz.A0n(th);
        String string = !(th instanceof C0411Kdg) ? th.toString() : null;
        J4B j4b = this.A03;
        FbUserSession fbUserSession = this.A00;
        Iqj iqj = this.A01;
        if (j4b.A03().A01()) {
            if (iqj.A08 && iqj.A09) {
                i = 0;
            } else {
                i = 2;
                if (iqj.A09) {
                    i = 1;
                }
            }
            K1m.A00(iqj, new KmN(fbUserSession, j4b, i));
        } else {
            new C0566Kkj(j4b instanceof J4B ? (K63) j4b.A06.getValue() : ((J4C) j4b).A08, iqj.A09 ? 0 : 1).invoke(iqj.A01, iqj.A07, iqj.A05, string, iqj.A02, iqj.A00, iqj.A03, iqj.A04);
        }
        InterfaceC0760KpB interfaceC0760KpB = this.A02;
        if (interfaceC0760KpB != null) {
            interfaceC0760KpB.Edf(th);
        }
    }

    @Override // X.InterfaceC0760KpB
    public void onSuccess() {
        int i;
        Iqj iqj = this.A01;
        J4B j4b = this.A03;
        boolean z = j4b instanceof J4B;
        if (z) {
            19I.A0F(j4b.A02);
        } else {
            19I.A0F(((J4C) j4b).A03);
        }
        ThreadKey threadKey = iqj.A01;
        5k2 r6 = 1B2.A09();
        if (threadKey != null && threadKey.A1J() && 18k.A1W(1Dr.A0A, r6, 36317362986692549L)) {
            (z ? (RFe) 19I.A0F(j4b.A02) : (RFe) 19I.A0F(((J4C) j4b).A03)).A00(iqj.A09 ? 0Rv.A00 : 0Rv.A01, 0Rv.A00, iqj.A07);
        }
        FbUserSession fbUserSession = this.A00;
        if (j4b.A03().A01()) {
            if (iqj.A08 && iqj.A09) {
                i = 3;
            } else {
                i = 5;
                if (iqj.A09) {
                    i = 4;
                }
            }
            K1m.A00(iqj, new KmN(fbUserSession, j4b, i));
        } else {
            K1m.A01(iqj, new C0565Kki(z ? (K63) j4b.A06.getValue() : ((J4C) j4b).A08, iqj.A09 ? 2 : 3));
        }
        InterfaceC0760KpB interfaceC0760KpB = this.A02;
        if (interfaceC0760KpB != null) {
            interfaceC0760KpB.onSuccess();
        }
    }
}
