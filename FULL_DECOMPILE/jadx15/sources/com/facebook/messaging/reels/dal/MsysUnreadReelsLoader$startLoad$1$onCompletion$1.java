package com.facebook.messaging.reels.dal;

import X.18k;
import X.5Bx;
import X.J6q;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.reels.dal.MsysUnreadReelsLoader$startLoad$1$onCompletion$1", f = "MsysUnreadReelsLoader.kt", l = {181}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MsysUnreadReelsLoader$startLoad$1$onCompletion$1 extends Vuz implements fum {
    public final /* synthetic */ boolean $isPogViewed;
    public final /* synthetic */ boolean $isUnreadReelsSettingDisabled;
    public final /* synthetic */ J6q $unreadReelsResult;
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
    public final /* synthetic */ MsysUnreadReelsLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysUnreadReelsLoader$startLoad$1$onCompletion$1(J6q j6q, MsysUnreadReelsLoader msysUnreadReelsLoader, 5Bx r4, boolean z, boolean z2) {
        super(2, r4);
        this.this$0 = msysUnreadReelsLoader;
        this.$unreadReelsResult = j6q;
        this.$isUnreadReelsSettingDisabled = z;
        this.$isPogViewed = z2;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        return new MsysUnreadReelsLoader$startLoad$1$onCompletion$1(this.$unreadReelsResult, this.this$0, r8, this.$isUnreadReelsSettingDisabled, this.$isPogViewed);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004a -> B:6:0x001c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            X.1HI r5 = X.1HI.A02
            int r0 = r8.label
            r3 = 1
            if (r0 == 0) goto L4d
            if (r0 != r3) goto Lc3
            java.lang.Object r7 = r8.L$6
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r4 = r8.L$4
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r6 = r8.L$2
            X.J6q r6 = (X.J6q) r6
            java.lang.Object r2 = r8.L$1
            com.facebook.messaging.reels.dal.MsysUnreadReelsLoader r2 = (com.facebook.messaging.reels.dal.MsysUnreadReelsLoader) r2
            X.04M.A01(r9)
        L1c:
            if (r9 == 0) goto L21
            r4.add(r9)
        L21:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r7.next()
            int r1 = X.001.A00(r0)
            r0 = 0
            r8.L$0 = r0
            r8.L$1 = r2
            r8.L$2 = r6
            r8.L$3 = r0
            r8.L$4 = r4
            r8.L$5 = r0
            r8.L$6 = r7
            r8.L$7 = r0
            r8.L$8 = r0
            r8.I$0 = r1
            r8.label = r3
            java.lang.Object r9 = r2.A00(r6, r8, r1)
            if (r9 != r5) goto L1c
            return r5
        L4d:
            X.04M.A01(r9)
            com.facebook.messaging.reels.dal.MsysUnreadReelsLoader r0 = r8.this$0
            X.19I r0 = r0.A03
            X.5yS r2 = X.19I.A09(r0)
            r0 = 72622064409904222(0x10201620002045e, double:8.20497376017093E-304)
            int r1 = X.18k.A09(r2, r0)
            X.J6q r0 = r8.$unreadReelsResult
            int r0 = X.18k.A04(r0)
            int r0 = java.lang.Math.min(r1, r0)
            X.1L5 r0 = X.1Zw.A0G(r0)
            com.facebook.messaging.reels.dal.MsysUnreadReelsLoader r2 = r8.this$0
            X.J6q r6 = r8.$unreadReelsResult
            java.util.ArrayList r4 = X.001.A0z()
            java.util.Iterator r7 = r0.iterator()
            goto L21
        L7c:
            java.util.List r4 = (java.util.List) r4
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Laa
            com.facebook.messaging.reels.dal.MsysUnreadReelsLoader r0 = r8.this$0
            X.19I r0 = r0.A03
            java.lang.Object r0 = X.19I.A0F(r0)
            X.246 r0 = (X.246) r0
            boolean r0 = r0.A00()
            if (r0 == 0) goto Laa
            com.facebook.messaging.reels.dal.MsysUnreadReelsLoader r0 = r8.this$0
            X.3jn r3 = r0.A05
            if (r3 == 0) goto Laa
            boolean r0 = r8.$isUnreadReelsSettingDisabled
            if (r0 == 0) goto Lbe
            X.QJa r2 = X.QJa.A00
        La0:
            boolean r1 = r8.$isPogViewed
            com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel r0 = new com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel
            r0.<init>(r2, r1)
            r3.A00(r0)
        Laa:
            com.facebook.messaging.reels.dal.MsysUnreadReelsLoader r0 = r8.this$0
            com.facebook.auth.usersession.FbUserSession r2 = r0.A00
            java.lang.Integer r1 = X.0Rv.A0C
            int r0 = r4.size()
            java.lang.Integer r0 = X.7Br.A0v(r0)
            X.Jb5.A00(r2, r1, r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        Lbe:
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.copyOf(r4)
            goto La0
        Lc3:
            java.lang.IllegalStateException r0 = X.18k.A0i()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.messaging.reels.dal.MsysUnreadReelsLoader$startLoad$1$onCompletion$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
