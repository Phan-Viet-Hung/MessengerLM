package X;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Environment;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MgP {
    public static final MgP A00 = new MgP();
    public static final LinkedHashSet A01 = 4HW.A18();

    public final void A00(Context context, MCF mcf, String str, String str2, String str3) {
        boolean zA1S = 18m.A1S(context, str);
        csz.A0h(str3);
        Object systemService = context.getSystemService("download");
        csz.A0t(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        DownloadManager downloadManager = (DownloadManager) systemService;
        Uri uriA04 = 09E.A04(str2);
        if ("data".equalsIgnoreCase(uriA04.getScheme())) {
            long j = Long.parseLong(str);
            NOZ noz = new NOZ(str3, context, 23);
            int i = 7Bs.A0D(context).heightPixels;
            4NT r6 = 4NS.A0N();
            8fX r9 = 8fL.A03();
            Resources resourcesA0A = 18l.A0A(context);
            Integer numValueOf = Integer.valueOf(i);
            5EM r2 = r9.A01((4br) null, r9.A05(resourcesA0A, 8f3.A04(str2, 4NS.A0B(r6, 39C.A04("meta_ai_max_height", numValueOf, 02y.A00("meta_ai_max_width", numValueOf))))), (5dv) null, CallerContext.A0A("ImagineNetworkService"), j);
            r2.FyB(new TYg(r2, noz, 4), 1Ip.A01);
            return;
        }
        if ("http".equalsIgnoreCase(uriA04.getScheme()) || "https".equalsIgnoreCase(uriA04.getScheme())) {
            String str4 = mcf == MCF.VIDEO ? ".mp4" : ".jpg";
            DownloadManager.Request request = new DownloadManager.Request(uriA04);
            request.setTitle(str3).setAllowedNetworkTypes(3).setNotificationVisibility(zA1S ? 1 : 0);
            try {
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, 0SF.A0b(str3, str4));
                long jEnqueue = downloadManager.enqueue(request);
                if (jEnqueue >= 0) {
                    LinkedHashSet linkedHashSet = A01;
                    synchronized (linkedHashSet) {
                        linkedHashSet.add(Long.valueOf(jEnqueue));
                        while (linkedHashSet.size() > 32) {
                            Iterator it = linkedHashSet.iterator();
                            csz.A0a(it);
                            it.next();
                            it.remove();
                        }
                    }
                }
            } catch (RuntimeException e) {
                0sS.A0H("MediaDownloader", "Failed to enqueue media download", e);
                Intent intentPutExtra = new Intent("com.meta.ai.notify.ACTION_DOWNLOAD_COMPLETE").putExtra("download_success", false);
                csz.A0a(intentPutExtra);
                18l.A0Q().A0H(context, intentPutExtra);
            }
        }
    }
}
