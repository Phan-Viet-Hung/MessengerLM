package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0J extends Uut {
    public Vln A00;

    public void A06(9Ae r10) {
        Vln vln = this.A00;
        List listBGS = vln.BGS(32);
        csz.A0a(listBGS);
        boolean z = vln.getBoolean(36, false);
        Vln vlnCIu = vln.CIu(38);
        int iBH7 = vln.BH7();
        AbstractC5262Mko.A01();
        Stack stack = AbstractC5262Mko.A00;
        if (stack != null) {
            int size = stack.size();
            for (int i = 0; i < size; i++) {
                Object objElementAt = AbstractC5262Mko.A00.elementAt(i);
                objElementAt.getClass();
                C4317MKo c4317MKo = (C4317MKo) objElementAt;
                if (c4317MKo.A00 == iBH7) {
                    Dialog dialog = (Dialog) c4317MKo.A02.get();
                    if (dialog == null || !dialog.isShowing()) {
                        break;
                        break;
                    } else {
                        0sS.A0F("FBOpenDialogAction", "Ignoring open for shown dialog");
                        return;
                    }
                }
            }
        }
        Context context = r10.A00;
        csz.A0a(context);
        1PS r3 = Fv5.A0E(context);
        TeU teUA04 = TmH.A04(r3);
        teUA04.A24(Uvn.A02(r10, "openDialog", listBGS));
        TmH tmHA23 = teUA04.A23();
        csz.A0a(tmHA23);
        20b r0 = new 20b(r3);
        r0.A04 = tmHA23;
        ComponentTree componentTreeA00 = r0.A00();
        Context context2 = r3.A0B;
        View viewA06 = LithoView.A0F.A06(context2, componentTreeA00);
        Dialog dialog2 = new Dialog(context2, 2132869708);
        viewA06.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        dialog2.setContentView(viewA06);
        dialog2.setCancelable(!z);
        AbstractC5262Mko.A03(dialog2, vln.getString(33), vln.BH7());
        dialog2.setOnDismissListener(new DialogInterfaceOnDismissListenerC5391Mnb(dialog2, 1));
        if (vlnCIu != null) {
            dialog2.setOnCancelListener(new Ux8(vlnCIu, r10, 1));
        }
        dialog2.show();
    }
}
