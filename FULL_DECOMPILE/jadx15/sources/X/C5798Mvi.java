package X;

import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.presence.note.msys.mutator.MsysNotesMutator;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Mvi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5798Mvi implements MailboxCallback {
    public final int $t;
    public final Object A00;

    @NeverInline
    public C5798Mvi(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Number number;
        switch (this.$t) {
            case 3:
                ANR.A1M(this.A00, obj);
                return;
            case 4:
                6BW r2 = (6BW) ((MailboxNullable) obj).value;
                ArrayList arrayListA0z = 001.A0z();
                if (r2 != null) {
                    int count = r2.resultSet.getCount();
                    for (int i = 0; i < count; i++) {
                        int i2 = AvatarAudioMessagePose.A0A;
                        int integer = r2.resultSet.getInteger(i, 0);
                        String string = r2.resultSet.getString(i, 2);
                        if (string == null) {
                            throw 001.A0P();
                        }
                        String string2 = r2.resultSet.getString(i, 3);
                        if (string2 == null) {
                            throw 001.A0P();
                        }
                        String string3 = r2.resultSet.getString(i, 6);
                        if (string3 == null) {
                            throw 001.A0P();
                        }
                        String string4 = r2.resultSet.getString(i, 7);
                        if (string4 == null) {
                            throw 001.A0P();
                        }
                        String string5 = r2.resultSet.getString(i, 22);
                        if (string5 == null) {
                            throw 001.A0P();
                        }
                        long j = r2.resultSet.getLong(i, 23);
                        String string6 = r2.resultSet.getString(i, 14);
                        if (string6 == null) {
                            throw 001.A0P();
                        }
                        String string7 = r2.resultSet.getString(i, 10);
                        if (string7 == null) {
                            throw 001.A0P();
                        }
                        arrayListA0z.add(new AvatarAudioMessagePose(string, string2, string3, string4, string5, string6, string7, r2.resultSet.getString(i, 18), integer, j));
                    }
                }
                C4806Mby c4806Mby = ((eHo) this.A00).A00;
                c4806Mby.A03.post(new NAB(c4806Mby, arrayListA0z));
                return;
            case 5:
                ((5Bx) this.A00).resumeWith(Integer.valueOf(((990) obj).A00));
                return;
            case 6:
                ((5Bx) this.A00).resumeWith(((MailboxNullable) obj).value);
                return;
            case 7:
                4ae.A00((4ae) 19I.A0F(((MsysNotesMutator) this.A00).A00)).markerPoint(913377048, "deletion_sproc_completed");
                return;
            default:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                ((3Bl) this.A00).set((mailboxNullable == null || (number = (Number) mailboxNullable.value) == null) ? null : 4HW.A0r(number));
                return;
        }
    }
}
