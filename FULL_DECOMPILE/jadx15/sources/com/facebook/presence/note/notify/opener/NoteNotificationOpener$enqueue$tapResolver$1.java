package com.facebook.presence.note.notify.opener;

import X.001;
import X.04M;
import X.18k;
import X.19I;
import X.1F0;
import X.1G5;
import X.1HI;
import X.5Bx;
import X.7Br;
import X.C5326MmW;
import X.C6439NGh;
import X.FbM;
import X.Hqg;
import X.Vuz;
import X.fum;
import android.content.Context;
import android.view.ViewGroup;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.note.notify.opener.NoteNotificationOpener$enqueue$tapResolver$1", f = "NoteNotificationOpener.kt", l = {166}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class NoteNotificationOpener$enqueue$tapResolver$1 extends Vuz implements fum {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ 1G5 $fetchStartMs;
    public final /* synthetic */ ViewGroup $uiControllerContentView;
    public /* synthetic */ long J$0;
    public int label;
    public final /* synthetic */ NoteNotificationOpener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteNotificationOpener$enqueue$tapResolver$1(Context context, ViewGroup viewGroup, NoteNotificationOpener noteNotificationOpener, 5Bx r5, 1G5 r6) {
        super(2, r5);
        this.$fetchStartMs = r6;
        this.this$0 = noteNotificationOpener;
        this.$context = context;
        this.$uiControllerContentView = viewGroup;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        1G5 r7 = this.$fetchStartMs;
        NoteNotificationOpener$enqueue$tapResolver$1 noteNotificationOpener$enqueue$tapResolver$1 = new NoteNotificationOpener$enqueue$tapResolver$1(this.$context, this.$uiControllerContentView, this.this$0, r10, r7);
        noteNotificationOpener$enqueue$tapResolver$1.J$0 = 001.A04(obj);
        return noteNotificationOpener$enqueue$tapResolver$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create(Long.valueOf(001.A04(obj)), (5Bx) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        long j = this.J$0;
        1HI r1 = 1HI.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            return obj;
        }
        04M.A01(obj);
        this.$fetchStartMs.element = 7Br.A0w(C5326MmW.A00((C5326MmW) 19I.A0F(this.this$0.A09)).currentMonotonicTimestamp());
        NoteNotificationOpener noteNotificationOpener = this.this$0;
        Context context = this.$context;
        Hqg hqgA00 = Hqg.A00(context, noteNotificationOpener, this.$uiControllerContentView, 36);
        C6439NGh c6439NGh = new C6439NGh(context, noteNotificationOpener, null, 1, j);
        this.J$0 = j;
        this.label = 1;
        Object objA00 = 1F0.A00(this, new FbM((5Bx) null, hqgA00, c6439NGh, 600L));
        return objA00 == r1 ? r1 : objA00;
    }
}
