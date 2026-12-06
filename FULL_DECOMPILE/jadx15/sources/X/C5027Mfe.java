package X;

import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* JADX INFO: renamed from: X.Mfe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5027Mfe {
    public boolean A00;
    public boolean A01;
    public final C4622MWw A02;

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public C5027Mfe(Note note) {
        boolean z;
        if (NoteTypeEnum.A01(note.A0B) && note.A0H.length() > 0) {
            z = note.A0S;
        }
        this.A01 = z;
        this.A00 = z;
        this.A02 = new C4622MWw(this);
    }

    public static void A00(Note note, C5027Mfe c5027Mfe) {
        String strValueOf = String.valueOf(note.A09);
        if (c5027Mfe.A01) {
            NotesMusicGrootComponent.Companion.A00(PlayerOrigin.A0O, strValueOf);
            c5027Mfe.A00 = false;
        }
    }
}
