package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: X.LxD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3693LxD extends 1Nm {
    public C3693LxD() {
        super("P2PPaymentCredentialPickerCardIcons");
    }

    public 1Jx A0w(1PS r9) {
        5T1 r2 = AbstractC4916Mdl.A00(r9);
        Context context = r9.A0E.A00;
        Drawable drawable = context.getDrawable(2132738050);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        Float fValueOf = Float.valueOf(44.0f);
        2J8 r5 = 2J8.A05;
        2QH r7 = 2QH.A09;
        r2.A27(MRB.A00(drawable, scaleType, 1Ry.A02(r5, ANR.A01(r7)).A00, fValueOf, fValueOf));
        r2.A27(MRB.A00(context.getDrawable(2132738049), scaleType, 1Ry.A02(r5, ANR.A01(r7)).A00, fValueOf, fValueOf));
        r2.A27(MRB.A00(context.getDrawable(2132738209), scaleType, 1Ry.A02(r5, ANR.A01(r7)).A00, fValueOf, fValueOf));
        ((2Ik) r2).A04 = 2JR.A03;
        r2.A0k(ANR.A01(2QH.A05));
        return r2.A22();
    }

    public final Object[] getProps() {
        return 1Jx.EMPTY_ARRAY;
    }
}
