package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N62 implements InterfaceC7007Nbc {
    public final Integer A00;
    public final Integer A01;
    public final List A02;
    public final boolean A03;

    public N62(Integer num, Integer num2, List list) {
        this.A02 = list;
        this.A01 = num;
        this.A00 = num2;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C5307Mm5.A00(it).BqX()) {
                    z = true;
                    break;
                }
            }
        }
        this.A03 = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "addon_action";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A03;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N62) {
                N62 n62 = (N62) obj;
                if (!csz.areEqual(this.A02, n62.A02) || this.A01 != n62.A01 || this.A00 != n62.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A02);
        int iIntValue = this.A01.intValue();
        int iA0I = Dhl.A0I(iIntValue != 0 ? "END" : "START", iIntValue, iA07);
        int iIntValue2 = this.A00.intValue();
        return 4HW.A09(iIntValue2 != 0 ? "SEND_TO_CHAT" : "COPY_TO_CLIPBOARD", iIntValue2, iA0I);
    }

    public String toString() {
        List list = this.A02;
        Integer num = this.A01;
        Integer num2 = this.A00;
        StringBuilder sbA0t = 001.A0t(list, "AddonActionSectionContent(items=");
        sbA0t.append(AbstractC1603L6w.A06(num, ", alignment=", sbA0t) != 0 ? "END" : "START");
        return AbstractC1602L6v.A16(AbstractC1603L6w.A06(num2, ", actionType=", sbA0t) != 0 ? "SEND_TO_CHAT" : "COPY_TO_CLIPBOARD", sbA0t);
    }
}
