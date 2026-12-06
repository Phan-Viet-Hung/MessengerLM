package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: X.MgL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5065MgL {
    public static final C5065MgL A00 = new C5065MgL();
    public static final WeakHashMap A01 = new WeakHashMap();

    public final int A00(Context context) {
        int iWidth;
        int iHeight;
        csz.A0n(context);
        Configuration configurationA09 = 18l.A09(context);
        WeakHashMap weakHashMap = A01;
        Size size = (Size) weakHashMap.get(configurationA09);
        if (size == null) {
            int i = Build.VERSION.SDK_INT;
            String strA00 = ANQ.A00(0);
            Object systemService = context.getSystemService("window");
            if (i < 30) {
                csz.A0t(systemService, strA00);
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                iWidth = point.x;
                iHeight = point.y;
            } else {
                if (systemService == null) {
                    throw 001.A0P();
                }
                WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
                csz.A0a(currentWindowMetrics);
                iWidth = currentWindowMetrics.getBounds().width();
                iHeight = currentWindowMetrics.getBounds().height();
            }
            size = new Size(iWidth, iHeight);
            weakHashMap.put(configurationA09, size);
        }
        return size.getWidth();
    }
}
