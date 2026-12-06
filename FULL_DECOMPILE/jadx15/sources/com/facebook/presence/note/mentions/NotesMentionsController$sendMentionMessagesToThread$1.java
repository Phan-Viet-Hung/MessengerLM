package com.facebook.presence.note.mentions;

import X.18k;
import X.5Bx;
import X.Vuz;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.note.mentions.NotesMentionsController$sendMentionMessagesToThread$1", f = "NotesMentionsController.kt", l = {182, 191}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class NotesMentionsController$sendMentionMessagesToThread$1 extends Vuz implements fum {
    public final /* synthetic */ NotesAudienceControlType $audienceControlType;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ long $expirationDurationMs;
    public final /* synthetic */ List $mentions;
    public final /* synthetic */ String $noteText;
    public final /* synthetic */ NoteTypeEnum $noteType;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ NotesMentionsController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesMentionsController$sendMentionMessagesToThread$1(Context context, NoteTypeEnum noteTypeEnum, NotesMentionsController notesMentionsController, NotesAudienceControlType notesAudienceControlType, String str, List list, 5Bx r8, long j) {
        super(2, r8);
        this.this$0 = notesMentionsController;
        this.$context = context;
        this.$mentions = list;
        this.$audienceControlType = notesAudienceControlType;
        this.$expirationDurationMs = j;
        this.$noteType = noteTypeEnum;
        this.$noteText = str;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        NotesMentionsController notesMentionsController = this.this$0;
        Context context = this.$context;
        List list = this.$mentions;
        return new NotesMentionsController$sendMentionMessagesToThread$1(context, this.$noteType, notesMentionsController, this.$audienceControlType, this.$noteText, list, r12, this.$expirationDurationMs);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:14:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x00c7 -> B:7:0x0017). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.note.mentions.NotesMentionsController$sendMentionMessagesToThread$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
