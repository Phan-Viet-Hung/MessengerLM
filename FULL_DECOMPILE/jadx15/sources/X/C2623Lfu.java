package X;

import android.widget.ImageView;

/* JADX INFO: renamed from: X.Lfu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2623Lfu extends 1NX {
    public V7l A00;

    public 1Jx render(2Gk r4) {
        csz.A0n(r4);
        TeR teRA04 = Tmc.A04(r4.A0D);
        String strA00 = 4HV.A00(379);
        Tmc tmc = teRA04.A00;
        tmc.A04 = strA00;
        tmc.A03 = "wearables_to_meta_icon_animation";
        teRA04.A23(2131951882);
        tmc.A01 = ImageView.ScaleType.CENTER_CROP;
        teRA04.A24(this.A00);
        teRA04.A0L();
        teRA04.A0g(100.0f);
        teRA04.A0T(100.0f);
        teRA04.A0B();
        Tmc tmc2 = teRA04.A00;
        csz.A0a(tmc2);
        return tmc2;
    }
}
