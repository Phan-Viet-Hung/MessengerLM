package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.KOh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0028KOh implements Vgr {
    public final /* synthetic */ 91l A00;

    public C0028KOh(91l r1) {
        this.A00 = r1;
    }

    public void ETl(SharedMedia sharedMedia, List list) {
        boolean zA1S = 18m.A1S(list, sharedMedia);
        Jir jir = this.A00.A05;
        if (jir != null) {
            SharedMediaTabContentImplementation sharedMediaTabContentImplementation = jir.A00.A00;
            TF1 tf1 = sharedMediaTabContentImplementation.A0R;
            if (tf1 != null && tf1.A0F == zA1S) {
                tf1.A1k(sharedMedia);
                return;
            }
            FbUserSession fbUserSession = sharedMediaTabContentImplementation.A06;
            5mG r8 = 1KK.A00(fbUserSession);
            MediaResource mediaResource = sharedMedia.A05;
            String strA02 = mediaResource.A02();
            ThreadKey threadKey = sharedMediaTabContentImplementation.A0K;
            r8.FOQ(new OnMediaSelected(threadKey.A07, mediaResource.A0R, strA02, "thread_settings"));
            Context context = sharedMediaTabContentImplementation.A0G.A0B;
            0YG r11 = sharedMediaTabContentImplementation.A01;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(list);
            6bA.A00(context, r11, fbUserSession, (773) null, threadKey, sharedMediaTabContentImplementation.A0L, sharedMediaTabContentImplementation.A0S, sharedMedia, immutableListCopyOf, "SharedMediaTabContentImplementation", (Function1) null, 0, sharedMediaTabContentImplementation.A0m, false, false, zA1S);
            sharedMediaTabContentImplementation.A0T.A0E(fbUserSession, SharedMediaTabContentImplementation.A0p);
        }
    }
}
