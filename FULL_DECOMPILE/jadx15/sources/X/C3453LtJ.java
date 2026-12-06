package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.ImageView;
import app.hushmessenger.extension.Settings;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LtJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3453LtJ extends 1NX {
    public final int A00;
    public final FbUserSession A01;
    public final 1iX A02;
    public final 4Ib A03;
    public final 1Rt A04;
    public final FvK A05;
    public final 2JS A06;
    public final Float A07;
    public final Function0 A08;
    public final Function0 A09;
    public final fum A0A;

    public C3453LtJ(FbUserSession fbUserSession, 1iX r2, 4Ib r3, 1Rt r4, FvK fvK, 2JS r6, Float f, Function0 function0, Function0 function1, fum fumVar, int i) {
        csz.A0n(fbUserSession);
        csz.A0o(fvK);
        this.A01 = fbUserSession;
        this.A05 = fvK;
        this.A00 = i;
        this.A02 = r2;
        this.A0A = fumVar;
        this.A06 = r6;
        this.A04 = r4;
        this.A08 = function0;
        this.A03 = r3;
        this.A09 = function1;
        this.A07 = f;
    }

    public 1Jx render(2Gk r23) {
        int i = this.A00;
        if ((i == 2132018542 || i == 2132024433) && Settings.enabled("ai_stickers")) {
            return null;
        }
        csz.A0q(r23, 0);
        r23.A09(-2132698114, 0);
        try {
            FvK fvK = this.A05;
            ShapeDrawable shapeDrawable = (ShapeDrawable) L7G.A01(r23, this, new Object[]{fvK}, 63);
            r23.A07();
            r23.A09(-2132698113, 0);
            ShapeDrawable shapeDrawable2 = (ShapeDrawable) L7G.A01(r23, this, new Object[]{fvK}, 64);
            r23.A07();
            r23.A09(-2132698112, 0);
            Drawable drawableA07 = Fv6.A07(r23, L7G.A03(this, 65), new Object[]{null, this.A01, this.A02, this.A03});
            2KG r3 = 2KB.A04(r23.BMg());
            Float f = this.A07;
            r3.A0g(f != null ? f.floatValue() : 74.0f);
            r3.A0O(1.0f);
            r3.A26(drawableA07);
            r3.A23(fvK.FZA(0Rv.A0R));
            r3.A27(ImageView.ScaleType.FIT_XY);
            r3.A0Q(1.0f);
            r3.A0B();
            2KB r8 = r3.A00;
            csz.A0p(r8);
            20X r4 = 1Rt.A02;
            2JV r10 = new 2JV(2QR.A01(20Y.A02(shapeDrawable, 2QL.A07(2H1.A03(r4, f != null ? f.floatValue() : 74.0f), 1.0f)), C1612L7f.A03(this, 15)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A07, 2JR.A03, (5tT) null, (String) null, 18l.A0w(r8), false);
            r23.A09(-2132698111, 0);
            return new 2tA(r4, new L95(17, r10, (1Jx) C6571NMt.A00(r23, shapeDrawable2, this, new Object[]{null, shapeDrawable2, fvK}, 72), this));
        } finally {
            r23.A07();
        }
    }
}
