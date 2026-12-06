package com.facebook.rp.platform.metaai.rsys;

import X.001;
import X.002;
import X.04M;
import X.0Rv;
import X.0SF;
import X.0Up;
import X.18k;
import X.18m;
import X.1G5;
import X.1HI;
import X.1Zw;
import X.39F;
import X.4de;
import X.5Bx;
import X.7Br;
import X.7Bs;
import X.AbstractC1600L6t;
import X.AbstractC4334MLf;
import X.BWj;
import X.BbN;
import X.C1664L9f;
import X.C2443LcA;
import X.C2445LcC;
import X.C2493Ld1;
import X.C3884M1u;
import X.C5302Mlx;
import X.L8U;
import X.MBN;
import X.NIY;
import X.QJX;
import X.Vuz;
import X.csz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.rp.platform.metaai.rsys.voicestate.MetaAiVoiceStateProxyImpl;
import com.facebook.rsys.outgoingcallconfig.gen.StateSyncMessage;
import com.facebook.rsys.transport.gen.SignalingProtocolParams;
import com.facebook.rsys.transport.gen.UllcEdgerayAddress;
import com.facebook.rsys.transport.gen.UllcParams;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk$startSession$3$7", f = "MetaAiRsysSdk.kt", l = {538}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MetaAiRsysSdk$startSession$3$7 extends Vuz implements fum {
    public final /* synthetic */ BbN $audioProxy;
    public final /* synthetic */ C5302Mlx $audioStateManager;
    public final /* synthetic */ MBN $generatedVideoProfile;
    public final /* synthetic */ 1G5 $initialDataMessages;
    public final /* synthetic */ StateSyncMessage $initialStateSyncMessage;
    public final /* synthetic */ boolean $isSilentStartBypass;
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ AbstractC4334MLf $mediaConfig;
    public final /* synthetic */ C2445LcC $params;
    public final /* synthetic */ MetaAiRsysSdkRealTimeSession $session;
    public final /* synthetic */ MetaAiVoiceStateProxyImpl $voiceStateProxy;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public int I$5;
    public int I$6;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ MetaAiRsysSdk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiRsysSdk$startSession$3$7(C5302Mlx c5302Mlx, AbstractC4334MLf abstractC4334MLf, C2445LcC c2445LcC, MetaAiRsysSdk metaAiRsysSdk, MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, MetaAiVoiceStateProxyImpl metaAiVoiceStateProxyImpl, MBN mbn, BbN bbN, StateSyncMessage stateSyncMessage, String str, 5Bx r12, 1G5 r13, boolean z) {
        super(2, r12);
        this.$params = c2445LcC;
        this.$generatedVideoProfile = mbn;
        this.this$0 = metaAiRsysSdk;
        this.$mediaConfig = abstractC4334MLf;
        this.$session = metaAiRsysSdkRealTimeSession;
        this.$initialDataMessages = r13;
        this.$audioStateManager = c5302Mlx;
        this.$initialStateSyncMessage = stateSyncMessage;
        this.$isSilentStartBypass = z;
        this.$localCallId = str;
        this.$voiceStateProxy = metaAiVoiceStateProxyImpl;
        this.$audioProxy = bbN;
    }

    public final 5Bx create(Object obj, 5Bx r16) {
        C2445LcC c2445LcC = this.$params;
        MBN mbn = this.$generatedVideoProfile;
        MetaAiRsysSdk metaAiRsysSdk = this.this$0;
        AbstractC4334MLf abstractC4334MLf = this.$mediaConfig;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = this.$session;
        1G5 r12 = this.$initialDataMessages;
        C5302Mlx c5302Mlx = this.$audioStateManager;
        StateSyncMessage stateSyncMessage = this.$initialStateSyncMessage;
        boolean z = this.$isSilentStartBypass;
        return new MetaAiRsysSdk$startSession$3$7(c5302Mlx, abstractC4334MLf, c2445LcC, metaAiRsysSdk, metaAiRsysSdkRealTimeSession, this.$voiceStateProxy, mbn, this.$audioProxy, stateSyncMessage, this.$localCallId, r16, r12, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:112:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:120:0x0201  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    public final Object invokeSuspend(Object obj) throws 0Up {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        UllcEdgerayAddress ullcEdgerayAddress;
        int i6;
        boolean z;
        boolean z2;
        boolean z3;
        C3884M1u c3884M1u;
        C2493Ld1 c2493Ld1;
        C2493Ld1 c2493Ld2;
        int iA0O;
        int i7;
        Object objA00 = obj;
        String str = null;
        Long l = null;
        1HI r30 = 1HI.A02;
        int i8 = this.label;
        try {
            if (i8 == 0) {
                04M.A01(objA00);
                C2493Ld1 c2493Ld3 = this.$params.A04;
                if (c2493Ld3 != null) {
                    i = !c2493Ld3.A0d ? 0 : 1;
                }
                String str2 = c2493Ld3 != null ? c2493Ld3.A0Q : null;
                if (c2493Ld3 != null) {
                    i2 = !c2493Ld3.A0j ? 0 : 1;
                }
                Integer numA0v = c2493Ld3 != null ? 7Br.A0v(c2493Ld3.A01) : null;
                String str3 = c2493Ld3 != null ? c2493Ld3.A0U : null;
                if (str3 == null) {
                    str3 = "";
                }
                int length = str3.length();
                if (length > 0) {
                    i3 = 0;
                    if (str3.startsWith("[") && (iA0O = QJX.A0O(str3, ']', 0)) > 1 && (i7 = iA0O + 1) < length) {
                        int i9 = iA0O + 2;
                        if (str3.substring(i7, i9).equals(":")) {
                            String strSubstring = str3.substring(1, iA0O);
                            Long lA0A = 39F.A0A(str3.substring(i9));
                            if (lA0A != null) {
                                long jLongValue = lA0A.longValue();
                                if (jLongValue >= 1 && jLongValue <= 65535) {
                                    i3 = 1;
                                    str = strSubstring;
                                    l = lA0A;
                                }
                            }
                        }
                    }
                } else {
                    i3 = 0;
                }
                if (length > 0 && i3 == 0) {
                    4de.A00.A05("MetaAiRsysSdk", 0SF.A0b("Invalid ullcRelayOverride format, expected [ipv6]:port: ", str3), (Throwable) null);
                }
                boolean zA0n = 002.A0n(i3);
                if (numA0v != null && numA0v.intValue() == 26 && (c2493Ld2 = this.$params.A04) != null) {
                    i4 = !c2493Ld2.A0g ? 0 : 1;
                }
                if (numA0v != null && numA0v.intValue() == 26 && (c2493Ld1 = this.$params.A04) != null) {
                    i5 = !c2493Ld1.A0h ? 0 : 1;
                }
                C2493Ld1 c2493Ld4 = this.$params.A04;
                int i10 = c2493Ld4 != null ? c2493Ld4.A00 : 0;
                if (i5 != 0) {
                    ullcEdgerayAddress = new UllcEdgerayAddress("meta-ai-realtime.facebook.com", 3478L, 2);
                } else if (i4 != 0) {
                    ullcEdgerayAddress = new UllcEdgerayAddress("genai-hatch-realtime.facebook.com", 3483L, 8);
                } else if ((numA0v != null && numA0v.intValue() == 28) || ((numA0v != null && numA0v.intValue() == 41) || ((numA0v != null && numA0v.intValue() == 29) || (numA0v != null && numA0v.intValue() == 26)))) {
                    ullcEdgerayAddress = i10 != 0 ? new UllcEdgerayAddress("meta-ai-realtime.facebook.com", 3478L, 6) : new UllcEdgerayAddress("genai-kepler-realtime.facebook.com", 3488L, 6);
                } else if (i != 0) {
                    ullcEdgerayAddress = new UllcEdgerayAddress("genai-waveform-realtime.facebook.com", 3486L, 3);
                } else {
                    ullcEdgerayAddress = i2 != 0 ? new UllcEdgerayAddress("meta-ai-realtime.facebook.com", 3482L, 1) : new UllcEdgerayAddress("meta-ai-realtime.facebook.com", 3478L, 2);
                }
                if (i3 != 0) {
                    ullcEdgerayAddress = new UllcEdgerayAddress(str, l.longValue(), ullcEdgerayAddress.vipType);
                }
                int iOrdinal = this.$generatedVideoProfile.ordinal();
                if (iOrdinal == 0) {
                    i6 = 2;
                } else if (iOrdinal == 1) {
                    i6 = 0;
                } else {
                    if (iOrdinal != 2) {
                        throw 18k.A1A();
                    }
                    i6 = 1;
                }
                SignalingProtocolParams signalingProtocolParams = new SignalingProtocolParams(new UllcParams(str2, ullcEdgerayAddress, 0, i6, zA0n, i10));
                MessengerMetaAiRsysDelegate messengerMetaAiRsysDelegate = this.this$0.A01;
                C2445LcC c2445LcC = this.$params;
                String strValueOf = String.valueOf(c2445LcC.A01);
                String str4 = c2445LcC.A0Z;
                C2493Ld1 c2493Ld5 = c2445LcC.A04;
                if (c2493Ld5 != null) {
                    z = c2493Ld5.A0Z;
                }
                boolean zA1O = 18m.A1O(c2445LcC.A0N, 0Rv.A00);
                Boolean bool = c2445LcC.A0F;
                Boolean bool2 = c2445LcC.A06;
                Boolean bool3 = c2445LcC.A0A;
                Integer num = c2445LcC.A0J;
                Boolean bool4 = c2445LcC.A0B;
                Integer num2 = c2445LcC.A0M;
                Integer num3 = c2445LcC.A0L;
                Integer num4 = c2445LcC.A0K;
                Boolean bool5 = c2445LcC.A09;
                Boolean bool6 = c2445LcC.A07;
                Boolean bool7 = c2445LcC.A08;
                boolean z4 = c2445LcC.A0f;
                int i11 = c2445LcC.A00;
                MBN mbn = this.$generatedVideoProfile;
                boolean zA1W = 001.A1W(mbn, MBN.NO_VIDEO);
                if (c2493Ld5 != null) {
                    z2 = c2493Ld5.A0k;
                }
                boolean z5 = c2445LcC.A0g;
                Integer num5 = c2445LcC.A0I;
                csz.A0q(mbn, 19);
                BWj bWj = new BWj();
                int iMin = Math.min(num5 != null ? num5.intValue() : 0, 100);
                int[] iArr = bWj.A00;
                iArr[3318] = 1;
                iArr[4733] = 1;
                iArr[3319] = 2;
                iArr[4463] = 1;
                iArr[3511] = 1;
                iArr[765] = 0;
                if (z) {
                    iArr[4466] = 0;
                }
                if (zA1O) {
                    iArr[3085] = 1;
                    iArr[4025] = 0;
                    iArr[6227] = 1;
                }
                if (bool != null) {
                    iArr[6227] = bool.booleanValue() ? 1 : 0;
                }
                if (bool2 != null) {
                    iArr[3085] = bool2.booleanValue() ? 1 : 0;
                }
                if (bool3 != null) {
                    iArr[4025] = bool3.booleanValue() ? 1 : 0;
                }
                if (num != null) {
                    iArr[5355] = num.intValue();
                }
                if (bool4 != null) {
                    iArr[2951] = bool4.booleanValue() ? 1 : 0;
                }
                if (num2 != null) {
                    iArr[4026] = num2.intValue();
                }
                if (num3 != null) {
                    iArr[4253] = num3.intValue();
                }
                if (num4 != null) {
                    iArr[4254] = num4.intValue();
                }
                if (bool5 != null) {
                    iArr[6325] = bool5.booleanValue() ? 1 : 0;
                }
                if (bool6 != null) {
                    iArr[6328] = bool6.booleanValue() ? 1 : 0;
                }
                if (bool7 != null) {
                    iArr[6327] = bool7.booleanValue() ? 1 : 0;
                }
                iArr[1928] = 0;
                iArr[4359] = 20;
                iArr[2927] = 20;
                iArr[2337] = 20;
                iArr[1543] = 20;
                iArr[2920] = 20;
                iArr[2960] = 20;
                iArr[1529] = 20;
                iArr[3139] = 20;
                iArr[4419] = 1;
                iArr[4420] = 1;
                iArr[778] = 1;
                iArr[4824] = 1;
                iArr[4823] = 2;
                iArr[885] = 35;
                iArr[9] = 200;
                iArr[4887] = 1;
                iArr[4784] = 0;
                iArr[1112] = 0;
                iArr[5157] = 0;
                iArr[5156] = 0;
                iArr[1576] = 200;
                iArr[3910] = 0;
                iArr[3911] = 0;
                iArr[4174] = 1;
                iArr[5886] = 1;
                iArr[1874] = 0;
                iArr[4908] = 1;
                if (z4) {
                    iArr[1300] = i11;
                }
                if (zA1W) {
                    iArr[5353] = 1;
                }
                if (z2) {
                    iArr[6037] = 1;
                }
                if (z5) {
                    iArr[2166] = 1;
                    iArr[4865] = 1;
                    long j = iMin;
                    iArr[4864] = (int) 1Zw.A0A((96000 * j) + ((j * 960000) / 100), 3100000L, 2147483647L);
                    iArr[4895] = 53;
                    iArr[2800] = 3;
                    iArr[2801] = 3;
                    iArr[2802] = 3;
                }
                if (iMin > 0) {
                    iArr[5258] = 1;
                    iArr[5256] = 1;
                    iArr[6276] = iMin;
                    iArr[5364] = 1;
                }
                if (mbn == MBN.LIVE_AI_H265_FLEX_FEC) {
                    iArr[4240] = 1;
                    iArr[6386] = 1;
                    iArr[91] = 1;
                    iArr[761] = 1;
                }
                NIY niyA13 = AbstractC1600L6t.A13(this.$session.A0C, 34);
                C2445LcC c2445LcC2 = this.$params;
                String str5 = c2445LcC2.A0Q;
                String str6 = c2445LcC2.A0T;
                String str7 = c2445LcC2.A0U;
                List list = c2445LcC2.A0a;
                List list2 = c2445LcC2.A0b;
                C2493Ld1 c2493Ld6 = c2445LcC2.A04;
                String str8 = c2493Ld6 != null ? c2493Ld6.A0B : null;
                boolean z6 = this.$mediaConfig.A04;
                if (c2493Ld6 != null) {
                    z3 = c2493Ld6.A0c;
                }
                List list3 = (List) this.$initialDataMessages.element;
                C5302Mlx c5302Mlx = this.$audioStateManager;
                if (c5302Mlx != null) {
                    c3884M1u = new C3884M1u();
                    c3884M1u.A00 = c5302Mlx;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c3884M1u = null;
                }
                boolean zA1V = c2493Ld6 != null ? 18m.A1V(c2493Ld6.A06, true) : false;
                StateSyncMessage stateSyncMessage = this.$initialStateSyncMessage;
                List listSingletonList = stateSyncMessage != null ? Collections.singletonList(stateSyncMessage) : null;
                boolean z7 = this.$isSilentStartBypass;
                String str9 = this.$localCallId;
                MetaAiVoiceStateProxyImpl metaAiVoiceStateProxyImpl = this.$voiceStateProxy;
                MetaAiRsysSdk metaAiRsysSdk = this.this$0;
                C2445LcC c2445LcC3 = this.$params;
                C1664L9f c1664L9fA03 = C1664L9f.A03(c2445LcC3, metaAiRsysSdk, 78);
                L8U l8uA00 = L8U.A00(this.$mediaConfig, c2445LcC3, metaAiRsysSdk, this.$session, 38);
                BbN bbN = this.$audioProxy;
                7Bs.A17(0, str9, str4, metaAiVoiceStateProxyImpl);
                csz.A0q(bbN, 20);
                C2443LcA c2443LcA = new C2443LcA();
                c2443LcA.A09 = str9;
                c2443LcA.A0A = strValueOf;
                c2443LcA.A0B = str4;
                c2443LcA.A02 = metaAiVoiceStateProxyImpl;
                c2443LcA.A0G = c1664L9fA03;
                c2443LcA.A04 = bWj;
                c2443LcA.A05 = str5;
                c2443LcA.A06 = str6;
                c2443LcA.A08 = str7;
                c2443LcA.A07 = str8;
                c2443LcA.A0C = list;
                c2443LcA.A0F = list2;
                c2443LcA.A0H = l8uA00;
                c2443LcA.A0L = z6;
                c2443LcA.A0J = z3;
                c2443LcA.A0D = list3;
                c2443LcA.A00 = c3884M1u;
                c2443LcA.A0E = listSingletonList;
                c2443LcA.A03 = signalingProtocolParams;
                c2443LcA.A01 = bbN;
                c2443LcA.A0K = z7;
                c2443LcA.A0M = zA1V;
                c2443LcA.A0I = niyA13;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.I$0 = i;
                this.I$1 = i2;
                this.I$2 = zA0n ? 1 : 0;
                this.I$3 = i4;
                this.I$4 = i5;
                this.I$5 = i10;
                this.I$6 = i6;
                this.label = 1;
                objA00 = messengerMetaAiRsysDelegate.A00(c2443LcA, this);
                if (objA00 == r30) {
                    return r30;
                }
            } else {
                if (i8 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            if (objA00 == null) {
                String str10 = this.$localCallId;
                csz.A0n(str10);
                ConnectFunnel.CProxy.fail(str10, "start_session_failure", "call == null");
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            4de r5 = 4de.A00;
            r5.A02("MetaAiRsysSdk", "Scope cancelled before session ready");
            if (csz.areEqual(this.$session.A0C.A05, this.$localCallId)) {
                r5.A02("MetaAiRsysSdk", "Session UI closed before StartSessionResult available, ending session.");
                this.$session.A0C.A02(1, "call_ui_closed_before_session_ready");
                throw e;
            }
            MetaAiRsysSdk metaAiRsysSdk2 = this.this$0;
            String str11 = this.$localCallId;
            synchronized (metaAiRsysSdk2) {
                metaAiRsysSdk2.A05.add(str11);
                throw e;
            }
        }
    }
}
