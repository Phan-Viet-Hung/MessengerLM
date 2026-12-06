package X;

import android.content.Context;
import android.graphics.Paint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBz extends FrameLayout {
    public float A00;
    public final float A01;
    public final View A02;
    public final ImageView A03;
    public final View A04;

    public LBz(Context context) {
        super(context, null, 0);
        this.A01 = Xfh.A01(context, 2130971522, 2132410382);
        this.A00 = context.getResources().getDimension(2132410380);
        setOutlineProvider(new C1718LBk(this, 1));
        setClipToOutline(true);
        ImageView imageView = new ImageView(context);
        this.A03 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        AbstractC1601L6u.A1K(this, imageView, -1);
        View view = new View(context);
        this.A04 = view;
        view.setBackgroundColor(Xfh.A02(context, 2130971507));
        AbstractC1601L6u.A1K(this, view, -1);
        LBQ lbq = new LBQ(context);
        float fA00 = 18m.A00(context);
        lbq.A02 = 48.0f * fA00;
        lbq.A01 = 35.0f * fA00;
        float f = fA00 * 7.0f;
        lbq.A00 = f / 2.0f;
        lbq.A04 = Xfh.A02(context, 2130971509);
        lbq.A03 = Xfh.A02(context, 2130971508);
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        AbstractC1600L6t.A1J(paintA0F);
        paintA0F.setStrokeWidth(f);
        paintA0F.setStrokeCap(Paint.Cap.ROUND);
        paintA0F.setStrokeJoin(Paint.Join.ROUND);
        lbq.A05 = paintA0F;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = lbq;
        AbstractC1601L6u.A1K(this, lbq, -1);
    }

    public static final TextureView A00(View view, LBz lBz) {
        if (view instanceof TextureView) {
            return (TextureView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            csz.A0a(childAt);
            TextureView textureViewA00 = A00(childAt, lBz);
            if (textureViewA00 != null) {
                return textureViewA00;
            }
        }
        return null;
    }
}
