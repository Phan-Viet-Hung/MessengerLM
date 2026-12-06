package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZU {
    public final /* synthetic */ C1790LFh A00;

    public MZU(C1790LFh c1790LFh) {
        this.A00 = c1790LFh;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    public void A00(NotesAudienceControlType notesAudienceControlType) {
        4aA r1;
        int i;
        int iIntValue;
        boolean z;
        C1790LFh c1790LFh = this.A00;
        NotesAudienceControlType notesAudienceControlType2 = c1790LFh.A09;
        if (notesAudienceControlType2 == null) {
            csz.A0x("selectedAudienceOptionTag");
            throw 0S4.createAndThrow();
        }
        c1790LFh.A09 = notesAudienceControlType;
        if (c1790LFh.A0F && notesAudienceControlType == NotesAudienceControlType.CLOSE_FRIENDS && notesAudienceControlType2 != notesAudienceControlType) {
            FbUserSession fbUserSession = c1790LFh.A06;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            C5332Mmc c5332Mmc = (C5332Mmc) 1DJ.A06(fbUserSession, 131423);
            Integer num = c1790LFh.A0N;
            boolean z2 = c1790LFh.A0Q;
            String str = c5332Mmc.A02;
            if (str != null) {
                0K2 r4 = C5332Mmc.A00(c5332Mmc);
                if (r4.isSampled()) {
                    r4.A7o(EnumC4238MHn.CF_AUDIENCE_OPTION_SELECTED, "event");
                    r4.A7o(MHX.STATUS_AUDIENCE_SETTINGS, "surface");
                    ANR.A1B(r4, str);
                    if (num != null && (iIntValue = num.intValue()) >= 0) {
                        if (iIntValue == 0) {
                            z = z2 ? false : true;
                        }
                        r4.A7P("is_create", Boolean.valueOf(z));
                        Fv3.A1J(z ? EnumC4231MHg.SETTINGS_CREATE_LINK : EnumC4231MHg.SETTINGS_EDIT_LINK, r4);
                    }
                    r4.EAs();
                }
            }
        }
        switch (notesAudienceControlType.ordinal()) {
            case 0:
                r1 = c1790LFh.A07;
                if (r1 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                i = 1;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                r1 = c1790LFh.A07;
                if (r1 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                i = 2;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r1 = c1790LFh.A07;
                if (r1 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                i = 3;
                break;
            case 3:
                r1 = c1790LFh.A07;
                if (r1 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                i = 13;
                break;
            case 4:
                r1 = c1790LFh.A07;
                if (r1 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                i = 24;
                break;
            case 5:
                r1 = c1790LFh.A07;
                if (r1 == null) {
                    csz.A0x("notesCreationLogger");
                    throw 0S4.createAndThrow();
                }
                i = 25;
                break;
            default:
                throw 18k.A1A();
        }
        r1.A07(i);
        4aA r5 = c1790LFh.A07;
        if (r5 == null) {
            csz.A0x("notesCreationLogger");
            throw 0S4.createAndThrow();
        }
        if (c1790LFh.A06 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        r5.A08(AbstractC4493MRt.A00(notesAudienceControlType), 2lG.A0G, c1790LFh.A04, (JH0) null, c1790LFh.A05, c1790LFh.A0D);
        c1790LFh.A1j();
    }
}
