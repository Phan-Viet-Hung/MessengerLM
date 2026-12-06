package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LvY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3591LvY extends 1NX {
    public static final CallerContext A06 = CallerContext.A0A("StatusBubblePhotoElementComponent");
    public final float A00;
    public final float A01;
    public final float A02;
    public final FbUserSession A03;
    public final StatusElementModel.StatusPhotoElementModel A04;
    public final C5326MmW A05;

    public C3591LvY(FbUserSession fbUserSession, StatusElementModel.StatusPhotoElementModel statusPhotoElementModel, C5326MmW c5326MmW, float f, float f2, float f3) {
        csz.A0n(fbUserSession);
        csz.A0o(statusPhotoElementModel);
        this.A03 = fbUserSession;
        this.A04 = statusPhotoElementModel;
        this.A02 = f;
        this.A01 = f2;
        this.A00 = f3;
        this.A05 = c5326MmW;
    }

    public static final void A03(Throwable th) {
        try {
            AbstractC1603L6w.A1H((Rmz) 195.A02(82143), "status_photo_preview_decode_failed", "StatusBubblePhotoElementComponent", th);
        } catch (Throwable th2) {
            04M.A00(th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x016e  */
    /* JADX WARN: Code duplicated, block: B:54:0x018a  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c5  */
    public 1Jx render(2Gk r30) {
        String str;
        boolean z;
        Uri uri;
        8sj r4;
        1PS r9;
        8f2 r6;
        float f;
        Integer num;
        2Qr r5;
        C5326MmW c5326MmW;
        20X r7;
        ArrayList arrayListA0z;
        csz.A0q(r30, 0);
        StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = this.A04;
        String str2 = statusPhotoElementModel.A08;
        if ((str2 != null && !QJX.A19(str2)) || ((str = statusPhotoElementModel.A07) != null && !QJX.A19(str))) {
            190.A03(98874);
            FbUserSession fbUserSession = this.A03;
            Object objA0y = AbstractC1600L6t.A0y();
            csz.A0q(fbUserSession, 0);
            csz.A0q(objA0y, 1);
            if (objA0y == 0ry.A09) {
                z = 18k.A1Y(1B2.A06(), 72342522187034111L);
            }
        }
        String str3 = statusPhotoElementModel.A07;
        Drawable drawable = null;
        if (str3 == null || !z || QJX.A19(str3)) {
            str3 = null;
        }
        float f2 = this.A01;
        long jA03 = Fv3.A03(f2);
        float fA00 = Fv3.A00(r30, jA03);
        r30.A09(-1050616259, 0);
        try {
            2Vu r8 = L7B.A02(r30, 31);
            r30.A09(-1050616258, 0);
            2Vw.A00(r30, new C6518NKs(r8, this, str3, fA00), new Object[]{str3, Float.valueOf(fA00)});
            02y r3 = (02y) Fv4.A0i(r30, r8);
            if (r3 != null && csz.areEqual(r3.first, str3)) {
                drawable = (Drawable) r3.second;
            }
            Uri uri2 = Uri.parse(statusPhotoElementModel.A05);
            String str4 = statusPhotoElementModel.A08;
            Drawable drawable2 = null;
            if (str4 != null && z && !QJX.A19(str4)) {
                uri = Uri.parse(str4);
                if (uri != null) {
                    r4 = new 8sj(new Fqo[]{8f3.A03(uri, (java.util.Map) null), 8f3.A03(uri2, (java.util.Map) null)});
                }
                r9 = r30.A0D;
                r6 = 8f0.A05(r9);
                r6.A28(A06);
                f = this.A02;
                r6.A0S(f);
                r6.A0f(f);
                r6.A27(r4);
                2Qp r10 = AbstractC4593MVs.A00;
                float fA01 = Fv3.A00(r30, jA03);
                num = z ? 150 : null;
                r5 = new 2Qr(AbstractC4593MVs.A00);
                Fv3.A1M(r5, fA01);
                if (num != null) {
                    r5.A01 = num.intValue();
                }
                ANS.A1A(r6, r5);
                c5326MmW = this.A05;
                if (c5326MmW != null) {
                    r6.A25(new T3O(1, uri, uri2, this, c5326MmW));
                }
                8f0 r11 = Fv5.A0C(r6);
                r7 = 1Rt.A02;
                1Rt r12 = 2QL.A06(r7);
                float f3 = this.A00;
                1Rt r13 = Fv7.A0X(2QL.A0E(r12, Fv7.A0w(-f3)), (2.0f * f3) + f);
                9BM r14 = 1Oi.A01(r9);
                2J8 r15 = 2J8.A02;
                r14.A06(r15, f3);
                r14.A07(r15, Fv5.A01(1js.A0M, r9));
                2IP r16 = new 2IP(AbstractC1602L6v.A0a(r14, r13, f2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                if (drawable == null) {
                    drawable2 = drawable;
                } else if (z) {
                    GradientDrawable gradientDrawableA09 = Fv3.A09();
                    AbstractC5343Mmn.A0H(gradientDrawableA09, 1js.A0T, r9);
                    Fv4.A0w(gradientDrawableA09, r30, jA03);
                    drawable2 = gradientDrawableA09;
                }
                1Rt r17 = 20Y.A0B(20Y.A0S(r7, "StatusBubblePhotoElement"));
                arrayListA0z = 001.A0z();
                if (drawable2 != null) {
                    arrayListA0z.add(new 2IP(20Y.A02(drawable2, Fv7.A0X(AbstractC1603L6w.A0F(r7), f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                }
                arrayListA0z.add(r11);
                arrayListA0z.add(r16);
                return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            uri = null;
            r4 = 8f3.A03(uri2, (java.util.Map) null);
            r9 = r30.A0D;
            r6 = 8f0.A05(r9);
            r6.A28(A06);
            f = this.A02;
            r6.A0S(f);
            r6.A0f(f);
            r6.A27(r4);
            2Qp r18 = AbstractC4593MVs.A00;
            float fA02 = Fv3.A00(r30, jA03);
            if (z) {
            }
            r5 = new 2Qr(AbstractC4593MVs.A00);
            Fv3.A1M(r5, fA02);
            if (num != null) {
                r5.A01 = num.intValue();
            }
            ANS.A1A(r6, r5);
            c5326MmW = this.A05;
            if (c5326MmW != null) {
                r6.A25(new T3O(1, uri, uri2, this, c5326MmW));
            }
            8f0 r19 = Fv5.A0C(r6);
            r7 = 1Rt.A02;
            1Rt r110 = 2QL.A06(r7);
            float f4 = this.A00;
            1Rt r111 = Fv7.A0X(2QL.A0E(r110, Fv7.A0w(-f4)), (2.0f * f4) + f);
            9BM r112 = 1Oi.A01(r9);
            2J8 r113 = 2J8.A02;
            r112.A06(r113, f4);
            r112.A07(r113, Fv5.A01(1js.A0M, r9));
            2IP r114 = new 2IP(AbstractC1602L6v.A0a(r112, r111, f2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            if (drawable == null) {
                drawable2 = drawable;
            } else if (z) {
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                AbstractC5343Mmn.A0H(gradientDrawableA010, 1js.A0T, r9);
                Fv4.A0w(gradientDrawableA010, r30, jA03);
                drawable2 = gradientDrawableA010;
            }
            1Rt r115 = 20Y.A0B(20Y.A0S(r7, "StatusBubblePhotoElement"));
            arrayListA0z = 001.A0z();
            if (drawable2 != null) {
                arrayListA0z.add(new 2IP(20Y.A02(drawable2, Fv7.A0X(AbstractC1603L6w.A0F(r7), f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            arrayListA0z.add(r19);
            arrayListA0z.add(r114);
            return new 2IP(r115, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r30.A07();
            throw th;
        }
    }
}
