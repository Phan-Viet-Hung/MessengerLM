package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import java.util.Collections;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5495Mqo implements ViewModelProvider.Factory {
    public LifecycleCoroutineScope A00;
    public InterfaceC6707NSb A01;
    public MQB A02;

    public ViewModel create(Class cls) {
        MQB mqb = this.A02;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        18m.A1A(mqb, lifecycleCoroutineScope, interfaceC6707NSb);
        C4291MJo c4291MJo = new C4291MJo();
        5tF r0 = 1dJ.A00(interfaceC6707NSb);
        MKV mkv = new MKV();
        mkv.A01 = interfaceC6707NSb;
        mkv.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4291MJo.A00 = mkv;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LDD ldd = new LDD();
        ldd.A01 = interfaceC6707NSb;
        ldd.A02 = mqb;
        ldd.A00 = lifecycleCoroutineScope;
        ldd.A03 = c4291MJo;
        Integer num = null;
        Integer num2 = null;
        ldd.A04 = new C5328MmY(interfaceC6707NSb, mqb.A06, mqb.A03, mqb.A02, mqb.A0B);
        ldd.A05 = 4HW.A18();
        QJa qJaA1D = mqb.A07;
        M7D m7d = mqb.A00;
        if (qJaA1D.isEmpty()) {
            qJaA1D = QJa.A00;
        } else {
            Iterator it = qJaA1D.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (csz.areEqual(((M7D) it.next()).A05, m7d.A05)) {
                    if (i <= 0) {
                        break;
                    }
                    qJaA1D = QJb.A1D(qJaA1D.subList(i + 1, qJaA1D.size()), QJb.A1D(qJaA1D.subList(0, i), Collections.singletonList(qJaA1D.get(i))));
                    break;
                }
                i++;
            }
        }
        M7D m7d2 = (M7D) QJb.A0y(qJaA1D);
        String str = m7d.A05;
        String str2 = m7d.A02;
        String str3 = m7d.A04;
        boolean z = m7d.A06;
        if (m7d2 != null) {
            num2 = m7d2.A01;
            num = m7d2.A00;
        }
        csz.A0q(str, 1);
        C4827McJ c4827McJ = new C4827McJ();
        c4827McJ.A08 = false;
        c4827McJ.A03 = str;
        c4827McJ.A04 = str2;
        c4827McJ.A05 = str3;
        c4827McJ.A07 = z;
        c4827McJ.A06 = qJaA1D;
        c4827McJ.A00 = 0;
        c4827McJ.A02 = num2;
        c4827McJ.A01 = num;
        3Bf r1 = Dhh.A0y(c4827McJ);
        ldd.A09 = r1;
        ldd.A0B = r1;
        String str4 = mqb.A04;
        String str5 = mqb.A05;
        csz.A0q(str4, 1);
        csz.A0f(str5);
        C4775MbS c4775MbS = new C4775MbS();
        c4775MbS.A02 = true;
        c4775MbS.A00 = str4;
        c4775MbS.A01 = str5;
        3Bf r2 = Dhh.A0y(c4775MbS);
        ldd.A08 = r2;
        ldd.A0A = r2;
        1tR r3 = 1wP.A00(0);
        ldd.A07 = r3;
        ldd.A06 = r3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldd;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
