package X;

import android.content.Context;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY8 implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public KY8(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                Jsr jsr = (Jsr) this.A01;
                ConcurrentHashMap concurrentHashMap = jsr.A09;
                String str = this.A02;
                if (csz.areEqual(concurrentHashMap.get(str), this.A00)) {
                    ConcurrentHashMap concurrentHashMap2 = jsr.A08;
                    Boolean boolA0L = 001.A0L();
                    concurrentHashMap2.put(str, boolA0L);
                    Jsr.A00(jsr, boolA0L, str);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                K0t k0t = (K0t) this.A01;
                K3s k3s = (K3s) 19I.A0F(k0t.A05);
                FbUserSession fbUserSession = k0t.A01;
                String strValueOf = String.valueOf(this.A02);
                Long l = ((CommunityMessagingInviteLinkData) this.A00).A0C;
                k3s.A03(k0t.A00, fbUserSession, strValueOf, l != null ? 18l.A0p(l) : null);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(th);
                JUO juo = (JUO) this.A01;
                String str2 = this.A02;
                if (str2 != null) {
                    Pair pair = juo.A00;
                    if (str2.equals(pair != null ? pair.first : null)) {
                        juo.A00 = null;
                    }
                }
                InterfaceC0728Kof interfaceC0728Kof = (InterfaceC0728Kof) this.A00;
                if (interfaceC0728Kof != null && !(th instanceof CancellationException)) {
                    interfaceC0728Kof.EdG();
                    break;
                }
                break;
            case 3:
                csz.A0q(th, 0);
                bDM bdm = (bDM) this.A01;
                bdm.A0F = false;
                if (bdm.A0C == aYJ.A04) {
                    JiU jiU = (JiU) 19I.A0F(bdm.A06);
                    QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                    if (qPLInstance != null) {
                        qPLInstance.markerAnnotate(89338841, "scan_attempt", jiU.A00);
                        qPLInstance.markerEnd(89338841, (short) 3);
                    }
                }
                0sS.A0N("QRCodeDetectionHelper", th, "Failed to parse QR code");
                break;
            case 5:
                Jli.A00((Jli) this.A01, 001.A0L(), this.A02);
                break;
            case 6:
                0sS.A0Q("ThreadKeyUtil", th, "Failed to resolve thread key and type for recipient: %s", new Object[]{this.A02});
                ((3Bl) this.A01).setException(th);
                break;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean zBqF;
        boolean z;
        InterfaceC1349Kyi interfaceC1349Kyi;
        InterfaceC1348Kyh interfaceC1348KyhCEU;
        InterfaceC1349Kyi interfaceC1349Kyi2;
        InterfaceC1348Kyh interfaceC1348KyhCEU2;
        L3V l3vC93;
        L3U l3uCzt;
        bDM bdm;
        L3N l3n;
        InterfaceC1307Ky2 interfaceC1307Ky2DgO;
        String strDgN;
        String str;
        ThreadKey threadKeyA0c;
        InterfaceC0926Krt interfaceC0926Krt;
        InterfaceC0925Krs interfaceC0925KrsDaR;
        switch (this.$t) {
            case 0:
                63B r15 = (63B) obj;
                Jsr jsr = (Jsr) this.A01;
                ConcurrentHashMap concurrentHashMap = jsr.A09;
                String str2 = this.A02;
                if (csz.areEqual(concurrentHashMap.get(str2), this.A00)) {
                    Boolean boolValueOf = (r15 == null || (interfaceC0926Krt = (InterfaceC0926Krt) r15.Cue()) == null || (interfaceC0925KrsDaR = interfaceC0926Krt.DaR()) == null) ? null : Boolean.valueOf(interfaceC0925KrsDaR.D7i());
                    18l.A1R(str2, jsr.A08, 4HX.A1Z(boolValueOf));
                    Jsr.A00(jsr, boolValueOf, str2);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                if (18n.A1U(obj)) {
                    return;
                }
                K0t k0t = (K0t) this.A01;
                K3s k3s = (K3s) 19I.A0F(k0t.A05);
                FbUserSession fbUserSession = k0t.A01;
                String strValueOf = String.valueOf(this.A02);
                Long l = ((CommunityMessagingInviteLinkData) this.A00).A0C;
                k3s.A03(k0t.A00, fbUserSession, strValueOf, l != null ? 18l.A0p(l) : null);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                JUO juo = (JUO) this.A01;
                String str3 = this.A02;
                if (str3 != null) {
                    Pair pair = juo.A00;
                    if (str3.equals(pair != null ? pair.first : null)) {
                        juo.A00 = null;
                    }
                }
                InterfaceC0728Kof interfaceC0728Kof = (InterfaceC0728Kof) this.A00;
                if (interfaceC0728Kof != null) {
                    interfaceC0728Kof.onSuccess();
                    return;
                }
                return;
            case 3:
                63B r16 = (63B) obj;
                if (r16 == null || (l3n = (L3N) r16.Cue()) == null || (((interfaceC1307Ky2DgO = l3n.DgO()) == null || (strDgN = interfaceC1307Ky2DgO.DQF()) == null) && (strDgN = l3n.DgN()) == null)) {
                    bdm = (bDM) this.A01;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    if (18k.A1Y(1B2.A06(), 72340391864899515L) || 2Q1.A01(fbUserSession2)) {
                        bDM.A00(fbUserSession2, bdm);
                        return;
                    }
                } else {
                    bdm = (bDM) this.A01;
                    if (!bdm.A0G) {
                        bdm.A0G = true;
                        if (bdm.A0C == aYJ.A04) {
                            JiU jiU = (JiU) 19I.A0F(bdm.A06);
                            QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                            if (qPLInstance != null) {
                                qPLInstance.markerAnnotate(89338841, "scan_attempt", jiU.A00);
                                qPLInstance.markerEnd(89338841, (short) 2);
                            }
                        }
                        19I.A0H(bdm.A05);
                        FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                        String str4 = this.A02;
                        K4k.A00(fbUserSession3, str4, strDgN);
                        UserKey userKeyA0U = 4HW.A0U(strDgN);
                        cG3 cg3 = new cG3(fbUserSession3, bdm, str4, strDgN, 1);
                        ThreadKey threadKeyA00 = 8DA.A00((8DA) 19I.A0F(bdm.A08), userKeyA0U);
                        if (threadKeyA00 == null) {
                            throw 001.A0P();
                        }
                        4HX.A0N().A00(bdm.A01, fbUserSession3, userKeyA0U).A03(new PYR(fbUserSession3, threadKeyA00, bdm, userKeyA0U, str4, HqO.A0F(bdm, 25), cg3));
                        return;
                    }
                }
                bdm.A0F = false;
                return;
            case 4:
                Boolean bool = (Boolean) obj;
                if (bool != null && bool.booleanValue()) {
                    I0i i0i = (I0i) this.A01;
                    FbUserSession fbUserSession4 = i0i.A04;
                    if (fbUserSession4 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) 1DJ.A06(fbUserSession4, 115304);
                    Context context = i0i.A01;
                    if (context == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    advancedCryptoThreadOpener.A04(context, 7HF.A1z, I0i.A03(i0i), (Long) null);
                    I0i.A05(i0i);
                    return;
                }
                I0i i0i2 = (I0i) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A00;
                ProfileFragmentParams profileFragmentParamsA02 = I0i.A02(i0i2);
                if (profileFragmentParamsA02 == null || (str = profileFragmentParamsA02.A05) == null || (threadKeyA0c = ThreadKey.A0c(str)) == null || !(threadKeyA0c.A19() || threadKey.equals(threadKeyA0c))) {
                    K45 k45 = (K45) 19I.A0F(i0i2.A0T);
                    FbUserSession fbUserSession5 = i0i2.A04;
                    if (fbUserSession5 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    k45.A05(fbUserSession5, threadKey, this.A02);
                    I0i.A05(i0i2);
                    return;
                }
                I0i.A05(i0i2);
                FragmentActivity activity = i0i2.getActivity();
                if (activity != null) {
                    String strA0d = 001.A0d(activity);
                    if (strA0d.equals("MessengerThreadSettingsActivity") || strA0d.equals("ThreadSettingsActivity")) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                63B r17 = (63B) obj;
                Jli jli = (Jli) this.A01;
                L61 l61C8w = null;
                boolean zEquals = ((FbUserSession) this.A00).A02.equals((r17 == null || (interfaceC1349Kyi2 = (InterfaceC1349Kyi) r17.Cue()) == null || (interfaceC1348KyhCEU2 = interfaceC1349Kyi2.CEU()) == null || (l3vC93 = interfaceC1348KyhCEU2.AMr().C93()) == null || (l3uCzt = l3vC93.Czt()) == null) ? null : l3uCzt.getId());
                if (r17 != null && (interfaceC1349Kyi = (InterfaceC1349Kyi) r17.Cue()) != null && (interfaceC1348KyhCEU = interfaceC1349Kyi.CEU()) != null) {
                    l61C8w = interfaceC1348KyhCEU.AMr().C8w();
                }
                if (zEquals) {
                    if (l61C8w != null) {
                        zBqF = l61C8w.Bqz();
                        z = true;
                        if (!zBqF) {
                        }
                    }
                    Jli.A00(jli, Boolean.valueOf(z), this.A02);
                    return;
                }
                if (l61C8w != null) {
                    zBqF = l61C8w.BqF();
                    z = true;
                    if (!zBqF) {
                    }
                }
                Jli.A00(jli, Boolean.valueOf(z), this.A02);
                return;
                z = false;
                Jli.A00(jli, Boolean.valueOf(z), this.A02);
                return;
            case 6:
                List list = (List) obj;
                if (list == null || list.size() != 2) {
                    ANR.A1J((3Bl) this.A01, "Invalid result from combined future");
                    return;
                }
                ThreadKey threadKey2 = (ThreadKey) list.get(0);
                boolean zA1V = 001.A1V(list.get(1));
                3Bl r2 = (3Bl) this.A01;
                JNQ jnq = new JNQ();
                jnq.A00 = threadKey2;
                jnq.A01 = zA1V;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r2.set(jnq);
                return;
            default:
                7hF r1 = (7hF) ((KMO) this.A00).A02.A00;
                ImmutableSet immutableSet = 7hF.A0T;
                HwZ hwZA00 = HwZ.A00((1gY) r1.A0O.get());
                2KC r3 = new 2KC("messenger_new_contact_thread_bump_contact_delete");
                r3.A0E(18j.A00(7), "fbobj");
                r3.A0E(18j.A00(5), this.A02);
                User user = (User) this.A01;
                2KC.A02(r3);
                r3.A0A(user.A02(), "primary_phone_number");
                hwZA00.A03(r3);
                return;
        }
    }
}
