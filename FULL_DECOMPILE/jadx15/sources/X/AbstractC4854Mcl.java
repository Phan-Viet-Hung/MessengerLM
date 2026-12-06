package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* JADX INFO: renamed from: X.Mcl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4854Mcl {
    public final FbUserSession A00;
    public final 19I A01 = 19h.A00(98853);
    public final EnumC4071MAr A02;
    public final EnumC4131MDa A03;

    public AbstractC4854Mcl(FbUserSession fbUserSession, EnumC4071MAr enumC4071MAr, EnumC4131MDa enumC4131MDa) {
        this.A00 = fbUserSession;
        this.A03 = enumC4131MDa;
        this.A02 = enumC4071MAr;
    }

    public H0C A01() {
        G1V g1v;
        float f;
        if (this instanceof M0T) {
            g1v = G1V.A0d;
            f = 1.6652542f;
        } else if (this instanceof M0Y) {
            g1v = G1V.A0T;
            f = 1.6846846f;
        } else if (this instanceof M0X) {
            g1v = Gs2.A0h;
            f = 1.87f;
        } else if (this instanceof M0W) {
            g1v = G1V.A0S;
            f = 1.0505618f;
        } else {
            if (this instanceof M0V) {
                return new GiX(Gs2.A0d, (Integer) null);
            }
            g1v = G1V.A03;
            f = 1.6106558f;
        }
        return new G1R(g1v, f, true);
    }

    public String A02(Context context) {
        int i;
        if (this instanceof M0T) {
            csz.A0n(context);
            i = 2132021799;
        } else {
            if (this instanceof M0Y) {
                return 4HW.A0x(context, 3GX.A02(18l.A0A(context)), 2132033247);
            }
            if (this instanceof M0X) {
                csz.A0n(context);
                i = 2132033227;
            } else if (this instanceof M0W) {
                csz.A0n(context);
                i = 2132038798;
            } else if (this instanceof M0V) {
                csz.A0n(context);
                i = 2132027081;
            } else {
                csz.A0n(context);
                i = 2132033205;
            }
        }
        return context.getString(i);
    }

    public String A03(Context context) {
        int i;
        if (this instanceof M0T) {
            csz.A0n(context);
            i = 2132021800;
        } else if (this instanceof M0Y) {
            csz.A0n(context);
            i = 2132033248;
        } else if (this instanceof M0X) {
            csz.A0n(context);
            i = 2132033228;
        } else if (this instanceof M0W) {
            csz.A0n(context);
            i = 2132038799;
        } else if (this instanceof M0V) {
            csz.A0n(context);
            i = 2132027082;
        } else {
            csz.A0n(context);
            i = 2132033206;
        }
        return context.getString(i);
    }

    public boolean A04() {
        if (!(this instanceof M0Y)) {
            if (this instanceof M0X) {
                19I.A0H(this.A01);
                return 23E.A00();
            }
            if (!(this instanceof M0W)) {
                return true;
            }
            19I.A0H(this.A01);
            return 23E.A04(this.A00);
        }
        0MK r7 = this.A01.A00;
        r7.get();
        FbUserSession fbUserSession = this.A00;
        if (18k.A1Y(18l.A0M(fbUserSession), 72339876473475488L)) {
            r7.get();
            if (18k.A1Y(1B2.A06(), 72339876474196387L)) {
                8iT r5 = (8iT) 1DJ.A06(fbUserSession, 131125);
                1Dn r0 = 8iT.A02;
                NotesAudienceControlType notesAudienceControlTypeA03 = r5.A03(false, true);
                r7.get();
                if ((!18k.A1Y(1B2.A06(), 72339876474261924L) || r5.A06()) && notesAudienceControlTypeA03 != NotesAudienceControlType.PUBLIC) {
                    return true;
                }
            }
        }
        return false;
    }
}
