package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ll3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2941Ll3 extends 1NX {
    public MigColorScheme A00;
    public NotesAudienceControlType A01;
    public String A02;
    public String A03;
    public Function0 A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public 1Jx render(2Gk r15) throws 0Up {
        AudienceType audienceType;
        csz.A0q(r15, 0);
        NotesAudienceControlType notesAudienceControlType = this.A01;
        String str = this.A03;
        if (notesAudienceControlType != null) {
            switch (notesAudienceControlType.ordinal()) {
                case -1:
                case 0:
                case TonePalette.NEUTRAL /* 1 */:
                    audienceType = AudienceType.A05;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    if (str != null && !QJX.A19(str)) {
                        audienceType = AudienceType.A04;
                        break;
                    }
                case 3:
                    audienceType = AudienceType.A03;
                    break;
                case 4:
                    audienceType = AudienceType.A06;
                    break;
                case 5:
                    audienceType = AudienceType.A02;
                    break;
                default:
                    throw 18k.A1A();
            }
        } else {
            audienceType = AudienceType.A05;
        }
        r15.A09(575558474, 0);
        try {
            RAV rav = (RAV) C1664L9f.A02(r15, this, new Object[]{this.A02}, 27);
            MigColorScheme migColorScheme = this.A00;
            String strA04 = RpZ.A04(r15, audienceType, str);
            GqM gqM = GqM.A03;
            1Jx r2 = RpZ.A00(r15, rav, audienceType, migColorScheme);
            8zP r3 = RpZ.A02(1i4.A1r, migColorScheme, 18);
            Function0 function0 = this.A04;
            return new GZN(r2, r3, (1Rt) null, 20V.A05, gqM, migColorScheme, (CharSequence) null, 0Rv.A00, strA04, function0, 1, true);
        } finally {
            r15.A07();
        }
    }
}
