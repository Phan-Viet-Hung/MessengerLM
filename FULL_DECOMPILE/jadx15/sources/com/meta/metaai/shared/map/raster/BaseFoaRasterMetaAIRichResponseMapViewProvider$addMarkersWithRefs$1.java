package com.meta.metaai.shared.map.raster;

import X.18k;
import X.5Bx;
import X.AbstractC4687MZq;
import X.C4331MLc;
import X.Vuz;
import X.fqa;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$addMarkersWithRefs$1", f = "BaseFoaRasterMetaAIRichResponseMapViewProvider.kt", l = {335, 348}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class BaseFoaRasterMetaAIRichResponseMapViewProvider$addMarkersWithRefs$1 extends Vuz implements fum {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ fqa $mapDelegate;
    public final /* synthetic */ List $places;
    public final /* synthetic */ C4331MLc $state;
    public final /* synthetic */ boolean $useImageMarkers;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ AbstractC4687MZq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFoaRasterMetaAIRichResponseMapViewProvider$addMarkersWithRefs$1(Context context, fqa fqaVar, C4331MLc c4331MLc, AbstractC4687MZq abstractC4687MZq, List list, 5Bx r7, boolean z) {
        super(2, r7);
        this.$places = list;
        this.$useImageMarkers = z;
        this.this$0 = abstractC4687MZq;
        this.$context = context;
        this.$state = c4331MLc;
        this.$mapDelegate = fqaVar;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        List list = this.$places;
        boolean z = this.$useImageMarkers;
        AbstractC4687MZq abstractC4687MZq = this.this$0;
        return new BaseFoaRasterMetaAIRichResponseMapViewProvider$addMarkersWithRefs$1(this.$context, this.$mapDelegate, this.$state, abstractC4687MZq, list, r10, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005e -> B:21:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$addMarkersWithRefs$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
