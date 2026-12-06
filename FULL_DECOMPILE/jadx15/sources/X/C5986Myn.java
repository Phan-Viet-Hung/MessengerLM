package X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.user.model.Name;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.Myn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5986Myn implements HmI {
    public final Context A00;
    public final C2486Lcu A04;
    public final Ho9 A05;
    public final String A06;
    public final boolean A07;
    public final Note A08;
    public final NotePromptResponse A09;
    public final C4643MXr A0A;
    public final Integer A0B;
    public final boolean A0C;
    public final 0MK A01 = 18v.A00(82143);
    public final 0MK A03 = 18v.A00(16421);
    public final 0MK A02 = 18w.A00(98853);

    public C5986Myn(Context context, Note note, NotePromptResponse notePromptResponse, C2486Lcu c2486Lcu, C4643MXr c4643MXr, Ho9 ho9, Integer num, String str, boolean z, boolean z2) {
        this.A00 = context;
        this.A06 = str;
        this.A04 = c2486Lcu;
        this.A05 = ho9;
        this.A07 = z;
        this.A0A = c4643MXr;
        this.A08 = note;
        this.A09 = notePromptResponse;
        this.A0B = num;
        this.A0C = z2;
    }

    public static final int A00(Message message, C5986Myn c5986Myn) {
        if (!message.A1L.isEmpty() || !message.A1D.isEmpty()) {
            return 17;
        }
        if (message.A23 != null) {
            return 18;
        }
        return c5986Myn.A07 ? 14 : 13;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0249  */
    /* JADX WARN: Code duplicated, block: B:113:0x0260 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0265  */
    /* JADX WARN: Code duplicated, block: B:117:0x026a A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x027c  */
    /* JADX WARN: Code duplicated, block: B:120:0x027d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x027f A[PHI: r18
      0x027f: PHI (r18v4 int) = (r18v0 int), (r18v5 int) binds: [B:120:0x027d, B:119:0x027c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x0285  */
    /* JADX WARN: Code duplicated, block: B:126:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x028b  */
    /* JADX WARN: Code duplicated, block: B:128:0x028c A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0297 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x029c A[PHI: r18
      0x029c: PHI (r18v1 int) = (r18v0 int), (r18v5 int) binds: [B:120:0x027d, B:118:0x027a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x02e7 A[Catch: all -> 0x0326, TRY_LEAVE, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0331  */
    /* JADX WARN: Code duplicated, block: B:147:0x0345  */
    /* JADX WARN: Code duplicated, block: B:169:0x038f  */
    /* JADX WARN: Code duplicated, block: B:174:0x039f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:177:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:179:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:183:0x042e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0430  */
    /* JADX WARN: Code duplicated, block: B:190:0x044a  */
    /* JADX WARN: Code duplicated, block: B:193:0x045a  */
    /* JADX WARN: Code duplicated, block: B:200:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:202:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:203:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d9 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e4 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ff A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0212 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0215 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0221 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0224 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x022b A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0231 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0236 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:34:0x011d, B:36:0x0131, B:37:0x0133, B:39:0x013b, B:40:0x0141, B:42:0x0145, B:44:0x0149, B:51:0x015b, B:53:0x015f, B:54:0x0167, B:71:0x01b0, B:75:0x01ca, B:79:0x01d9, B:81:0x01e4, B:82:0x01ec, B:84:0x01fa, B:100:0x023b, B:102:0x023f, B:103:0x0243, B:106:0x024b, B:108:0x0251, B:110:0x0255, B:112:0x025b, B:117:0x026a, B:132:0x029f, B:134:0x02ce, B:136:0x02e7, B:138:0x02f9, B:139:0x030c, B:128:0x028c, B:130:0x0297, B:113:0x0260, B:96:0x022b, B:98:0x0231, B:99:0x0236, B:86:0x01ff, B:88:0x0212, B:89:0x0215, B:91:0x0221, B:92:0x0224, B:73:0x01b7, B:68:0x01a7, B:69:0x01aa, B:70:0x01ad, B:58:0x0193, B:48:0x0153), top: B:227:0x011d, inners: #10 }] */
    public void FdF(FbUserSession fbUserSession, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, 6Bf r75, String str) {
        String strA15;
        Unit unitA1C;
        Throwable thA00;
        Note note;
        Long lValueOf;
        Message message2;
        int i;
        Integer num;
        Integer num2;
        ArrayList arrayListA02;
        boolean z;
        6Vz r1;
        long j;
        String str2;
        boolean zIsEmpty;
        String str3;
        String str4;
        NoteTypeEnum noteTypeEnum;
        Boolean bool;
        Long lValueOf2;
        long j2;
        2lG r25;
        JSONObject jSONObject;
        String strOptString;
        long jA12;
        long jA13;
        boolean z2;
        long jOptLong;
        ThreadParticipant threadParticipantA00;
        ParticipantInfo participantInfo;
        String str5;
        Long l;
        Ho9 ho9;
        csz.A0h(navigationTrigger);
        boolean z3 = this.A07;
        if (!z3) {
            A00(message, this);
            ((Executor) 18k.A0n(this.A03)).execute(new RunnableC6257N8k(this));
        }
        NotePromptResponse notePromptResponse = this.A09;
        boolean z4 = true;
        if (notePromptResponse != null) {
            NotePrompt notePrompt = notePromptResponse.A02;
            String str6 = notePrompt.A08;
            int length = str6.length() + 1;
            JSONObject jSONObjectA1B = 001.A1B();
            try {
                jSONObjectA1B.put("length", length);
            } catch (JSONException unused) {
            }
            try {
                jSONObjectA1B.put("offset", 0);
            } catch (JSONException unused2) {
            }
            Name name = notePrompt.A06.A0b;
            int length2 = name.A00().length() + 1;
            JSONObject jSONObjectA1B2 = 001.A1B();
            try {
                jSONObjectA1B2.put("length", length2);
            } catch (JSONException unused3) {
            }
            try {
                jSONObjectA1B2.put("offset", length);
            } catch (JSONException unused4) {
            }
            String str7 = notePromptResponse.A04;
            int length3 = str7 != null ? str7.length() : 0;
            int i2 = length + length2;
            JSONObject jSONObjectA1B3 = 001.A1B();
            try {
                jSONObjectA1B3.put("length", Integer.valueOf(length3).intValue());
            } catch (JSONException unused5) {
            }
            try {
                jSONObjectA1B3.put("offset", i2);
            } catch (JSONException unused6) {
            }
            JSONObject jSONObjectA1B4 = 001.A1B();
            try {
                jSONObjectA1B4.put(4HV.A00(760), jSONObjectA1B2);
            } catch (JSONException unused7) {
            }
            try {
                jSONObjectA1B4.put(4HV.A00(762), jSONObjectA1B);
            } catch (JSONException unused8) {
            }
            try {
                jSONObjectA1B4.put(4HV.A00(761), jSONObjectA1B3);
            } catch (JSONException unused9) {
            }
            LMR lmr = new LMR();
            lmr.A05("expiration_timestamp_ms", Long.valueOf(notePrompt.A02 * 1000));
            lmr.A04("mentions", QJa.A00);
            lmr.A01(As5.A03, "message_type");
            lValueOf = Long.valueOf(notePromptResponse.A01);
            lmr.A05("note_id_corrected", lValueOf);
            lmr.A03("note_type", Integer.valueOf(NoteTypeEnum.A08.value));
            lmr.A01(6Vz.A02, "note_model_type");
            String strA00 = Nc0.A00(89);
            JSONObject jSONObject2 = ((6BZ) lmr).A00;
            try {
                jSONObject2.put(strA00, jSONObjectA1B4);
            } catch (JSONException unused10) {
            }
            Ng9 ng9 = new Ng9(jSONObject2);
            5qo r2 = new 5qo(message);
            r2.A0e = this.A04.A04;
            r2.A17 = new NoteMetadata(ng9);
            message2 = new Message(r2);
            strA15 = 0SF.A15(str6, "\n", name.A00(), "\n", str7);
            i = 28;
        } else {
            18l.A1N(this.A02);
            strA15 = null;
            if (23E.A05(fbUserSession) || this.A0B != 0Rv.A00) {
                int iA00 = A00(message, this);
                4ax r9 = (4ax) 1DJ.A06(fbUserSession, 131103);
                r9.A0O((MsgrNoteEntryPoint) null, iA00);
                try {
                    5U7 r4 = (5U7) 1DJ.A06(fbUserSession, 98919);
                    C2486Lcu c2486Lcu = this.A04;
                    ThreadSummary threadSummary = (ThreadSummary) c2486Lcu.A09.getValue();
                    2bL r20 = c2486Lcu.A0B ? 2bL.A05 : 2bL.A0O;
                    8eU r0 = c2486Lcu.A02;
                    C4643MXr c4643MXr = this.A0A;
                    if (c4643MXr != null) {
                        bool = c4643MXr.A00;
                        c4643MXr.A00 = null;
                    } else {
                        bool = null;
                    }
                    boolean z5 = this.A0C || ((ho9 = this.A05) != null && ho9.EFM(iA00));
                    Note note2 = this.A08;
                    if (note2 != null) {
                        lValueOf2 = Long.valueOf(note2.A05);
                        j2 = note2.A07;
                    } else {
                        lValueOf2 = null;
                        j2 = 0;
                    }
                    int iOptInt = c2486Lcu.A00;
                    boolean z6 = c2486Lcu.A0A;
                    4bA r29 = r9.A0D(c2486Lcu.A06, false);
                    UAF uaf = c2486Lcu.A03;
                    Integer num3 = c2486Lcu.A08;
                    csz.A0i(r0);
                    AtomicBoolean atomicBoolean = r4.A09;
                    Long lValueOf3 = null;
                    String str8 = navigationTrigger.A07;
                    if (iA00 == 13) {
                        r25 = 2lG.A1o;
                    } else if (iA00 == 14) {
                        r25 = 2lG.A1b;
                    } else if (iA00 != 17) {
                        r25 = iA00 != 18 ? null : 2lG.A1v;
                    } else {
                        r25 = 2lG.A0y;
                    }
                    if (str8 != null) {
                        try {
                            jSONObject = new JSONObject(str8);
                        } catch (JSONException e) {
                            AbstractC1603L6w.A1H(AbstractC1602L6v.A0W(r4.A05), "note_conversion_extra_data_parse_failed", 4HV.A00(105), e);
                            jSONObject = null;
                        }
                        if (!18m.A1Y(5U7.A0E, iA00)) {
                            if (jSONObject == null) {
                                lValueOf3 = lValueOf2;
                            } else if (jSONObject.optLong("note_id", -1L) != -1) {
                                lValueOf3 = Long.valueOf(jSONObject.optLong("note_id", -1L));
                            }
                        }
                        if (!((1WW) 19I.A0F(r4.A07)).A0G()) {
                            r29 = 4bA.A02;
                        } else if (jSONObject != null) {
                            strOptString = jSONObject.optString(18j.A00(121));
                            if ("active_now".equals(strOptString)) {
                                r29 = 4bA.A01;
                            } else if (18j.A00(209).equals(strOptString)) {
                                r29 = 4bA.A04;
                            } else {
                                r29 = 4bA.A03;
                            }
                        }
                        if (threadSummary == null && (l = threadSummary.A1S) != null) {
                            jA12 = l.longValue();
                        } else if (threadKey.A19()) {
                            jA12 = threadKey.A01;
                        } else {
                            jA12 = threadKey.A12();
                        }
                        if (threadKey.A19()) {
                            jA13 = threadKey.A12();
                        } else if (threadSummary != null || (threadParticipantA00 = 5U7.A00(r4, threadSummary)) == null || (participantInfo = threadParticipantA00.A05) == null || (str5 = participantInfo.A0F.id) == null) {
                            jA13 = -1;
                        } else {
                            jA13 = Long.parseLong(str5);
                        }
                        if (jSONObject != null) {
                            iOptInt = jSONObject.optInt("rp", -1);
                            if (jSONObject.optLong("story_id", -1L) != -1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else if (z6) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jOptLong = 0;
                        if (jSONObject == null) {
                            jOptLong = j2;
                        } else if (jSONObject.optLong("note_music_id", -1L) != -1) {
                            jOptLong = jSONObject.optLong("note_music_id", -1L);
                        }
                        if (r25 != null) {
                            if (jSONObject != null) {
                                2lF.A04(r25, r20, r29, 2bQ.A07, r4.A03, (2lF) 19I.A0F(r4.A06), lValueOf3, jSONObject.optString("r"), jSONObject.optString("rfv"), 5U7.A01(jSONObject), jSONObject.optDouble("rs", 0.0d), iOptInt, jA12, jA13, z2, false, 001.A1W(r0, 8eU.A0G));
                            }
                            if (!z5) {
                                ((4ax) 1DJ.A06(r4.A03, 131103)).A0I(r25, r0, 2bM.A0A, uaf, r29, 2bQ.A0S, (C2407LbU) null, bool, num3, lValueOf3, Long.valueOf(jA13), (String) null, iOptInt, jA13, jOptLong, jA12, 001.A1W(r20, 2bL.A05), z2);
                            }
                        }
                        5U7.A02(r4, threadKey, threadSummary, navigationTrigger, ImmutableList.of(), (String) null, atomicBoolean, r4.A0C, iA00, 0);
                        unitA1C = Unit.INSTANCE;
                        thA00 = 04J.A00(unitA1C);
                        if (thA00 != null) {
                            AbstractC1603L6w.A1H((Rmz) 18k.A0n(this.A01), "note_conversion_logging_failed", "ReplySender", thA00);
                        }
                        note = this.A08;
                        if (note != null) {
                            num = this.A0B;
                            num2 = 0Rv.A00;
                            if (num == num2 || (z = note.A0Z) || (noteTypeEnum = note.A0B) == NoteTypeEnum.A02 || NoteTypeEnum.A01(noteTypeEnum) || noteTypeEnum == NoteTypeEnum.A08 || noteTypeEnum == NoteTypeEnum.A03 || noteTypeEnum == NoteTypeEnum.A06) {
                                List<NoteMentionEntry> list = note.A0P;
                                arrayListA02 = 39B.A02(list);
                                for (NoteMentionEntry noteMentionEntry : list) {
                                    JSONObject jSONObjectA1B5 = 001.A1B();
                                    try {
                                        jSONObjectA1B5.put("length", (int) noteMentionEntry.A00);
                                    } catch (JSONException unused11) {
                                    }
                                    try {
                                        jSONObjectA1B5.put("offset", (int) noteMentionEntry.A01);
                                    } catch (JSONException unused12) {
                                    }
                                    arrayListA02.add(new LMS(jSONObjectA1B5));
                                }
                                LMR lmr2 = new LMR();
                                lmr2.A05("expiration_timestamp_ms", Long.valueOf(note.A04));
                                lmr2.A04("mentions", arrayListA02);
                                lmr2.A01(As5.A03, "message_type");
                                lmr2.A03("note_type", Integer.valueOf(note.A0B.value));
                                z = note.A0Z;
                                if (z) {
                                    r1 = 6Vz.A03;
                                } else {
                                    r1 = null;
                                }
                                lmr2.A01(r1, "note_model_type");
                                5qo r5 = new 5qo(message);
                                r5.A17 = new NoteMetadata(new Ng9(((6BZ) lmr2).A00));
                                message2 = new Message(r5);
                            } else {
                                message2 = message;
                            }
                            j = note.A05;
                            lValueOf = Long.valueOf(j);
                            boolean zA1W = 001.A1W(num, num2);
                            if (z && !z3 && (str2 = note.A0O) != null) {
                                190.A03(98874);
                                if (18k.A1Y(1B2.A06(), 72342522171960686L)) {
                                    zIsEmpty = message.A1L.isEmpty();
                                    if (message.A23 == null && zIsEmpty) {
                                        z4 = false;
                                    }
                                    if (num == num2) {
                                        if (z4) {
                                            190.A03(98874);
                                            if (18k.A1Y(1B2.A06(), 72342522173402492L)) {
                                                String strValueOf = String.valueOf(j);
                                                String strValueOf2 = String.valueOf(note.A06);
                                                String strA0b = 0SF.A0b("https://facebook.com/notes/", strValueOf);
                                                str3 = note.A0M;
                                                str4 = str3;
                                                if (str3.length() == 0) {
                                                    str4 = "Status";
                                                }
                                                SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b, (String) null, strValueOf2, strValueOf, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                                Bundle bundleA06 = 001.A06();
                                                bundleA06.putString("tam_xma_status_reply_note_text", str3);
                                                SentShareAttachment sentShareAttachmentA00 = SentShareAttachment.A00(bundleA06, (Share) null, sendTamXMAMessageParams);
                                                5qo r3 = new 5qo(message2);
                                                r3.A0b = sentShareAttachmentA00;
                                                message2 = new Message(r3);
                                            }
                                        } else {
                                            String strValueOf3 = String.valueOf(j);
                                            String strValueOf4 = String.valueOf(note.A06);
                                            String strA0b2 = 0SF.A0b("https://facebook.com/notes/", strValueOf3);
                                            str3 = note.A0M;
                                            str4 = str3;
                                            if (str3.length() == 0) {
                                                str4 = "Status";
                                            }
                                            SendTamXMAMessageParams sendTamXMAMessageParams2 = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b2, (String) null, strValueOf4, strValueOf3, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                            Bundle bundleA07 = 001.A06();
                                            bundleA07.putString("tam_xma_status_reply_note_text", str3);
                                            SentShareAttachment sentShareAttachmentA01 = SentShareAttachment.A00(bundleA07, (Share) null, sendTamXMAMessageParams2);
                                            5qo r6 = new 5qo(message2);
                                            r6.A0b = sentShareAttachmentA01;
                                            message2 = new Message(r6);
                                        }
                                    } else if (zIsEmpty) {
                                        if (z4 || num == 0Rv.A01) {
                                            String strValueOf5 = String.valueOf(j);
                                            String strValueOf6 = String.valueOf(note.A06);
                                            String strA0b3 = 0SF.A0b("https://facebook.com/notes/", strValueOf5);
                                            str3 = note.A0M;
                                            str4 = str3;
                                            if (str3.length() == 0) {
                                                str4 = "Status";
                                            }
                                            SendTamXMAMessageParams sendTamXMAMessageParams3 = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b3, (String) null, strValueOf6, strValueOf5, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                            Bundle bundleA08 = 001.A06();
                                            bundleA08.putString("tam_xma_status_reply_note_text", str3);
                                            SentShareAttachment sentShareAttachmentA02 = SentShareAttachment.A00(bundleA08, (Share) null, sendTamXMAMessageParams3);
                                            5qo r7 = new 5qo(message2);
                                            r7.A0b = sentShareAttachmentA02;
                                            message2 = new Message(r7);
                                        } else {
                                            190.A03(98874);
                                            if (18k.A1Y(1B2.A06(), 72342522173402492L)) {
                                                String strValueOf7 = String.valueOf(j);
                                                String strValueOf8 = String.valueOf(note.A06);
                                                String strA0b4 = 0SF.A0b("https://facebook.com/notes/", strValueOf7);
                                                str3 = note.A0M;
                                                str4 = str3;
                                                if (str3.length() == 0) {
                                                    str4 = "Status";
                                                }
                                                SendTamXMAMessageParams sendTamXMAMessageParams4 = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b4, (String) null, strValueOf8, strValueOf7, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                                Bundle bundleA09 = 001.A06();
                                                bundleA09.putString("tam_xma_status_reply_note_text", str3);
                                                SentShareAttachment sentShareAttachmentA03 = SentShareAttachment.A00(bundleA09, (Share) null, sendTamXMAMessageParams4);
                                                5qo r8 = new 5qo(message2);
                                                r8.A0b = sentShareAttachmentA03;
                                                message2 = new Message(r8);
                                            }
                                        }
                                    }
                                }
                            }
                            z4 = zA1W;
                        } else {
                            lValueOf = null;
                            message2 = message;
                        }
                        i = 7;
                    } else {
                        jSONObject = null;
                        if (!18m.A1Y(5U7.A0E, iA00)) {
                            if (jSONObject == null) {
                                lValueOf3 = lValueOf2;
                            } else if (jSONObject.optLong("note_id", -1L) != -1) {
                                lValueOf3 = Long.valueOf(jSONObject.optLong("note_id", -1L));
                            }
                        }
                        if (!((1WW) 19I.A0F(r4.A07)).A0G()) {
                            r29 = 4bA.A02;
                        } else if (jSONObject != null) {
                            strOptString = jSONObject.optString(18j.A00(121));
                            if ("active_now".equals(strOptString)) {
                                r29 = 4bA.A01;
                            } else if (18j.A00(209).equals(strOptString)) {
                                r29 = 4bA.A04;
                            } else {
                                r29 = 4bA.A03;
                            }
                        }
                        if (threadSummary == null) {
                            if (threadKey.A19()) {
                                jA12 = threadKey.A01;
                            } else {
                                jA12 = threadKey.A12();
                            }
                        } else if (threadKey.A19()) {
                            jA12 = threadKey.A01;
                        } else {
                            jA12 = threadKey.A12();
                        }
                        if (threadKey.A19()) {
                            jA13 = threadKey.A12();
                        } else if (threadSummary != null) {
                            jA13 = -1;
                        } else {
                            jA13 = -1;
                        }
                        if (jSONObject != null) {
                            iOptInt = jSONObject.optInt("rp", -1);
                            if (jSONObject.optLong("story_id", -1L) != -1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else if (z6) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jOptLong = 0;
                        if (jSONObject == null) {
                            jOptLong = j2;
                        } else if (jSONObject.optLong("note_music_id", -1L) != -1) {
                            jOptLong = jSONObject.optLong("note_music_id", -1L);
                        }
                        if (r25 != null) {
                            if (jSONObject != null) {
                                2lF.A04(r25, r20, r29, 2bQ.A07, r4.A03, (2lF) 19I.A0F(r4.A06), lValueOf3, jSONObject.optString("r"), jSONObject.optString("rfv"), 5U7.A01(jSONObject), jSONObject.optDouble("rs", 0.0d), iOptInt, jA12, jA13, z2, false, 001.A1W(r0, 8eU.A0G));
                            }
                            if (!z5) {
                                ((4ax) 1DJ.A06(r4.A03, 131103)).A0I(r25, r0, 2bM.A0A, uaf, r29, 2bQ.A0S, (C2407LbU) null, bool, num3, lValueOf3, Long.valueOf(jA13), (String) null, iOptInt, jA13, jOptLong, jA12, 001.A1W(r20, 2bL.A05), z2);
                            }
                        }
                        5U7.A02(r4, threadKey, threadSummary, navigationTrigger, ImmutableList.of(), (String) null, atomicBoolean, r4.A0C, iA00, 0);
                        unitA1C = Unit.INSTANCE;
                        thA00 = 04J.A00(unitA1C);
                        if (thA00 != null) {
                            AbstractC1603L6w.A1H((Rmz) 18k.A0n(this.A01), "note_conversion_logging_failed", "ReplySender", thA00);
                        }
                        note = this.A08;
                        if (note != null) {
                            num = this.A0B;
                            num2 = 0Rv.A00;
                            if (num == num2) {
                                List<NoteMentionEntry> list2 = note.A0P;
                                arrayListA02 = 39B.A02(list2);
                                while (r11.hasNext()) {
                                    JSONObject jSONObjectA1B6 = 001.A1B();
                                    jSONObjectA1B6.put("length", (int) noteMentionEntry.A00);
                                    jSONObjectA1B6.put("offset", (int) noteMentionEntry.A01);
                                    arrayListA02.add(new LMS(jSONObjectA1B6));
                                }
                                LMR lmr3 = new LMR();
                                lmr3.A05("expiration_timestamp_ms", Long.valueOf(note.A04));
                                lmr3.A04("mentions", arrayListA02);
                                lmr3.A01(As5.A03, "message_type");
                                lmr3.A03("note_type", Integer.valueOf(note.A0B.value));
                                z = note.A0Z;
                                if (z) {
                                    r1 = 6Vz.A03;
                                } else {
                                    r1 = null;
                                }
                                lmr3.A01(r1, "note_model_type");
                                5qo r10 = new 5qo(message);
                                r10.A17 = new NoteMetadata(new Ng9(((6BZ) lmr3).A00));
                                message2 = new Message(r10);
                            } else {
                                List<NoteMentionEntry> list3 = note.A0P;
                                arrayListA02 = 39B.A02(list3);
                                while (r11.hasNext()) {
                                    JSONObject jSONObjectA1B7 = 001.A1B();
                                    jSONObjectA1B7.put("length", (int) noteMentionEntry.A00);
                                    jSONObjectA1B7.put("offset", (int) noteMentionEntry.A01);
                                    arrayListA02.add(new LMS(jSONObjectA1B7));
                                }
                                LMR lmr4 = new LMR();
                                lmr4.A05("expiration_timestamp_ms", Long.valueOf(note.A04));
                                lmr4.A04("mentions", arrayListA02);
                                lmr4.A01(As5.A03, "message_type");
                                lmr4.A03("note_type", Integer.valueOf(note.A0B.value));
                                z = note.A0Z;
                                if (z) {
                                    r1 = 6Vz.A03;
                                } else {
                                    r1 = null;
                                }
                                lmr4.A01(r1, "note_model_type");
                                5qo r11 = new 5qo(message);
                                r11.A17 = new NoteMetadata(new Ng9(((6BZ) lmr4).A00));
                                message2 = new Message(r11);
                            }
                            j = note.A05;
                            lValueOf = Long.valueOf(j);
                            boolean zA1W2 = 001.A1W(num, num2);
                            if (z) {
                                190.A03(98874);
                                if (18k.A1Y(1B2.A06(), 72342522171960686L)) {
                                    zIsEmpty = message.A1L.isEmpty();
                                    if (message.A23 == null) {
                                        z4 = false;
                                    }
                                    if (num == num2) {
                                        if (z4) {
                                            190.A03(98874);
                                            if (18k.A1Y(1B2.A06(), 72342522173402492L)) {
                                                String strValueOf9 = String.valueOf(j);
                                                String strValueOf10 = String.valueOf(note.A06);
                                                String strA0b5 = 0SF.A0b("https://facebook.com/notes/", strValueOf9);
                                                str3 = note.A0M;
                                                str4 = str3;
                                                if (str3.length() == 0) {
                                                    str4 = "Status";
                                                }
                                                SendTamXMAMessageParams sendTamXMAMessageParams5 = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b5, (String) null, strValueOf10, strValueOf9, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                                Bundle bundleA010 = 001.A06();
                                                bundleA010.putString("tam_xma_status_reply_note_text", str3);
                                                SentShareAttachment sentShareAttachmentA04 = SentShareAttachment.A00(bundleA010, (Share) null, sendTamXMAMessageParams5);
                                                5qo r12 = new 5qo(message2);
                                                r12.A0b = sentShareAttachmentA04;
                                                message2 = new Message(r12);
                                            }
                                        } else {
                                            String strValueOf11 = String.valueOf(j);
                                            String strValueOf12 = String.valueOf(note.A06);
                                            String strA0b6 = 0SF.A0b("https://facebook.com/notes/", strValueOf11);
                                            str3 = note.A0M;
                                            str4 = str3;
                                            if (str3.length() == 0) {
                                                str4 = "Status";
                                            }
                                            SendTamXMAMessageParams sendTamXMAMessageParams6 = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b6, (String) null, strValueOf12, strValueOf11, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                            Bundle bundleA011 = 001.A06();
                                            bundleA011.putString("tam_xma_status_reply_note_text", str3);
                                            SentShareAttachment sentShareAttachmentA05 = SentShareAttachment.A00(bundleA011, (Share) null, sendTamXMAMessageParams6);
                                            5qo r13 = new 5qo(message2);
                                            r13.A0b = sentShareAttachmentA05;
                                            message2 = new Message(r13);
                                        }
                                    } else if (zIsEmpty) {
                                        if (z4) {
                                            String strValueOf13 = String.valueOf(j);
                                            String strValueOf14 = String.valueOf(note.A06);
                                            String strA0b7 = 0SF.A0b("https://facebook.com/notes/", strValueOf13);
                                            str3 = note.A0M;
                                            str4 = str3;
                                            if (str3.length() == 0) {
                                                str4 = "Status";
                                            }
                                            SendTamXMAMessageParams sendTamXMAMessageParams7 = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b7, (String) null, strValueOf14, strValueOf13, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                            Bundle bundleA012 = 001.A06();
                                            bundleA012.putString("tam_xma_status_reply_note_text", str3);
                                            SentShareAttachment sentShareAttachmentA06 = SentShareAttachment.A00(bundleA012, (Share) null, sendTamXMAMessageParams7);
                                            5qo r14 = new 5qo(message2);
                                            r14.A0b = sentShareAttachmentA06;
                                            message2 = new Message(r14);
                                        } else {
                                            String strValueOf15 = String.valueOf(j);
                                            String strValueOf16 = String.valueOf(note.A06);
                                            String strA0b8 = 0SF.A0b("https://facebook.com/notes/", strValueOf15);
                                            str3 = note.A0M;
                                            str4 = str3;
                                            if (str3.length() == 0) {
                                                str4 = "Status";
                                            }
                                            SendTamXMAMessageParams sendTamXMAMessageParams8 = new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, Long.valueOf(note.A04), "none", strA0b8, (String) null, strValueOf16, strValueOf15, str2, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 0, 3075, false);
                                            Bundle bundleA013 = 001.A06();
                                            bundleA013.putString("tam_xma_status_reply_note_text", str3);
                                            SentShareAttachment sentShareAttachmentA07 = SentShareAttachment.A00(bundleA013, (Share) null, sendTamXMAMessageParams8);
                                            5qo r15 = new 5qo(message2);
                                            r15.A0b = sentShareAttachmentA07;
                                            message2 = new Message(r15);
                                        }
                                    }
                                }
                            }
                            z4 = zA1W2;
                        } else {
                            lValueOf = null;
                            message2 = message;
                        }
                        i = 7;
                    }
                } catch (Throwable th) {
                    unitA1C = 4HW.A1C(th);
                }
            } else {
                lValueOf = null;
                message2 = message;
                i = 0;
            }
        }
        9QC r16 = (9QC) 1DJ.A06(fbUserSession, 149135);
        HashMap map = new HashMap((java.util.Map) message2.A1O);
        map.put("is_note_reply", "true");
        PKP.A02(this.A04.A01, map);
        if (this.A0B == 0Rv.A01) {
            map.put("posttap_v2_reply", "true");
        }
        5qo r17 = new 5qo(message2);
        r17.A0J(map);
        5qo r18 = new 5qo(new Message(r17));
        if (lValueOf != null) {
            9te.A00(r18, strA15, i, lValueOf.longValue(), z4);
        }
        1JE.A0G(new C5998Mz5(message, this, 2), r16.A0L(5GM.A00(str), new Message(r18), navigationTrigger, this.A06), (Executor) 18k.A0n(this.A03));
    }
}
