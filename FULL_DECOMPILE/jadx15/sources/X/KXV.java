package X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXV implements Function {
    public static final KXV A00 = new KXV();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC1176Kvv interfaceC1176KvvDUx;
        InterfaceC1175Kvu interfaceC1175KvuDNk;
        InterfaceC1174Kvt interfaceC1174KvtCLF;
        ImmutableList immutableListBZF;
        InterfaceC1171Kvq interfaceC1171KvqAwG;
        String id;
        InterfaceC1177Kvw interfaceC1177Kvw = (InterfaceC1177Kvw) ANR.A0m(obj);
        ArrayList arrayListA0z = 001.A0z();
        if (interfaceC1177Kvw != null && (interfaceC1176KvvDUx = interfaceC1177Kvw.DUx()) != null && (interfaceC1175KvuDNk = interfaceC1176KvvDUx.DNk()) != null && (interfaceC1174KvtCLF = interfaceC1175KvuDNk.CLF()) != null && (immutableListBZF = interfaceC1174KvtCLF.BZF()) != null && !immutableListBZF.isEmpty()) {
            ArrayList arrayListA02 = 39B.A02(immutableListBZF);
            Iterator it = immutableListBZF.iterator();
            while (it.hasNext()) {
                InterfaceC1172Kvr interfaceC1172KvrCOk = ((InterfaceC1173Kvs) it.next()).COk();
                arrayListA02.add((interfaceC1172KvrCOk == null || (interfaceC1171KvqAwG = interfaceC1172KvrCOk.AwG()) == null || (id = interfaceC1171KvqAwG.getId()) == null) ? null : Boolean.valueOf(arrayListA0z.add(id)));
            }
        }
        return arrayListA0z;
    }
}
