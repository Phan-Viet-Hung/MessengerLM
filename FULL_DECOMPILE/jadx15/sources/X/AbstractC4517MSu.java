package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MSu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4517MSu {
    public static final MQG A00(InterfaceC6983NbC interfaceC6983NbC, String str, Yod yod, boolean z) {
        MNG mng;
        InterfaceC6796NVr interfaceC6796NVrDi0;
        csz.A0n(interfaceC6983NbC);
        InterfaceC6943NaY interfaceC6943NaYBOx = interfaceC6983NbC.BOx();
        if (interfaceC6943NaYBOx != null) {
            String strValueOf = String.valueOf(interfaceC6943NaYBOx.DQF());
            String strValueOf2 = String.valueOf(interfaceC6943NaYBOx.getName());
            String strCko = interfaceC6943NaYBOx.Cko();
            String strCkh = interfaceC6943NaYBOx.Ckh();
            boolean zE7E = interfaceC6943NaYBOx.E7E();
            MPM mpm = new MPM();
            mpm.A03 = strValueOf;
            mpm.A00 = strValueOf2;
            mpm.A02 = strCko;
            mpm.A01 = strCkh;
            mpm.A04 = zE7E;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC6986NbF interfaceC6986NbFCb6 = interfaceC6983NbC.Cb6();
            if (interfaceC6986NbFCb6 != null) {
                InterfaceC6868NYl interfaceC6868NYlCKI = interfaceC6983NbC.CKI();
                if (interfaceC6868NYlCKI != null) {
                    String strBAI = interfaceC6868NYlCKI.BAI();
                    String strDGP = interfaceC6868NYlCKI.DGP();
                    mng = new MNG();
                    mng.A00 = strBAI;
                    mng.A01 = strDGP;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    mng = null;
                }
                String strValueOf3 = String.valueOf(interfaceC6983NbC.getId());
                String strValueOf4 = String.valueOf(interfaceC6983NbC.AyK());
                String strValueOf5 = String.valueOf(interfaceC6986NbFCb6.getId());
                boolean zE1O = interfaceC6983NbC.E1O();
                int iD4s = interfaceC6983NbC.AD2().D4s();
                boolean zE7E2 = interfaceC6983NbC.E7E();
                String strValueOf6 = String.valueOf(interfaceC6986NbFCb6.getName());
                String strCih = interfaceC6986NbFCb6.Cih();
                InterfaceC6795NVq interfaceC6795NVqB6q = interfaceC6986NbFCb6.B6q();
                String uri = interfaceC6795NVqB6q != null ? interfaceC6795NVqB6q.getUri() : null;
                String strAze = interfaceC6986NbFCb6.Aze();
                String strAzg = interfaceC6986NbFCb6.Azg();
                String strDDn = interfaceC6986NbFCb6.DDn();
                boolean zA1W = 001.A1W(interfaceC6986NbFCb6.CYn(), MG1.IS_PARODY_AND_ACKNOWLEDGED);
                String strD7o = null;
                boolean zDxY = interfaceC6986NbFCb6.DxY();
                if (z && (interfaceC6796NVrDi0 = interfaceC6983NbC.Di0()) != null) {
                    strD7o = interfaceC6796NVrDi0.D7o();
                }
                boolean zA1W2 = 001.A1W(interfaceC6986NbFCb6.Ceg(), MG2.YES);
                String strAzx = interfaceC6986NbFCb6.Azx();
                if (strAzx == null) {
                    strAzx = interfaceC6986NbFCb6.DYQ();
                }
                MQG mqg = new MQG();
                mqg.A07 = strValueOf3;
                mqg.A06 = strValueOf4;
                mqg.A0B = strValueOf5;
                mqg.A0H = zE1O;
                mqg.A00 = iD4s;
                mqg.A0K = zE7E2;
                mqg.A02 = mpm;
                mqg.A09 = strValueOf6;
                mqg.A0A = strCih;
                mqg.A05 = uri;
                mqg.A03 = strAze;
                mqg.A04 = strAzg;
                mqg.A0C = strDDn;
                mqg.A0I = zA1W;
                mqg.A0G = zDxY;
                mqg.A01 = mng;
                mqg.A0E = strD7o;
                mqg.A08 = str;
                mqg.A0F = yod;
                mqg.A0D = strAzx;
                mqg.A0J = zA1W2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mqg;
            }
        }
        return null;
    }
}
