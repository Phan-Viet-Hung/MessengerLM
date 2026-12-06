package X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO0 extends Vuw implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Long $expirationTimeMs;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $noteId;
    public final /* synthetic */ int $noteType;
    public final /* synthetic */ Long $numericNoteId;
    public final /* synthetic */ Function1 $onResult;
    public final /* synthetic */ String $ownerId;
    public final /* synthetic */ U8U $replySurface;
    public final /* synthetic */ String $statusText;
    public final /* synthetic */ String $text;
    public final /* synthetic */ String $xmaPhotoUri;
    public final /* synthetic */ PM1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO0(Context context, FbUserSession fbUserSession, PM1 pm1, U8U u8u, Long l, Long l2, String str, String str2, String str3, String str4, String str5, Function1 function1, int i) {
        super(1);
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$text = str;
        this.$expirationTimeMs = l;
        this.$noteType = i;
        this.this$0 = pm1;
        this.$replySurface = u8u;
        this.$xmaPhotoUri = str2;
        this.$noteId = str3;
        this.$statusText = str4;
        this.$ownerId = str5;
        this.$numericNoteId = l2;
        this.$onResult = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadKey threadKey = (ThreadKey) obj;
        String strA00 = 7Bq.A00(60);
        csz.A0q(threadKey, 0);
        try {
            Message messageA0K = ((PM8) 18n.A0Q(this.$context, 149143)).A0K(this.$fbUserSession, threadKey, this.$text);
            LMR lmr = new LMR();
            Long l = this.$expirationTimeMs;
            lmr.A05("expiration_timestamp_ms", Long.valueOf(l != null ? l.longValue() : 0L));
            lmr.A04("mentions", QJa.A00);
            lmr.A01(As5.A03, "message_type");
            lmr.A03("note_type", Integer.valueOf(this.$noteType));
            lmr.A01(6Vz.A03, "note_model_type");
            Ng9 ng9 = new Ng9(((6BZ) lmr).A00);
            HashMap map = new HashMap((java.util.Map) messageA0K.A1O);
            map.put("is_note_reply", "true");
            PKP.A02(PM1.A00(this.$replySurface), map);
            5qo r4 = new 5qo(messageA0K);
            r4.A17 = new NoteMetadata(ng9);
            r4.A0J(map);
            Message message = new Message(r4);
            if (this.$xmaPhotoUri != null) {
                5qo r6 = new 5qo(message);
                String str = this.$noteId;
                csz.A0q(str, 0);
                String strA0b = 0SF.A0b("https://facebook.com/notes/", str);
                String string = this.$statusText;
                if (string == null || QJX.A19(string)) {
                    string = this.$context.getString(2132020968);
                }
                r6.A0b = SentShareAttachment.A00((Bundle) null, (Share) null, new SendTamXMAMessageParams((Boolean) null, (Integer) null, (Integer) null, (Integer) null, this.$expirationTimeMs, "none", strA0b, (String) null, this.$ownerId, this.$noteId, this.$xmaPhotoUri, string, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, 4, 3075, false));
                message = new Message(r6);
            }
            FbUserSession fbUserSession = this.$fbUserSession;
            Long l2 = this.$numericNoteId;
            boolean z = !threadKey.A1G();
            csz.A0q(fbUserSession, 0);
            5qo r8 = new 5qo(message);
            if (l2 != null) {
                9te.A00(r8, (String) null, 7, l2.longValue(), z);
            }
            PM1.A07(this.this$0, threadKey, ((9QC) 1DJ.A06(this.$fbUserSession, 149135)).A0L(5GM.A00(strA00), new Message(r8), NavigationTrigger.A05(Nc0.A00(160)), strA00), "status reply", this.$onResult);
        } catch (Throwable th) {
            0sS.A0H(Nc0.A00(5), "Failed to start status reply send", th);
            this.$onResult.invoke(V9A.A00);
        }
        return Unit.INSTANCE;
    }
}
