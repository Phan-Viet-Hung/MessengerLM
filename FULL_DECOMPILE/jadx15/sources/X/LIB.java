package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LIB extends Sl8 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public LIB(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static void A00(LIB lib, Integer num, Integer num2, Throwable th) {
        AoM aoMA03 = AoL.A03(num, num2, th);
        aoMA03.A05(((C3364Lrs) lib.A01).A01);
        AbstractC5256Mki.A01((65P) lib.A00, aoMA03);
        aoMA03.A03();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    public void Edm(Drawable drawable, Throwable th, long j) {
        2Vu r2;
        YY3 yy3;
        String str;
        String message;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                r2 = (2Vu) this.A00;
                yy3 = ((GP4) this.A01).A02;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 6:
            default:
                return;
            case 3:
                if (th == null || (message = th.getMessage()) == null) {
                    return;
                }
                Fv3.A1Y(this.A00, message);
                return;
            case 5:
                C5215Mjr c5215Mjr = (C5215Mjr) 195.A02(131418);
                int i = ((C3421Lsn) this.A01).A00;
                if (i == 0 || i != c5215Mjr.A00) {
                    return;
                }
                if (th == null) {
                    str = "other";
                } else if ((th instanceof SocketTimeoutException) || (th instanceof TimeoutException)) {
                    str = "timeout";
                } else if (th instanceof IOException) {
                    str = "network";
                } else if (th instanceof CancellationException) {
                    str = "cancelled";
                } else if (th instanceof OutOfMemoryError) {
                    str = "oom";
                } else {
                    str = "other";
                }
                C5215Mjr.A00(c5215Mjr, "error_type", str);
                C5215Mjr.A01(c5215Mjr, (short) 3);
                return;
            case 7:
                r2 = (2Vu) this.A00;
                C3332LrM c3332LrM = (C3332LrM) this.A01;
                2Qp r0 = C3332LrM.A04;
                yy3 = c3332LrM.A03;
                break;
            case 8:
                A00(this, C3364Lrs.A05, 0Rv.A0N, th);
                return;
        }
        r2.A02(yy3);
    }

    public void Eej(Drawable drawable, 5Md r11, int i, long j) {
        2Vu r5;
        Integer numValueOf;
        5TU r10;
        fum fumVar;
        56G r7;
        switch (this.$t) {
            case 0:
                if (drawable == null) {
                    return;
                }
                C3603Lvk c3603Lvk = (C3603Lvk) this.A01;
                r5 = (2Vu) this.A00;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                csz.A0a(bitmapCreateBitmap);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                Spu spuA00 = new Svj(bitmapCreateBitmap).A00();
                int iB7c = c3603Lvk.A0A.B7c();
                Svl svl = spuA00.A02;
                if (svl != null) {
                    iB7c = svl.A05;
                }
                numValueOf = Integer.valueOf(iB7c);
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case 7:
            default:
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (18m.A1Y(18r.A0O(new Integer[]{5, 6}), i)) {
                    GZi gZi = (GZi) this.A01;
                    if (gZi.A0C == 0Rv.A00 && (r7 = gZi.A0B) != null) {
                        Object obj = this.A00;
                        CallerContext callerContext = GZi.A0I;
                        Long l = gZi.A0D;
                        56G r8 = r7;
                        2Mq r0 = r8.A01.A07;
                        if (r0 != null && 65l.A06(ThreadKey.A00(r0)) && l != null) {
                            long jLongValue = l.longValue();
                            FbUserSession fbUserSession = r8.A00;
                            if (jLongValue >= 4sh.A00(fbUserSession) && 4sh.A01(fbUserSession) && ((2dI) 1DJ.A06(fbUserSession, 98936)).A02(18k.A0w(obj))) {
                                56G.A01(callerContext, r8, 18k.A0w(obj));
                            }
                        }
                    }
                }
                GZi gZi2 = (GZi) this.A01;
                if (gZi2.A0C == 0Rv.A00 && (fumVar = gZi2.A0F) != null) {
                    fumVar.invoke(this.A00, GZi.A0I);
                }
                Function0 function0 = gZi2.A0E;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 3:
                r5 = (2Vu) this.A01;
                numValueOf = Integer.valueOf(i);
                break;
            case 4:
                ((C5326MmW) this.A00).A0D(((C3520LuP) this.A01).A03.A03, i);
                return;
            case 5:
                C3421Lsn c3421Lsn = (C3421Lsn) this.A01;
                2Vu r2 = (2Vu) this.A00;
                if (r11 != null && r11.getHeight() != 0 && r11.getWidth() != 0) {
                    AbstractC1600L6t.A1U(r2, r11.getWidth() / r11.getHeight());
                }
                C5215Mjr c5215Mjr = (C5215Mjr) 195.A02(131418);
                int i2 = c3421Lsn.A00;
                if (i2 == 0 || i2 != c5215Mjr.A00) {
                    return;
                }
                if (!c5215Mjr.A03) {
                    C5215Mjr.A00(c5215Mjr, "full_origin", MSD.A00(i));
                }
                C5215Mjr.A01(c5215Mjr, (short) 2);
                return;
            case 6:
                if (drawable instanceof 5TU) {
                    r10 = (5TU) drawable;
                    if (r10 != null) {
                        r10.stop();
                    }
                } else {
                    r10 = null;
                }
                Wx4 wx4 = (Wx4) ((XVM) this.A01).A03.get(((java.util.Map.Entry) this.A00).getKey());
                if (wx4 != null) {
                    wx4.A01 = r10;
                    return;
                }
                return;
            case 8:
                A00(this, C3364Lrs.A05, 0Rv.A0C, null);
                return;
        }
        r5.A02(numValueOf);
    }

    public void Ejk(5Md r5, long j) {
        if (5 - this.$t == 0) {
            C3421Lsn c3421Lsn = (C3421Lsn) this.A01;
            2Vu r2 = (2Vu) this.A00;
            if (r5 != null && r5.getHeight() != 0 && r5.getWidth() != 0) {
                AbstractC1600L6t.A1U(r2, r5.getWidth() / r5.getHeight());
            }
            C5215Mjr c5215Mjr = (C5215Mjr) 195.A02(131418);
            int i = c3421Lsn.A00;
            if (i == 0 || i != c5215Mjr.A00 || c5215Mjr.A03) {
                return;
            }
            c5215Mjr.A03 = true;
            AbstractC1602L6v.A0n(c5215Mjr.A04).markerPoint(971379721, "preview_shown");
        }
    }

    public void F8t(long j, Object obj) {
        if (8 - this.$t == 0) {
            A00(this, C3364Lrs.A05, 0Rv.A01, null);
        }
    }
}
