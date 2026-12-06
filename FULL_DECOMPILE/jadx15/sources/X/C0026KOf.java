package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.KOf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0026KOf implements InterfaceC0802Kps {
    public final /* synthetic */ K3M A00;

    public C0026KOf(K3M k3m) {
        this.A00 = k3m;
    }

    @Override // X.InterfaceC0802Kps
    public void FXY(Integer num) {
        K3M k3m = this.A00;
        if (csz.areEqual(k3m.A0A, num)) {
            return;
        }
        k3m.A0A = num;
        K3M.A02(k3m);
    }

    @Override // X.InterfaceC0802Kps
    public void FXZ() {
        K3M k3m = this.A00;
        if (!k3m.A0F) {
            k3m.A0F = true;
            K3M.A02(k3m);
        }
    }

    @Override // X.InterfaceC0802Kps
    public void FXa(int i) {
        FXd(this.A00.A00.getString(i), null);
    }

    @Override // X.InterfaceC0802Kps
    public void FXb(String str) {
        csz.A0n(str);
        FXd(str, null);
    }

    @Override // X.InterfaceC0802Kps
    /* JADX INFO: renamed from: FXc */
    public void FXd(String str, String str2) {
        csz.A0q(str, 0);
        K3M k3m = this.A00;
        k3m.A0C = str;
        k3m.A0B = str2;
        k3m.A0E = false;
        K3M.A02(k3m);
    }

    @Override // X.InterfaceC0802Kps
    public void FXd(String str, String str2) {
        K3M k3m = this.A00;
        k3m.A0C = str;
        k3m.A0B = str2;
        k3m.A0E = true;
        K3M.A02(k3m);
    }

    @Override // X.InterfaceC0802Kps
    public void FXe(InterfaceC0684Knx interfaceC0684Knx, String str, String str2) {
        K3M k3m = this.A00;
        k3m.A0C = str;
        k3m.A0B = str2;
        k3m.A0E = true;
        FY3(interfaceC0684Knx);
    }

    @Override // X.InterfaceC0802Kps
    public void FY3(InterfaceC0684Knx interfaceC0684Knx) {
        ImmutableList immutableListA00 = null;
        ImmutableList immutableListCCh = interfaceC0684Knx != null ? interfaceC0684Knx.CCh() : null;
        K3M k3m = this.A00;
        if (immutableListCCh != null && !immutableListCCh.isEmpty()) {
            19I.A0H(k3m.A02);
            FbUserSession fbUserSession = k3m.A01;
            if (18k.A1Y(18l.A0M(fbUserSession), 72341444132348688L)) {
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj : immutableListCCh) {
                    Jo6 jo6 = (Jo6) obj;
                    if (jo6.A01 != 0 && !jo6.A07) {
                        arrayListA0z.add(obj);
                    }
                }
                ArrayList arrayListA0z2 = 001.A0z();
                for (Object obj2 : immutableListCCh) {
                    Jo6 jo7 = (Jo6) obj2;
                    if (jo7.A01 == 0 || jo7.A07) {
                        arrayListA0z2.add(obj2);
                    }
                }
                19I.A0H(k3m.A03);
                immutableListA00 = Jxj.A00(k3m.A00, fbUserSession, new C0045KOy(arrayListA0z2, 1), (InterfaceC0686Knz) null, arrayListA0z.isEmpty() ? null : ImmutableList.copyOf(arrayListA0z), 0, false);
            } else {
                19I.A0H(k3m.A03);
                immutableListA00 = Jxj.A00(k3m.A00, fbUserSession, new C0045KOy(immutableListCCh, 2), (InterfaceC0686Knz) null, (ImmutableList) null, 0, false);
            }
        }
        k3m.A09 = immutableListA00;
        K3M.A02(k3m);
    }

    @Override // X.InterfaceC0802Kps
    public void Fnw(boolean z) {
        K3M k3m = this.A00;
        k3m.A0D = z;
        K3M.A02(k3m);
    }
}
