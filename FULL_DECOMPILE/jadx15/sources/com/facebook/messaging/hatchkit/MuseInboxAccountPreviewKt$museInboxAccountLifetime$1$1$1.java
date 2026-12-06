package com.facebook.messaging.hatchkit;

import X.04M;
import X.18k;
import X.5Bx;
import X.7Br;
import X.Dhh;
import X.Fuf;
import X.Vuz;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.hatchkit.MuseInboxAccountPreviewKt$museInboxAccountLifetime$1$1$1", f = "MuseInboxAccountPreview.kt", l = {}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MuseInboxAccountPreviewKt$museInboxAccountLifetime$1$1$1 extends Vuz implements Function3 {
    public final /* synthetic */ long $owner;
    public final /* synthetic */ Fuf $session;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MuseInboxAccountPreviewKt$museInboxAccountLifetime$1$1$1(Fuf fuf, 5Bx r3, long j) {
        super(3, r3);
        this.$owner = j;
        this.$session = fuf;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        long j = this.$owner;
        return new MuseInboxAccountPreviewKt$museInboxAccountLifetime$1$1$1(this.$session, (5Bx) obj3, j).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        return Dhh.A0s(7Br.A0w(this.$owner), this.$session.isClosed());
    }
}
