package com.meta.metaai.coreux.richresponse.inlineentity;

import X.18k;
import X.5Bx;
import X.Vuz;
import X.fum;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3", f = "RichResponseInlineEntityManagerImpl.kt", l = {436, 438, 459}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class RichResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3 extends Vuz implements fum {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ fum $onPartialResult;
    public final /* synthetic */ List $pendingLatex;
    public final /* synthetic */ String $plainText;
    public final /* synthetic */ SpannedString $preparedText;
    public final /* synthetic */ SpannableStringBuilder $richText;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ RichResponseInlineEntityManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RichResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3(Context context, SpannableStringBuilder spannableStringBuilder, SpannedString spannedString, RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl, String str, List list, 5Bx r8, fum fumVar) {
        super(2, r8);
        this.$pendingLatex = list;
        this.$onPartialResult = fumVar;
        this.$preparedText = spannedString;
        this.$plainText = str;
        this.this$0 = richResponseInlineEntityManagerImpl;
        this.$context = context;
        this.$richText = spannableStringBuilder;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        List list = this.$pendingLatex;
        fum fumVar = this.$onPartialResult;
        SpannedString spannedString = this.$preparedText;
        String str = this.$plainText;
        RichResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3 richResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3 = new RichResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3(this.$context, this.$richText, spannedString, this.this$0, str, list, r11, fumVar);
        richResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3.L$0 = obj;
        return richResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8 A[LOOP:0: B:16:0x0084->B:29:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00dc -> B:10:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x010b -> B:10:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl$applyInlineEntitiesAsync$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
