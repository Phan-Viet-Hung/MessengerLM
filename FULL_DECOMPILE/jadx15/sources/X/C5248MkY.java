package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5248MkY {
    public Context A00;
    public M3A A01;
    public WlN A02;

    public static final C5248MkY A00(Context context, View view, CharSequence charSequence, int i) {
        csz.A0f(charSequence);
        if (context == null) {
            context = null;
        }
        WlN wlNA00 = WlN.A00(context, view, charSequence, i);
        ((XcF) wlNA00).A0C.getChildAt(0).A01.setText(charSequence);
        ((XcF) wlNA00).A00 = i;
        C5248MkY c5248MkY = new C5248MkY();
        c5248MkY.A02 = wlNA00;
        c5248MkY.A00 = 18l.A08(((XcF) wlNA00).A0C);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5248MkY;
    }

    public static final C5248MkY A01(View view, CharSequence charSequence, int i) {
        csz.A0n(view);
        return A00(null, view, charSequence, i);
    }

    public static final C5248MkY A02(View view, String str) {
        csz.A0o(str);
        Resources resources = view.getResources();
        C5248MkY c5248MkYA00 = A00(null, view, str, 0);
        c5248MkYA00.A05(resources.getColor(2132344936));
        c5248MkYA00.A04(resources.getColor(2132345131));
        return c5248MkYA00;
    }

    public final void A03() {
        WlN wlN = this.A02;
        ((XcF) wlN).A0C.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5436Mpr(this, 3));
        ANS.A0I().A0D();
        wlN.A06();
    }

    public final void A04(int i) {
        ((XcF) this.A02).A0C.setBackground(Fv3.A08(i));
    }

    public final void A05(int i) {
        Dhk.A0D(((XcF) this.A02).A0C, 2131431809).setTextColor(i);
    }

    public final void A06(M3A m3a) {
        List list;
        this.A01 = m3a;
        WlN wlN = this.A02;
        X1x x1x = wlN.A01;
        if (x1x != null && (list = ((XcF) wlN).A0G) != null) {
            list.remove(x1x);
        }
        List listA0z = ((XcF) wlN).A0G;
        if (listA0z == null) {
            listA0z = 001.A0z();
            ((XcF) wlN).A0G = listA0z;
        }
        listA0z.add(m3a);
        wlN.A01 = m3a;
    }
}
