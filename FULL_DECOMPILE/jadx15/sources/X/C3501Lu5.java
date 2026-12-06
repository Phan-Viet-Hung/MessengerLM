package X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;

/* JADX INFO: renamed from: X.Lu5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3501Lu5 extends 1NX {
    public static final CallerContext A02 = CallerContext.A0A("ProfilePicTileLayout");
    public final int A00;
    public final 99n A01;

    public C3501Lu5(99n r1, int i) {
        this.A01 = r1;
        this.A00 = i;
    }

    public 1Jx render(2Gk r6) {
        Uri uriA04;
        PicSquareUrlWithSize picSquareUrlWithSizeA00;
        String str;
        csz.A0n(r6);
        99n r4 = this.A01;
        PicSquare picSquare = r4.A01;
        if (picSquare == null || (picSquareUrlWithSizeA00 = picSquare.A00(this.A00)) == null || (str = picSquareUrlWithSizeA00.url) == null) {
            uriA04 = null;
        } else {
            uriA04 = null;
            try {
                uriA04 = 09E.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        8f2 r2 = Fv3.A0G(r6);
        2Qr r1 = AbstractC1601L6u.A0K();
        r1.A03(2131230729);
        r1.A0a = true;
        ANS.A1A(r2, r1);
        r2.A28(A02);
        r2.A24(uriA04);
        r2.A1m(r4.A02);
        r2.A11(r4.A00);
        int i = this.A00;
        r2.A18(i);
        r2.A0z(i);
        return Fv5.A0C(r2);
    }
}
