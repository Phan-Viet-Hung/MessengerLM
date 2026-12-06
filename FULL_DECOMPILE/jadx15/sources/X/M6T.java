package X;

import android.app.Application;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6T extends AbstractC1742LCp {
    public int A00;
    public Application A01;
    public EnumC4235MHk A02;
    public InterfaceC6707NSb A03;
    public MEmuDataRepository A04;
    public C5316MmJ A05;
    public C4801Mbs A06;
    public MEmuNetworkService A07;
    public C4696Ma3 A08;
    public C5177MiI A09;
    public ImagineMEmuParams A0A;
    public String A0B;
    public String A0C;
    public Yod A0D;
    public 5Jf A0E;
    public 5Jf A0F;
    public 5Jf A0G;
    public 5Jf A0H;
    public 5Jf A0I;
    public Yoq A0J;
    public Fuk A0K;
    public Fuk A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public static final void A01(M6T m6t, boolean z, boolean z2) {
        C5177MiI c5177MiI = m6t.A09;
        if (c5177MiI == null) {
            AbstractC1600L6t.A1F();
            throw 0S4.createAndThrow();
        }
        if (c5177MiI.A00 instanceof C6151N3z) {
            m6t.A05 = new C5316MmJ(null, null, null, null, null, null, 31);
            1G9.A06(1vc.A00, new C6440NGl(m6t, null, 2, z2, z), AbstractC1600L6t.A15(m6t));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:108:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01db  */
    /* JADX WARN: Code duplicated, block: B:131:0x01de  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:143:0x0205  */
    /* JADX WARN: Code duplicated, block: B:145:0x0209  */
    /* JADX WARN: Code duplicated, block: B:148:0x0212  */
    /* JADX WARN: Code duplicated, block: B:151:0x021f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0223  */
    /* JADX WARN: Code duplicated, block: B:153:0x0227  */
    /* JADX WARN: Code duplicated, block: B:178:0x026e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0271  */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:262:0x03af  */
    /* JADX WARN: Code duplicated, block: B:270:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:276:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:278:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:291:0x0436  */
    /* JADX WARN: Code duplicated, block: B:297:? A[LOOP:1: B:263:0x03b1->B:297:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:? A[LOOP:2: B:266:0x03bf->B:299:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0395, code lost:
    
        if ((r1 instanceof X.C6126N3a) == false) goto L257;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:178:0x026e, please report this as an issue */
    @Override // X.AbstractC1742LCp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A0G(X.AbstractC4951MeL r27) throws org.json.JSONException, X.0S4, X.0Up {
        /*
            Method dump skipped, instruction units count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.M6T.A0G(X.MeL):void");
    }

    public void onCleared() {
        5Jf r0 = this.A0E;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5Jf r1 = this.A0I;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        5Jf r2 = this.A0G;
        if (r2 != null) {
            r2.AUe((CancellationException) null);
        }
    }
}
