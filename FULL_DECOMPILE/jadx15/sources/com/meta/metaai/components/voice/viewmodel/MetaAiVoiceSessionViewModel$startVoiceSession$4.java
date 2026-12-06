package com.meta.metaai.components.voice.viewmodel;

import X.04M;
import X.0BZ;
import X.0I6;
import X.0KC;
import X.0Rv;
import X.18k;
import X.195;
import X.19I;
import X.1Eu;
import X.1G9;
import X.1GE;
import X.1Gc;
import X.1HI;
import X.1vc;
import X.1ww;
import X.1yl;
import X.3CK;
import X.4Di;
import X.5Bx;
import X.5Jf;
import X.5zU;
import X.7HZ;
import X.7Hy;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC4334MLf;
import X.C2445LcC;
import X.C2493Ld1;
import X.C3874M1h;
import X.C3875M1i;
import X.C3876M1j;
import X.C3877M1k;
import X.C3878M1l;
import X.C3916M4g;
import X.C4679MZf;
import X.C5300Mlu;
import X.C5338Mmi;
import X.C6505NKe;
import X.Fv2;
import X.Fv7;
import X.Fv8;
import X.Ju4;
import X.LB2;
import X.LDY;
import X.M4Y;
import X.MIV;
import X.MKW;
import X.NHA;
import X.NI4;
import X.NIE;
import X.NTG;
import X.Vuz;
import X.Yoq;
import X.csz;
import X.fum;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$startVoiceSession$4", f = "MetaAiVoiceSessionViewModel.kt", l = {475, 501, 556, 577, 587, 590, 601}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MetaAiVoiceSessionViewModel$startVoiceSession$4 extends Vuz implements fum {
    public final /* synthetic */ 7HZ $aIAgentEntryPoint;
    public final /* synthetic */ String $adId;
    public final /* synthetic */ List $adProductIds;
    public final /* synthetic */ boolean $allowStartWithoutMicPermission;
    public final /* synthetic */ boolean $autoMuteBotWhenVolumeAtMinimum;
    public final /* synthetic */ String $botName;
    public final /* synthetic */ String $conversationStarterPrompt;
    public final /* synthetic */ String $conversationStarterResponse;
    public final /* synthetic */ boolean $deferConnectingStatus;
    public final /* synthetic */ String $entryPoint;
    public final /* synthetic */ String $fabAppSessionId;
    public final /* synthetic */ boolean $isVideoOutputEnabled;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ long $metaAiId;
    public final /* synthetic */ C2493Ld1 $newStartSessionMetadata;
    public final /* synthetic */ List $pillProductIds;
    public final /* synthetic */ Function1 $requestPermissions;
    public final /* synthetic */ boolean $startConnectFunnelAtEntryPointTrigger;
    public final /* synthetic */ boolean $startWithRtcAudioDeferred;
    public final /* synthetic */ boolean $suppressMicPermissionPromptAtStart;
    public final /* synthetic */ Long $voiceSessionEntryPointTriggerTimstamp;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ LDY this$0;

    /* JADX INFO: renamed from: com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$startVoiceSession$4$3, reason: invalid class name */
    @DebugMetadata(c = "com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$startVoiceSession$4$3", f = "MetaAiVoiceSessionViewModel.kt", l = {}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
    public final class AnonymousClass3 extends Vuz implements fum {
        public final /* synthetic */ String $adId;
        public final /* synthetic */ boolean $isVideoOutputEnabled;
        public final /* synthetic */ LifecycleOwner $lifecycleOwner;
        public final /* synthetic */ long $metaAiId;
        public final /* synthetic */ Function1 $requestPermissions;
        public int label;
        public final /* synthetic */ LDY this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(LifecycleOwner lifecycleOwner, LDY ldy, String str, 5Bx r5, Function1 function1, long j, boolean z) {
            super(2, r5);
            this.this$0 = ldy;
            this.$metaAiId = j;
            this.$lifecycleOwner = lifecycleOwner;
            this.$requestPermissions = function1;
            this.$isVideoOutputEnabled = z;
            this.$adId = str;
        }

        public final 5Bx create(Object obj, 5Bx r11) {
            LDY ldy = this.this$0;
            long j = this.$metaAiId;
            return new AnonymousClass3(this.$lifecycleOwner, ldy, this.$adId, r11, this.$requestPermissions, j, this.$isVideoOutputEnabled);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            M4Y m4y;
            Context context;
            0BZ r5;
            if (this.label != 0) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            LDY ldy = this.this$0;
            long j = this.$metaAiId;
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            Function1 function1 = this.$requestPermissions;
            boolean z = this.$isVideoOutputEnabled;
            String str = this.$adId;
            long j2 = LDY.A0w;
            C4679MZf c4679MZf = ldy.A0H;
            if (c4679MZf != null) {
                c4679MZf.A00((short) 3);
            }
            Yoq yoq = ldy.A0c;
            do {
                value = yoq.getValue();
                Integer num = 0Rv.A00;
                m4y = new M4Y();
                m4y.A00 = num;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                context = ldy.A00;
                r5 = Fv7.A0J(context);
                r5.A02(context.getString(2132033136));
                r5.A02(" ");
                r5.A04(new LB2(lifecycleOwner, ldy, str, function1, j, z), 33);
            } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, m4y, null, null, (C5338Mmi) value, null, null, null, Fv8.A08(r5, context.getString(2132033135)), null, null, null, null, null, null, null, null, null, null, 0, -193, 2047, false, false, false, false, false, false, false, false, false, false)));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiVoiceSessionViewModel$startVoiceSession$4(LifecycleOwner lifecycleOwner, 7HZ r4, C2493Ld1 c2493Ld1, LDY ldy, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, 5Bx r17, Function1 function1, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        super(2, r17);
        this.this$0 = ldy;
        this.$newStartSessionMetadata = c2493Ld1;
        this.$entryPoint = str;
        this.$startWithRtcAudioDeferred = z;
        this.$autoMuteBotWhenVolumeAtMinimum = z2;
        this.$isVideoOutputEnabled = z3;
        this.$requestPermissions = function1;
        this.$allowStartWithoutMicPermission = z4;
        this.$metaAiId = j;
        this.$localCallId = str2;
        this.$voiceSessionEntryPointTriggerTimstamp = l;
        this.$adId = str3;
        this.$conversationStarterPrompt = str4;
        this.$conversationStarterResponse = str5;
        this.$adProductIds = list;
        this.$pillProductIds = list2;
        this.$fabAppSessionId = str6;
        this.$botName = str7;
        this.$startConnectFunnelAtEntryPointTrigger = z5;
        this.$deferConnectingStatus = z6;
        this.$lifecycleOwner = lifecycleOwner;
        this.$aIAgentEntryPoint = r4;
        this.$suppressMicPermissionPromptAtStart = z7;
    }

    public final 5Bx create(Object obj, 5Bx r46) {
        LDY ldy = this.this$0;
        C2493Ld1 c2493Ld1 = this.$newStartSessionMetadata;
        String str = this.$entryPoint;
        boolean z = this.$startWithRtcAudioDeferred;
        boolean z2 = this.$autoMuteBotWhenVolumeAtMinimum;
        boolean z3 = this.$isVideoOutputEnabled;
        Function1 function1 = this.$requestPermissions;
        boolean z4 = this.$allowStartWithoutMicPermission;
        long j = this.$metaAiId;
        String str2 = this.$localCallId;
        Long l = this.$voiceSessionEntryPointTriggerTimstamp;
        String str3 = this.$adId;
        String str4 = this.$conversationStarterPrompt;
        String str5 = this.$conversationStarterResponse;
        List list = this.$adProductIds;
        List list2 = this.$pillProductIds;
        return new MetaAiVoiceSessionViewModel$startVoiceSession$4(this.$lifecycleOwner, this.$aIAgentEntryPoint, c2493Ld1, ldy, l, str, str2, str3, str4, str5, this.$fabAppSessionId, this.$botName, list, list2, r46, function1, j, z, z2, z3, z4, this.$startConnectFunnelAtEntryPointTrigger, this.$deferConnectingStatus, this.$suppressMicPermissionPromptAtStart);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x029b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x0386  */
    /* JADX WARN: Code duplicated, block: B:63:0x0392 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0393  */
    /* JADX WARN: Code duplicated, block: B:66:0x0397  */
    /* JADX WARN: Code duplicated, block: B:68:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:71:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x0412  */
    /* JADX WARN: Code duplicated, block: B:89:0x0424  */
    /* JADX WARN: Code duplicated, block: B:90:0x0432  */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0087, please report this as an issue */
    public final Object invokeSuspend(Object obj) {
        MIV miv;
        boolean z;
        4Di r3;
        LDY ldy;
        long j;
        LifecycleOwner lifecycleOwner;
        Function1 function1;
        boolean z2;
        fum ni4;
        int i;
        Object objA00;
        LDY ldy2;
        1ww r1;
        LDY ldy3;
        1ww r0;
        C2493Ld1 c2493Ld1;
        LDY ldy4;
        LifecycleOwner lifecycleOwner2;
        long j2;
        Function1 function2;
        boolean z3;
        7HZ r5;
        String str;
        Ju4 ju4;
        int i2;
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00;
        String str2;
        Yoq yoq;
        Object value;
        MKW mkw;
        Ju4 ju5;
        5Jf r2;
        LDY ldy5;
        1ww r4;
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA01;
        LDY ldy6;
        C2493Ld1 c2493Ld2;
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA02;
        C5338Mmi c5338MmiA0f;
        String str3;
        String strA00;
        C2493Ld1 c2493Ld3;
        C2493Ld1 c2493Ld4;
        boolean z4;
        0I6 r6;
        Object objFwi = obj;
        1HI r18 = 1HI.A02;
        C2493Ld1 c2493Ld5 = null;
        switch (this.label) {
            case 0:
                04M.A01(objFwi);
                LDY ldy7 = this.this$0;
                if (ldy7.A0W != null) {
                    long j3 = LDY.A0w;
                    NIE nieA04 = NIE.A04(ldy7, null, 23);
                    this.label = 1;
                    objFwi = 7Hy.A02(this, nieA04, 1yl.A00(j3));
                    if (objFwi == r18) {
                        return r18;
                    }
                    if (!csz.A1A(objFwi)) {
                        LDY ldy8 = this.this$0;
                        long j4 = LDY.A0w;
                        r6 = ((0KC) 19I.A0F(ldy8.A01)).AT6("Timeout waiting for end exisiting call to complete", 337324114);
                        if (r6 != null) {
                            r6.ABN("last_local_call_id", this.this$0.A0I);
                            r6.report();
                        }
                    }
                }
                ldy6 = this.this$0;
                c2493Ld2 = this.$newStartSessionMetadata;
                ldy6.A04 = c2493Ld2;
                if (c2493Ld2 != null && c2493Ld2.A01 == 39) {
                    csz.A0n(ldy6.A07);
                    195.A02(81950);
                }
                fOAMessagingAiVoiceLoggerA02 = C5300Mlu.A00(this.this$0.A07);
                if (fOAMessagingAiVoiceLoggerA02 != null) {
                    c2493Ld4 = this.$newStartSessionMetadata;
                    if (c2493Ld4 != null) {
                        z4 = c2493Ld4.A07 != null;
                    }
                    fOAMessagingAiVoiceLoggerA02.annotateHasPrefetchedSessionConfig(z4);
                }
                c5338MmiA0f = AbstractC1600L6t.A0f(this.this$0.A0c);
                LDY ldy9 = this.this$0;
                NTG ntg = ldy9.A03;
                str3 = this.$entryPoint;
                strA00 = str3;
                if (str3 == null) {
                    strA00 = Fv2.A00(349);
                }
                Context context = ldy9.A00;
                5zU viewModelScope = ViewModelKt.getViewModelScope(ldy9);
                c2493Ld3 = this.$newStartSessionMetadata;
                if (c2493Ld3 != null) {
                    boolean z5 = c5338MmiA0f.A0Y;
                    String str4 = c2493Ld3.A0R;
                    String str5 = c2493Ld3.A0S;
                    String str6 = c2493Ld3.A0D;
                    String str7 = c2493Ld3.A0T;
                    String str8 = c2493Ld3.A0N;
                    String str9 = c2493Ld3.A08;
                    String str10 = c2493Ld3.A0M;
                    String str11 = c2493Ld3.A0A;
                    String str12 = c2493Ld3.A0B;
                    String str13 = c2493Ld3.A0J;
                    Boolean bool = c2493Ld3.A04;
                    String str14 = c2493Ld3.A0H;
                    int i3 = c2493Ld3.A01;
                    String str15 = c2493Ld3.A0X;
                    7HZ r7 = c2493Ld3.A02;
                    boolean z6 = c2493Ld3.A0a;
                    boolean z7 = c2493Ld3.A0d;
                    boolean z8 = c2493Ld3.A0c;
                    boolean z9 = c2493Ld3.A0i;
                    String str16 = c2493Ld3.A0O;
                    String str17 = c2493Ld3.A0V;
                    String str18 = c2493Ld3.A0W;
                    boolean z10 = c2493Ld3.A0Z;
                    String str19 = c2493Ld3.A0L;
                    String str20 = c2493Ld3.A09;
                    String str21 = c2493Ld3.A0K;
                    String str22 = c2493Ld3.A0Q;
                    boolean z11 = c2493Ld3.A0j;
                    Boolean bool2 = c2493Ld3.A06;
                    Boolean bool3 = c2493Ld3.A03;
                    Boolean bool4 = c2493Ld3.A05;
                    String str23 = c2493Ld3.A0F;
                    String str24 = c2493Ld3.A0G;
                    String str25 = c2493Ld3.A07;
                    String str26 = c2493Ld3.A0U;
                    String str27 = c2493Ld3.A0P;
                    String str28 = c2493Ld3.A0I;
                    boolean z12 = c2493Ld3.A0k;
                    boolean z13 = c2493Ld3.A0g;
                    boolean z14 = c2493Ld3.A0h;
                    int i4 = c2493Ld3.A00;
                    boolean z15 = c2493Ld3.A0e;
                    boolean z16 = c2493Ld3.A0f;
                    String str29 = c2493Ld3.A0Y;
                    String str30 = c2493Ld3.A0C;
                    String str31 = c2493Ld3.A0E;
                    AbstractC1602L6v.A1N(str4, 0, r7);
                    c2493Ld5 = new C2493Ld1(r7, bool, bool2, bool3, bool4, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, i3, i4, z6, z7, z8, z9, z10, z11, z5, z12, z13, z14, z15, z16);
                }
                boolean z17 = c5338MmiA0f.A0Y;
                boolean z18 = c5338MmiA0f.A0U;
                LDY ldy10 = this.this$0;
                boolean z19 = ldy10.A0s;
                boolean z20 = this.$suppressMicPermissionPromptAtStart;
                ldy10.A0s = false;
                C6505NKe c6505NKe = new C6505NKe(z19, z20);
                boolean z21 = ldy10.A0o;
                boolean z22 = this.$startWithRtcAudioDeferred;
                boolean z23 = this.$autoMuteBotWhenVolumeAtMinimum;
                boolean z24 = this.$isVideoOutputEnabled;
                Function1 function3 = this.$requestPermissions;
                boolean z25 = this.$allowStartWithoutMicPermission;
                csz.A0m(function3);
                boolean z26 = z22;
                C3874M1h c3874M1h = new C3874M1h();
                ((AbstractC4334MLf) c3874M1h).A04 = z17;
                ((AbstractC4334MLf) c3874M1h).A02 = z18;
                ((AbstractC4334MLf) c3874M1h).A03 = z23;
                ((AbstractC4334MLf) c3874M1h).A06 = z24;
                ((AbstractC4334MLf) c3874M1h).A01 = z21;
                ((AbstractC4334MLf) c3874M1h).A00 = z26;
                ((AbstractC4334MLf) c3874M1h).A05 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3874M1h.A07 = z17;
                c3874M1h.A06 = z18;
                c3874M1h.A09 = z22;
                c3874M1h.A08 = true;
                c3874M1h.A03 = z23;
                c3874M1h.A04 = z24;
                c3874M1h.A05 = z21;
                c3874M1h.A00 = c6505NKe;
                c3874M1h.A01 = function3;
                c3874M1h.A02 = z25;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                LDY ldy11 = this.this$0;
                boolean z27 = ldy11.A0m;
                boolean z28 = ldy11.A0j;
                boolean z29 = ldy11.A0l;
                long j5 = this.$metaAiId;
                String str32 = this.$localCallId;
                Long l = this.$voiceSessionEntryPointTriggerTimstamp;
                String str33 = this.$adId;
                String str34 = this.$conversationStarterPrompt;
                String str35 = this.$conversationStarterResponse;
                List list = this.$adProductIds;
                List list2 = this.$pillProductIds;
                String str36 = this.$fabAppSessionId;
                String str37 = this.$botName;
                boolean z30 = this.$startConnectFunnelAtEntryPointTrigger;
                Integer num = 0Rv.A00;
                csz.A0f(context);
                csz.A0h(str32);
                C2445LcC c2445LcC = new C2445LcC();
                c2445LcC.A01 = j5;
                c2445LcC.A0Z = strA00;
                c2445LcC.A02 = context;
                c2445LcC.A0c = viewModelScope;
                c2445LcC.A0X = str32;
                c2445LcC.A03 = c3874M1h;
                c2445LcC.A04 = c2493Ld5;
                c2445LcC.A0j = z27;
                c2445LcC.A0h = z28;
                c2445LcC.A0i = z29;
                c2445LcC.A0P = l;
                c2445LcC.A0Q = str33;
                c2445LcC.A0T = str34;
                c2445LcC.A0U = str35;
                c2445LcC.A0a = list;
                c2445LcC.A0b = list2;
                c2445LcC.A0R = null;
                c2445LcC.A0W = str36;
                c2445LcC.A0n = false;
                c2445LcC.A0S = str37;
                c2445LcC.A0N = num;
                c2445LcC.A0G = null;
                c2445LcC.A0f = false;
                c2445LcC.A00 = 60000;
                c2445LcC.A0g = false;
                c2445LcC.A0I = null;
                c2445LcC.A0F = null;
                c2445LcC.A06 = null;
                c2445LcC.A0A = null;
                c2445LcC.A0J = null;
                c2445LcC.A0B = null;
                c2445LcC.A0M = null;
                c2445LcC.A0L = null;
                c2445LcC.A0K = null;
                c2445LcC.A09 = null;
                c2445LcC.A07 = null;
                c2445LcC.A08 = null;
                c2445LcC.A0C = null;
                c2445LcC.A0D = null;
                c2445LcC.A0E = null;
                c2445LcC.A0Y = null;
                c2445LcC.A0O = num;
                c2445LcC.A0m = false;
                c2445LcC.A0l = false;
                c2445LcC.A0V = null;
                c2445LcC.A0d = false;
                c2445LcC.A05 = null;
                c2445LcC.A0k = false;
                c2445LcC.A0o = false;
                c2445LcC.A0H = null;
                c2445LcC.A0q = false;
                c2445LcC.A0e = false;
                c2445LcC.A0p = z30;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.L$0 = null;
                this.label = 2;
                objFwi = ntg.Fwi(c2445LcC, this);
                if (objFwi == r18) {
                    return r18;
                }
                miv = (MIV) objFwi;
                if (!(miv instanceof C3875M1i)) {
                    if (miv instanceof C3876M1j) {
                        LDY.A07(this.this$0, this.$deferConnectingStatus);
                        ldy2 = this.this$0;
                        r1 = ((C3876M1j) miv).A00;
                        if (r1 != null) {
                            ldy2.A0I = ((MetaAiRsysSdkRealTimeSession) r1).A0G;
                        }
                        ldy2.A02 = r1;
                        ldy2.A0Q.invoke();
                        ldy3 = this.this$0;
                        r0 = ldy3.A02;
                        if (r0 != null) {
                            ((MetaAiRsysSdkRealTimeSession) r0).A0B.A01 = 50L;
                        }
                        c2493Ld1 = this.$newStartSessionMetadata;
                        if (c2493Ld1 != null && (str2 = c2493Ld1.A0A) != null) {
                            LDY.A06(ldy3, str2);
                        }
                        if (this.$isVideoOutputEnabled && (fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A00(this.this$0.A07)) != null) {
                            fOAMessagingAiVoiceLoggerA00.setDeferUserPerceivedConnectionConnected(true);
                        }
                        ldy4 = this.this$0;
                        lifecycleOwner2 = this.$lifecycleOwner;
                        j2 = this.$metaAiId;
                        function2 = this.$requestPermissions;
                        z3 = this.$isVideoOutputEnabled;
                        r5 = this.$aIAgentEntryPoint;
                        str = this.$adId;
                        ju4 = null;
                        this.L$0 = null;
                        this.L$1 = null;
                        i2 = 4;
                    } else {
                        if (miv instanceof C3877M1k) {
                            3CK r8 = 1GE.A00;
                            r3 = 1vc.A00;
                            ni4 = NIE.A04(this.this$0, null, 22);
                            this.L$0 = null;
                            this.L$1 = null;
                            i = 5;
                        } else {
                            z = miv instanceof C3878M1l;
                            3CK r9 = 1GE.A00;
                            r3 = 1vc.A00;
                            ldy = this.this$0;
                            j = this.$metaAiId;
                            lifecycleOwner = this.$lifecycleOwner;
                            function1 = this.$requestPermissions;
                            z2 = this.$isVideoOutputEnabled;
                            if (z) {
                                ni4 = new AnonymousClass3(lifecycleOwner, ldy, this.$adId, null, function1, j, z2);
                                this.L$0 = null;
                                this.L$1 = null;
                                i = 6;
                            } else {
                                ni4 = new NI4(lifecycleOwner, ldy, (5Bx) null, function1, j, z2);
                                this.L$0 = null;
                                this.L$1 = null;
                                i = 7;
                            }
                        }
                        this.label = i;
                        objA00 = 1G9.A00(this, r3, ni4);
                    }
                    if (objA00 == r18) {
                        return r18;
                    }
                    return Unit.INSTANCE;
                }
                LDY.A07(this.this$0, this.$deferConnectingStatus);
                ldy5 = this.this$0;
                r4 = ((C3875M1i) miv).A00;
                if (r4 != null) {
                    ldy5.A0I = ((MetaAiRsysSdkRealTimeSession) r4).A0G;
                }
                ldy5.A02 = r4;
                ldy5.A0P.invoke();
                if (this.$isVideoOutputEnabled && (fOAMessagingAiVoiceLoggerA01 = C5300Mlu.A00(this.this$0.A07)) != null) {
                    fOAMessagingAiVoiceLoggerA01.setDeferUserPerceivedConnectionConnected(true);
                }
                ldy4 = this.this$0;
                lifecycleOwner2 = this.$lifecycleOwner;
                j2 = this.$metaAiId;
                function2 = this.$requestPermissions;
                z3 = this.$isVideoOutputEnabled;
                r5 = this.$aIAgentEntryPoint;
                str = this.$adId;
                ju4 = null;
                this.L$0 = null;
                this.L$1 = null;
                i2 = 3;
                this.label = i2;
                yoq = ldy4.A0c;
                do {
                    value = yoq.getValue();
                    mkw = ldy4.A08;
                    C3916M4g c3916M4g = C3916M4g.A00;
                    ju5 = ju4;
                } while (!yoq.AYl(value, C5338Mmi.A00(ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju5, ju4, (C5338Mmi) value, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, mkw.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0), -3162433, 2047, true, false, false, false, true, false, false, false, false, false)));
                1Gc r10 = 1G9.A03(0Rv.A01, 1Eu.A00, new NHA(Lifecycle.State.STARTED, lifecycleOwner2, r5, ldy4, function2, str, ju5, 2, j2, z3), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2));
                r2 = (5Jf) ldy4.A0L.getAndSet(r10);
                if (r2 != null) {
                    r2.AUe(ju4);
                }
                r10.start();
                objA00 = Unit.INSTANCE;
                if (objA00 == r18) {
                    return r18;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                04M.A01(objFwi);
                if (!csz.A1A(objFwi)) {
                    LDY ldy12 = this.this$0;
                    long j6 = LDY.A0w;
                    r6 = ((0KC) 19I.A0F(ldy12.A01)).AT6("Timeout waiting for end exisiting call to complete", 337324114);
                    if (r6 != null) {
                        r6.ABN("last_local_call_id", this.this$0.A0I);
                        r6.report();
                    }
                }
                ldy6 = this.this$0;
                c2493Ld2 = this.$newStartSessionMetadata;
                ldy6.A04 = c2493Ld2;
                if (c2493Ld2 != null) {
                    csz.A0n(ldy6.A07);
                    195.A02(81950);
                }
                fOAMessagingAiVoiceLoggerA02 = C5300Mlu.A00(this.this$0.A07);
                if (fOAMessagingAiVoiceLoggerA02 != null) {
                    c2493Ld4 = this.$newStartSessionMetadata;
                    if (c2493Ld4 != null) {
                        if (c2493Ld4.A07 != null) {
                        }
                    }
                    fOAMessagingAiVoiceLoggerA02.annotateHasPrefetchedSessionConfig(z4);
                }
                c5338MmiA0f = AbstractC1600L6t.A0f(this.this$0.A0c);
                LDY ldy13 = this.this$0;
                NTG ntg2 = ldy13.A03;
                str3 = this.$entryPoint;
                strA00 = str3;
                if (str3 == null) {
                    strA00 = Fv2.A00(349);
                }
                Context context2 = ldy13.A00;
                5zU viewModelScope2 = ViewModelKt.getViewModelScope(ldy13);
                c2493Ld3 = this.$newStartSessionMetadata;
                if (c2493Ld3 != null) {
                    boolean z31 = c5338MmiA0f.A0Y;
                    String str38 = c2493Ld3.A0R;
                    String str39 = c2493Ld3.A0S;
                    String str40 = c2493Ld3.A0D;
                    String str41 = c2493Ld3.A0T;
                    String str42 = c2493Ld3.A0N;
                    String str43 = c2493Ld3.A08;
                    String str110 = c2493Ld3.A0M;
                    String str111 = c2493Ld3.A0A;
                    String str112 = c2493Ld3.A0B;
                    String str113 = c2493Ld3.A0J;
                    Boolean bool5 = c2493Ld3.A04;
                    String str114 = c2493Ld3.A0H;
                    int i5 = c2493Ld3.A01;
                    String str115 = c2493Ld3.A0X;
                    7HZ r11 = c2493Ld3.A02;
                    boolean z32 = c2493Ld3.A0a;
                    boolean z33 = c2493Ld3.A0d;
                    boolean z34 = c2493Ld3.A0c;
                    boolean z35 = c2493Ld3.A0i;
                    String str116 = c2493Ld3.A0O;
                    String str117 = c2493Ld3.A0V;
                    String str118 = c2493Ld3.A0W;
                    boolean z110 = c2493Ld3.A0Z;
                    String str119 = c2493Ld3.A0L;
                    String str210 = c2493Ld3.A09;
                    String str211 = c2493Ld3.A0K;
                    String str212 = c2493Ld3.A0Q;
                    boolean z111 = c2493Ld3.A0j;
                    Boolean bool6 = c2493Ld3.A06;
                    Boolean bool7 = c2493Ld3.A03;
                    Boolean bool8 = c2493Ld3.A05;
                    String str213 = c2493Ld3.A0F;
                    String str214 = c2493Ld3.A0G;
                    String str215 = c2493Ld3.A07;
                    String str216 = c2493Ld3.A0U;
                    String str217 = c2493Ld3.A0P;
                    String str218 = c2493Ld3.A0I;
                    boolean z112 = c2493Ld3.A0k;
                    boolean z113 = c2493Ld3.A0g;
                    boolean z114 = c2493Ld3.A0h;
                    int i6 = c2493Ld3.A00;
                    boolean z115 = c2493Ld3.A0e;
                    boolean z116 = c2493Ld3.A0f;
                    String str219 = c2493Ld3.A0Y;
                    String str310 = c2493Ld3.A0C;
                    String str311 = c2493Ld3.A0E;
                    AbstractC1602L6v.A1N(str38, 0, r11);
                    c2493Ld5 = new C2493Ld1(r11, bool5, bool6, bool7, bool8, str38, str39, str40, str41, str42, str43, str110, str111, str112, str113, str114, str115, str116, str117, str118, str119, str210, str211, str212, str213, str214, str215, str216, str217, str218, str219, str310, str311, i5, i6, z32, z33, z34, z35, z110, z111, z31, z112, z113, z114, z115, z116);
                }
                boolean z117 = c5338MmiA0f.A0Y;
                boolean z118 = c5338MmiA0f.A0U;
                LDY ldy14 = this.this$0;
                boolean z119 = ldy14.A0s;
                boolean z210 = this.$suppressMicPermissionPromptAtStart;
                ldy14.A0s = false;
                C6505NKe c6505NKe2 = new C6505NKe(z119, z210);
                boolean z211 = ldy14.A0o;
                boolean z212 = this.$startWithRtcAudioDeferred;
                boolean z213 = this.$autoMuteBotWhenVolumeAtMinimum;
                boolean z214 = this.$isVideoOutputEnabled;
                Function1 function4 = this.$requestPermissions;
                boolean z215 = this.$allowStartWithoutMicPermission;
                csz.A0m(function4);
                if (z212) {
                }
                C3874M1h c3874M1h2 = new C3874M1h();
                ((AbstractC4334MLf) c3874M1h2).A04 = z117;
                ((AbstractC4334MLf) c3874M1h2).A02 = z118;
                ((AbstractC4334MLf) c3874M1h2).A03 = z213;
                ((AbstractC4334MLf) c3874M1h2).A06 = z214;
                ((AbstractC4334MLf) c3874M1h2).A01 = z211;
                ((AbstractC4334MLf) c3874M1h2).A00 = z26;
                ((AbstractC4334MLf) c3874M1h2).A05 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3874M1h2.A07 = z117;
                c3874M1h2.A06 = z118;
                c3874M1h2.A09 = z212;
                c3874M1h2.A08 = true;
                c3874M1h2.A03 = z213;
                c3874M1h2.A04 = z214;
                c3874M1h2.A05 = z211;
                c3874M1h2.A00 = c6505NKe2;
                c3874M1h2.A01 = function4;
                c3874M1h2.A02 = z215;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                LDY ldy15 = this.this$0;
                boolean z216 = ldy15.A0m;
                boolean z217 = ldy15.A0j;
                boolean z218 = ldy15.A0l;
                long j7 = this.$metaAiId;
                String str312 = this.$localCallId;
                Long l2 = this.$voiceSessionEntryPointTriggerTimstamp;
                String str313 = this.$adId;
                String str314 = this.$conversationStarterPrompt;
                String str315 = this.$conversationStarterResponse;
                List list3 = this.$adProductIds;
                List list4 = this.$pillProductIds;
                String str316 = this.$fabAppSessionId;
                String str317 = this.$botName;
                boolean z36 = this.$startConnectFunnelAtEntryPointTrigger;
                Integer num2 = 0Rv.A00;
                csz.A0f(context2);
                csz.A0h(str312);
                C2445LcC c2445LcC2 = new C2445LcC();
                c2445LcC2.A01 = j7;
                c2445LcC2.A0Z = strA00;
                c2445LcC2.A02 = context2;
                c2445LcC2.A0c = viewModelScope2;
                c2445LcC2.A0X = str312;
                c2445LcC2.A03 = c3874M1h2;
                c2445LcC2.A04 = c2493Ld5;
                c2445LcC2.A0j = z216;
                c2445LcC2.A0h = z217;
                c2445LcC2.A0i = z218;
                c2445LcC2.A0P = l2;
                c2445LcC2.A0Q = str313;
                c2445LcC2.A0T = str314;
                c2445LcC2.A0U = str315;
                c2445LcC2.A0a = list3;
                c2445LcC2.A0b = list4;
                c2445LcC2.A0R = null;
                c2445LcC2.A0W = str316;
                c2445LcC2.A0n = false;
                c2445LcC2.A0S = str317;
                c2445LcC2.A0N = num2;
                c2445LcC2.A0G = null;
                c2445LcC2.A0f = false;
                c2445LcC2.A00 = 60000;
                c2445LcC2.A0g = false;
                c2445LcC2.A0I = null;
                c2445LcC2.A0F = null;
                c2445LcC2.A06 = null;
                c2445LcC2.A0A = null;
                c2445LcC2.A0J = null;
                c2445LcC2.A0B = null;
                c2445LcC2.A0M = null;
                c2445LcC2.A0L = null;
                c2445LcC2.A0K = null;
                c2445LcC2.A09 = null;
                c2445LcC2.A07 = null;
                c2445LcC2.A08 = null;
                c2445LcC2.A0C = null;
                c2445LcC2.A0D = null;
                c2445LcC2.A0E = null;
                c2445LcC2.A0Y = null;
                c2445LcC2.A0O = num2;
                c2445LcC2.A0m = false;
                c2445LcC2.A0l = false;
                c2445LcC2.A0V = null;
                c2445LcC2.A0d = false;
                c2445LcC2.A05 = null;
                c2445LcC2.A0k = false;
                c2445LcC2.A0o = false;
                c2445LcC2.A0H = null;
                c2445LcC2.A0q = false;
                c2445LcC2.A0e = false;
                c2445LcC2.A0p = z36;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.L$0 = null;
                this.label = 2;
                objFwi = ntg2.Fwi(c2445LcC2, this);
                if (objFwi == r18) {
                    return r18;
                }
                miv = (MIV) objFwi;
                if (!(miv instanceof C3875M1i)) {
                    if (miv instanceof C3876M1j) {
                        LDY.A07(this.this$0, this.$deferConnectingStatus);
                        ldy2 = this.this$0;
                        r1 = ((C3876M1j) miv).A00;
                        if (r1 != null) {
                            ldy2.A0I = ((MetaAiRsysSdkRealTimeSession) r1).A0G;
                        }
                        ldy2.A02 = r1;
                        ldy2.A0Q.invoke();
                        ldy3 = this.this$0;
                        r0 = ldy3.A02;
                        if (r0 != null) {
                            ((MetaAiRsysSdkRealTimeSession) r0).A0B.A01 = 50L;
                        }
                        c2493Ld1 = this.$newStartSessionMetadata;
                        if (c2493Ld1 != null) {
                            LDY.A06(ldy3, str2);
                        }
                        if (this.$isVideoOutputEnabled) {
                            fOAMessagingAiVoiceLoggerA00.setDeferUserPerceivedConnectionConnected(true);
                        }
                        ldy4 = this.this$0;
                        lifecycleOwner2 = this.$lifecycleOwner;
                        j2 = this.$metaAiId;
                        function2 = this.$requestPermissions;
                        z3 = this.$isVideoOutputEnabled;
                        r5 = this.$aIAgentEntryPoint;
                        str = this.$adId;
                        ju4 = null;
                        this.L$0 = null;
                        this.L$1 = null;
                        i2 = 4;
                    } else {
                        if (miv instanceof C3877M1k) {
                            3CK r12 = 1GE.A00;
                            r3 = 1vc.A00;
                            ni4 = NIE.A04(this.this$0, null, 22);
                            this.L$0 = null;
                            this.L$1 = null;
                            i = 5;
                        } else {
                            z = miv instanceof C3878M1l;
                            3CK r13 = 1GE.A00;
                            r3 = 1vc.A00;
                            ldy = this.this$0;
                            j = this.$metaAiId;
                            lifecycleOwner = this.$lifecycleOwner;
                            function1 = this.$requestPermissions;
                            z2 = this.$isVideoOutputEnabled;
                            if (z) {
                                ni4 = new AnonymousClass3(lifecycleOwner, ldy, this.$adId, null, function1, j, z2);
                                this.L$0 = null;
                                this.L$1 = null;
                                i = 6;
                            } else {
                                ni4 = new NI4(lifecycleOwner, ldy, (5Bx) null, function1, j, z2);
                                this.L$0 = null;
                                this.L$1 = null;
                                i = 7;
                            }
                        }
                        this.label = i;
                        objA00 = 1G9.A00(this, r3, ni4);
                    }
                    if (objA00 == r18) {
                        return r18;
                    }
                    return Unit.INSTANCE;
                }
                LDY.A07(this.this$0, this.$deferConnectingStatus);
                ldy5 = this.this$0;
                r4 = ((C3875M1i) miv).A00;
                if (r4 != null) {
                    ldy5.A0I = ((MetaAiRsysSdkRealTimeSession) r4).A0G;
                }
                ldy5.A02 = r4;
                ldy5.A0P.invoke();
                if (this.$isVideoOutputEnabled) {
                    fOAMessagingAiVoiceLoggerA01.setDeferUserPerceivedConnectionConnected(true);
                }
                ldy4 = this.this$0;
                lifecycleOwner2 = this.$lifecycleOwner;
                j2 = this.$metaAiId;
                function2 = this.$requestPermissions;
                z3 = this.$isVideoOutputEnabled;
                r5 = this.$aIAgentEntryPoint;
                str = this.$adId;
                ju4 = null;
                this.L$0 = null;
                this.L$1 = null;
                i2 = 3;
                this.label = i2;
                yoq = ldy4.A0c;
                do {
                    value = yoq.getValue();
                    mkw = ldy4.A08;
                    C3916M4g c3916M4g2 = C3916M4g.A00;
                    ju5 = ju4;
                } while (!yoq.AYl(value, C5338Mmi.A00(ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju5, ju4, (C5338Mmi) value, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, mkw.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0), -3162433, 2047, true, false, false, false, true, false, false, false, false, false)));
                1Gc r14 = 1G9.A03(0Rv.A01, 1Eu.A00, new NHA(Lifecycle.State.STARTED, lifecycleOwner2, r5, ldy4, function2, str, ju5, 2, j2, z3), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2));
                r2 = (5Jf) ldy4.A0L.getAndSet(r14);
                if (r2 != null) {
                    r2.AUe(ju4);
                }
                r14.start();
                objA00 = Unit.INSTANCE;
                if (objA00 == r18) {
                    return r18;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                04M.A01(objFwi);
                miv = (MIV) objFwi;
                if (!(miv instanceof C3875M1i)) {
                    if (miv instanceof C3876M1j) {
                        LDY.A07(this.this$0, this.$deferConnectingStatus);
                        ldy2 = this.this$0;
                        r1 = ((C3876M1j) miv).A00;
                        if (r1 != null) {
                            ldy2.A0I = ((MetaAiRsysSdkRealTimeSession) r1).A0G;
                        }
                        ldy2.A02 = r1;
                        ldy2.A0Q.invoke();
                        ldy3 = this.this$0;
                        r0 = ldy3.A02;
                        if (r0 != null) {
                            ((MetaAiRsysSdkRealTimeSession) r0).A0B.A01 = 50L;
                        }
                        c2493Ld1 = this.$newStartSessionMetadata;
                        if (c2493Ld1 != null) {
                            LDY.A06(ldy3, str2);
                        }
                        if (this.$isVideoOutputEnabled) {
                            fOAMessagingAiVoiceLoggerA00.setDeferUserPerceivedConnectionConnected(true);
                        }
                        ldy4 = this.this$0;
                        lifecycleOwner2 = this.$lifecycleOwner;
                        j2 = this.$metaAiId;
                        function2 = this.$requestPermissions;
                        z3 = this.$isVideoOutputEnabled;
                        r5 = this.$aIAgentEntryPoint;
                        str = this.$adId;
                        ju4 = null;
                        this.L$0 = null;
                        this.L$1 = null;
                        i2 = 4;
                    } else {
                        if (miv instanceof C3877M1k) {
                            3CK r15 = 1GE.A00;
                            r3 = 1vc.A00;
                            ni4 = NIE.A04(this.this$0, null, 22);
                            this.L$0 = null;
                            this.L$1 = null;
                            i = 5;
                        } else {
                            z = miv instanceof C3878M1l;
                            3CK r16 = 1GE.A00;
                            r3 = 1vc.A00;
                            ldy = this.this$0;
                            j = this.$metaAiId;
                            lifecycleOwner = this.$lifecycleOwner;
                            function1 = this.$requestPermissions;
                            z2 = this.$isVideoOutputEnabled;
                            if (z) {
                                ni4 = new AnonymousClass3(lifecycleOwner, ldy, this.$adId, null, function1, j, z2);
                                this.L$0 = null;
                                this.L$1 = null;
                                i = 6;
                            } else {
                                ni4 = new NI4(lifecycleOwner, ldy, (5Bx) null, function1, j, z2);
                                this.L$0 = null;
                                this.L$1 = null;
                                i = 7;
                            }
                        }
                        this.label = i;
                        objA00 = 1G9.A00(this, r3, ni4);
                    }
                    if (objA00 == r18) {
                        return r18;
                    }
                    return Unit.INSTANCE;
                }
                LDY.A07(this.this$0, this.$deferConnectingStatus);
                ldy5 = this.this$0;
                r4 = ((C3875M1i) miv).A00;
                if (r4 != null) {
                    ldy5.A0I = ((MetaAiRsysSdkRealTimeSession) r4).A0G;
                }
                ldy5.A02 = r4;
                ldy5.A0P.invoke();
                if (this.$isVideoOutputEnabled) {
                    fOAMessagingAiVoiceLoggerA01.setDeferUserPerceivedConnectionConnected(true);
                }
                ldy4 = this.this$0;
                lifecycleOwner2 = this.$lifecycleOwner;
                j2 = this.$metaAiId;
                function2 = this.$requestPermissions;
                z3 = this.$isVideoOutputEnabled;
                r5 = this.$aIAgentEntryPoint;
                str = this.$adId;
                ju4 = null;
                this.L$0 = null;
                this.L$1 = null;
                i2 = 3;
                this.label = i2;
                yoq = ldy4.A0c;
                do {
                    value = yoq.getValue();
                    mkw = ldy4.A08;
                    C3916M4g c3916M4g3 = C3916M4g.A00;
                    ju5 = ju4;
                } while (!yoq.AYl(value, C5338Mmi.A00(ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju5, ju4, (C5338Mmi) value, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, ju4, mkw.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0), -3162433, 2047, true, false, false, false, true, false, false, false, false, false)));
                1Gc r17 = 1G9.A03(0Rv.A01, 1Eu.A00, new NHA(Lifecycle.State.STARTED, lifecycleOwner2, r5, ldy4, function2, str, ju5, 2, j2, z3), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2));
                r2 = (5Jf) ldy4.A0L.getAndSet(r17);
                if (r2 != null) {
                    r2.AUe(ju4);
                }
                r17.start();
                objA00 = Unit.INSTANCE;
                if (objA00 == r18) {
                    return r18;
                }
                return Unit.INSTANCE;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                04M.A01(objFwi);
                return Unit.INSTANCE;
            default:
                throw 18k.A0i();
        }
    }
}
