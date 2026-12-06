package X;

import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import java.util.List;

/* JADX INFO: renamed from: X.Mcj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4852Mcj {
    public int A00;
    public final List A01 = 001.A0z();

    public final synchronized ImagineVideoResponse A00() {
        int i;
        i = this.A00;
        return i == 0 ? null : (ImagineVideoResponse) this.A01.get(i - 1);
    }

    public final synchronized void A01(ImagineVideoResponse imagineVideoResponse) {
        csz.A0q(imagineVideoResponse, 0);
        List list = this.A01;
        if (list.size() >= 10) {
            list.remove(0);
            int i = this.A00;
            if (i > 0) {
                this.A00 = i - 1;
            }
        }
        list.add(imagineVideoResponse);
        this.A00 = list.size();
    }

    public final synchronized boolean A02() {
        return 002.A0p(this.A00);
    }

    public final synchronized boolean A03() {
        return ANS.A1S(this.A00, this.A01.size());
    }
}
