package X;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYA implements 655 {
    public final /* synthetic */ bFT A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Function1 A03;
    public final /* synthetic */ Function1 A04;

    public KYA(bFT bft, String str, String str2, Function1 function1, Function1 function2) {
        this.A00 = bft;
        this.A01 = str;
        this.A02 = str2;
        this.A04 = function1;
        this.A03 = function2;
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        0sS.A0H("MetaMediaCloudRepository", "Failed to fetch recent assets", th);
        Fvj fvj = this.A03;
        if (fvj != null) {
            fvj.invoke(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC1143KvO interfaceC1143KvO;
        InterfaceC1142KvN interfaceC1142KvNDfU;
        L5T l5tDYw;
        boolean z;
        63B r12 = (63B) obj;
        if (r12 == null || (interfaceC1143KvO = (InterfaceC1143KvO) r12.Cue()) == null || (interfaceC1142KvNDfU = interfaceC1143KvO.DfU()) == null || (l5tDYw = interfaceC1142KvNDfU.DYw()) == null) {
            return;
        }
        bFT bft = this.A00;
        List listA01 = bFT.A01(l5tDYw.CBC());
        String str = this.A01;
        String str2 = this.A02;
        ZyF zyF = (ZyF) QJb.A0y(listA01);
        String str3 = zyF != null ? zyF.A07 : null;
        int size = listA01.size();
        IpK ipK = new IpK();
        ipK.A01 = str;
        ipK.A02 = "From Meta apps";
        ipK.A05 = "meta_media_cloud";
        ipK.A03 = str2;
        ipK.A04 = str3;
        ipK.A00 = size;
        ipK.A06 = listA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ConcurrentHashMap concurrentHashMap = bft.A02;
        String strBSI = l5tDYw.BSI();
        if (l5tDYw.Dlw()) {
            z = l5tDYw.Bqg();
        }
        Iot iot = new Iot();
        iot.A00 = str;
        iot.A01 = strBSI;
        iot.A02 = z;
        iot.A03 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        concurrentHashMap.put(str, iot);
        Dhh.A1I(bft.A04, Collections.singletonList(ipK));
        this.A04.invoke(listA01);
    }
}
