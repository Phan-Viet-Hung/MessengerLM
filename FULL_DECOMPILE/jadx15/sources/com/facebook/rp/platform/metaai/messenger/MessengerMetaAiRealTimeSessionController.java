package com.facebook.rp.platform.metaai.messenger;

import X.001;
import X.04M;
import X.0V3;
import X.0ZN;
import X.18k;
import X.18m;
import X.18n;
import X.19I;
import X.1B2;
import X.1EX;
import X.1Eu;
import X.1F2;
import X.1G9;
import X.1HI;
import X.1ww;
import X.39C;
import X.3Da;
import X.5Bx;
import X.5Jf;
import X.5k2;
import X.5zU;
import X.7Br;
import X.7Bs;
import X.7HZ;
import X.8pM;
import X.AbstractC1604L6x;
import X.AbstractC4334MLf;
import X.AbstractC4523MTa;
import X.BbN;
import X.Be4;
import X.C2445LcC;
import X.C2493Ld1;
import X.C2549LeX;
import X.C3875M1i;
import X.C3876M1j;
import X.C3877M1k;
import X.C3879M1m;
import X.C3G;
import X.C4719MaX;
import X.C5233MkC;
import X.C5300Mlu;
import X.C5302Mlx;
import X.CWG;
import X.CiX;
import X.DD3;
import X.DD4;
import X.Dhg;
import X.Fv6;
import X.Fy7;
import X.M9E;
import X.MBN;
import X.MIV;
import X.MMj;
import X.MSV;
import X.N52;
import X.NGK;
import X.NIC;
import X.NTG;
import X.Yoq;
import X.csz;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MessengerMetaAiRealTimeSessionController implements NTG {
    public FbUserSession A00;
    public 19I A01;
    public 19I A02;
    public 19I A03;
    public 19I A04;
    public 19I A05;
    public 19I A06;
    public 19I A07;
    public 19I A08;
    public CWG A09;
    public C5233MkC A0A;
    public DD4 A0B;
    public 0V3 A0C;
    public 0V3 A0D;
    public 0V3 A0E;
    public 0V3 A0F;
    public 0V3 A0G;
    public 0V3 A0H;
    public 0V3 A0I;
    public 5Jf A0J;
    public 5Jf A0K;

    @Override // X.NTG
    public MetaAiRsysSdkRealTimeSession BS0() {
        return ((MetaAiRsysSdk) this.A0H.getValue()).A0B;
    }

    @Override // X.NTG
    public void E90(Context context) {
        C5233MkC c5233MkC = this.A0A;
        if (c5233MkC != null) {
            FbUserSession fbUserSession = c5233MkC.A01;
            C4719MaX c4719MaX = c5233MkC.A06;
            String str = c4719MaX.A04;
            if (str == null) {
                str = "";
            }
            List list = c4719MaX.A0A;
            csz.A0o(str);
            AbstractC4523MTa.A00(context, new M9E(fbUserSession, c5233MkC.A09, new MetaAIPsiQueryModel(str, null, null, MSV.A00(context, list)), c4719MaX.A06, 18n.A1X(c4719MaX.A0C), c5233MkC.A0F), new N52(c5233MkC, 3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x05e8  */
    @Override // X.NTG
    public Object Fwi(C2445LcC c2445LcC, 5Bx r87) {
        NGK ngk;
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00;
        C2445LcC c2445LcC2;
        1ww r7;
        String str;
        C2445LcC c2445LcC3 = c2445LcC;
        if (r87 instanceof NGK) {
            ngk = (NGK) r87;
            int i = ngk.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngk.label = i - Integer.MIN_VALUE;
            } else {
                ngk = new NGK(this, r87);
            }
        } else {
            ngk = new NGK(this, r87);
        }
        Object objA02 = ngk.result;
        1HI r25 = 1HI.A02;
        int i2 = ngk.label;
        if (i2 == 0) {
            04M.A01(objA02);
            FbUserSession fbUserSession = this.A00;
            fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A00(fbUserSession);
            boolean z = ((MetaAiRsysSdk) this.A0H.getValue()).A01(c2445LcC3) instanceof C3875M1i;
            boolean zA1Z = AbstractC1604L6x.A1Z(c2445LcC3.A02);
            c2445LcC3.A0F = 18m.A0O(1B2.A09(), 36321675134321871L);
            c2445LcC3.A06 = 18m.A0O(1B2.A09(), 36321675133863116L);
            c2445LcC3.A0A = 18m.A0O(1B2.A09(), 36321675133928653L);
            long jA0J = 18k.A0J(1B2.A09(), 36603150110694004L);
            if (jA0J != -1) {
                c2445LcC3.A0J = 7Br.A0v((int) jA0J);
            }
            c2445LcC3.A0B = 18m.A0O(1B2.A09(), 36321675134059726L);
            long jA0J2 = 18k.A0J(1B2.A09(), 36603150110825077L);
            if (jA0J2 != -1) {
                c2445LcC3.A0M = 7Br.A0v((int) jA0J2);
            }
            long jA0J3 = 18k.A0J(1B2.A09(), 36603150110890614L);
            if (jA0J3 != -1) {
                c2445LcC3.A0L = 7Br.A0v((int) jA0J3);
            }
            long jA0J4 = 18k.A0J(1B2.A09(), 36603150110956151L);
            if (jA0J4 != -1) {
                c2445LcC3.A0K = 7Br.A0v((int) jA0J4);
            }
            c2445LcC3.A0C = 18m.A0O(1B2.A09(), 2342164684348081360L);
            c2445LcC3.A0D = 18m.A0O(1B2.A09(), 2342164684348212434L);
            c2445LcC3.A0E = 18m.A0O(1B2.A09(), 2342164684348146897L);
            if (!z) {
                if (fOAMessagingAiVoiceLoggerA00 == null || !fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
                    fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A01(fbUserSession);
                    fOAMessagingAiVoiceLoggerA00.onStartFlow(c2445LcC3.A0P);
                    fOAMessagingAiVoiceLoggerA00.markerPointInitialConnectionStart();
                    fOAMessagingAiVoiceLoggerA00.annotateEntryPoint(c2445LcC3.A0Z);
                    fOAMessagingAiVoiceLoggerA00.annotateIsConsentFlow(false);
                } else {
                    fOAMessagingAiVoiceLoggerA00.markerPointInitialConnectionStart();
                    fOAMessagingAiVoiceLoggerA00.annotateEntryPoint(c2445LcC3.A0Z);
                }
                fOAMessagingAiVoiceLoggerA00.annotateHasMicPermissionFlowTriggered(!zA1Z);
            }
            String str2 = c2445LcC3.A0X;
            if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.markerPointStartConnectFunnel();
            }
            ConnectFunnel.CProxy.startWithProxy((ConnectFunnelProxy) this.A0F.getValue(), str2, 2, (Long) null, (Map) null);
            ConnectFunnel.CProxy.annotateMultipleTyped(str2, 39C.A03(20, "meta_ai_call_controller"), 39C.A03(16, true), (Map) null);
            if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.markerPointStartSessionWithRsysSdk();
            }
            0ZN.A00();
            DD4 dd4 = this.A0B;
            CiX ciX = (CiX) this.A0C.getValue();
            CWG cwg = this.A09;
            boolean z2 = c2445LcC3.A03.A04;
            Executor executorA0G = 19I.A0G(this.A06);
            7Bs.A17(1, dd4, ciX, cwg);
            BbN bbN = new BbN();
            bbN.A04 = 001.A0V();
            bbN.A06 = Collections.synchronizedCollection(001.A0z());
            bbN.A05 = AudioOutputRoute.UNKNOWN.identifier;
            bbN.A07 = executorA0G;
            bbN.A0D = true;
            bbN.A0E = true;
            bbN.A08 = 18k.A1Y(1B2.A09(), 36321211277394637L);
            bbN.A0G = z2;
            bbN.A03 = dd4;
            bbN.A02 = ciX;
            DD3 dd3 = new DD3();
            dd3.A00 = bbN;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C3G c3g = ciX.A00;
            c3g.A02 = dd3;
            8pM r1 = c3g.A01;
            if (r1 != null) {
                dd3.Fen(r1);
            }
            bbN.A0F = 18k.A1Y(1B2.A06(), 72340314555356991L);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) this.A0H.getValue();
            C2493Ld1 c2493Ld1 = c2445LcC3.A04;
            if (c2493Ld1 == null) {
                c2445LcC2 = c2445LcC3;
            } else {
                5k2 r10 = 1B2.A09();
                String strA0k = c2493Ld1.A0Q;
                if (strA0k == null) {
                    strA0k = 18m.A0k(r10, 36882645107869052L);
                }
                String strA0k2 = c2493Ld1.A0U;
                if (strA0k2 == null) {
                    strA0k2 = 18m.A0k(r10, 36882645108917629L);
                }
                int i3 = c2493Ld1.A01;
                int i4 = (i3 == 29 && 18k.A1Y(r10, 36319695156034618L)) ? 6 : c2493Ld1.A00;
                String str3 = c2493Ld1.A0R;
                String str4 = c2493Ld1.A0S;
                String str5 = c2493Ld1.A0D;
                String str6 = c2493Ld1.A0T;
                String str7 = c2493Ld1.A0N;
                String str8 = c2493Ld1.A08;
                String str9 = c2493Ld1.A0M;
                String str10 = c2493Ld1.A0A;
                String str11 = c2493Ld1.A0B;
                String str12 = c2493Ld1.A0J;
                Boolean bool = c2493Ld1.A04;
                String str13 = c2493Ld1.A0H;
                String str14 = c2493Ld1.A0X;
                7HZ r14 = c2493Ld1.A02;
                boolean z3 = c2493Ld1.A0a;
                boolean z4 = c2493Ld1.A0d;
                boolean z5 = c2493Ld1.A0c;
                boolean z6 = c2493Ld1.A0i;
                String str15 = c2493Ld1.A0O;
                String str16 = c2493Ld1.A0V;
                String str17 = c2493Ld1.A0W;
                boolean z7 = c2493Ld1.A0Z;
                String str18 = c2493Ld1.A0L;
                String str19 = c2493Ld1.A09;
                String str20 = c2493Ld1.A0K;
                boolean z8 = c2493Ld1.A0j;
                Boolean bool2 = c2493Ld1.A06;
                Boolean bool3 = c2493Ld1.A03;
                Boolean bool4 = c2493Ld1.A05;
                String str21 = c2493Ld1.A0F;
                String str22 = c2493Ld1.A0G;
                String str23 = c2493Ld1.A07;
                boolean z9 = c2493Ld1.A0b;
                String str24 = c2493Ld1.A0P;
                String str25 = c2493Ld1.A0I;
                boolean z10 = c2493Ld1.A0k;
                boolean z11 = c2493Ld1.A0g;
                boolean z12 = c2493Ld1.A0h;
                boolean z13 = c2493Ld1.A0e;
                boolean z14 = c2493Ld1.A0f;
                String str26 = c2493Ld1.A0Y;
                String str27 = c2493Ld1.A0C;
                String str28 = c2493Ld1.A0E;
                csz.A0n(str3);
                csz.A0q(r14, 14);
                C2493Ld1 c2493Ld2 = new C2493Ld1(r14, bool, bool2, bool3, bool4, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, strA0k, str21, str22, str23, strA0k2, str24, str25, str26, str27, str28, i3, i4, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14);
                long j = c2445LcC3.A01;
                String str29 = c2445LcC3.A0Z;
                Context context = c2445LcC3.A02;
                5zU r12 = c2445LcC3.A0c;
                String str30 = c2445LcC3.A0X;
                AbstractC4334MLf abstractC4334MLf = c2445LcC3.A03;
                boolean z15 = c2445LcC3.A0j;
                boolean z16 = c2445LcC3.A0h;
                boolean z17 = c2445LcC3.A0i;
                Long l = c2445LcC3.A0P;
                String str31 = c2445LcC3.A0Q;
                String str32 = c2445LcC3.A0T;
                String str33 = c2445LcC3.A0U;
                List list = c2445LcC3.A0a;
                List list2 = c2445LcC3.A0b;
                String str34 = c2445LcC3.A0R;
                String str35 = c2445LcC3.A0W;
                boolean z18 = c2445LcC3.A0n;
                String str36 = c2445LcC3.A0S;
                Integer num = c2445LcC3.A0N;
                Integer num2 = c2445LcC3.A0G;
                boolean z19 = c2445LcC3.A0f;
                int i5 = c2445LcC3.A00;
                boolean z20 = c2445LcC3.A0g;
                Integer num3 = c2445LcC3.A0I;
                Boolean bool5 = c2445LcC3.A0F;
                Boolean bool6 = c2445LcC3.A06;
                Boolean bool7 = c2445LcC3.A0A;
                Integer num4 = c2445LcC3.A0J;
                Boolean bool8 = c2445LcC3.A0B;
                Integer num5 = c2445LcC3.A0M;
                Integer num6 = c2445LcC3.A0L;
                Integer num7 = c2445LcC3.A0K;
                Boolean bool9 = c2445LcC3.A09;
                Boolean bool10 = c2445LcC3.A07;
                Boolean bool11 = c2445LcC3.A08;
                Boolean bool12 = c2445LcC3.A0C;
                Boolean bool13 = c2445LcC3.A0D;
                Boolean bool14 = c2445LcC3.A0E;
                String str37 = c2445LcC3.A0Y;
                Integer num8 = c2445LcC3.A0O;
                boolean z21 = c2445LcC3.A0m;
                boolean z22 = c2445LcC3.A0l;
                String str38 = c2445LcC3.A0V;
                boolean z23 = c2445LcC3.A0d;
                MBN mbn = c2445LcC3.A05;
                boolean z24 = c2445LcC3.A0k;
                boolean z25 = c2445LcC3.A0o;
                Integer num9 = c2445LcC3.A0H;
                boolean z26 = c2445LcC3.A0q;
                boolean z27 = c2445LcC3.A0e;
                boolean z28 = c2445LcC3.A0p;
                7Bs.A17(1, str29, context, r12);
                csz.A0h(str30);
                csz.A0i(abstractC4334MLf);
                csz.A0q(num, 20);
                csz.A0q(num8, 41);
                c2445LcC2 = new C2445LcC();
                c2445LcC2.A01 = j;
                c2445LcC2.A0Z = str29;
                c2445LcC2.A02 = context;
                c2445LcC2.A0c = r12;
                c2445LcC2.A0X = str30;
                c2445LcC2.A03 = abstractC4334MLf;
                c2445LcC2.A04 = c2493Ld2;
                c2445LcC2.A0j = z15;
                c2445LcC2.A0h = z16;
                c2445LcC2.A0i = z17;
                c2445LcC2.A0P = l;
                c2445LcC2.A0Q = str31;
                c2445LcC2.A0T = str32;
                c2445LcC2.A0U = str33;
                c2445LcC2.A0a = list;
                c2445LcC2.A0b = list2;
                c2445LcC2.A0R = str34;
                c2445LcC2.A0W = str35;
                c2445LcC2.A0n = z18;
                c2445LcC2.A0S = str36;
                c2445LcC2.A0N = num;
                c2445LcC2.A0G = num2;
                c2445LcC2.A0f = z19;
                c2445LcC2.A00 = i5;
                c2445LcC2.A0g = z20;
                c2445LcC2.A0I = num3;
                c2445LcC2.A0F = bool5;
                c2445LcC2.A06 = bool6;
                c2445LcC2.A0A = bool7;
                c2445LcC2.A0J = num4;
                c2445LcC2.A0B = bool8;
                c2445LcC2.A0M = num5;
                c2445LcC2.A0L = num6;
                c2445LcC2.A0K = num7;
                c2445LcC2.A09 = bool9;
                c2445LcC2.A07 = bool10;
                c2445LcC2.A08 = bool11;
                c2445LcC2.A0C = bool12;
                c2445LcC2.A0D = bool13;
                c2445LcC2.A0E = bool14;
                c2445LcC2.A0Y = str37;
                c2445LcC2.A0O = num8;
                c2445LcC2.A0m = z21;
                c2445LcC2.A0l = z22;
                c2445LcC2.A0V = str38;
                c2445LcC2.A0d = z23;
                c2445LcC2.A05 = mbn;
                c2445LcC2.A0k = z24;
                c2445LcC2.A0o = z25;
                c2445LcC2.A0H = num9;
                c2445LcC2.A0q = z26;
                c2445LcC2.A0e = z27;
                c2445LcC2.A0p = z28;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            C5302Mlx c5302Mlx = (C5302Mlx) this.A0D.getValue();
            CiX ciX2 = MobileConfigUnsafeContext.A09(72340314555356991L) ? (CiX) this.A0C.getValue() : null;
            ngk.L$0 = c2445LcC3;
            ngk.L$1 = fOAMessagingAiVoiceLoggerA00;
            ngk.L$2 = null;
            ngk.I$0 = z ? 1 : 0;
            ngk.I$1 = zA1Z ? 1 : 0;
            ngk.J$0 = jA0J;
            ngk.J$1 = jA0J2;
            ngk.J$2 = jA0J3;
            ngk.J$3 = jA0J4;
            ngk.label = 1;
            objA02 = metaAiRsysSdk.A02(c5302Mlx, c2445LcC2, bbN, ciX2, ngk);
            if (objA02 == r25) {
                return r25;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            fOAMessagingAiVoiceLoggerA00 = (FOAMessagingAiVoiceLogger) ngk.L$1;
            c2445LcC3 = (C2445LcC) ngk.L$0;
            04M.A01(objA02);
        }
        MIV miv = (MIV) objA02;
        if (!(miv instanceof C3876M1j)) {
            if (csz.areEqual(miv, C3879M1m.A00)) {
                str = "voip_active";
            } else if (miv instanceof C3875M1i) {
                str = "other_meta_ai_session_active";
            } else {
                str = csz.areEqual(miv, C3877M1k.A00) ? "no_microphone_permission" : "";
            }
            ConnectFunnel.CProxy.fail(c2445LcC3.A0X, "start_session_failure", str);
            if (miv instanceof C3875M1i) {
                r7 = ((C3875M1i) miv).A00;
            } else if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.onEndFlowFail(str);
            }
            return miv;
        }
        if (fOAMessagingAiVoiceLoggerA00 != null) {
            fOAMessagingAiVoiceLoggerA00.markerPointInitialConnectionSuccess();
        }
        if (c2445LcC3.A0j) {
            Be4.A04((Be4) this.A0I.getValue(), c2445LcC3.A0X, (String) null);
        }
        if (fOAMessagingAiVoiceLoggerA00 != null) {
            fOAMessagingAiVoiceLoggerA00.annotateLocalCallId(((MetaAiRsysSdkRealTimeSession) ((C3876M1j) miv).A00).A0G);
        }
        r7 = ((C3876M1j) miv).A00;
        if (r7 != null) {
            if (fOAMessagingAiVoiceLoggerA00 != null) {
                fOAMessagingAiVoiceLoggerA00.markerPointStartObservingSession();
            }
            5Bx r4 = Fv6.A16(this.A0K);
            1F2 r2 = 1EX.A08();
            NIC nic = new NIC(fOAMessagingAiVoiceLoggerA00, r7, this, r4, 40);
            1Eu r9 = 1Eu.A00;
            this.A0K = 1G9.A04(r9, nic, r2);
            if (c2445LcC3.A0h) {
                this.A0J = 1G9.A04(r9, new Fy7(this, r4, 5), 1EX.A08());
            }
            C5233MkC c5233MkC = this.A0A;
            if (c5233MkC != null) {
                ((MMj) 19I.A0F(c5233MkC.A03)).A01(0ZN.A00(), 1EX.A08());
                c5233MkC.A0G = true;
            }
            if (!(r7.BLH().getValue() instanceof C2549LeX)) {
                3Da r3 = (3Da) 19I.A0F(this.A08);
                r3.A04(false);
                Yoq yoq = r3.A03;
                if (yoq.getValue() != r7) {
                    r3.A06.Fpa(r4);
                    Dhg.A1K(yoq, r4, r7);
                }
                ((3Da) 19I.A0F(this.A08)).A02.Fpa(c2445LcC3.A0R);
                return miv;
            }
        }
        return miv;
    }
}
