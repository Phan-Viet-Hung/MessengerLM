package X;

import android.app.Dialog;
import android.widget.Button;
import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRI implements InterfaceC0700KoD {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KRI(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0046  */
    @Override // X.InterfaceC0700KoD
    public final void Ek8(int i, boolean z) {
        Button button;
        boolean z2;
        switch (this.$t) {
            case 0:
                ((2D0) this.A00).element = i;
                Vw9 vw9 = (Vw9) ((1G5) this.A01).element;
                if (vw9 != null && (button = vw9.A00.A0H) != null) {
                    button.setEnabled(true);
                    break;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Dialog dialog = (Dialog) ((1G5) this.A00).element;
                if (dialog != null) {
                    dialog.dismiss();
                }
                4HW.A1R(((02y) ((List) this.A01).get(i)).second);
                break;
            default:
                JT6 jt6 = (JT6) this.A01;
                1rf r3 = (1rf) 19I.A0F(jt6.A05);
                List list = (List) this.A00;
                r3.A00(0SF.A0b("Click on choice: ", ((KOY) list.get(i)).A02), 0Rv.A01);
                jt6.A00 = i;
                Vw9 vw10 = jt6.A03;
                int size = list.size();
                csz.A0t(vw10, AbstractC1599L6s.A00(53));
                Button button2 = vw10.A00.A0H;
                if (button2 != null) {
                    int i2 = jt6.A00;
                    if (i2 >= 0) {
                        z2 = i2 < size;
                    }
                    button2.setEnabled(z2);
                }
                InterfaceC0668Knh interfaceC0668Knh = jt6.A08;
                if (interfaceC0668Knh != null) {
                    interfaceC0668Knh.EJX(jt6.A00);
                }
                break;
        }
    }
}
