package com.meta.metaai.shared.map.raster;

import X.18k;
import X.5Bx;
import X.AbstractC4687MZq;
import X.C4331MLc;
import X.Vuz;
import X.fum;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$updateSelectedMarker$1", f = "BaseFoaRasterMetaAIRichResponseMapViewProvider.kt", l = {241, 248, 267}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class BaseFoaRasterMetaAIRichResponseMapViewProvider$updateSelectedMarker$1 extends Vuz implements fum {
    public final /* synthetic */ List $indicesToUpdate;
    public final /* synthetic */ Map $placeIdToImageUrl;
    public final /* synthetic */ List $places;
    public final /* synthetic */ Integer $selectedIndex;
    public final /* synthetic */ C4331MLc $state;
    public final /* synthetic */ boolean $useImageMarkers;
    public final /* synthetic */ View $view;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ AbstractC4687MZq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFoaRasterMetaAIRichResponseMapViewProvider$updateSelectedMarker$1(View view, C4331MLc c4331MLc, AbstractC4687MZq abstractC4687MZq, Integer num, List list, List list2, Map map, 5Bx r9, boolean z) {
        super(2, r9);
        this.$indicesToUpdate = list;
        this.$places = list2;
        this.$selectedIndex = num;
        this.$useImageMarkers = z;
        this.$view = view;
        this.this$0 = abstractC4687MZq;
        this.$placeIdToImageUrl = map;
        this.$state = c4331MLc;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        List list = this.$indicesToUpdate;
        List list2 = this.$places;
        Integer num = this.$selectedIndex;
        boolean z = this.$useImageMarkers;
        return new BaseFoaRasterMetaAIRichResponseMapViewProvider$updateSelectedMarker$1(this.$view, this.$state, this.this$0, num, list, list2, this.$placeIdToImageUrl, r12, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:25:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x011c A[PHI: r0 r1 r2 r3 r4 r5 r6 r7 r8 r9 r14
      0x011c: PHI (r0v1 java.util.List) = (r0v2 java.util.List), (r0v3 java.util.List) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r1v2 java.lang.Number) = (r1v3 java.lang.Number), (r1v4 java.lang.Number) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r2v1 android.view.View) = (r2v2 android.view.View), (r2v3 android.view.View) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r3v1 X.MZq) = (r3v2 X.MZq), (r3v3 X.MZq) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r4v1 java.util.Map) = (r4v2 java.util.Map), (r4v3 java.util.Map) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r5v1 X.MLc) = (r5v2 X.MLc), (r5v3 X.MLc) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r6v1 int) = (r6v5 int), (r6v6 int) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r7v0 int) = (r7v1 int), (r7v2 int) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r8v1 java.util.Iterator) = (r8v2 java.util.Iterator), (r8v3 java.util.Iterator) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r9v1 boolean) = (r9v2 boolean), (r9v3 boolean) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r14v1 android.graphics.Bitmap) = (r14v3 android.graphics.Bitmap), (r14v5 android.graphics.Bitmap) binds: [B:35:0x011a, B:29:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0174  */
    /* JADX WARN: Code duplicated, block: B:47:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:10:0x003a->B:49:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x011a -> B:10:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0158 -> B:10:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:36:0x011c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$updateSelectedMarker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
