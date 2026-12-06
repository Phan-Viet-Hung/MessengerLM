package com.facebook.messaging.quicksnap.data.datasource.archive;

import X.001;
import X.04M;
import X.0V3;
import X.18k;
import X.1HI;
import X.36T;
import X.4HW;
import X.5Bx;
import X.5wn;
import X.63B;
import X.HqN;
import X.InterfaceC1316KyB;
import X.InterfaceC1317KyC;
import X.InterfaceC1318KyD;
import X.InterfaceC1319KyE;
import X.InterfaceC1320KyF;
import X.InterfaceC1321KyG;
import X.JRu;
import X.KeA;
import X.L3O;
import X.L3P;
import X.Qt3;
import X.Sen;
import X.Yor;
import X.ai0;
import X.bMf;
import android.os.SystemClock;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsgrQuicksnapArchiveSplitDataSource$fetchGridPage$$inlined$map$1$2 implements Sen {
    public final /* synthetic */ 0V3 A00;
    public final /* synthetic */ Sen A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public MsgrQuicksnapArchiveSplitDataSource$fetchGridPage$$inlined$map$1$2(0V3 r1, Sen sen, boolean z, boolean z2) {
        this.A01 = sen;
        this.A03 = z;
        this.A02 = z2;
        this.A00 = r1;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x0152  */
    public final Object emit(Object obj, 5Bx r20) {
        KeA keA;
        List listA1A;
        boolean z;
        Summary summary;
        InterfaceC1320KyF interfaceC1320KyFDVS;
        InterfaceC1319KyE interfaceC1319KyEAuH;
        InterfaceC1318KyD interfaceC1318KyDBhu;
        if (r20 instanceof KeA) {
            keA = (KeA) r20;
            if (keA.$t == 8) {
                int i = keA.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    keA.A00 = i - Integer.MIN_VALUE;
                } else {
                    keA = new KeA(this, r20, 8);
                }
            } else {
                keA = new KeA(this, r20, 8);
            }
        } else {
            keA = new KeA(this, r20, 8);
        }
        Object obj2 = keA.A01;
        1HI r11 = 1HI.A02;
        int i2 = keA.A00;
        if (i2 == 0) {
            04M.A01(obj2);
            Sen sen = this.A01;
            63B r19 = (63B) obj;
            List listA03 = bMf.A03(r19);
            if (!(listA03 instanceof Collection) || !listA03.isEmpty()) {
                Iterator it = listA03.iterator();
                while (it.hasNext()) {
                    String str = ((ai0) it.next()).A01;
                    if (str == null || (listA1A = 4HW.A1A(str, Yor.A00(351), 0)) == null || !listA1A.contains(Yor.A00(362))) {
                        throw 001.A0Q("Archive grid returned GraphQL errors");
                    }
                }
            }
            InterfaceC1321KyG interfaceC1321KyG = (InterfaceC1321KyG) r19.Cue();
            Long lValueOf = null;
            L3P l3pB13 = (interfaceC1321KyG == null || (interfaceC1320KyFDVS = interfaceC1321KyG.DVS()) == null || (interfaceC1319KyEAuH = interfaceC1320KyFDVS.AuH()) == null || (interfaceC1318KyDBhu = interfaceC1319KyEAuH.Bhu()) == null) ? null : interfaceC1318KyDBhu.B13();
            if (l3pB13 == null) {
                throw 001.A0Q("Required value was null.");
            }
            L3O l3oCXe = l3pB13.CXe();
            if (l3oCXe == null) {
                throw 001.A0Q("Required value was null.");
            }
            ImmutableList immutableListBZF = l3pB13.BZF();
            if (immutableListBZF == null) {
                throw 001.A0Q("Missing archive grid edges");
            }
            ArrayList arrayListA0z = 001.A0z();
            Iterator it2 = immutableListBZF.iterator();
            while (it2.hasNext()) {
                InterfaceC1316KyB interfaceC1316KyBCPG = ((InterfaceC1317KyC) it2.next()).CPG();
                if (interfaceC1316KyBCPG == null) {
                    throw 001.A0Q("Required value was null.");
                }
                MsgrQuicksnapArchive msgrQuicksnapArchiveA01 = bMf.A01(interfaceC1316KyBCPG.AF5(), HqN.A05(this.A00, 56));
                if (msgrQuicksnapArchiveA01 != null) {
                    arrayListA0z.add(msgrQuicksnapArchiveA01);
                }
            }
            String strBbf = l3oCXe.Bbf();
            boolean zBqg = l3oCXe.Bqg();
            int size = immutableListBZF.size();
            36T r0 = r19.Bmb();
            36T r5 = 36T.A04;
            if (r0 != r5) {
                z = r19.Bmb() == 36T.A03;
            }
            if (this.A03) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (r19.Bmb() != r5) {
                    Summary summaryDCF = r19.DCF();
                    if ((summaryDCF instanceof Summary) && (summary = summaryDCF) != null) {
                        boolean zEquals = "cache".equals(summary.source);
                        long j = summary.cachedResponseAge;
                        if (zEquals && j > 0) {
                            jElapsedRealtime -= j;
                            lValueOf = Long.valueOf(jElapsedRealtime);
                        }
                    }
                } else {
                    lValueOf = Long.valueOf(jElapsedRealtime);
                }
            }
            JRu jRu = new JRu();
            jRu.A03 = arrayListA0z;
            jRu.A02 = strBbf;
            jRu.A04 = zBqg;
            jRu.A00 = size;
            jRu.A05 = z;
            jRu.A01 = lValueOf;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (KeA.A00((!this.A02 || r19.Bmb() == r5) ? new Qt3(jRu) : new 5wn(jRu), keA, sen) == r11) {
                return r11;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }
}
