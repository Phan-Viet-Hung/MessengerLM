package X;

import android.content.Context;

/* JADX INFO: renamed from: X.KOe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0025KOe implements InterfaceC0802Kps {
    public final /* synthetic */ JzV A00;

    public C0025KOe(JzV jzV) {
        this.A00 = jzV;
    }

    @Override // X.InterfaceC0802Kps
    public /* synthetic */ void FXY(Integer num) {
    }

    @Override // X.InterfaceC0802Kps
    public /* synthetic */ void FXZ() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0802Kps
    public void FXa(int i) throws 0S4 {
        Context context = this.A00.A00;
        if (context == null) {
            csz.A0x("context");
            throw 0S4.createAndThrow();
        }
        FXd(context.getString(i), null);
    }

    @Override // X.InterfaceC0802Kps
    public void FXb(String str) {
        csz.A0n(str);
        FXd(str, null);
    }

    @Override // X.InterfaceC0802Kps
    /* JADX INFO: renamed from: FXc, reason: merged with bridge method [inline-methods] */
    public void FXd(String str, String str2) {
        csz.A0n(str);
        JzV jzV = this.A00;
        jzV.A05 = str;
        jzV.A04 = str2;
        JzV.A00(jzV);
    }

    @Override // X.InterfaceC0802Kps
    public /* synthetic */ void FXe(InterfaceC0684Knx interfaceC0684Knx, String str, String str2) {
        FXd(str, str2);
    }

    @Override // X.InterfaceC0802Kps
    public void FY3(InterfaceC0684Knx interfaceC0684Knx) {
    }

    @Override // X.InterfaceC0802Kps
    public void Fnw(boolean z) {
        JzV jzV = this.A00;
        jzV.A06 = z;
        JzV.A00(jzV);
    }
}
