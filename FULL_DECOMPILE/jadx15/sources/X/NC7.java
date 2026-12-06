package X;

import android.graphics.Typeface;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.note.models.shared.MentionData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC7 implements Runnable {
    public static final String __redex_internal_original_name = "MentionsUtils$getSpannedText$1";
    public final /* synthetic */ SpannableString A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 4aj A02;
    public final /* synthetic */ CharSequence A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ Function0 A05;
    public final /* synthetic */ boolean A06;

    public NC7(SpannableString spannableString, FbUserSession fbUserSession, 4aj r3, CharSequence charSequence, List list, Function0 function0, boolean z) {
        this.A04 = list;
        this.A02 = r3;
        this.A01 = fbUserSession;
        this.A00 = spannableString;
        this.A06 = z;
        this.A05 = function0;
        this.A03 = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<NoteMentionEntry> list = this.A04;
        CharSequence charSequence = this.A03;
        ArrayList arrayListA0z = 001.A0z();
        for (NoteMentionEntry noteMentionEntry : list) {
            MentionData mentionDataA00 = MentionData.Companion.A00(charSequence, String.valueOf(noteMentionEntry.A02), noteMentionEntry.A01, noteMentionEntry.A00);
            if (mentionDataA00 != null) {
                arrayListA0z.add(mentionDataA00);
            }
        }
        4aj r3 = this.A02;
        FbUserSession fbUserSession = this.A01;
        4aj.A06((Typeface) null, this.A00, fbUserSession, r3, arrayListA0z, this.A05, this.A06);
    }
}
