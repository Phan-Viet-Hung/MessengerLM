package com.meta.metaai.shared.map.raster;

import X.18k;
import X.5Bx;
import X.C4331MLc;
import X.Vuz;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1", f = "BaseFoaRasterMetaAIRichResponseMapViewProvider.kt", l = {386, 393, 398}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1 extends Vuz implements fum {
    public final /* synthetic */ int $borderColor;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $markerCount;
    public final /* synthetic */ Map $placeIdToImageUrl;
    public final /* synthetic */ List $places;
    public final /* synthetic */ Integer $selectedIndex;
    public final /* synthetic */ C4331MLc $state;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1(Context context, C4331MLc c4331MLc, Integer num, List list, Map map, 5Bx r7, int i, int i2) {
        super(2, r7);
        this.$places = list;
        this.$markerCount = i;
        this.$selectedIndex = num;
        this.$context = context;
        this.$borderColor = i2;
        this.$placeIdToImageUrl = map;
        this.$state = c4331MLc;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        List list = this.$places;
        int i = this.$markerCount;
        Integer num = this.$selectedIndex;
        Context context = this.$context;
        int i2 = this.$borderColor;
        return new BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1(context, this.$state, num, list, this.$placeIdToImageUrl, r11, i, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097 A[LOOP:0: B:8:0x0030->B:27:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x010c A[PHI: r0 r1 r2 r3 r4 r5 r6 r7 r8 r14 r15
      0x010c: PHI (r0v2 android.content.Context) = (r0v3 android.content.Context), (r0v4 android.content.Context) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r1v2 int) = (r1v6 int), (r1v7 int) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r2v1 java.lang.Number) = (r2v2 java.lang.Number), (r2v3 java.lang.Number) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r3v1 java.util.Map) = (r3v2 java.util.Map), (r3v3 java.util.Map) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r4v1 X.MLc) = (r4v2 X.MLc), (r4v3 X.MLc) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r5v1 java.util.Iterator) = (r5v2 java.util.Iterator), (r5v3 java.util.Iterator) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r6v1 int) = (r6v2 int), (r6v3 int) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r7v1 int) = (r7v2 int), (r7v3 int) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r8v1 int) = (r8v2 int), (r8v3 int) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r14v0 int) = (r14v1 int), (r14v2 int) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r15v1 android.graphics.Bitmap) = (r15v3 android.graphics.Bitmap), (r15v5 android.graphics.Bitmap) binds: [B:35:0x010a, B:30:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x014d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x004a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x014b -> B:8:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
