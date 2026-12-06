package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: X.Lxe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3719Lxe extends 1Nm {
    public C3719Lxe() {
        super("HomeFloorShadowComponent");
    }

    public /* bridge */ /* synthetic */ 1Oh A0i() {
        return new C5721MuT();
    }

    public void A0l(1PS r5, 1OT r6, 1Oh r7) {
        csz.A0o(r6);
        3cQ r3 = ((2aI) r6).A01;
        Integer numValueOf = Integer.valueOf((r3.A0B() - r3.A08()) - r3.A09());
        Integer numValueOf2 = Integer.valueOf((r3.A05() - r3.A0A()) - r3.A07());
        C5721MuT c5721MuT = (C5721MuT) r7;
        c5721MuT.A01 = numValueOf;
        c5721MuT.A00 = numValueOf2;
    }

    public void A0m(1Oh r2, 1Oh r3) {
        C5721MuT c5721MuT = (C5721MuT) r2;
        C5721MuT c5721MuT2 = (C5721MuT) r3;
        c5721MuT.A00 = c5721MuT2.A00;
        c5721MuT.A01 = c5721MuT2.A01;
    }

    public boolean A0o() {
        return true;
    }

    public void A0s(1PS r9, 1Oh r10, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C5721MuT c5721MuT = (C5721MuT) r10;
        int iIntValue = c5721MuT.A01.intValue();
        int iIntValue2 = c5721MuT.A00.intValue();
        boolean zA1Q = 18m.A1Q(r9, viewGroup);
        viewGroup.removeAllViews();
        View view = new View(r9.A0B);
        int i = (int) (iIntValue * 0.4f);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1090519039, 1090519039, 16777215});
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(zA1Q ? 1 : 0);
        gradientDrawable.setGradientRadius(i);
        view.setBackgroundDrawable(gradientDrawable);
        view.setPivotY(iIntValue2);
        view.setScaleY(0.3f);
        view.setTranslationY((-iIntValue2) * (-2.9802322E-8f));
        AbstractC1601L6u.A1H(view, -1);
        viewGroup.addView(view);
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean isEquivalentProps(1Jx r4) {
        if (this != r4) {
            return r4 != null && getClass() == r4.getClass();
        }
        return true;
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        return new FrameLayout(context);
    }
}
