package X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.payments.plugins.invoicecreation.banner.InvoiceCreationBanner;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYN implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public KYN(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.$t = i;
        this.A04 = obj2;
        this.A03 = obj4;
        this.A00 = obj5;
        this.A02 = obj3;
        this.A05 = obj6;
        this.A01 = obj;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                ((Handler) this.A04).post(new RunnableC0295KYu((Xy7) this.A03));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(th);
                ((3Bl) this.A03).set(this.A00);
                0sS.A0O(000.A00(118), th, 002.A0N("Callback for MsysShimLookupService.resolveThreadType failed : ", th));
                break;
            default:
                InterfaceC0807Kpx.A00(this.A04);
                break;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC1238Kwv interfaceC1238KwvCEQ;
        String strDJW;
        String strDBP;
        String strDP6;
        1i4 r32;
        2HT r33;
        int i;
        switch (this.$t) {
            case 0:
                ((Handler) this.A04).post(new RunnableC0394Kcp((Context) this.A01, (FbUserSession) this.A02, (Xy7) this.A03, (Jsp) this.A00, (JX0) this.A05, (Boolean) obj));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                Iq1 iq1 = (Iq1) obj;
                csz.A0n(iq1);
                Hsi hsi = (Hsi) this.A05;
                if (!Hsi.A02(iq1)) {
                    ((3Bl) this.A03).set(this.A00);
                    return;
                }
                7FG r3 = (7FG) ((0Jy) this.A01).DRE();
                csz.A0a(r3);
                User user = (User) this.A04;
                SettableFuture settableFutureA08 = r3.A08(new SingletonImmutableSet(user), (String) null);
                Object obj2 = this.A03;
                Object obj3 = this.A00;
                Object obj4 = this.A02;
                long jA08 = 7Bs.A08(user.A0p);
                02k.A05("ThreadCutoverHelper.getThreadKeyFromThreadSummaryCallback", 1097643887);
                try {
                    VM5 vm5 = new VM5(1, jA08, iq1, obj3, hsi, obj2, obj4);
                    02k.A00(257549251);
                    1JE.A0G(vm5, settableFutureA08, Hsi.A01(hsi));
                    return;
                } catch (Throwable th) {
                    02k.A00(153581137);
                    throw th;
                }
            default:
                63B r8 = (63B) obj;
                csz.A0q(r8, 0);
                190.A03(114990);
                InvoiceCreationBanner invoiceCreationBanner = (InvoiceCreationBanner) this.A05;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A03;
                19I.A0H((19I) this.A02);
                InterfaceC0807Kpx interfaceC0807Kpx = (InterfaceC0807Kpx) this.A04;
                Object objCue = r8.Cue();
                InterfaceC1239Kww interfaceC1239Kww = (InterfaceC1239Kww) objCue;
                if (interfaceC1239Kww != null && (interfaceC1238KwvCEQ = interfaceC1239Kww.CEQ()) != null && interfaceC1238KwvCEQ.CW3() != null) {
                    csz.A0p(objCue);
                    InterfaceC1238Kwv interfaceC1238KwvCEQ2 = interfaceC1239Kww.CEQ();
                    csz.A0p(interfaceC1238KwvCEQ2);
                    InterfaceC1237Kwu interfaceC1237KwuCW3 = interfaceC1238KwvCEQ2.CW3();
                    csz.A0p(interfaceC1237KwuCW3);
                    L6I l6iCW1 = interfaceC1237KwuCW3.CW1();
                    if (l6iCW1 != null && (strDJW = l6iCW1.DJW()) != null && strDJW.length() != 0 && (strDBP = l6iCW1.DBP()) != null && strDBP.length() != 0) {
                        String strBu9 = null;
                        HCN hcn = null;
                        C3220LpY c3220LpY = null;
                        HCN hcn2 = null;
                        String strDJW2 = l6iCW1.DJW();
                        csz.A0p(strDJW2);
                        String strDBP2 = l6iCW1.DBP();
                        String strBu10 = l6iCW1.Bu9();
                        if (strBu10 != null && strBu10.length() != 0) {
                            strBu9 = l6iCW1.Bu9();
                        }
                        if (!l6iCW1.CvV().isEmpty()) {
                            ImmutableList immutableListCvV = l6iCW1.CvV();
                            csz.A0q(immutableListCvV, 0);
                            c3220LpY = new C3220LpY();
                            c3220LpY.A00 = immutableListCvV;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        String strDTU = l6iCW1.DTU();
                        if (strDTU == null) {
                            strDTU = "";
                        }
                        int size = l6iCW1.BR6().size();
                        for (int i2 = 0; i2 < size; i2++) {
                            L6H l6h = (L6H) 18l.A0e(l6iCW1.BR6(), i2);
                            String strC2M = l6h.C2M();
                            if (strC2M != null && strC2M.length() != 0 && (strDP6 = l6h.DP6()) != null && strDP6.length() != 0) {
                                String strDP7 = l6h.DP6();
                                WrP wrPBuR = l6h.BuR();
                                if (wrPBuR == null || wrPBuR.ordinal() != 5) {
                                    r32 = null;
                                    r33 = null;
                                    i = Integer.MIN_VALUE;
                                } else {
                                    r32 = 1i4.A0J;
                                    r33 = 2HT.A02;
                                    i = 32;
                                }
                                String strC2M2 = l6h.C2M();
                                if (strC2M2 == null) {
                                    throw 001.A0P();
                                }
                                HCN hcn3 = new HCN(new KAh(context, fbUserSession, threadKey, invoiceCreationBanner, l6h, interfaceC0807Kpx, strDTU, strDP7), r32, r33, strC2M2, (CharSequence) null, i, true, false);
                                if (i2 == 0) {
                                    hcn = hcn3;
                                } else if (i2 == 1) {
                                    hcn2 = hcn3;
                                }
                            }
                        }
                        interfaceC0807Kpx.FLs(new 7lC((View.OnClickListener) null, (View.OnClickListener) null, c3220LpY, (HCN) null, hcn, hcn2, (ImmutableList) null, strBu9, strDBP2, strDJW2, (Class) null, (Integer) null, 0, false, false, false));
                        19I.A0H(invoiceCreationBanner.A01);
                        long jA12 = threadKey.A12();
                        HashMap mapA12 = 001.A12();
                        0K2 r4 = 1Nf.A00(fbUserSession).A5Z(18j.A00(1738));
                        if (r4.isSampled()) {
                            HzN hzN = new HzN();
                            hzN.A07("view_name", strDTU);
                            Long lValueOf = Long.valueOf(jA12);
                            hzN.A06("thread_id", lValueOf);
                            hzN.A06("seller_id", lValueOf);
                            hzN.A01(JGi.A01, "app_platform");
                            hzN.A07("country", "TH");
                            HqE.A17(r4, hzN, 8Ky.A01());
                            18l.A14(r4, mapA12);
                            return;
                        }
                        return;
                    }
                }
                interfaceC0807Kpx.DqW();
                return;
        }
    }
}
