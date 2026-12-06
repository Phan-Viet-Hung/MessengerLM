package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mpr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnAttachStateChangeListenerC5436Mpr implements View.OnAttachStateChangeListener {
    public final int $t;
    public final Object A00;

    public ViewOnAttachStateChangeListenerC5436Mpr(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        View view2;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                ((View) this.A00).removeOnAttachStateChangeListener(this);
                Object parent = view.getParent();
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    LCW lcw = new LCW(1);
                    lcw.A00 = view2;
                    lcw.A01 = new int[2];
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    0R4.A01(view2, lcw);
                    break;
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4694Ma1 c4694Ma1 = (C4694Ma1) this.A00;
                ((C4851Mci) 19I.A0F(c4694Ma1.A02)).A00(c4694Ma1.A04, c4694Ma1.A00);
                c4694Ma1.A00((C4851Mci) 19I.A0F(c4694Ma1.A02));
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        List list;
        switch (this.$t) {
            case 0:
                4HW.A1R(this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4694Ma1 c4694Ma1 = (C4694Ma1) this.A00;
                C4851Mci c4851Mci = (C4851Mci) 19I.A0F(c4694Ma1.A02);
                MKA mka = c4694Ma1.A00;
                C4614MWo c4614MWo = c4694Ma1.A04;
                if (mka != null) {
                    c4851Mci.A01.remove(mka.A01, c4614MWo);
                }
                break;
            default:
                C5248MkY c5248MkY = (C5248MkY) this.A00;
                M3A m3a = c5248MkY.A01;
                if (m3a != null) {
                    WlN wlN = c5248MkY.A02;
                    m3a.A02(wlN, 3);
                    X1x x1x = wlN.A01;
                    if (x1x != null && (list = ((XcF) wlN).A0G) != null) {
                        list.remove(x1x);
                    }
                    wlN.A01 = null;
                }
                break;
        }
    }
}
