package X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* JADX INFO: renamed from: X.Mnd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnDismissListenerC5393Mnd implements DialogInterface.OnDismissListener {
    public NSC A01;
    public Dialog A00 = null;
    public final RQi A02 = (RQi) 195.A02(131385);

    public void A00() {
        Dialog dialog = this.A00;
        if (dialog != null) {
            try {
                dialog.dismiss();
                this.A00 = null;
            } catch (Exception e) {
                0sY.A03("CIXNTActionProgressDialogController", "Failed to dismiss dialog", new Object[]{e});
            }
        }
    }

    public void A01(Context context, R5x r5x, NSC nsc) {
        WgL wgL;
        if (r5x.ordinal() != 2) {
            wgL = new WgL(context, 0);
            1PS r1 = new 1PS(context);
            2pS r5 = 2pQ.A00(r1, 0);
            5T1 r4 = new 5T1(r1, (String) null);
            Float fValueOf = Float.valueOf(16.0f);
            r4.A27(98C.A04(fValueOf, fValueOf, 0));
            5T1 r7 = new 5T1(r1, (String) null);
            2RU r6 = 1Rq.A04(r1, 0);
            r6.A2K(context.getString(2132024450));
            r6.A2A(14.0f);
            r6.A1Y(2J8.A06, 12.0f);
            1js r0 = 1js.A1h;
            1k9 r3 = 1k7.A02;
            r6.A2C(r3.A04(context, r0));
            r6.A2M(false);
            r7.A27(r6.A24());
            r4.A26(r7);
            ((2Ik) r4).A04 = 2JR.A03;
            r4.A0q(42.0f);
            r4.A0a(100.0f);
            AbstractC1603L6w.A1I(r5, r4);
            LithoView lithoViewA03 = 1uA.A03(r1, ComponentTree.A04(r5.A22(), r1).A00());
            Dhh.A14(lithoViewA03, r3.A02(context));
            wgL.setContentView(lithoViewA03);
            wgL.A0G(iVH.A00);
            Window window = wgL.getWindow();
            window.getClass();
            window.setSoftInputMode(16);
            wgL.getWindow().setStatusBarColor(r3.A04(context, 1js.A0c));
        } else {
            wgL = new 5j7(context);
            wgL.A0C(true);
            wgL.A0B(context.getString(2132024450));
        }
        this.A00 = wgL;
        this.A01 = nsc;
        this.A01 = nsc;
        wgL.setOnDismissListener(this);
        this.A00.show();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.A00 = null;
        NSC nsc = this.A01;
        if (nsc != null) {
            nsc.DjJ();
            this.A01 = null;
        }
    }
}
