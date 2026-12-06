package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingTeeHandshakeHandler;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYH implements 655 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KYH(Object obj, Object obj2, Object obj3, String str, int i, long j) {
        this.$t = i;
        this.A03 = obj3;
        this.A02 = obj;
        this.A00 = j;
        this.A04 = str;
        this.A01 = obj2;
    }

    public void Edf(Throwable th) {
        if (this.$t == 0) {
            csz.A0n(th);
            ((P8w) this.A01).A00(th);
            return;
        }
        csz.A0q(th, 0);
        AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler = (AdvancedSafeBrowsingTeeHandshakeHandler) this.A03;
        fum fumVar = (fum) this.A01;
        7Yc r3 = advancedSafeBrowsingTeeHandshakeHandler.A02;
        r3.A01(000.A00(557));
        String strA0d = 001.A0d(th);
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        r3.A03(4HV.A00(1494), 0SF.A0o(strA0d, ": ", message));
        r3.A04(false);
        if (fumVar != null) {
            fumVar.invoke((Object) null, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[LOOP:0: B:17:0x0052->B:19:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[PHI: r6
      0x006a: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:21:0x0067, B:10:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String strDEb;
        String strDEZ;
        8Ya r2;
        InterfaceC1554L4v interfaceC1554L4vDaC;
        ImmutableList immutableListDOv;
        Iterator it;
        InterfaceC1554L4v interfaceC1554L4vDaC2;
        63B r14 = (63B) obj;
        if (this.$t == 0) {
            csz.A0n(r14);
            if (!PEE.A00(r14)) {
                PEE pee = (PEE) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                long j = this.A00;
                String str = this.A04;
                19I.A0H(pee.A01);
                if (33P.A00(fbUserSession)) {
                    if (str != null) {
                        ((Q6L) 1DJ.A06(fbUserSession, 213478)).AgC(str);
                    }
                    ((5aF) 1DJ.A06(fbUserSession, 148720)).A09(j);
                    ((2SP) 19I.A0F(pee.A00)).A03(new AjW((ImmutableMap) null, (ImmutableSet) null, "MontageViewerStoryDeleteHelper"));
                }
            }
            P8w p8w = (P8w) this.A01;
            Nhc nhc = p8w.A01;
            19I.A06(nhc.A1b).A05(new PtC(r14, p8w.A00, nhc));
            return;
        }
        csz.A0n(r14);
        AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler = (AdvancedSafeBrowsingTeeHandshakeHandler) this.A03;
        J6C j6c = (J6C) this.A02;
        String str2 = this.A04;
        long j2 = this.A00;
        fum fumVar = (fum) this.A01;
        advancedSafeBrowsingTeeHandshakeHandler.A02.A01("start_processing_response");
        InterfaceC1360Kyt interfaceC1360Kyt = (InterfaceC1360Kyt) r14.Cue();
        ArrayList arrayListA0z = null;
        if (interfaceC1360Kyt == null || (interfaceC1554L4vDaC2 = interfaceC1360Kyt.DaC()) == null) {
            strDEb = null;
            if (interfaceC1360Kyt == null) {
                strDEZ = null;
                if (interfaceC1360Kyt != null) {
                    interfaceC1554L4vDaC = interfaceC1360Kyt.DaC();
                    if (interfaceC1554L4vDaC != null && (immutableListDOv = interfaceC1554L4vDaC.DOv()) != null) {
                        arrayListA0z = 001.A0z();
                        it = immutableListDOv.iterator();
                        while (it.hasNext()) {
                            arrayListA0z.add(((InterfaceC1359Kys) it.next()).APA());
                        }
                    }
                }
            }
            r2 = advancedSafeBrowsingTeeHandshakeHandler.A0E(j6c, strDEb, strDEZ, str2, (String) null, arrayListA0z, j2);
            if (r2 != null) {
                19I.A0I(((Hru) advancedSafeBrowsingTeeHandshakeHandler).A01, new Hrt(fumVar, r14, 33), r2);
            } else if (fumVar != null) {
                fumVar.invoke((Object) null, (Object) null);
            }
        }
        strDEb = interfaceC1554L4vDaC2.DEb();
        InterfaceC1554L4v interfaceC1554L4vDaC3 = interfaceC1360Kyt.DaC();
        if (interfaceC1554L4vDaC3 == null) {
            strDEZ = null;
            if (interfaceC1360Kyt != null) {
            }
            r2 = advancedSafeBrowsingTeeHandshakeHandler.A0E(j6c, strDEb, strDEZ, str2, (String) null, arrayListA0z, j2);
            if (r2 != null) {
                19I.A0I(((Hru) advancedSafeBrowsingTeeHandshakeHandler).A01, new Hrt(fumVar, r14, 33), r2);
            } else if (fumVar != null) {
                fumVar.invoke((Object) null, (Object) null);
            }
        }
        strDEZ = interfaceC1554L4vDaC3.DEZ();
        interfaceC1554L4vDaC = interfaceC1360Kyt.DaC();
        if (interfaceC1554L4vDaC != null) {
            arrayListA0z = 001.A0z();
            it = immutableListDOv.iterator();
            while (it.hasNext()) {
                arrayListA0z.add(((InterfaceC1359Kys) it.next()).APA());
            }
        }
        r2 = advancedSafeBrowsingTeeHandshakeHandler.A0E(j6c, strDEb, strDEZ, str2, (String) null, arrayListA0z, j2);
        if (r2 != null) {
            19I.A0I(((Hru) advancedSafeBrowsingTeeHandshakeHandler).A01, new Hrt(fumVar, r14, 33), r2);
        } else if (fumVar != null) {
            fumVar.invoke((Object) null, (Object) null);
        }
    }
}
