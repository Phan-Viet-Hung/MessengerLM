package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.mention.event.SelectCompletionEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYO implements 655 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public KYO(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A05 = str;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A02 = obj;
        this.A01 = obj4;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                5Ny r2 = (5Ny) this.A04;
                if (r2.A04 == this.A02) {
                    r2.A04 = null;
                    5Ny.A01(r2);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(th);
                0sS.A0H("BlockedPeopleFetcher", "GraphQL query to get blocked messenger contacts failed", th);
                19I.A0G(((K3D) this.A04).A07).execute(new Kb7((JtD) this.A03, th));
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0S4 {
        InterfaceC1509L3c interfaceC1509L3cCXn;
        InterfaceC1373Kz6 interfaceC1373Kz6;
        InterfaceC1372Kz5 interfaceC1372Kz5DVl;
        InterfaceC1510L3d interfaceC1510L3dB96;
        InterfaceC1568L5j interfaceC1568L5jCF9;
        String id;
        String strDFP;
        switch (this.$t) {
            case 0:
                5Ny r3 = (5Ny) this.A04;
                if (r3.A04 == this.A02) {
                    r3.A04 = null;
                    5Ny.A01(r3);
                    if (5Ny.A02(r3)) {
                        HashSet hashSetA13 = 001.A13();
                        User user = (User) this.A03;
                        String str = user.A18;
                        if (str != null) {
                            String strA0v = HqA.A0v(user);
                            if (strA0v != null) {
                                String strA05 = user.A05();
                                if (strA05 == null) {
                                    strA05 = "";
                                }
                                AOF.A03((4nJ) this.A01, new SelectCompletionEvent(new 6Ps(new 4wA((2TV) null, (2TO) null, (UserKey) null, (Capabilities) null, (5GJ) null, (HeterogeneousMap) null, (1BK) null, (String) null, str, strA0v, (String) null, strA05, (String) null, hashSetA13, 0L, 0L, 0L, false)), Integer.valueOf(this.A00), this.A05, false));
                                return;
                            }
                            2nh.A06(strA0v, "authorName");
                        } else {
                            2nh.A06(str, "authorId");
                        }
                        throw 0S4.createAndThrow();
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                63B r29 = (63B) obj;
                String strBbf = null;
                if (r29 == null || (interfaceC1373Kz6 = (InterfaceC1373Kz6) r29.Cue()) == null || (interfaceC1372Kz5DVl = interfaceC1373Kz6.DVl()) == null || (interfaceC1510L3dB96 = interfaceC1372Kz5DVl.B96()) == null) {
                    interfaceC1509L3cCXn = null;
                } else {
                    ImmutableList immutableListBZF = interfaceC1510L3dB96.BZF();
                    if (immutableListBZF != null) {
                        List list = (List) this.A01;
                        Iterator it = immutableListBZF.iterator();
                        while (it.hasNext()) {
                            InterfaceC1508L3b interfaceC1508L3bCPY = ((InterfaceC1371Kz4) it.next()).CPY();
                            if (interfaceC1508L3bCPY != null && (interfaceC1568L5jCF9 = interfaceC1508L3bCPY.CF9()) != null && (id = interfaceC1568L5jCF9.getId()) != null) {
                                InterfaceC1370Kz3 interfaceC1370Kz3DAV = interfaceC1508L3bCPY.DAV();
                                if (interfaceC1370Kz3DAV == null || (strDFP = interfaceC1370Kz3DAV.DFP()) == null) {
                                    strDFP = "";
                                }
                                InterfaceC1369Kz2 interfaceC1369Kz2B94 = interfaceC1568L5jCF9.B94();
                                OeM oeMB91 = interfaceC1369Kz2B94 != null ? interfaceC1369Kz2B94.B91() : null;
                                Long lA0k = interfaceC1568L5jCF9.Dlk() ? 18k.A0k(interfaceC1568L5jCF9.BhG()) : null;
                                Ip2 ip2 = new Ip2();
                                ip2.A02 = id;
                                ip2.A03 = strDFP;
                                ip2.A00 = oeMB91;
                                ip2.A01 = lA0k;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                list.add(ip2);
                            }
                        }
                    }
                    interfaceC1509L3cCXn = interfaceC1510L3dB96.CXn();
                    if (interfaceC1509L3cCXn != null) {
                        strBbf = interfaceC1509L3cCXn.Bbf();
                    }
                }
                int i = this.A00 + 1;
                if (interfaceC1509L3cCXn != null) {
                    if (interfaceC1509L3cCXn.Bqg() && strBbf != null && strBbf.length() != 0 && !strBbf.equals(this.A05) && i < 50) {
                        K3D.A00((FbUserSession) this.A02, (K3D) this.A04, (JtD) this.A03, strBbf, (List) this.A01, i);
                        return;
                    } else if (interfaceC1509L3cCXn.Bqg()) {
                        19I.A05(((K3D) this.A04).A05).Fuu("BlockedPeopleFetcher_page_cap", 0SF.A0j("Stopped paging blocked contacts after ", " pages", i));
                    }
                }
                K3D.A01((FbUserSession) this.A02, (K3D) this.A04, (JtD) this.A03, (List) this.A01);
                return;
            default:
                return;
        }
    }
}
