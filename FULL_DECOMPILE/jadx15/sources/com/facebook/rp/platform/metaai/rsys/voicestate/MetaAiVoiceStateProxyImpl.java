package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.0SF;
import X.37n;
import X.4HU;
import X.4de;
import X.6Dd;
import X.7Bq;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.C2384Lb7;
import X.C2385Lb8;
import X.C3881M1o;
import X.Dhh;
import X.Fuj;
import X.Fuk;
import X.QJb;
import X.Yoq;
import X.csz;
import com.facebook.rsys.metaaivoicestate.gen.DeepDiveState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiConnectState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiSessionInfo;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiToolCallCancel;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiToolCallRequest;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceCommand;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.metaaivoicestate.gen.RealtimeaiInternalDebugContent;
import com.facebook.rsys.metaaivoicestate.gen.S2sConnectionState;
import com.facebook.rsys.metaaivoicestate.gen.StandardizedResponseItem;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.facebook.rsys.metaaivoicestate.gen.UgcBotChangeResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiVoiceStateProxyImpl extends MetaAiVoiceStateProxy {
    public 37n A00;
    public String A01;
    public Fuj A02;
    public Fuj A03;
    public Fuj A04;
    public Fuj A05;
    public Yoq A06;
    public Yoq A07;
    public Yoq A08;
    public Yoq A09;
    public Yoq A0A;
    public Yoq A0B;
    public Yoq A0C;
    public Yoq A0D;
    public 4HU A0E;
    public 4HU A0F;
    public 4HU A0G;
    public 4HU A0H;
    public Fuk A0I;
    public Fuk A0J;
    public Fuk A0K;
    public Fuk A0L;
    public Fuk A0M;
    public Fuk A0N;
    public Fuk A0O;

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onConnected(MetaAiConnectState metaAiConnectState) {
        csz.A0n(metaAiConnectState);
        this.A09.Fpa(metaAiConnectState);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onCosmosSessionCreated() {
        4de.A00.A02("MetaAiVoiceStateProxyImpl", "Cosmos session created");
        this.A02.G16(Unit.INSTANCE);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onDeepDiveState(DeepDiveState deepDiveState) {
        csz.A0n(deepDiveState);
        4de.A00.A02("MetaAiVoiceStateProxyImpl", 0SF.A0A(deepDiveState.discussedSubjects.size(), deepDiveState.snapshots.size(), "Received Deep Dive state: discussedSubjects=", ", snapshots="));
        Dhh.A1I(this.A06, deepDiveState);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onInternalDebug(RealtimeaiInternalDebugContent realtimeaiInternalDebugContent) {
        Object value;
        csz.A0n(realtimeaiInternalDebugContent);
        Yoq yoq = this.A07;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, QJb.A1E(realtimeaiInternalDebugContent, (Collection) value)));
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onSessionInfo(MetaAiSessionInfo metaAiSessionInfo) {
        csz.A0n(metaAiSessionInfo);
        4de.A00.A02("MetaAiVoiceStateProxyImpl", 0SF.A0y("Received session info: threadId=", metaAiSessionInfo.threadId, ", errorMsg=", metaAiSessionInfo.errorMsg));
        Dhh.A1I(this.A08, metaAiSessionInfo);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onToolCallCancel(MetaAiToolCallCancel metaAiToolCallCancel) {
        csz.A0n(metaAiToolCallCancel);
        4de r4 = 4de.A00;
        r4.A03("MetaAiVoiceStateProxyImpl", 0SF.A0b("Received tool call cancel: toolCallId=", metaAiToolCallCancel.toolCallId), (Throwable) null);
        if (this.A04.G16(metaAiToolCallCancel)) {
            return;
        }
        r4.A05("MetaAiVoiceStateProxyImpl", 0SF.A0b("Dropped tool call cancel, collector too far behind: toolCallId=", metaAiToolCallCancel.toolCallId), (Throwable) null);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onToolCallRequest(MetaAiToolCallRequest metaAiToolCallRequest) {
        csz.A0n(metaAiToolCallRequest);
        4de r6 = 4de.A00;
        r6.A03("MetaAiVoiceStateProxyImpl", 0SF.A0y("Received tool call request: toolCallId=", metaAiToolCallRequest.toolCallId, ", toolName=", metaAiToolCallRequest.toolName), (Throwable) null);
        if (this.A05.G16(metaAiToolCallRequest)) {
            return;
        }
        r6.A05("MetaAiVoiceStateProxyImpl", 0SF.A0y("Dropped tool call request, collector too far behind: toolCallId=", metaAiToolCallRequest.toolCallId, ", toolName=", metaAiToolCallRequest.toolName), (Throwable) null);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onUgcBotChangeResult(UgcBotChangeResult ugcBotChangeResult) {
        csz.A0n(ugcBotChangeResult);
        this.A0C.Fpa(ugcBotChangeResult);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onUpdate(MetaAiVoiceState metaAiVoiceState) {
        Object objPrevious;
        Object next;
        String str;
        String str2;
        Object value;
        C2385Lb8 c2385Lb8;
        String str3;
        Object value2;
        C2384Lb7 c2384Lb7;
        csz.A0n(metaAiVoiceState);
        S2sConnectionState s2sConnectionState = metaAiVoiceState.s2sConnectionState;
        if (s2sConnectionState != null) {
            4de.A00.A02("MetaAiVoiceStateProxyImpl", 0SF.A0A(s2sConnectionState.state, s2sConnectionState.reason, "Received FAVO S2S connection state: state=", 7Bq.A00(153)));
            this.A03.G16(s2sConnectionState);
        }
        ArrayList arrayList = metaAiVoiceState.standardizedResponse;
        csz.A0Z(arrayList);
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            } else {
                objPrevious = listIterator.previous();
            }
        } while (((StandardizedResponseItem) objPrevious).type != 4);
        StandardizedResponseItem standardizedResponseItem = (StandardizedResponseItem) objPrevious;
        if (standardizedResponseItem != null && (str3 = standardizedResponseItem.payload) != null && str3.length() > 0) {
            Yoq yoq = this.A0B;
            do {
                value2 = yoq.getValue();
                C2384Lb7 c2384Lb8 = (C2384Lb7) value2;
                long j = c2384Lb8 != null ? c2384Lb8.A00 : 0L;
                c2384Lb7 = new C2384Lb7();
                c2384Lb7.A01 = str3;
                c2384Lb7.A00 = j + 1;
            } while (!AbstractC1600L6t.A1a(value2, c2384Lb7, yoq));
        }
        TurnMetaData turnMetaData = metaAiVoiceState.turnMetaData;
        if (turnMetaData != null && (str2 = turnMetaData.turnUuid) != null && str2.length() > 0 && !str2.equals(this.A01)) {
            this.A01 = str2;
            Yoq yoq2 = this.A0D;
            do {
                value = yoq2.getValue();
                c2385Lb8 = (C2385Lb8) value;
                if (c2385Lb8 == null || !str2.equals(c2385Lb8.A01)) {
                    c2385Lb8 = null;
                }
            } while (!yoq2.AYl(value, c2385Lb8));
        }
        ArrayList arrayList2 = metaAiVoiceState.standardizedResponse;
        csz.A0Z(arrayList2);
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((StandardizedResponseItem) next).type != 1);
        StandardizedResponseItem standardizedResponseItem2 = (StandardizedResponseItem) next;
        if (standardizedResponseItem2 != null && (str = standardizedResponseItem2.payload) != null && str.length() > 0) {
            Yoq yoq3 = this.A0D;
            String str4 = this.A01;
            C2385Lb8 c2385Lb9 = new C2385Lb8();
            c2385Lb9.A00 = str;
            c2385Lb9.A01 = str4;
            AbstractC1602L6v.A1P(yoq3, c2385Lb9);
        }
        Function1 function1 = ((6Dd) this.A00).A00;
        int i = metaAiVoiceState.state;
        C3881M1o c3881M1o = new C3881M1o();
        c3881M1o.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c3881M1o);
        Dhh.A1I(this.A0A, metaAiVoiceState);
    }

    @Override // com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy
    public void onVoiceCommand(MetaAiVoiceCommand metaAiVoiceCommand) {
        csz.A0n(metaAiVoiceCommand);
        4de.A00.A02("MetaAiVoiceStateProxyImpl", 0SF.A0G(metaAiVoiceCommand.commandType, "Received voice command: commandId=", metaAiVoiceCommand.commandId, ", commandType="));
    }
}
