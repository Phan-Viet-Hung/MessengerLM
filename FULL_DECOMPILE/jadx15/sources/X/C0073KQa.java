package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KQa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0073KQa implements InterfaceC0760KpB {
    public final /* synthetic */ long A00;
    public final /* synthetic */ K6N A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C0073KQa(K6N k6n, String str, String str2, long j, boolean z) {
        this.A01 = k6n;
        this.A04 = z;
        this.A00 = j;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // X.InterfaceC0760KpB
    public void Edf(Throwable th) {
        csz.A0n(th);
        K6N k6n = this.A01;
        K6N.A0D(k6n, this.A03, this.A04);
        7Bs.A0W(k6n.A0K).flowEndFail(this.A00, "BlockUserPresenter::getMessengerBlockCallback", th.getMessage());
        K6N.A0C(k6n, 0Rv.A0j);
    }

    @Override // X.InterfaceC0760KpB
    public void onSuccess() {
        K6N k6n = this.A01;
        boolean z = this.A04;
        K6N.A0E(k6n, z);
        7Bs.A0W(k6n.A0K).flowEndSuccess(this.A00);
        2SP r2 = k6n.A05;
        String str = this.A02;
        csz.A0o(str);
        KGL kgl = new KGL();
        kgl.A01 = z;
        kgl.A00 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.A03(kgl);
        K6N.A0C(k6n, 0Rv.A0Y);
    }
}
