package X;

import com.google.common.base.Function;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KXi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0258KXi implements Function {
    public static final C0258KXi A00 = new C0258KXi();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ArrayList arrayListA0z;
        InterfaceC1471L1q interfaceC1471L1qBib;
        L49 l49Big;
        WrS wrSBis;
        InterfaceC1473L1s interfaceC1473L1sAEg = ((InterfaceC1474L1t) obj).AEg();
        InterfaceC1472L1r interfaceC1472L1rBif = interfaceC1473L1sAEg.Bif();
        String strName = "DELETED";
        if ((interfaceC1472L1rBif != null ? interfaceC1472L1rBif.Bib() : null) != null) {
            arrayListA0z = 001.A0z();
            InterfaceC1472L1r interfaceC1472L1rBif2 = interfaceC1473L1sAEg.Bif();
            if (interfaceC1472L1rBif2 != null && (interfaceC1471L1qBib = interfaceC1472L1rBif2.Bib()) != null && (l49Big = interfaceC1471L1qBib.Big()) != null) {
                InterfaceC1470L1p interfaceC1470L1pBir = l49Big.Bir();
                if (interfaceC1470L1pBir != null && (wrSBis = interfaceC1470L1pBir.Bis()) != null) {
                    strName = wrSBis.name();
                }
                DPY dpyA0V = 18l.A0V(l49Big.B46());
                while (dpyA0V.hasNext()) {
                    arrayListA0z.add(XBB.A00(((InterfaceC1469L1o) dpyA0V.next()).AEf()));
                }
            }
        } else {
            arrayListA0z = QJa.A00;
        }
        JPT jpt = new JPT();
        jpt.A01 = strName;
        jpt.A02 = arrayListA0z;
        jpt.A00 = System.currentTimeMillis();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jpt;
    }
}
