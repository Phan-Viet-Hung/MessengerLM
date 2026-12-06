package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX4 implements Function {
    public final int $t;

    public KX4(int i) {
        this.$t = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.fYH */
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws fYH {
        ImmutableList immutableListOf;
        ImmutableList immutableListOf2;
        L43 l43Bia;
        ImmutableList immutableListBaD;
        L43 l43Bia2;
        ImmutableList immutableListCbk;
        L1U l1u;
        L46 l46Bil;
        switch (this.$t) {
            case 0:
                InterfaceC0829KqK interfaceC0829KqK = (InterfaceC0829KqK) obj;
                ImmutableList.of();
                ImmutableList.of();
                csz.A0p(interfaceC0829KqK);
                L19 l19AEi = interfaceC0829KqK.AEi();
                ImmutableList.Builder builder = ImmutableList.builder();
                L18 l18Bie = l19AEi.Bie();
                if (l18Bie == null || (l43Bia2 = l18Bie.Bia()) == null || (immutableListCbk = l43Bia2.Cbk()) == null) {
                    immutableListOf = ImmutableList.of();
                } else {
                    Iterator it = immutableListCbk.iterator();
                    while (it.hasNext()) {
                        builder.add(((L17) it.next()).AEu());
                    }
                    immutableListOf = 393.A00(builder);
                }
                L19 l19AEi2 = interfaceC0829KqK.AEi();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                L18 l18Bie2 = l19AEi2.Bie();
                if (l18Bie2 == null || (l43Bia = l18Bie2.Bia()) == null || (immutableListBaD = l43Bia.BaD()) == null) {
                    immutableListOf2 = ImmutableList.of();
                } else {
                    Iterator it2 = immutableListBaD.iterator();
                    while (it2.hasNext()) {
                        builder2.add(((L16) it2.next()).AEn());
                    }
                    immutableListOf2 = 393.A00(builder2);
                }
                JVS jvs = new JVS();
                jvs.A00 = immutableListOf2;
                jvs.A01 = immutableListOf;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jvs;
            case TonePalette.NEUTRAL /* 1 */:
                63B r5 = (63B) obj;
                if (r5 != null) {
                    return r5.Cue();
                }
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((OperationResult) obj).A07();
            case 3:
                L15 l15 = (L15) obj;
                if (l15 != null) {
                    return JdY.A00.apply(l15.AEd());
                }
                throw 001.A0X("api failed");
            case 4:
                L1X l1x = (L1X) obj;
                if (l1x == null) {
                    throw 001.A0X("api failed");
                }
                L48 l48Bim = l1x.AEk().Bim();
                if (l48Bim != null) {
                    L1V l1vB44 = l48Bim.B44();
                    l1vB44.getClass();
                    YnU ynUAEf = l1vB44.AEf();
                    L47 l47Biq = l48Bim.Biq();
                    if (l47Biq != null) {
                        l47Biq.Bug();
                        l47Biq.Bis().getClass();
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        X4Q x4qA00 = XBB.A00(ynUAEf);
                        Wvw wvw = new Wvw();
                        wvw.A00 = x4qA00;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return wvw;
                    }
                }
                throw new fYH(0, "", "No FbpayCreateFbpayPin");
            case 5:
                InterfaceC1464L1j interfaceC1464L1j = (InterfaceC1464L1j) obj;
                if (interfaceC1464L1j == null) {
                    throw 001.A0X("Request failed");
                }
                InterfaceC1462L1h interfaceC1462L1hBip = interfaceC1464L1j.AEo().Bip();
                if (interfaceC1462L1hBip == null) {
                    throw new fYH(0, "", "No FbpayEnableFbpayPin");
                }
                if (interfaceC1462L1hBip.CZy() != null) {
                    throw new fYH(interfaceC1462L1hBip.CZy().AEw().BdV(), "", "Payment Error");
                }
                return 001.A0M();
            case 6:
                InterfaceC1460L1f interfaceC1460L1f = (InterfaceC1460L1f) obj;
                if (interfaceC1460L1f == null) {
                    throw 001.A0X("Request failed");
                }
                InterfaceC1458L1d interfaceC1458L1dBio = interfaceC1460L1f.AEm().Bio();
                if (interfaceC1458L1dBio == null) {
                    throw new fYH(0, "", "No FbpayDisableFbpayPin");
                }
                if (interfaceC1458L1dBio.CZx() != null) {
                    throw new fYH(interfaceC1458L1dBio.CZx().AEw().BdV(), "", "Payment Error");
                }
                return 001.A0M();
            case 7:
                l1u = (L1U) obj;
                if (l1u == null) {
                    throw 001.A0X("Request failed");
                }
                l46Bil = l1u.AEj().Bil();
                if (l46Bil == null && l46Bil.CZv() != null) {
                    throw new fYH(l46Bil.CZv().AEw().BdV(), "", "Payment Error");
                }
                l46Bil.getClass();
                L1R l1rB43 = l46Bil.B43();
                l1rB43.getClass();
                return XBB.A00(l1rB43.AEf());
            case 8:
                l1u = (L1U) obj;
                if (l1u == null) {
                    throw 001.A0X("Request failed");
                }
                l46Bil = l1u.AEj().Bil();
                if (l46Bil == null) {
                    break;
                }
                l46Bil.getClass();
                L1R l1rB44 = l46Bil.B43();
                l1rB44.getClass();
                return XBB.A00(l1rB44.AEf());
            case 9:
                InterfaceC1456L1b interfaceC1456L1b = (InterfaceC1456L1b) obj;
                if (interfaceC1456L1b == null) {
                    throw 001.A0X("Request failed");
                }
                InterfaceC1455L1a interfaceC1455L1aAEl = interfaceC1456L1b.AEl();
                interfaceC1455L1aAEl.Bin().getClass();
                if (interfaceC1455L1aAEl.Bin().CZw() != null) {
                    throw new fYH(interfaceC1455L1aAEl.Bin().CZw().AEw().BdV(), "", "Payment Error");
                }
                return 001.A0M();
            case 10:
                InterfaceC1466L1l interfaceC1466L1lBih = ((InterfaceC1468L1n) obj).AEx().Bih();
                interfaceC1466L1lBih.getClass();
                InterfaceC1465L1k interfaceC1465L1kB45 = interfaceC1466L1lBih.B45();
                interfaceC1465L1kB45.getClass();
                return XBB.A00(interfaceC1465L1kB45.AEf());
            default:
                return null;
        }
    }
}
