package com.meta.metaai.components.voice.viewmodel;

import X.04M;
import X.18k;
import X.1Eu;
import X.1G9;
import X.1HI;
import X.1ww;
import X.5Bx;
import X.5zU;
import X.7HZ;
import X.LDY;
import X.NHA;
import X.NIC;
import X.Vuz;
import X.fum;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1", f = "MetaAiVoiceSessionViewModel.kt", l = {1761}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1 extends Vuz implements fum {
    public final /* synthetic */ 7HZ $aIAgentEntryPoint;
    public final /* synthetic */ String $adId;
    public final /* synthetic */ boolean $isVideoOutputEnabled;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ long $metaAiId;
    public final /* synthetic */ Function1 $requestPermissions;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ LDY this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1(LifecycleOwner lifecycleOwner, 7HZ r3, LDY ldy, String str, 5Bx r6, Function1 function1, long j, boolean z) {
        super(2, r6);
        this.this$0 = ldy;
        this.$lifecycleOwner = lifecycleOwner;
        this.$metaAiId = j;
        this.$requestPermissions = function1;
        this.$isVideoOutputEnabled = z;
        this.$aIAgentEntryPoint = r3;
        this.$adId = str;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        LDY ldy = this.this$0;
        LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
        long j = this.$metaAiId;
        MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1 metaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1 = new MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1(lifecycleOwner, this.$aIAgentEntryPoint, ldy, this.$adId, r12, this.$requestPermissions, j, this.$isVideoOutputEnabled);
        metaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1.L$0 = obj;
        return metaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        5zU r1 = (5zU) this.L$0;
        1HI r3 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            LDY ldy = this.this$0;
            long j = LDY.A0w;
            1ww r7 = ldy.A02;
            if (r7 != null) {
                long j2 = this.$metaAiId;
                1G9.A06(1Eu.A00, new NHA(r7, this.$lifecycleOwner, this.$aIAgentEntryPoint, ldy, this.$requestPermissions, this.$adId, null, 1, j2, this.$isVideoOutputEnabled), r1);
                Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
                Lifecycle.State state = Lifecycle.State.STARTED;
                NIC nic = new NIC(r7, this.this$0, (5Bx) null, 49);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, nic, this) == r3) {
                    return r3;
                }
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }
}
