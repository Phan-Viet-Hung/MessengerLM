package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Deprecated;

/* JADX INFO: renamed from: X.LsW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated(message = "Use [FDSButton] instead.")
public final class C3404LsW extends 1NX {
    public static final Typeface A07;
    public int A00;
    public Drawable A01;
    public FbUserSession A02;
    public 5nA A03;
    public 1Rt A04;
    public CharSequence A05;
    public boolean A06;

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        csz.A0a(typefaceCreate);
        A07 = typefaceCreate;
    }

    public 1Jx render(2Gk r26) {
        int i;
        CharSequence charSequence;
        csz.A0q(r26, 0);
        18w r23 = 18w.A00(131115);
        1PS r0 = r26.A0D;
        Context context = r0.A0B;
        int i2 = this.A00;
        int resourceId = 0;
        ColorStateList colorStateListA00 = null;
        int dimensionPixelSize = 0;
        int dimensionPixelSize2 = 0;
        int dimensionPixelSize3 = 0;
        int dimensionPixelSize4 = 0;
        int dimensionPixelSize5 = 0;
        int dimensionPixelSize6 = 0;
        csz.A0q(context, 0);
        SparseIntArray sparseIntArray = AbstractC4587MVm.A00;
        int i3 = i2 & 16776960;
        if (i3 == 256 || i3 == 1024 || i3 == 2048 || i3 == 4096 || i3 == 8192 || i3 == 16384) {
            i2 ^= i3;
            if (i3 == 256) {
                i = 65536;
            } else if (i3 == 1024) {
                i = 262144;
            } else if (i3 == 2048) {
                i = 524288;
            } else if (i3 == 4096) {
                i = 1048576;
            } else if (i3 == 8192) {
                i = 2097152;
            } else if (i3 == 16384) {
                i = 4194304;
            }
            i2 |= i;
        }
        int[] iArr = {sparseIntArray.get(i2 & 255, -1), sparseIntArray.get(i2 & 16776960, -1)};
        int i4 = 0;
        do {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr[i4], 1iF.A19);
            csz.A0a(typedArrayObtainStyledAttributes);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 7) {
                    dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 9) {
                    dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 0) {
                    resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 8) {
                    colorStateListA00 = 7vK.A00(context, typedArrayObtainStyledAttributes, index);
                } else if (index == 1) {
                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            i4++;
        } while (i4 < 2);
        02y[] r8 = Fv9.A1b();
        8fu r9 = 8ft.A04(r0);
        Drawable drawable = this.A01;
        8ft r1 = r9.A00;
        r1.A09 = drawable;
        r1.A02 = dimensionPixelSize;
        r1.A06 = colorStateListA00;
        CharSequence transformation = (!this.A06 || (charSequence = this.A05) == null) ? this.A05 : ((AjO) r23.get()).getTransformation(charSequence, (View) null);
        8ft r2 = r9.A00;
        r2.A0F = transformation;
        r2.A05 = dimensionPixelSize6;
        r2.A01 = dimensionPixelSize2;
        r2.A08 = A07;
        r9.A1I(this.A03);
        r9.A0z(dimensionPixelSize3);
        r9.A0w(resourceId);
        r9.A1f(2J8.A08, dimensionPixelSize5);
        r9.A1f(2J8.A04, dimensionPixelSize4);
        r9.A1q("com.facebook.fig.components.button.FigButtonComponentSpec");
        2Ii.A00(r9, this.A04);
        r9.A0B();
        8ft r3 = r9.A00;
        csz.A0a(r3);
        return AbstractC1601L6u.A0Y(r3, r8);
    }
}
