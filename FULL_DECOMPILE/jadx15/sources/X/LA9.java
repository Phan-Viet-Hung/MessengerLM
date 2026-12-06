package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LA9 extends Drawable {
    public final Paint A00;
    public final /* synthetic */ 4MF A01;
    public final /* synthetic */ FDSDualProfilePhoto A02;
    public final /* synthetic */ 65P A03;

    public LA9(4MF r4, FDSDualProfilePhoto fDSDualProfilePhoto, 65P r6) {
        this.A03 = r6;
        this.A02 = fDSDualProfilePhoto;
        this.A01 = r4;
        Paint paintA0E = AbstractC1600L6t.A0E();
        paintA0E.setColor(Fv5.A01(1js.A16, r6.BMg()));
        paintA0E.setAntiAlias(true);
        this.A00 = paintA0E;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws 0Up {
        4MF r6;
        4MH r0;
        csz.A0q(canvas, 0);
        float fWidth = 18k.A0L(this).width();
        float f = fWidth * 0.66f;
        float f2 = f / 2.0f;
        65P r7 = this.A03;
        FDSDualProfilePhoto fDSDualProfilePhoto = this.A02;
        if (r7.Fzs(fDSDualProfilePhoto.dualProfilePhotoSize.profilePhotoSize) <= 40) {
            r6 = this.A01;
            r0 = 4MH.A0c;
        } else {
            int iFzs = r7.Fzs(fDSDualProfilePhoto.dualProfilePhotoSize.profilePhotoSize);
            r6 = this.A01;
            r0 = iFzs <= 72 ? 4MH.A0b : 4MH.A0a;
        }
        float fA08 = r6.A08(r0);
        int iOrdinal = fDSDualProfilePhoto.type.ordinal();
        if (iOrdinal == 0) {
            Paint paint = this.A00;
            canvas.drawRoundRect(0.0f, 0.0f, f, f, fA08, fA08, paint);
            float f3 = fWidth - f2;
            canvas.drawCircle(f3, f3, f2, paint);
            return;
        }
        if (iOrdinal != 1) {
            throw 18k.A1A();
        }
        Paint paint2 = this.A00;
        canvas.drawCircle(f2, fWidth - f2, f2, paint2);
        canvas.drawRoundRect(fWidth - f, 0.0f, fWidth, f, fA08, fA08, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.setAlpha((i * 80) / 255);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
    }
}
