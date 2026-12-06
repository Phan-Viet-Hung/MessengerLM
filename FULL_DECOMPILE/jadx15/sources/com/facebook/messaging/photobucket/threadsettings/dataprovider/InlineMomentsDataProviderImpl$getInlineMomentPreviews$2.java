package com.facebook.messaging.photobucket.threadsettings.dataprovider;

import X.02y;
import X.04J;
import X.04K;
import X.04M;
import X.0Rv;
import X.0S4;
import X.0SF;
import X.18k;
import X.19I;
import X.1Eu;
import X.1G9;
import X.1HI;
import X.1KD;
import X.3Bc;
import X.5Bx;
import X.5Oq;
import X.5zU;
import X.7Br;
import X.7Yu;
import X.HqA;
import X.HqC;
import X.IpG;
import X.QJa;
import X.RqG;
import X.Vuz;
import X.YQB;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.photobucket.threadsettings.dataprovider.InlineMomentsDataProviderImpl$getInlineMomentPreviews$2", f = "InlineMomentsDataProviderImpl.kt", l = {109, 122, 124}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class InlineMomentsDataProviderImpl$getInlineMomentPreviews$2 extends Vuz implements fum {
    public final /* synthetic */ int $limit;
    public final /* synthetic */ String $threadId;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ InlineMomentsDataProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineMomentsDataProviderImpl$getInlineMomentPreviews$2(InlineMomentsDataProviderImpl inlineMomentsDataProviderImpl, String str, 5Bx r4, int i) {
        super(2, r4);
        this.this$0 = inlineMomentsDataProviderImpl;
        this.$threadId = str;
        this.$limit = i;
    }

    public static RqG A00(InlineMomentsDataProviderImpl$getInlineMomentPreviews$2 inlineMomentsDataProviderImpl$getInlineMomentPreviews$2) {
        return InlineMomentsDataProviderImpl.A00(inlineMomentsDataProviderImpl$getInlineMomentPreviews$2.this$0);
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        InlineMomentsDataProviderImpl$getInlineMomentPreviews$2 inlineMomentsDataProviderImpl$getInlineMomentPreviews$2 = new InlineMomentsDataProviderImpl$getInlineMomentPreviews$2(this.this$0, this.$threadId, r6, this.$limit);
        inlineMomentsDataProviderImpl$getInlineMomentPreviews$2.L$0 = obj;
        return inlineMomentsDataProviderImpl$getInlineMomentPreviews$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:108:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x02b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0296 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x015f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0164 A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x016d A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0175 A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01a0 A[Catch: CancellationException -> 0x02e8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x020e A[Catch: CancellationException -> 0x02e8, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0232  */
    /* JADX WARN: Code duplicated, block: B:64:0x0234  */
    /* JADX WARN: Code duplicated, block: B:67:0x024e  */
    /* JADX WARN: Code duplicated, block: B:70:0x025a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0286 A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x028d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0291 A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x029c A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b2 A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02bc A[Catch: CancellationException -> 0x02e8, TryCatch #0 {CancellationException -> 0x02e8, blocks: (B:31:0x0154, B:32:0x0157, B:35:0x0160, B:37:0x0164, B:38:0x0166, B:40:0x016d, B:41:0x016f, B:43:0x0175, B:44:0x0179, B:47:0x018d, B:50:0x01a0, B:55:0x01b5, B:58:0x01fa, B:60:0x020e, B:65:0x0237, B:68:0x0251, B:71:0x025d, B:73:0x0286, B:86:0x02ae, B:97:0x02cd, B:99:0x02d3, B:89:0x02b2, B:90:0x02b6, B:92:0x02bc, B:94:0x02c8, B:100:0x02df, B:101:0x02e6, B:77:0x0291, B:78:0x0296, B:80:0x029c, B:82:0x02a8, B:45:0x017e, B:46:0x0181, B:16:0x00f7, B:17:0x00fa, B:20:0x0104, B:22:0x0108, B:23:0x010a, B:25:0x0122, B:28:0x013c, B:13:0x00ad), top: B:106:0x0015 }] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0303: INVOKE (r0v4 ?? I:com.facebook.quicklog.QuickPerformanceLogger), (r2v1 ?? I:int), (r1 I:int), (r4 I:short) INTERFACE call: com.facebook.quicklog.QuickPerformanceLogger.markerEnd(int, int, short):void, block:B:104:0x02e9 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x02f5: INVOKE (r0v2 ?? I:com.facebook.quicklog.QuickPerformanceLogger), (r5v0 ?? I:int), (r2 I:int), (r4 I:short) INTERFACE call: com.facebook.quicklog.QuickPerformanceLogger.markerEnd(int, int, short):void, block:B:104:0x02e9 */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        int iMarkerEnd;
        int iMarkerEnd2;
        int iA03;
        int iA04;
        5Oq r9;
        Object obj2;
        Object obj3;
        02y r4;
        List list;
        Throwable th;
        InlineMomentsDataProviderImpl inlineMomentsDataProviderImpl;
        int i;
        String str;
        boolean zIsEmpty;
        String str2;
        boolean z;
        Iterator it;
        int i2;
        Iterator it2;
        String message;
        Object obj4;
        QJa qJa;
        Throwable thA00;
        Object objAQi = obj;
        5zU r15 = (5zU) this.L$0;
        1HI r11 = 1HI.A02;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                04M.A01(objAQi);
                1KD r0 = 1KD.A01;
                iA03 = r0.A03();
                iA04 = r0.A03();
                RqG.A02(A00(this), 475544161, iA04);
                A00(this).A0B(iA04, "entrypoint", "4");
                A00(this).A0B(iA04, "thread_key", this.$threadId);
                A00(this).A0B(iA04, "surface", "thread_settings_inline");
                A00(this).A08(iA04, "fetch_server_collections_start");
                RqG.A02(A00(this), 475540628, iA03);
                A00(this).A09(iA03, "entrypoint", "4");
                A00(this).A09(iA03, "thread_key", this.$threadId);
                A00(this).A09(iA03, "surface", "thread_settings_inline");
                A00(this).A06(iA03, "feed_fetch_start");
                YQB yqb = new YQB(this.this$0, this.$threadId, (5Bx) null, this.$limit, 2);
                1Eu r13 = 1Eu.A00;
                r9 = 1G9.A02(r13, yqb, r15);
                7Yu r1 = 1G9.A02(r13, new YQB(this.this$0, this.$threadId, (5Bx) null, this.$limit, 3), r15);
                this.L$0 = null;
                this.L$1 = r9;
                this.L$2 = null;
                this.I$0 = iA03;
                this.I$1 = iA04;
                this.label = 1;
                objAQi = r1.AQi(this);
                if (objAQi == r11) {
                    return r11;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw 18k.A0i();
                        }
                        iA04 = this.I$1;
                        iA03 = this.I$0;
                        obj2 = this.L$3;
                        04M.A01(objAQi);
                        obj4 = ((04J) objAQi).value;
                        qJa = (List) (obj4 instanceof 04K ? null : obj4);
                        if (qJa == null) {
                            qJa = QJa.A00;
                        }
                        if (qJa.size() < 4) {
                            qJa = QJa.A00;
                        }
                        thA00 = 04J.A00(obj2);
                        if (thA00 == null) {
                            thA00 = 04J.A00(obj4);
                        }
                        r4 = 02y.A00(qJa, thA00);
                        list = (List) r4.first;
                        th = (Throwable) r4.second;
                        inlineMomentsDataProviderImpl = this.this$0;
                        i = 0;
                        if (th != null) {
                            RqG rqGA0h = HqC.A0h(inlineMomentsDataProviderImpl.A04);
                            Integer num = 0Rv.A00;
                            message = th.getMessage();
                            if (message == null) {
                                message = "inline_moments_fetch_failed";
                            }
                            rqGA0h.A0D(num, message, 475540628, iA03);
                            19I.A05(this.this$0.A01).softReport("PhotoBucketInlinePreview", 0SF.A0b("InlineMomentsDataProviderImpl fetch failed: threadId=", this.$threadId), th);
                            A00(this).A08(iA04, "fetch_server_collections_fail");
                            A00(this).A0B(iA04, "pipeline_state", "server_fetch_failed");
                            RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
                            RqG rqGA00 = A00(this);
                            String message2 = th.getMessage();
                            rqGA00.A0D(num, message2 != null ? message2 : "inline_moments_fetch_failed", 475544161, iA04);
                            InlineMomentsDataProviderImpl.A03(this.this$0, 7Br.A0w(13L), this.$threadId, 0L, 0L, false);
                            return list;
                        }
                        HqC.A0h(inlineMomentsDataProviderImpl.A04).A06(iA03, "feed_fetch_end");
                        A00(this).A04(iA03, list.size());
                        RqG rqGA01 = A00(this);
                        if (list.isEmpty()) {
                            str = "empty";
                        } else {
                            str = "network";
                        }
                        rqGA01.A09(iA03, "pipeline_state", str);
                        RqG.A01(A00(this), 475540628, iA03);
                        zIsEmpty = list.isEmpty();
                        RqG rqGA02 = A00(this);
                        if (zIsEmpty) {
                            str2 = "fetch_server_collections_empty";
                        } else {
                            str2 = "fetch_server_collections_end";
                        }
                        rqGA02.A08(iA04, str2);
                        A00(this).A0B(iA04, "pipeline_state", zIsEmpty ? "empty" : "server_collections");
                        RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
                        HqA.A1H(A00(this), "image_count", 475544161, iA04, list.size());
                        RqG.A01(A00(this), 475544161, iA04);
                        z = list instanceof Collection;
                        if (z || !list.isEmpty()) {
                            it = list.iterator();
                            i2 = 0;
                            while (it.hasNext()) {
                                if (((IpG) it.next()).A01 != 0Rv.A01 && (i2 = i2 + 1) < 0) {
                                    3Bc.A0K();
                                    throw 0S4.createAndThrow();
                                }
                            }
                        } else {
                            i2 = 0;
                        }
                        long j = i2;
                        if (z || !list.isEmpty()) {
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (((IpG) it2.next()).A01 != 0Rv.A00 && (i = i + 1) < 0) {
                                    3Bc.A0K();
                                    throw 0S4.createAndThrow();
                                }
                            }
                        }
                        InlineMomentsDataProviderImpl.A03(this.this$0, (Long) null, this.$threadId, j, i, true);
                        return list;
                    }
                    iA04 = this.I$1;
                    iA03 = this.I$0;
                    Object obj5 = this.L$5;
                    04M.A01(objAQi);
                    obj3 = obj5;
                    r4 = 02y.A00(obj3, 04J.A00(((04J) objAQi).value));
                    list = (List) r4.first;
                    th = (Throwable) r4.second;
                    inlineMomentsDataProviderImpl = this.this$0;
                    i = 0;
                    if (th != null) {
                        RqG rqGA0h2 = HqC.A0h(inlineMomentsDataProviderImpl.A04);
                        Integer num2 = 0Rv.A00;
                        message = th.getMessage();
                        if (message == null) {
                            message = "inline_moments_fetch_failed";
                        }
                        rqGA0h2.A0D(num2, message, 475540628, iA03);
                        19I.A05(this.this$0.A01).softReport("PhotoBucketInlinePreview", 0SF.A0b("InlineMomentsDataProviderImpl fetch failed: threadId=", this.$threadId), th);
                        A00(this).A08(iA04, "fetch_server_collections_fail");
                        A00(this).A0B(iA04, "pipeline_state", "server_fetch_failed");
                        RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
                        RqG rqGA03 = A00(this);
                        String message3 = th.getMessage();
                        rqGA03.A0D(num2, message3 != null ? message3 : "inline_moments_fetch_failed", 475544161, iA04);
                        InlineMomentsDataProviderImpl.A03(this.this$0, 7Br.A0w(13L), this.$threadId, 0L, 0L, false);
                        return list;
                    }
                    HqC.A0h(inlineMomentsDataProviderImpl.A04).A06(iA03, "feed_fetch_end");
                    A00(this).A04(iA03, list.size());
                    RqG rqGA04 = A00(this);
                    if (list.isEmpty()) {
                        str = "empty";
                    } else {
                        str = "network";
                    }
                    rqGA04.A09(iA03, "pipeline_state", str);
                    RqG.A01(A00(this), 475540628, iA03);
                    zIsEmpty = list.isEmpty();
                    RqG rqGA05 = A00(this);
                    if (zIsEmpty) {
                        str2 = "fetch_server_collections_empty";
                    } else {
                        str2 = "fetch_server_collections_end";
                    }
                    rqGA05.A08(iA04, str2);
                    A00(this).A0B(iA04, "pipeline_state", zIsEmpty ? "empty" : "server_collections");
                    RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
                    HqA.A1H(A00(this), "image_count", 475544161, iA04, list.size());
                    RqG.A01(A00(this), 475544161, iA04);
                    z = list instanceof Collection;
                    if (z) {
                        it = list.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (((IpG) it.next()).A01 != 0Rv.A01) {
                            }
                        }
                        long j2 = i2;
                        if (z) {
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (((IpG) it2.next()).A01 != 0Rv.A00) {
                                }
                            }
                        } else {
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (((IpG) it2.next()).A01 != 0Rv.A00) {
                                }
                            }
                        }
                        InlineMomentsDataProviderImpl.A03(this.this$0, (Long) null, this.$threadId, j2, i, true);
                        return list;
                    }
                    it = list.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((IpG) it.next()).A01 != 0Rv.A01) {
                        }
                    }
                    long j3 = i2;
                    if (z) {
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((IpG) it2.next()).A01 != 0Rv.A00) {
                            }
                        }
                    } else {
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((IpG) it2.next()).A01 != 0Rv.A00) {
                            }
                        }
                    }
                    InlineMomentsDataProviderImpl.A03(this.this$0, (Long) null, this.$threadId, j3, i, true);
                    return list;
                    3Bc.A0K();
                    throw 0S4.createAndThrow();
                }
                iA04 = this.I$1;
                iA03 = this.I$0;
                r9 = (5Oq) this.L$1;
                04M.A01(objAQi);
            }
            obj2 = ((04J) objAQi).value;
            Object obj6 = obj2;
            if (obj2 instanceof 04K) {
                obj6 = null;
            }
            List list2 = (List) obj6;
            List list3 = list2;
            if (list2 == null) {
                list3 = QJa.A00;
            }
            HqA.A1H(A00(this), "server_moment_count", 475544161, iA04, list3.size());
            if (list3.size() >= 4) {
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = list3;
                this.I$0 = iA03;
                this.I$1 = iA04;
                this.label = 2;
                objAQi = r9.AQi(this);
                obj3 = list3;
                if (objAQi == r11) {
                    return r11;
                }
                r4 = 02y.A00(obj3, 04J.A00(((04J) objAQi).value));
                list = (List) r4.first;
                th = (Throwable) r4.second;
                inlineMomentsDataProviderImpl = this.this$0;
                i = 0;
                if (th != null) {
                    RqG rqGA0h3 = HqC.A0h(inlineMomentsDataProviderImpl.A04);
                    Integer num3 = 0Rv.A00;
                    message = th.getMessage();
                    if (message == null) {
                        message = "inline_moments_fetch_failed";
                    }
                    rqGA0h3.A0D(num3, message, 475540628, iA03);
                    19I.A05(this.this$0.A01).softReport("PhotoBucketInlinePreview", 0SF.A0b("InlineMomentsDataProviderImpl fetch failed: threadId=", this.$threadId), th);
                    A00(this).A08(iA04, "fetch_server_collections_fail");
                    A00(this).A0B(iA04, "pipeline_state", "server_fetch_failed");
                    RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
                    RqG rqGA06 = A00(this);
                    String message4 = th.getMessage();
                    rqGA06.A0D(num3, message4 != null ? message4 : "inline_moments_fetch_failed", 475544161, iA04);
                    InlineMomentsDataProviderImpl.A03(this.this$0, 7Br.A0w(13L), this.$threadId, 0L, 0L, false);
                    return list;
                }
                HqC.A0h(inlineMomentsDataProviderImpl.A04).A06(iA03, "feed_fetch_end");
                A00(this).A04(iA03, list.size());
                RqG rqGA07 = A00(this);
                if (list.isEmpty()) {
                    str = "empty";
                } else {
                    str = "network";
                }
                rqGA07.A09(iA03, "pipeline_state", str);
                RqG.A01(A00(this), 475540628, iA03);
                zIsEmpty = list.isEmpty();
                RqG rqGA08 = A00(this);
                if (zIsEmpty) {
                    str2 = "fetch_server_collections_empty";
                } else {
                    str2 = "fetch_server_collections_end";
                }
                rqGA08.A08(iA04, str2);
                A00(this).A0B(iA04, "pipeline_state", zIsEmpty ? "empty" : "server_collections");
                RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
                HqA.A1H(A00(this), "image_count", 475544161, iA04, list.size());
                RqG.A01(A00(this), 475544161, iA04);
                z = list instanceof Collection;
                if (z) {
                    it = list.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((IpG) it.next()).A01 != 0Rv.A01) {
                        }
                    }
                    long j4 = i2;
                    if (z) {
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((IpG) it2.next()).A01 != 0Rv.A00) {
                            }
                        }
                    } else {
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((IpG) it2.next()).A01 != 0Rv.A00) {
                            }
                        }
                    }
                    InlineMomentsDataProviderImpl.A03(this.this$0, (Long) null, this.$threadId, j4, i, true);
                    return list;
                }
                it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((IpG) it.next()).A01 != 0Rv.A01) {
                    }
                }
                long j5 = i2;
                if (z) {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((IpG) it2.next()).A01 != 0Rv.A00) {
                        }
                    }
                } else {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((IpG) it2.next()).A01 != 0Rv.A00) {
                        }
                    }
                }
                InlineMomentsDataProviderImpl.A03(this.this$0, (Long) null, this.$threadId, j5, i, true);
                return list;
                3Bc.A0K();
                throw 0S4.createAndThrow();
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = obj2;
            this.L$4 = null;
            this.I$0 = iA03;
            this.I$1 = iA04;
            this.label = 3;
            objAQi = r9.AQi(this);
            if (objAQi == r11) {
                return r11;
            }
            obj4 = ((04J) objAQi).value;
            qJa = (List) (obj4 instanceof 04K ? null : obj4);
            if (qJa == null) {
                qJa = QJa.A00;
            }
            if (qJa.size() < 4) {
                qJa = QJa.A00;
            }
            thA00 = 04J.A00(obj2);
            if (thA00 == null) {
                thA00 = 04J.A00(obj4);
            }
            r4 = 02y.A00(qJa, thA00);
            list = (List) r4.first;
            th = (Throwable) r4.second;
            inlineMomentsDataProviderImpl = this.this$0;
            i = 0;
            if (th != null) {
                RqG rqGA0h4 = HqC.A0h(inlineMomentsDataProviderImpl.A04);
                Integer num4 = 0Rv.A00;
                message = th.getMessage();
                if (message == null) {
                    message = "inline_moments_fetch_failed";
                }
                rqGA0h4.A0D(num4, message, 475540628, iA03);
                19I.A05(this.this$0.A01).softReport("PhotoBucketInlinePreview", 0SF.A0b("InlineMomentsDataProviderImpl fetch failed: threadId=", this.$threadId), th);
                A00(this).A08(iA04, "fetch_server_collections_fail");
                A00(this).A0B(iA04, "pipeline_state", "server_fetch_failed");
                RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
                RqG rqGA09 = A00(this);
                String message5 = th.getMessage();
                rqGA09.A0D(num4, message5 != null ? message5 : "inline_moments_fetch_failed", 475544161, iA04);
                InlineMomentsDataProviderImpl.A03(this.this$0, 7Br.A0w(13L), this.$threadId, 0L, 0L, false);
                return list;
            }
            HqC.A0h(inlineMomentsDataProviderImpl.A04).A06(iA03, "feed_fetch_end");
            A00(this).A04(iA03, list.size());
            RqG rqGA010 = A00(this);
            if (list.isEmpty()) {
                str = "empty";
            } else {
                str = "network";
            }
            rqGA010.A09(iA03, "pipeline_state", str);
            RqG.A01(A00(this), 475540628, iA03);
            zIsEmpty = list.isEmpty();
            RqG rqGA011 = A00(this);
            if (zIsEmpty) {
                str2 = "fetch_server_collections_empty";
            } else {
                str2 = "fetch_server_collections_end";
            }
            rqGA011.A08(iA04, str2);
            A00(this).A0B(iA04, "pipeline_state", zIsEmpty ? "empty" : "server_collections");
            RqG.A00(A00(this)).markerAnnotate(475544161, iA04, "is_odml_required", false);
            HqA.A1H(A00(this), "image_count", 475544161, iA04, list.size());
            RqG.A01(A00(this), 475544161, iA04);
            z = list instanceof Collection;
            if (z) {
                it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((IpG) it.next()).A01 != 0Rv.A01) {
                    }
                }
                long j6 = i2;
                if (z) {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((IpG) it2.next()).A01 != 0Rv.A00) {
                        }
                    }
                } else {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((IpG) it2.next()).A01 != 0Rv.A00) {
                        }
                    }
                }
                InlineMomentsDataProviderImpl.A03(this.this$0, (Long) null, this.$threadId, j6, i, true);
                return list;
            }
            it = list.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((IpG) it.next()).A01 != 0Rv.A01) {
                }
            }
            long j7 = i2;
            if (z) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((IpG) it2.next()).A01 != 0Rv.A00) {
                    }
                }
            } else {
                it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((IpG) it2.next()).A01 != 0Rv.A00) {
                    }
                }
            }
            InlineMomentsDataProviderImpl.A03(this.this$0, (Long) null, this.$threadId, j7, i, true);
            return list;
            3Bc.A0K();
            throw 0S4.createAndThrow();
        } catch (CancellationException e) {
            RqG.A00(A00(this)).markerEnd(475540628, iMarkerEnd, (short) 4);
            RqG.A00(A00(this)).markerEnd(475544161, iMarkerEnd2, (short) 4);
            throw e;
        }
    }
}
