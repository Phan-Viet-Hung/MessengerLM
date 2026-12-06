package X;

import com.facebook.presence.api.model.Note;
import com.facebook.user.model.UserKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kky, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0581Kky extends Vuw implements Function0 {
    public final /* synthetic */ 1PS $c;
    public final /* synthetic */ 1G5 $montageBucketInfo;
    public final /* synthetic */ String $otherUserId;
    public final /* synthetic */ Note $recipientNote;
    public final /* synthetic */ 5Tc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0581Kky(1PS r2, 5Tc r3, Note note, String str, 1G5 r6) {
        super(0);
        this.$otherUserId = str;
        this.this$0 = r3;
        this.$c = r2;
        this.$recipientNote = note;
        this.$montageBucketInfo = r6;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        HqO hqOA0G = HqO.A0G(this.this$0, 58);
        2Sn r3 = 4HX.A0N();
        UserKey userKeyA0U = 4HW.A0U(this.$otherUserId);
        r3.A00(this.$c.A0B, this.this$0.A07, userKeyA0U).A03(new KKc(3, hqOA0G, this.$recipientNote, this.$montageBucketInfo, this.this$0));
        return Unit.INSTANCE;
    }
}
