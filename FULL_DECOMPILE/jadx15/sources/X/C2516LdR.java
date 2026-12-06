package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.UUID;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LdR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2516LdR extends DataClassSuper {
    public InterfaceC6679NQz A00;
    public InterfaceC6679NQz A01;
    public ae4 A02;
    public UUID A03;
    public UUID A04;

    public static ZyK A00(b70 b70Var, ZyK zyK, C2516LdR c2516LdR, ae4 ae4Var, Yoq yoq) {
        ZyK zyK2 = new ZyK(b70Var, A01(c2516LdR.A01, c2516LdR.A00, ae4Var, c2516LdR.A04, c2516LdR.A03), zyK.A02);
        3Bf.A00((Object) null, zyK2, (3Bf) yoq);
        return zyK2;
    }

    public static final C2516LdR A01(InterfaceC6679NQz interfaceC6679NQz, InterfaceC6679NQz interfaceC6679NQz2, ae4 ae4Var, UUID uuid, UUID uuid2) {
        18n.A1B(uuid, uuid2, interfaceC6679NQz, interfaceC6679NQz2);
        C2516LdR c2516LdR = new C2516LdR();
        c2516LdR.A04 = uuid;
        c2516LdR.A03 = uuid2;
        c2516LdR.A01 = interfaceC6679NQz;
        c2516LdR.A00 = interfaceC6679NQz2;
        c2516LdR.A02 = ae4Var;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2516LdR;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2516LdR) {
                C2516LdR c2516LdR = (C2516LdR) obj;
                if (!csz.areEqual(this.A04, c2516LdR.A04) || !csz.areEqual(this.A03, c2516LdR.A03) || !csz.areEqual(this.A01, c2516LdR.A01) || !csz.areEqual(this.A00, c2516LdR.A00) || this.A02 != c2516LdR.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 002.A05(this.A00, 002.A05(this.A01, 002.A05(this.A03, 18k.A07(this.A04)))));
    }

    public String toString() {
        UUID uuid = this.A04;
        UUID uuid2 = this.A03;
        InterfaceC6679NQz interfaceC6679NQz = this.A01;
        InterfaceC6679NQz interfaceC6679NQz2 = this.A00;
        ae4 ae4Var = this.A02;
        StringBuilder sbA0t = 001.A0t(uuid, "SetLinkResult(txId=");
        sbA0t.append(", rxId=");
        sbA0t.append(uuid2);
        sbA0t.append(", txTransformer=");
        sbA0t.append(interfaceC6679NQz);
        sbA0t.append(", rxTransformer=");
        sbA0t.append(interfaceC6679NQz2);
        sbA0t.append(ANQ.A00(435));
        sbA0t.append(ae4Var);
        return 18n.A0U((Object) null, ", rollover=", sbA0t);
    }
}
