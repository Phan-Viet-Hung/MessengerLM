package X;

import com.facebook.rsys.mediastats.gen.MediaStatsListener;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.M1y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3886M1y extends MediaStatsListener {
    public final /* synthetic */ C5166Mi5 A00;

    public C3886M1y(C5166Mi5 c5166Mi5) {
        this.A00 = c5166Mi5;
    }

    public void onMediaStats(ArrayList arrayList) {
        csz.A0n(arrayList);
        C5166Mi5 c5166Mi5 = this.A00;
        ArrayList arrayList2 = C5166Mi5.A0F;
        c5166Mi5.A0B.Fpa(QJb.A1O(arrayList));
    }
}
