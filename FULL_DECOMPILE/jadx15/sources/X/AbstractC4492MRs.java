package X;

import com.facebook.presence.api.model.NoteTypeEnum;

/* JADX INFO: renamed from: X.MRs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4492MRs {
    /* JADX WARN: Code duplicated, block: B:6:0x000a  */
    public static final boolean A00(NoteTypeEnum noteTypeEnum, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        csz.A0q(noteTypeEnum, 0);
        if (z3) {
            z5 = z2 ? false : true;
        }
        return ((noteTypeEnum == NoteTypeEnum.A08 && z) || (NoteTypeEnum.A01(noteTypeEnum) && z5) || noteTypeEnum == NoteTypeEnum.A03 || noteTypeEnum == NoteTypeEnum.A07 || z4) ? false : true;
    }
}
