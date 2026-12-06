package X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.notify.opener.NoteNotificationOpener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km9 extends Vuw implements fum {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ 5KX $contentViewManager;
    public final /* synthetic */ 8eU $entryPoint;
    public final /* synthetic */ UAF $notificationType;
    public final /* synthetic */ Function0 $onNavigateToCreation;
    public final /* synthetic */ NoteNotificationOpener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km9(FragmentActivity fragmentActivity, 8eU r3, UAF uaf, 5KX r5, NoteNotificationOpener noteNotificationOpener, Function0 function0) {
        super(2);
        this.$contentViewManager = r5;
        this.$notificationType = uaf;
        this.this$0 = noteNotificationOpener;
        this.$activity = fragmentActivity;
        this.$entryPoint = r3;
        this.$onNavigateToCreation = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) obj;
        String str = (String) obj2;
        csz.A0q(noteWithUserInfo, 0);
        if (this.$contentViewManager.E4M()) {
            UAF uaf = this.$notificationType;
            NoteNotificationOpener noteNotificationOpener = this.this$0;
            FragmentActivity fragmentActivity = this.$activity;
            LFV lfvA01 = LFV.A01(uaf, noteWithUserInfo, str, new KlA(1, noteNotificationOpener, this.$entryPoint, noteWithUserInfo, this.$contentViewManager, fragmentActivity, uaf, this.$onNavigateToCreation), false);
            this.$contentViewManager.FtW(lfvA01, 0Rv.A0j, AbstractC1599L6s.A00(171));
        }
        return Unit.INSTANCE;
    }
}
