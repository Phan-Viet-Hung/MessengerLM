package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mbi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4791Mbi {
    public final InterfaceC6685NRf A00;
    public final C6403NEb A01;
    public final Function0 A02;
    public final C5309Mm7 A03;

    public C4791Mbi(InterfaceC6685NRf interfaceC6685NRf, C6403NEb c6403NEb, Function0 function0, C5309Mm7 c5309Mm7) {
        4HX.A1O(interfaceC6685NRf, c5309Mm7, function0);
        this.A00 = interfaceC6685NRf;
        this.A01 = c6403NEb;
        this.A03 = c5309Mm7;
        this.A02 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4791Mbi) {
                C4791Mbi c4791Mbi = (C4791Mbi) obj;
                if (!this.A00.equals(c4791Mbi.A00) || !csz.areEqual(this.A01, c4791Mbi.A01) || !this.A03.equals(c4791Mbi.A03) || !this.A02.equals(c4791Mbi.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A03, (18k.A07(this.A00) + 002.A04(this.A01)) * 31));
    }

    public String toString() {
        InterfaceC6685NRf interfaceC6685NRf = this.A00;
        C6403NEb c6403NEb = this.A01;
        C5309Mm7 c5309Mm7 = this.A03;
        Function0 function0 = this.A02;
        StringBuilder sbA0t = 001.A0t(interfaceC6685NRf, "WidgetFullViewPayload(params=");
        sbA0t.append(", containerConfig=");
        sbA0t.append(c6403NEb);
        sbA0t.append(", unifiedResponseActionHandlers=");
        sbA0t.append(c5309Mm7);
        return 18n.A0U(function0, ", pricePillMarkersEnabled=", sbA0t);
    }
}
