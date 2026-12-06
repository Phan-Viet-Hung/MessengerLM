package X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.NoteWithUserInfo;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NOs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6621NOs extends Vuw implements fum {
    public final /* synthetic */ boolean $hasActiveStory;
    public final /* synthetic */ MontageBucketPreview $montageThreadInfo;
    public final /* synthetic */ UAF $notificationType;
    public final /* synthetic */ 2lT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6621NOs(UAF uaf, 2lT r3, MontageBucketPreview montageBucketPreview, boolean z) {
        super(2);
        this.this$0 = r3;
        this.$hasActiveStory = z;
        this.$notificationType = uaf;
        this.$montageThreadInfo = montageBucketPreview;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) obj;
        String str = (String) obj2;
        csz.A0n(noteWithUserInfo);
        if (this.this$0.A04.E4M()) {
            boolean z = this.$hasActiveStory;
            UAF uaf = this.$notificationType;
            2lT.A01(this.this$0).A05(new NAD(this.this$0, LFV.A01(uaf, noteWithUserInfo, str, new NLX(this.$montageThreadInfo, uaf, this.this$0, noteWithUserInfo, str, 2, z), z)));
        }
        return Unit.INSTANCE;
    }
}
