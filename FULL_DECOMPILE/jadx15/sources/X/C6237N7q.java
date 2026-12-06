package X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N7q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6237N7q implements Comparable, Serializable {
    public String _customPrice;
    public String _displayPrice;
    public String _pageId;
    public String _priceCurrency;
    public String _priceType;
    public String _serviceDescription;
    public String _serviceId;
    public String _servicePhotoId;
    public String _servicePhotoUri;
    public String _serviceTitle;
    public String _structurePrice;
    public int currencyOffset;
    public boolean durationEnable;
    public boolean extraTimeEnable;
    public boolean isDurationVaries;
    public boolean isImageIncluded;
    public boolean onlineBookingEnable;
    public String priceSymbol;
    public int serviceDurationInSeconds;
    public int servicePaddingAfterInSeconds;

    public static NZX A00(InterfaceC6985NbE interfaceC6985NbE) {
        NV5 nv5CWo = interfaceC6985NbE.CWo();
        csz.A0p(nv5CWo);
        NV4 nv4D15 = nv5CWo.D15();
        csz.A0p(nv4D15);
        return nv4D15.CWx();
    }

    public static final C6237N7q A01(InterfaceC6985NbE interfaceC6985NbE, String str) {
        csz.A0q(str, 0);
        C6237N7q c6237N7q = new C6237N7q();
        String strBXa = "";
        c6237N7q._serviceTitle = "";
        c6237N7q._serviceDescription = "";
        c6237N7q.onlineBookingEnable = true;
        c6237N7q.durationEnable = true;
        c6237N7q._pageId = str;
        c6237N7q._priceCurrency = "";
        c6237N7q.priceSymbol = "";
        c6237N7q._customPrice = "";
        c6237N7q.currencyOffset = 0;
        c6237N7q._priceType = "VALUE";
        c6237N7q._structurePrice = "";
        c6237N7q.serviceDurationInSeconds = 1800;
        c6237N7q.servicePaddingAfterInSeconds = 900;
        String strBYg = interfaceC6985NbE.BYg();
        if (strBYg == null) {
            strBYg = "FIXED";
        }
        int iHashCode = strBYg.hashCode();
        if (iHashCode != -1770316208) {
            if (iHashCode != 66907988) {
                if (iHashCode == 1782520814 && strBYg.equals("MINIMUM")) {
                    c6237N7q.isDurationVaries = true;
                    c6237N7q.serviceDurationInSeconds = interfaceC6985NbE.BYW();
                }
            } else if (strBYg.equals("FIXED")) {
                c6237N7q.serviceDurationInSeconds = interfaceC6985NbE.BYW();
            }
        } else if (strBYg.equals("VARIES")) {
            c6237N7q.durationEnable = false;
        }
        if (interfaceC6985NbE.DIV() > 0) {
            c6237N7q.servicePaddingAfterInSeconds = interfaceC6985NbE.DIV();
            c6237N7q.extraTimeEnable = true;
        }
        NYV nyv = interfaceC6985NbE.Bx7().isEmpty() ? null : (NYV) interfaceC6985NbE.Bx7().get(0);
        if (nyv != null) {
            boolean z = nyv.BwB() != null;
            c6237N7q._servicePhotoId = nyv.getId();
            c6237N7q.isImageIncluded = z;
            if (z) {
                NV3 nv3BwB = nyv.BwB();
                if (nv3BwB == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (nv3BwB.getUri() != null) {
                    NV3 nv3BwB2 = nyv.BwB();
                    if (nv3BwB2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String uri = nv3BwB2.getUri();
                    csz.A0p(uri);
                    c6237N7q._servicePhotoUri = 09E.A04(uri).toString();
                }
            }
        }
        c6237N7q._serviceId = interfaceC6985NbE.getId();
        c6237N7q._serviceTitle = interfaceC6985NbE.getName();
        String strBVl = interfaceC6985NbE.BVl();
        if (strBVl == null) {
            strBVl = "";
        }
        c6237N7q._serviceDescription = strBVl;
        c6237N7q.onlineBookingEnable = interfaceC6985NbE.isShown();
        String strCgy = interfaceC6985NbE.Cgy();
        if (strCgy == null) {
            strCgy = "VALUE";
        }
        c6237N7q._priceType = strCgy;
        c6237N7q._displayPrice = interfaceC6985NbE.BXa();
        if (interfaceC6985NbE.BXa() != null && "CUSTOM".equals(interfaceC6985NbE.Cgy()) && (strBXa = interfaceC6985NbE.BXa()) == null) {
            throw 001.A0Q("Required value was null.");
        }
        c6237N7q._customPrice = strBXa;
        if (interfaceC6985NbE.Cgq() != null) {
            NYW nywCgq = interfaceC6985NbE.Cgq();
            csz.A0p(nywCgq);
            if (nywCgq.AzF() != null) {
                NYW nywCgq2 = interfaceC6985NbE.Cgq();
                csz.A0p(nywCgq2);
                String strAzF = nywCgq2.AzF();
                if (strAzF == null) {
                    throw 001.A0Q("Required value was null.");
                }
                c6237N7q._structurePrice = strAzF;
            }
            NYW nywCgq3 = interfaceC6985NbE.Cgq();
            csz.A0p(nywCgq3);
            if (nywCgq3.BRH() != null) {
                NYW nywCgq4 = interfaceC6985NbE.Cgq();
                csz.A0p(nywCgq4);
                c6237N7q._priceCurrency = nywCgq4.BRH();
            }
        }
        NV5 nv5CWo = interfaceC6985NbE.CWo();
        if (nv5CWo == null || nv5CWo.D15() == null || A00(interfaceC6985NbE) == null) {
            return c6237N7q;
        }
        NZX nzxA00 = A00(interfaceC6985NbE);
        csz.A0p(nzxA00);
        c6237N7q._priceCurrency = nzxA00.BRH();
        NZX nzxA01 = A00(interfaceC6985NbE);
        csz.A0p(nzxA01);
        c6237N7q.priceSymbol = nzxA01.BRK();
        NZX nzxA02 = A00(interfaceC6985NbE);
        csz.A0p(nzxA02);
        c6237N7q.currencyOffset = nzxA02.BRJ();
        return c6237N7q;
    }

    public static final ArrayList A02(String str, List list) {
        csz.A0n(str);
        ArrayList arrayListA0z = 001.A0z();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC6985NbE interfaceC6985NbEA0o = ((37K) it.next()).A0o();
                csz.A0a(interfaceC6985NbEA0o);
                arrayListA0z.add(A01(interfaceC6985NbEA0o, str));
            }
        }
        return arrayListA0z;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C6237N7q c6237N7q = (C6237N7q) obj;
        csz.A0n(c6237N7q);
        return c6237N7q.serviceDurationInSeconds - this.serviceDurationInSeconds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6237N7q)) {
            return false;
        }
        String str = this._serviceId;
        csz.A0p(str);
        String str2 = ((C6237N7q) obj)._serviceId;
        csz.A0p(str2);
        return str.equals(str2);
    }

    public int hashCode() {
        String str = this._serviceId;
        csz.A0p(str);
        return Integer.parseInt(str);
    }
}
