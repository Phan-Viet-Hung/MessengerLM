package com.facebook.presence.status.creation.composer.viewmodel;

import X.18k;
import X.5Bx;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel$addPrefilledPhotos$2", f = "StatusComposerViewModel.kt", l = {2406}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusComposerViewModel$addPrefilledPhotos$2 extends Vuz implements fum {
    public final /* synthetic */ List $photos;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public final /* synthetic */ StatusComposerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusComposerViewModel$addPrefilledPhotos$2(StatusComposerViewModel statusComposerViewModel, List list, 5Bx r4) {
        super(2, r4);
        this.$photos = list;
        this.this$0 = statusComposerViewModel;
    }

    public final 5Bx create(Object obj, 5Bx r5) {
        return new StatusComposerViewModel$addPrefilledPhotos$2(this.this$0, this.$photos, r5);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0061 -> B:6:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel$addPrefilledPhotos$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
