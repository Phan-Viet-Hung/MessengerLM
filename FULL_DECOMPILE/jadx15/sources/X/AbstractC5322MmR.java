package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: X.MmR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5322MmR {
    public static final int A00(Context context) {
        return 7Bs.A0D(context).heightPixels;
    }

    public static final Bitmap A01(Context context, Uri uri) {
        String str;
        csz.A0n(context);
        Bitmap bitmapDecodeBitmap = null;
        try {
            bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), uri), new C5396Mng());
            return bitmapDecodeBitmap;
        } catch (ImageDecoder.DecodeException e) {
            e = e;
            str = "Failed to decode bitmap from content URI - image data corrupted or incomplete";
            0sS.A0J("BitmapUtil", str, e);
            return bitmapDecodeBitmap;
        } catch (FileNotFoundException e2) {
            e = e2;
            str = "Failed to load bitmap from content URI - file not found";
            0sS.A0J("BitmapUtil", str, e);
            return bitmapDecodeBitmap;
        } catch (Exception e3) {
            e = e3;
            str = "Failed to load bitmap from content URI - unexpected error";
            0sS.A0J("BitmapUtil", str, e);
            return bitmapDecodeBitmap;
        }
    }

    public static final Bitmap A02(Bitmap bitmap, int i) {
        float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight()) / i;
        return fMin > 1.0f ? AbstractC1605L6y.A00(bitmap, fMin) : bitmap;
    }

    public static final Object A03(Context context, String str, java.util.Map map, 5Bx r11, int i, long j) {
        return A04(context, str, map, r11, i, j, false, false);
    }

    public static final Object A04(Context context, String str, java.util.Map map, 5Bx r10, int i, long j, boolean z, boolean z2) {
        8fX r4 = 8fL.A03();
        8fR r6 = r4.A05(18l.A0A(context), 8f3.A04(str, 4NS.A0B(map, 4NS.A0M(new 02y[]{02y.A00("meta_ai_max_width", 7Br.A0v(i)), 02y.A00("meta_ai_max_height", 7Br.A0v(i))}))));
        1HQ r3 = 7Bt.A17(r10, 1);
        5EM r2 = r4.A01((4br) null, r6, (5dv) null, CallerContext.A0A("ImagineNetworkService"), j);
        if (z2) {
            r3.DtK(C6609NOg.A01(r2, 20));
        }
        r2.FyB(new C2341LaQ(r3, i, z2, z), 1Ip.A01);
        return r3.A0F();
    }

    public static Object A05(Context context, String str, 5Bx r6, long j) {
        return A03(context, str, 4NS.A0N(), r6, A00(context), j);
    }

    public static final String A06(Context context, Bitmap bitmap, String str) {
        csz.A0n(bitmap);
        csz.A0o(context);
        if (!bitmap.isRecycled()) {
            File fileAt7 = 1P6.A00(context).At7((23H) null, AbstractC4582MVh.A00);
            if (fileAt7.exists() || fileAt7.mkdirs()) {
                File file = new File(fileAt7, 0SF.A0o("meta_ai_imagine_", str, ".jpg"));
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        boolean zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        if (zCompress) {
                            return Uri.fromFile(file).toString();
                        }
                        0sS.A0F("BitmapUtil", "Failed to compress bitmap to cache file");
                        return null;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ct0.A00(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    0sS.A0I("BitmapUtil", "Failed to write bitmap to cache file", e);
                    return null;
                }
            }
            0sS.A0F("BitmapUtil", "Failed to create image cache directory");
        }
        return null;
    }
}
