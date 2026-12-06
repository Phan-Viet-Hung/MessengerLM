package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPN implements InterfaceC0691Ko4 {
    public final /* synthetic */ Hvl A00;

    public KPN(Hvl hvl) {
        this.A00 = hvl;
    }

    @Override // X.InterfaceC0691Ko4
    public void F2K(List list) {
        Object value;
        Iqa iqa;
        ArrayList arrayListA0z;
        Yoq yoq = this.A00.A03;
        do {
            value = yoq.getValue();
            iqa = (Iqa) value;
            arrayListA0z = 001.A0z();
            for (Object obj : list) {
                if (((IpS) obj).A0A != null) {
                    arrayListA0z.add(obj);
                }
            }
        } while (!yoq.AYl(value, Iqa.A00(arrayListA0z, iqa.A01, iqa.A02)));
    }
}
