package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXJ implements Function {
    public static final KXJ A00 = new KXJ();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC1079KuM interfaceC1079KuMCEN;
        InterfaceC1078KuL interfaceC1078KuLCF5;
        String id;
        InterfaceC1080KuN interfaceC1080KuN = (InterfaceC1080KuN) obj;
        if (interfaceC1080KuN == null || (interfaceC1079KuMCEN = interfaceC1080KuN.CEN()) == null || interfaceC1079KuMCEN.CF5() == null) {
            return ImmutableList.of();
        }
        InterfaceC1079KuM interfaceC1079KuMCEN2 = interfaceC1080KuN.CEN();
        if (interfaceC1079KuMCEN2 == null || (interfaceC1078KuLCF5 = interfaceC1079KuMCEN2.CF5()) == null) {
            throw 001.A0P();
        }
        ImmutableList.Builder builderA0q = 7Br.A0q();
        DPY dpyA0V = 18l.A0V(interfaceC1078KuLCF5.CQb());
        while (dpyA0V.hasNext()) {
            InterfaceC1076KuJ interfaceC1076KuJAJv = ((InterfaceC1077KuK) dpyA0V.next()).AJv();
            if (interfaceC1076KuJAJv != null && (id = interfaceC1076KuJAJv.getId()) != null && id.length() != 0) {
                builderA0q.add(id);
            }
        }
        return 393.A00(builderA0q);
    }
}
