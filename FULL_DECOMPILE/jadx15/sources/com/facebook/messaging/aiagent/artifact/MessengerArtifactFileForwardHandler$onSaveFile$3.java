package com.facebook.messaging.aiagent.artifact;

import X.001;
import X.04M;
import X.0KP;
import X.18k;
import X.1G9;
import X.1HI;
import X.1X3;
import X.4sK;
import X.5Bx;
import X.6wr;
import X.N6I;
import X.NHW;
import X.Vuz;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.aiagent.artifact.MessengerArtifactFileForwardHandler$onSaveFile$3", f = "MessengerArtifactFileForwardHandler.kt", l = {186}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MessengerArtifactFileForwardHandler$onSaveFile$3 extends Vuz implements 1X3 {
    public final /* synthetic */ N6I $content;
    public int I$0;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ 6wr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerArtifactFileForwardHandler$onSaveFile$3(6wr r2, N6I n6i, 5Bx r4) {
        super(4, r4);
        this.this$0 = r2;
        this.$content = n6i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MessengerArtifactFileForwardHandler$onSaveFile$3 messengerArtifactFileForwardHandler$onSaveFile$3 = new MessengerArtifactFileForwardHandler$onSaveFile$3(this.this$0, this.$content, (5Bx) obj4);
        messengerArtifactFileForwardHandler$onSaveFile$3.L$0 = obj;
        messengerArtifactFileForwardHandler$onSaveFile$3.L$1 = obj2;
        messengerArtifactFileForwardHandler$onSaveFile$3.L$2 = obj3;
        return messengerArtifactFileForwardHandler$onSaveFile$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean z;
        Object obj2 = this.L$0;
        Object obj3 = this.L$1;
        Object obj4 = this.L$2;
        1HI r6 = 1HI.A02;
        int i2 = this.label;
        if (i2 == 0) {
            04M.A01(obj);
            boolean zA1V = 001.A1V(this.this$0.A0G.invoke(obj2, obj3, obj4));
            if (zA1V) {
                6wr r3 = this.this$0;
                String str = this.$content.A05;
                synchronized (r3.A03) {
                    if (r3.A0I) {
                        0KP r0 = (0KP) r3.A04.put(str, obj2);
                        if (r0 != null) {
                            r0.delete();
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                i = z ? 1 : 0;
            }
            6wr r4 = this.this$0;
            4sK r2 = r4.A08;
            NHW nhw = new NHW(r4, null, 1, zA1V);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.Z$0 = zA1V;
            this.I$0 = i;
            this.label = 1;
            if (1G9.A00(this, r2, nhw) == r6) {
                return r6;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            i = this.I$0;
            04M.A01(obj);
        }
        return Boolean.valueOf(i != 0);
    }
}
