package com.facebook.presence.status.creation.mentions;

import X.18k;
import X.5Bx;
import X.Vuz;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.status.creation.mentions.StatusMentionMessageSender$sendMentionMessagesForStatus$1", f = "StatusMentionMessageSender.kt", l = {81, 89, 91}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusMentionMessageSender$sendMentionMessagesForStatus$1 extends Vuz implements fum {
    public final /* synthetic */ NotesAudienceControlType $audienceControlType;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List $statusElements;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ StatusMentionMessageSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusMentionMessageSender$sendMentionMessagesForStatus$1(Context context, NotesAudienceControlType notesAudienceControlType, StatusMentionMessageSender statusMentionMessageSender, List list, 5Bx r6) {
        super(2, r6);
        this.this$0 = statusMentionMessageSender;
        this.$statusElements = list;
        this.$context = context;
        this.$audienceControlType = notesAudienceControlType;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        return new StatusMentionMessageSender$sendMentionMessagesForStatus$1(this.$context, this.$audienceControlType, this.this$0, this.$statusElements, r8);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007b -> B:8:0x001a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d7 -> B:8:0x001a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x0009
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.status.creation.mentions.StatusMentionMessageSender$sendMentionMessagesForStatus$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
