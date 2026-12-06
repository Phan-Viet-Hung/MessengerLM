package X;

import androidx.lifecycle.ViewModel;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDG extends ViewModel {
    public C5335Mmf A00;
    public AiStudioSearchDataRepository A01;
    public MLE A02;
    public Yoq A03;
    public Fuk A04;

    public final void A00(String str) {
        Object value;
        C4832McO c4832McO;
        Yoq yoq = this.A03;
        do {
            value = yoq.getValue();
            C4832McO c4832McO2 = (C4832McO) value;
            boolean z = c4832McO2.A09;
            boolean z2 = c4832McO2.A08;
            C4365MMr c4365MMr = c4832McO2.A01;
            Integer num = c4832McO2.A03;
            C4366MMs c4366MMs = c4832McO2.A02;
            Yod yod = c4832McO2.A07;
            boolean z3 = c4832McO2.A0A;
            String str2 = c4832McO2.A05;
            String str3 = c4832McO2.A06;
            gcE gce = c4832McO2.A00;
            csz.A0f(c4365MMr);
            csz.A0j(yod);
            c4832McO = new C4832McO();
            c4832McO.A09 = z;
            c4832McO.A08 = z2;
            c4832McO.A01 = c4365MMr;
            c4832McO.A04 = str;
            c4832McO.A03 = num;
            c4832McO.A02 = c4366MMs;
            c4832McO.A07 = yod;
            c4832McO.A0A = z3;
            c4832McO.A05 = str2;
            c4832McO.A06 = str3;
            c4832McO.A00 = gce;
        } while (!AbstractC1600L6t.A1a(value, c4832McO, yoq));
    }

    public void onCleared() {
        this.A01.A02();
    }
}
