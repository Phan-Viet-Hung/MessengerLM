package com.facebook.messaging.msys.thread.xma.statusreply.ctahandler;

import X.04M;
import X.18k;
import X.19I;
import X.1F0;
import X.1G5;
import X.1HI;
import X.5Bx;
import X.7Br;
import X.Ay6;
import X.C5326MmW;
import X.C6439NGh;
import X.FbM;
import X.HqM;
import X.JLS;
import X.Vuz;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.repository.NotesRepository;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.msys.thread.xma.statusreply.ctahandler.StatusReplyClickHandler$onClick$1$resolution$3", f = "StatusReplyClickHandler.kt", l = {133}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusReplyClickHandler$onClick$1$resolution$3 extends Vuz implements Function1 {
    public final /* synthetic */ Context $c;
    public final /* synthetic */ 1G5 $fetchStartMs;
    public final /* synthetic */ long $noteId;
    public final /* synthetic */ NotesRepository $notesRepository;
    public int label;
    public final /* synthetic */ Ay6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusReplyClickHandler$onClick$1$resolution$3(Context context, Ay6 ay6, NotesRepository notesRepository, 5Bx r5, 1G5 r6, long j) {
        super(1, r5);
        this.$fetchStartMs = r6;
        this.this$0 = ay6;
        this.$c = context;
        this.$notesRepository = notesRepository;
        this.$noteId = j;
    }

    public final 5Bx create(5Bx r9) {
        1G5 r5 = this.$fetchStartMs;
        return new StatusReplyClickHandler$onClick$1$resolution$3(this.$c, this.this$0, this.$notesRepository, r9, r5, this.$noteId);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((5Bx) obj).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object objA00 = obj;
        1HI r3 = 1HI.A02;
        int i = this.label;
        try {
            if (i == 0) {
                04M.A01(objA00);
                this.$fetchStartMs.element = 7Br.A0w(C5326MmW.A00((C5326MmW) 19I.A0F(this.this$0.A04)).currentMonotonicTimestamp());
                Ay6 ay6 = this.this$0;
                Context context = this.$c;
                HqM hqMA01 = HqM.A01(context, ay6, 29);
                C6439NGh c6439NGh = new C6439NGh(context, this.$notesRepository, null, 0, this.$noteId);
                this.label = 1;
                objA00 = 1F0.A00(this, new FbM((5Bx) null, hqMA01, c6439NGh, 600L));
                if (objA00 == r3) {
                    return r3;
                }
            } else {
                if (i != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            Note note = (Note) objA00;
            Ay6 ay7 = this.this$0;
            ay7.A01 = false;
            JLS jls = ay7.A00;
            if (jls != null) {
                jls.A00.cancel();
            }
            this.this$0.A00 = null;
            return note;
        } catch (Throwable th) {
            Ay6 ay8 = this.this$0;
            ay8.A01 = false;
            JLS jls2 = ay8.A00;
            if (jls2 != null) {
                jls2.A00.cancel();
            }
            this.this$0.A00 = null;
            throw th;
        }
    }
}
